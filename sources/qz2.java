// default package

import android.text.TextUtils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ qz2(Object obj, Object obj2, int i, Serializable serializable, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = serializable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    /* JADX WARN: Type inference failed for: r1v19, types: [cj6] */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r7v6, types: [mv3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.a) {
            case 0:
                final a03 a03Var = (a03) this.c;
                final ArrayList arrayList3 = (ArrayList) this.d;
                final byte b = this.b;
                final ArrayList arrayList4 = (ArrayList) this.e;
                a03Var.getMessagesController().q4(arrayList3, b == 1);
                final dv6 dv6Var = new dv6();
                final boolean isEmpty = arrayList4.isEmpty();
                if (b == 2 && !a03Var.i0.isEmpty()) {
                    int i = 0;
                    while (i < arrayList4.size()) {
                        if (a03Var.j0.get(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i)).user_id)) != null) {
                            arrayList4.remove(i);
                            i--;
                        }
                        i++;
                    }
                    arrayList4.addAll(a03Var.i0);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    TLRPC.User b2 = a03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i2)).user_id));
                    if (b2 != null) {
                        dv6Var.k(b2.id, b2);
                    }
                }
                Utilities.d.b(new Runnable() { // from class: sz2
                    @Override // java.lang.Runnable
                    public final void run() {
                        long j;
                        HashMap hashMap;
                        HashMap hashMap2;
                        int i3;
                        ArrayList arrayList5;
                        int i4;
                        ConcurrentHashMap concurrentHashMap;
                        long j2;
                        long s;
                        final a03 a03Var2 = a03.this;
                        ArrayList arrayList6 = a03Var2.x;
                        if (z31.a) {
                            lk4.b("done loading contacts");
                        }
                        final byte b3 = b;
                        ArrayList arrayList7 = arrayList4;
                        long j3 = 1000;
                        int i5 = 0;
                        byte b4 = 1;
                        if (b3 != 1 || (!arrayList7.isEmpty() && Math.abs((System.currentTimeMillis() / 1000) - a03Var2.getUserConfig().r) < 86400)) {
                            j = 1000;
                        } else {
                            ArrayList arrayList8 = new ArrayList(arrayList7);
                            Collections.sort(arrayList8, new wa((byte) 28));
                            int size = arrayList8.size();
                            long j4 = 0;
                            int i6 = -1;
                            while (i6 < size) {
                                if (i6 == -1) {
                                    j2 = j3;
                                    s = c57.s(j4, a03Var2.getUserConfig().h);
                                } else {
                                    j2 = j3;
                                    s = c57.s(j4, ((TLRPC.TL_contact) arrayList8.get(i6)).user_id);
                                }
                                j4 = s;
                                i6++;
                                j3 = j2;
                            }
                            j = j3;
                            a03Var2.A(j4, false);
                            if (arrayList7.isEmpty()) {
                                an.h3(new fz2(a03Var2, (byte) 9));
                                return;
                            }
                        }
                        if (b3 == 0) {
                            a03Var2.getUserConfig().r = (int) (System.currentTimeMillis() / j);
                            a03Var2.getUserConfig().u(false);
                        }
                        int i7 = 0;
                        final boolean z = false;
                        while (i7 < arrayList7.size()) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList7.get(i7);
                            if (wp7.w1(a03Var2.currentAccount).b2(Long.valueOf(tL_contact.user_id)) == null && tL_contact.user_id != a03Var2.getUserConfig().e()) {
                                arrayList7.remove(i7);
                                i7--;
                                z = true;
                            }
                            i7++;
                        }
                        if (b3 != 1) {
                            a03Var2.getMessagesStorage().r1(arrayList3, null, true, true);
                            a03Var2.getMessagesStorage().h1(arrayList7, b3 != 2);
                        }
                        Collator u = a03.u();
                        dv6 dv6Var2 = dv6Var;
                        Collections.sort(arrayList7, new mz2(dv6Var2, u, b4));
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(20, 1.0f, 2);
                        final HashMap hashMap3 = new HashMap();
                        final HashMap hashMap4 = new HashMap();
                        final ArrayList arrayList9 = new ArrayList();
                        final ArrayList arrayList10 = new ArrayList();
                        if (a03Var2.r) {
                            hashMap = null;
                            hashMap2 = null;
                        } else {
                            hashMap2 = new HashMap();
                            hashMap = new HashMap();
                        }
                        while (i5 < arrayList7.size()) {
                            TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) arrayList7.get(i5);
                            boolean z2 = z;
                            ArrayList arrayList11 = arrayList6;
                            TLRPC.User user = (TLRPC.User) dv6Var2.f(tL_contact2.user_id);
                            if (user == null) {
                                arrayList5 = arrayList7;
                                concurrentHashMap = concurrentHashMap2;
                                i3 = i5;
                            } else {
                                i3 = i5;
                                concurrentHashMap2.put(Long.valueOf(tL_contact2.user_id), tL_contact2);
                                if (hashMap2 == null || TextUtils.isEmpty(user.phone)) {
                                    arrayList5 = arrayList7;
                                    i4 = 0;
                                } else {
                                    hashMap2.put(user.phone, tL_contact2);
                                    arrayList5 = arrayList7;
                                    i4 = 0;
                                    hashMap.put(user.phone.substring(Math.max(0, r11.length() - 7)), tL_contact2);
                                }
                                String k = nee.k(user, true);
                                concurrentHashMap = concurrentHashMap2;
                                if (k.length() > 1) {
                                    k = k.substring(i4, 1);
                                }
                                String upperCase = k.length() == 0 ? "#" : k.toUpperCase();
                                String str = (String) a03Var2.I.get(upperCase);
                                if (str != null) {
                                    upperCase = str;
                                }
                                ArrayList arrayList12 = (ArrayList) hashMap3.get(upperCase);
                                if (arrayList12 == null) {
                                    arrayList12 = new ArrayList();
                                    hashMap3.put(upperCase, arrayList12);
                                    arrayList9.add(upperCase);
                                }
                                arrayList12.add(tL_contact2);
                                if (user.mutual_contact) {
                                    ArrayList arrayList13 = (ArrayList) hashMap4.get(upperCase);
                                    if (arrayList13 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap4.put(upperCase, arrayList13);
                                        arrayList10.add(upperCase);
                                    }
                                    arrayList13.add(tL_contact2);
                                }
                            }
                            i5 = i3 + 1;
                            arrayList6 = arrayList11;
                            z = z2;
                            arrayList7 = arrayList5;
                            concurrentHashMap2 = concurrentHashMap;
                        }
                        final ArrayList arrayList14 = arrayList7;
                        final ConcurrentHashMap concurrentHashMap3 = concurrentHashMap2;
                        ArrayList arrayList15 = arrayList6;
                        Collections.sort(arrayList9, new fq0(u, (byte) 5));
                        Collections.sort(arrayList10, new fq0(u, (byte) 6));
                        final boolean z3 = isEmpty;
                        an.h3(new Runnable() { // from class: tz2
                            @Override // java.lang.Runnable
                            public final void run() {
                                a03 a03Var3 = a03.this;
                                ArrayList arrayList16 = arrayList14;
                                ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
                                HashMap hashMap5 = hashMap3;
                                HashMap hashMap6 = hashMap4;
                                ArrayList arrayList17 = arrayList9;
                                ArrayList arrayList18 = arrayList10;
                                byte b5 = b3;
                                boolean z4 = z3;
                                boolean z5 = z;
                                a03Var3.i0 = arrayList16;
                                a03Var3.j0 = concurrentHashMap4;
                                a03Var3.k0 = hashMap5;
                                a03Var3.m0 = hashMap6;
                                a03Var3.l0 = arrayList17;
                                a03Var3.n0 = arrayList18;
                                a03Var3.n = true;
                                byte b6 = 0;
                                if (b5 != 2) {
                                    synchronized (a03Var3.c) {
                                        a03Var3.b = false;
                                    }
                                }
                                Utilities.h.b(new pz2(a03Var3, new ArrayList(a03Var3.i0), b6));
                                a03Var3.N();
                                a03Var3.getNotificationCenter().k(q28.N, new Object[0]);
                                if (b5 == 1 || z4) {
                                    a03Var3.J(false);
                                } else {
                                    a03Var3.L();
                                }
                                if (z5) {
                                    a03Var3.A(0L, false);
                                }
                            }
                        });
                        if (!arrayList15.isEmpty() && a03Var2.h && a03Var2.r) {
                            a03Var2.c(arrayList15, null, null, null);
                            arrayList15.clear();
                        }
                        if (hashMap2 != null) {
                            an.h3(new uz2(a03Var2, hashMap2, hashMap, (byte) 0));
                        } else {
                            a03Var2.h = true;
                        }
                    }
                });
                break;
            case 1:
                lz5 lz5Var = (lz5) this.c;
                String str = (String) this.d;
                byte b3 = this.b;
                File file = (File) this.e;
                ?? r6 = lz5Var.i;
                HashMap hashMap = lz5Var.g;
                HashMap hashMap2 = lz5Var.l;
                jz5 jz5Var = (jz5) hashMap2.get(str);
                if (jz5Var != null && jz5Var.a != null) {
                    lz5Var.r(b3, file, jz5Var);
                    hashMap2.remove(str);
                }
                zy5 zy5Var = (zy5) hashMap.get(str);
                if (zy5Var != null) {
                    ArrayList arrayList5 = zy5Var.v;
                    hashMap.remove(str);
                    lz5Var.h.remove(str);
                    ArrayList arrayList6 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                        String str2 = (String) zy5Var.x.get(i3);
                        String str3 = (String) zy5Var.y.get(i3);
                        int intValue = ((Integer) zy5Var.z.get(i3)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList5.get(i3);
                        int intValue2 = ((Integer) zy5Var.w.get(i3)).intValue();
                        zy5 zy5Var2 = (zy5) r6.get(str2);
                        if (zy5Var2 == null) {
                            zy5Var2 = new zy5(lz5Var);
                            zy5Var2.a = zy5Var.a;
                            zy5Var2.h = zy5Var.h;
                            zy5Var2.o = zy5Var.o;
                            zy5Var2.p = file;
                            zy5Var2.j = zy5Var.j;
                            zy5Var2.c = zy5Var.c;
                            zy5Var2.d = str2;
                            zy5Var2.n = zy5Var.n;
                            zy5Var2.i = zy5Var.i;
                            zy5Var2.m = intValue;
                            zy5Var2.g = zy5Var.g;
                            zy5Var2.r = zy5Var.r;
                            zy5Var2.u = new az5(lz5Var, zy5Var2);
                            zy5Var2.f = str3;
                            zy5Var2.l = zy5Var.l;
                            r6.put(str2, zy5Var2);
                            lz5Var.j.add(lz5.j(str2));
                            arrayList6.add(zy5Var2.u);
                        }
                        zy5Var2.a(imageReceiver, str2, str3, intValue, intValue2);
                    }
                    for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                        az5 az5Var = (az5) arrayList6.get(i4);
                        zy5 zy5Var3 = az5Var.c;
                        if (zy5Var3.m == 1) {
                            lz5Var.q.b(az5Var);
                        } else {
                            h13 h13Var = lz5Var.p;
                            boolean z = zy5Var3.a;
                            if (!z) {
                                h13Var.getClass();
                                az5Var = new mv3(z ? 1 : 0, az5Var);
                            }
                            ((lv3) h13Var.b).execute(az5Var);
                        }
                    }
                    break;
                }
                break;
            default:
                ?? r1 = (cj6) this.c;
                NotificationsSettingsActivity notificationsSettingsActivity = (NotificationsSettingsActivity) this.d;
                byte b4 = this.b;
                String str4 = (String) this.e;
                r1.c();
                ArrayList arrayList7 = null;
                if (b4 == 1) {
                    arrayList = notificationsSettingsActivity.d;
                } else if (b4 != 0) {
                    if (b4 == 4) {
                        arrayList2 = null;
                    } else if (b4 == 3) {
                        arrayList7 = notificationsSettingsActivity.h;
                        arrayList2 = notificationsSettingsActivity.n;
                    } else {
                        arrayList = notificationsSettingsActivity.f;
                    }
                    NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = new NotificationsCustomSettingsActivity(b4, arrayList7, arrayList2, false);
                    notificationsCustomSettingsActivity.K = true;
                    notificationsCustomSettingsActivity.y0(false);
                    r1.v(notificationsCustomSettingsActivity, false);
                    if ("show".equalsIgnoreCase(str4)) {
                        r1.y("showRow");
                    }
                    if ("new".equalsIgnoreCase(str4)) {
                        r1.y("newRow");
                    }
                    if ("important".equalsIgnoreCase(str4)) {
                        r1.y("importantRow");
                    }
                    if ("messages".equalsIgnoreCase(str4)) {
                        r1.y("messagesRow");
                    }
                    if ("stories".equalsIgnoreCase(str4)) {
                        r1.y("storiesRow");
                    }
                    if ("preview".equalsIgnoreCase(str4)) {
                        r1.y("previewRow");
                    }
                    if ("show-sender".equalsIgnoreCase(str4)) {
                        r1.y("showSenderRow");
                    }
                    if ("sound".equalsIgnoreCase(str4)) {
                        r1.y("soundRow");
                    }
                    if ("add-exception".equalsIgnoreCase(str4)) {
                        r1.y("addExceptionRow");
                    }
                    if ("delete-exceptions".equalsIgnoreCase(str4)) {
                        r1.y("deleteExceptionsRow");
                    }
                    if ("light-color".equalsIgnoreCase(str4)) {
                        r1.y("lightColorRow");
                    }
                    if ("vibrate".equalsIgnoreCase(str4)) {
                        r1.y("vibrateRow");
                    }
                    if ("popup".equalsIgnoreCase(str4)) {
                        r1.y("popupRow");
                    }
                    if (!"priority".equalsIgnoreCase(str4)) {
                        r1.y("priorityRow");
                        break;
                    }
                } else {
                    arrayList = notificationsSettingsActivity.e;
                }
                arrayList7 = arrayList;
                arrayList2 = null;
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity2 = new NotificationsCustomSettingsActivity(b4, arrayList7, arrayList2, false);
                notificationsCustomSettingsActivity2.K = true;
                notificationsCustomSettingsActivity2.y0(false);
                r1.v(notificationsCustomSettingsActivity2, false);
                if ("show".equalsIgnoreCase(str4)) {
                }
                if ("new".equalsIgnoreCase(str4)) {
                }
                if ("important".equalsIgnoreCase(str4)) {
                }
                if ("messages".equalsIgnoreCase(str4)) {
                }
                if ("stories".equalsIgnoreCase(str4)) {
                }
                if ("preview".equalsIgnoreCase(str4)) {
                }
                if ("show-sender".equalsIgnoreCase(str4)) {
                }
                if ("sound".equalsIgnoreCase(str4)) {
                }
                if ("add-exception".equalsIgnoreCase(str4)) {
                }
                if ("delete-exceptions".equalsIgnoreCase(str4)) {
                }
                if ("light-color".equalsIgnoreCase(str4)) {
                }
                if ("vibrate".equalsIgnoreCase(str4)) {
                }
                if ("popup".equalsIgnoreCase(str4)) {
                }
                if (!"priority".equalsIgnoreCase(str4)) {
                }
                break;
        }
    }
}
