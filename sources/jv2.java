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
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jv2(Object obj, Object obj2, int i, Serializable serializable, byte b) {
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
    /* JADX WARN: Type inference failed for: r1v19, types: [p96] */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r7v6, types: [xq3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.a) {
            case 0:
                final uv2 uv2Var = (uv2) this.c;
                final ArrayList arrayList3 = (ArrayList) this.d;
                final byte b = this.b;
                final ArrayList arrayList4 = (ArrayList) this.e;
                uv2Var.getMessagesController().o4(arrayList3, b == 1);
                final bm6 bm6Var = new bm6();
                final boolean isEmpty = arrayList4.isEmpty();
                if (b == 2 && !uv2Var.i0.isEmpty()) {
                    int i = 0;
                    while (i < arrayList4.size()) {
                        if (uv2Var.j0.get(Long.valueOf(((jub) arrayList4.get(i)).user_id)) != null) {
                            arrayList4.remove(i);
                            i--;
                        }
                        i++;
                    }
                    arrayList4.addAll(uv2Var.i0);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    s8d b2 = uv2Var.getMessagesController().b2(Long.valueOf(((jub) arrayList4.get(i2)).user_id));
                    if (b2 != null) {
                        bm6Var.k(b2.id, b2);
                    }
                }
                Utilities.d.b(new Runnable() { // from class: lv2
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
                        final uv2 uv2Var2 = uv2.this;
                        ArrayList arrayList6 = uv2Var2.x;
                        if (n21.a) {
                            qe4.b("done loading contacts");
                        }
                        final byte b3 = b;
                        ArrayList arrayList7 = arrayList4;
                        long j3 = 1000;
                        int i5 = 0;
                        if (b3 != 1 || (!arrayList7.isEmpty() && Math.abs((System.currentTimeMillis() / 1000) - uv2Var2.getUserConfig().r) < 86400)) {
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
                                    s = cw6.s(j4, uv2Var2.getUserConfig().h);
                                } else {
                                    j2 = j3;
                                    s = cw6.s(j4, ((jub) arrayList8.get(i6)).user_id);
                                }
                                j4 = s;
                                i6++;
                                j3 = j2;
                            }
                            j = j3;
                            uv2Var2.A(j4, false);
                            if (arrayList7.isEmpty()) {
                                pm.h3(new yu2(uv2Var2, (byte) 9));
                                return;
                            }
                        }
                        if (b3 == 0) {
                            uv2Var2.getUserConfig().r = (int) (System.currentTimeMillis() / j);
                            uv2Var2.getUserConfig().u(false);
                        }
                        int i7 = 0;
                        final boolean z = false;
                        while (i7 < arrayList7.size()) {
                            jub jubVar = (jub) arrayList7.get(i7);
                            if (gg7.w1(uv2Var2.currentAccount).b2(Long.valueOf(jubVar.user_id)) == null && jubVar.user_id != uv2Var2.getUserConfig().e()) {
                                arrayList7.remove(i7);
                                i7--;
                                z = true;
                            }
                            i7++;
                        }
                        if (b3 != 1) {
                            uv2Var2.getMessagesStorage().s1(arrayList3, null, true, true);
                            uv2Var2.getMessagesStorage().i1(arrayList7, b3 != 2);
                        }
                        Collator u = uv2.u();
                        bm6 bm6Var2 = bm6Var;
                        Collections.sort(arrayList7, new fv2(bm6Var2, u, (byte) 1));
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(20, 1.0f, 2);
                        final HashMap hashMap3 = new HashMap();
                        final HashMap hashMap4 = new HashMap();
                        final ArrayList arrayList9 = new ArrayList();
                        final ArrayList arrayList10 = new ArrayList();
                        if (uv2Var2.r) {
                            hashMap = null;
                            hashMap2 = null;
                        } else {
                            hashMap2 = new HashMap();
                            hashMap = new HashMap();
                        }
                        while (i5 < arrayList7.size()) {
                            jub jubVar2 = (jub) arrayList7.get(i5);
                            boolean z2 = z;
                            ArrayList arrayList11 = arrayList6;
                            s8d s8dVar = (s8d) bm6Var2.f(jubVar2.user_id);
                            if (s8dVar == null) {
                                arrayList5 = arrayList7;
                                concurrentHashMap = concurrentHashMap2;
                                i3 = i5;
                            } else {
                                i3 = i5;
                                concurrentHashMap2.put(Long.valueOf(jubVar2.user_id), jubVar2);
                                if (hashMap2 == null || TextUtils.isEmpty(s8dVar.phone)) {
                                    arrayList5 = arrayList7;
                                    i4 = 0;
                                } else {
                                    hashMap2.put(s8dVar.phone, jubVar2);
                                    arrayList5 = arrayList7;
                                    i4 = 0;
                                    hashMap.put(s8dVar.phone.substring(Math.max(0, r11.length() - 7)), jubVar2);
                                }
                                String k = iif.k(s8dVar, true);
                                concurrentHashMap = concurrentHashMap2;
                                if (k.length() > 1) {
                                    k = k.substring(i4, 1);
                                }
                                String upperCase = k.length() == 0 ? "#" : k.toUpperCase();
                                String str = (String) uv2Var2.I.get(upperCase);
                                if (str != null) {
                                    upperCase = str;
                                }
                                ArrayList arrayList12 = (ArrayList) hashMap3.get(upperCase);
                                if (arrayList12 == null) {
                                    arrayList12 = new ArrayList();
                                    hashMap3.put(upperCase, arrayList12);
                                    arrayList9.add(upperCase);
                                }
                                arrayList12.add(jubVar2);
                                if (s8dVar.mutual_contact) {
                                    ArrayList arrayList13 = (ArrayList) hashMap4.get(upperCase);
                                    if (arrayList13 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap4.put(upperCase, arrayList13);
                                        arrayList10.add(upperCase);
                                    }
                                    arrayList13.add(jubVar2);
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
                        Collections.sort(arrayList9, new cp0(u, (byte) 5));
                        Collections.sort(arrayList10, new cp0(u, (byte) 6));
                        final boolean z3 = isEmpty;
                        pm.h3(new Runnable() { // from class: mv2
                            @Override // java.lang.Runnable
                            public final void run() {
                                uv2 uv2Var3 = uv2.this;
                                ArrayList arrayList16 = arrayList14;
                                ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
                                HashMap hashMap5 = hashMap3;
                                HashMap hashMap6 = hashMap4;
                                ArrayList arrayList17 = arrayList9;
                                ArrayList arrayList18 = arrayList10;
                                byte b4 = b3;
                                boolean z4 = z3;
                                boolean z5 = z;
                                uv2Var3.i0 = arrayList16;
                                uv2Var3.j0 = concurrentHashMap4;
                                uv2Var3.k0 = hashMap5;
                                uv2Var3.m0 = hashMap6;
                                uv2Var3.l0 = arrayList17;
                                uv2Var3.n0 = arrayList18;
                                uv2Var3.n = true;
                                byte b5 = 0;
                                if (b4 != 2) {
                                    synchronized (uv2Var3.c) {
                                        uv2Var3.b = false;
                                    }
                                }
                                Utilities.h.b(new iv2(uv2Var3, new ArrayList(uv2Var3.i0), b5));
                                uv2Var3.N();
                                uv2Var3.getNotificationCenter().k(ws7.N, new Object[0]);
                                if (b4 == 1 || z4) {
                                    uv2Var3.J(false);
                                } else {
                                    uv2Var3.L();
                                }
                                if (z5) {
                                    uv2Var3.A(0L, false);
                                }
                            }
                        });
                        if (!arrayList15.isEmpty() && uv2Var2.h && uv2Var2.r) {
                            uv2Var2.c(arrayList15, null, null, null);
                            arrayList15.clear();
                        }
                        if (hashMap2 != null) {
                            pm.h3(new nv2(uv2Var2, hashMap2, hashMap, (byte) 0));
                        } else {
                            uv2Var2.h = true;
                        }
                    }
                });
                break;
            case 1:
                sq5 sq5Var = (sq5) this.c;
                String str = (String) this.d;
                byte b3 = this.b;
                File file = (File) this.e;
                ?? r6 = sq5Var.i;
                HashMap hashMap = sq5Var.g;
                HashMap hashMap2 = sq5Var.l;
                qq5 qq5Var = (qq5) hashMap2.get(str);
                if (qq5Var != null && qq5Var.a != null) {
                    sq5Var.r(b3, file, qq5Var);
                    hashMap2.remove(str);
                }
                gq5 gq5Var = (gq5) hashMap.get(str);
                if (gq5Var != null) {
                    ArrayList arrayList5 = gq5Var.v;
                    hashMap.remove(str);
                    sq5Var.h.remove(str);
                    ArrayList arrayList6 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                        String str2 = (String) gq5Var.x.get(i3);
                        String str3 = (String) gq5Var.y.get(i3);
                        int intValue = ((Integer) gq5Var.z.get(i3)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList5.get(i3);
                        int intValue2 = ((Integer) gq5Var.w.get(i3)).intValue();
                        gq5 gq5Var2 = (gq5) r6.get(str2);
                        if (gq5Var2 == null) {
                            gq5Var2 = new gq5(sq5Var);
                            gq5Var2.a = gq5Var.a;
                            gq5Var2.h = gq5Var.h;
                            gq5Var2.o = gq5Var.o;
                            gq5Var2.p = file;
                            gq5Var2.j = gq5Var.j;
                            gq5Var2.c = gq5Var.c;
                            gq5Var2.d = str2;
                            gq5Var2.n = gq5Var.n;
                            gq5Var2.i = gq5Var.i;
                            gq5Var2.m = intValue;
                            gq5Var2.g = gq5Var.g;
                            gq5Var2.r = gq5Var.r;
                            gq5Var2.u = new hq5(sq5Var, gq5Var2);
                            gq5Var2.f = str3;
                            gq5Var2.l = gq5Var.l;
                            r6.put(str2, gq5Var2);
                            sq5Var.j.add(sq5.j(str2));
                            arrayList6.add(gq5Var2.u);
                        }
                        gq5Var2.a(imageReceiver, str2, str3, intValue, intValue2);
                    }
                    for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                        hq5 hq5Var = (hq5) arrayList6.get(i4);
                        gq5 gq5Var3 = hq5Var.c;
                        if (gq5Var3.m == 1) {
                            sq5Var.q.b(hq5Var);
                        } else {
                            ax2 ax2Var = sq5Var.p;
                            boolean z = gq5Var3.a;
                            if (!z) {
                                ax2Var.getClass();
                                hq5Var = new xq3(z ? 1 : 0, hq5Var);
                            }
                            ((wq3) ax2Var.b).execute(hq5Var);
                        }
                    }
                    break;
                }
                break;
            default:
                ?? r1 = (p96) this.c;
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
                    notificationsCustomSettingsActivity.x0(false);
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
                notificationsCustomSettingsActivity2.x0(false);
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
