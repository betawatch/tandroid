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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Serializable e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ lu2(Object obj, Object obj2, int i, Serializable serializable, byte b) {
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
    /* JADX WARN: Type inference failed for: r1v19, types: [m76] */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.ConcurrentHashMap] */
    /* JADX WARN: Type inference failed for: r7v6, types: [op3] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        ArrayList arrayList2;
        switch (this.a) {
            case 0:
                final wu2 wu2Var = (wu2) this.c;
                final ArrayList arrayList3 = (ArrayList) this.d;
                final byte b = this.b;
                final ArrayList arrayList4 = (ArrayList) this.e;
                wu2Var.getMessagesController().o4(arrayList3, b == 1);
                final xj6 xj6Var = new xj6();
                final boolean isEmpty = arrayList4.isEmpty();
                if (b == 2 && !wu2Var.i0.isEmpty()) {
                    int i = 0;
                    while (i < arrayList4.size()) {
                        if (wu2Var.j0.get(Long.valueOf(((ppb) arrayList4.get(i)).user_id)) != null) {
                            arrayList4.remove(i);
                            i--;
                        }
                        i++;
                    }
                    arrayList4.addAll(wu2Var.i0);
                }
                for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                    w8d b2 = wu2Var.getMessagesController().b2(Long.valueOf(((ppb) arrayList4.get(i2)).user_id));
                    if (b2 != null) {
                        xj6Var.k(b2.id, b2);
                    }
                }
                Utilities.d.b(new Runnable() { // from class: nu2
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
                        final wu2 wu2Var2 = wu2.this;
                        ArrayList arrayList6 = wu2Var2.x;
                        if (i21.a) {
                            xc4.b("done loading contacts");
                        }
                        final byte b3 = b;
                        ArrayList arrayList7 = arrayList4;
                        long j3 = 1000;
                        int i5 = 0;
                        if (b3 != 1 || (!arrayList7.isEmpty() && Math.abs((System.currentTimeMillis() / 1000) - wu2Var2.getUserConfig().r) < 86400)) {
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
                                    s = ut6.s(j4, wu2Var2.getUserConfig().h);
                                } else {
                                    j2 = j3;
                                    s = ut6.s(j4, ((ppb) arrayList8.get(i6)).user_id);
                                }
                                j4 = s;
                                i6++;
                                j3 = j2;
                            }
                            j = j3;
                            wu2Var2.A(j4, false);
                            if (arrayList7.isEmpty()) {
                                pm.h3(new au2(wu2Var2, (byte) 9));
                                return;
                            }
                        }
                        if (b3 == 0) {
                            wu2Var2.getUserConfig().r = (int) (System.currentTimeMillis() / j);
                            wu2Var2.getUserConfig().u(false);
                        }
                        int i7 = 0;
                        final boolean z = false;
                        while (i7 < arrayList7.size()) {
                            ppb ppbVar = (ppb) arrayList7.get(i7);
                            if (rd7.w1(wu2Var2.currentAccount).b2(Long.valueOf(ppbVar.user_id)) == null && ppbVar.user_id != wu2Var2.getUserConfig().e()) {
                                arrayList7.remove(i7);
                                i7--;
                                z = true;
                            }
                            i7++;
                        }
                        if (b3 != 1) {
                            wu2Var2.getMessagesStorage().s1(arrayList3, null, true, true);
                            wu2Var2.getMessagesStorage().i1(arrayList7, b3 != 2);
                        }
                        Collator u = wu2.u();
                        xj6 xj6Var2 = xj6Var;
                        Collections.sort(arrayList7, new hu2(xj6Var2, u, (byte) 1));
                        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap(20, 1.0f, 2);
                        final HashMap hashMap3 = new HashMap();
                        final HashMap hashMap4 = new HashMap();
                        final ArrayList arrayList9 = new ArrayList();
                        final ArrayList arrayList10 = new ArrayList();
                        if (wu2Var2.r) {
                            hashMap = null;
                            hashMap2 = null;
                        } else {
                            hashMap2 = new HashMap();
                            hashMap = new HashMap();
                        }
                        while (i5 < arrayList7.size()) {
                            ppb ppbVar2 = (ppb) arrayList7.get(i5);
                            boolean z2 = z;
                            ArrayList arrayList11 = arrayList6;
                            w8d w8dVar = (w8d) xj6Var2.f(ppbVar2.user_id);
                            if (w8dVar == null) {
                                arrayList5 = arrayList7;
                                concurrentHashMap = concurrentHashMap2;
                                i3 = i5;
                            } else {
                                i3 = i5;
                                concurrentHashMap2.put(Long.valueOf(ppbVar2.user_id), ppbVar2);
                                if (hashMap2 == null || TextUtils.isEmpty(w8dVar.phone)) {
                                    arrayList5 = arrayList7;
                                    i4 = 0;
                                } else {
                                    hashMap2.put(w8dVar.phone, ppbVar2);
                                    arrayList5 = arrayList7;
                                    i4 = 0;
                                    hashMap.put(w8dVar.phone.substring(Math.max(0, r11.length() - 7)), ppbVar2);
                                }
                                String k = hif.k(w8dVar, true);
                                concurrentHashMap = concurrentHashMap2;
                                if (k.length() > 1) {
                                    k = k.substring(i4, 1);
                                }
                                String upperCase = k.length() == 0 ? "#" : k.toUpperCase();
                                String str = (String) wu2Var2.I.get(upperCase);
                                if (str != null) {
                                    upperCase = str;
                                }
                                ArrayList arrayList12 = (ArrayList) hashMap3.get(upperCase);
                                if (arrayList12 == null) {
                                    arrayList12 = new ArrayList();
                                    hashMap3.put(upperCase, arrayList12);
                                    arrayList9.add(upperCase);
                                }
                                arrayList12.add(ppbVar2);
                                if (w8dVar.mutual_contact) {
                                    ArrayList arrayList13 = (ArrayList) hashMap4.get(upperCase);
                                    if (arrayList13 == null) {
                                        arrayList13 = new ArrayList();
                                        hashMap4.put(upperCase, arrayList13);
                                        arrayList10.add(upperCase);
                                    }
                                    arrayList13.add(ppbVar2);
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
                        Collections.sort(arrayList9, new zo0(u, (byte) 5));
                        Collections.sort(arrayList10, new zo0(u, (byte) 6));
                        final boolean z3 = isEmpty;
                        pm.h3(new Runnable() { // from class: ou2
                            @Override // java.lang.Runnable
                            public final void run() {
                                wu2 wu2Var3 = wu2.this;
                                ArrayList arrayList16 = arrayList14;
                                ConcurrentHashMap concurrentHashMap4 = concurrentHashMap3;
                                HashMap hashMap5 = hashMap3;
                                HashMap hashMap6 = hashMap4;
                                ArrayList arrayList17 = arrayList9;
                                ArrayList arrayList18 = arrayList10;
                                byte b4 = b3;
                                boolean z4 = z3;
                                boolean z5 = z;
                                wu2Var3.i0 = arrayList16;
                                wu2Var3.j0 = concurrentHashMap4;
                                wu2Var3.k0 = hashMap5;
                                wu2Var3.m0 = hashMap6;
                                wu2Var3.l0 = arrayList17;
                                wu2Var3.n0 = arrayList18;
                                wu2Var3.n = true;
                                if (b4 != 2) {
                                    synchronized (wu2Var3.c) {
                                        wu2Var3.b = false;
                                    }
                                }
                                Utilities.h.b(new ku2(wu2Var3, new ArrayList(wu2Var3.i0), (byte) 0));
                                wu2Var3.N();
                                wu2Var3.getNotificationCenter().k(jq7.N, new Object[0]);
                                if (b4 == 1 || z4) {
                                    wu2Var3.J(false);
                                } else {
                                    wu2Var3.L();
                                }
                                if (z5) {
                                    wu2Var3.A(0L, false);
                                }
                            }
                        });
                        if (!arrayList15.isEmpty() && wu2Var2.h && wu2Var2.r) {
                            wu2Var2.c(arrayList15, null, null, null);
                            arrayList15.clear();
                        }
                        if (hashMap2 != null) {
                            pm.h3(new pu2(wu2Var2, hashMap2, hashMap, (byte) 0));
                        } else {
                            wu2Var2.h = true;
                        }
                    }
                });
                break;
            case 1:
                uo5 uo5Var = (uo5) this.c;
                String str = (String) this.d;
                byte b3 = this.b;
                File file = (File) this.e;
                ?? r6 = uo5Var.i;
                HashMap hashMap = uo5Var.g;
                HashMap hashMap2 = uo5Var.l;
                so5 so5Var = (so5) hashMap2.get(str);
                if (so5Var != null && so5Var.a != null) {
                    uo5Var.r(b3, file, so5Var);
                    hashMap2.remove(str);
                }
                io5 io5Var = (io5) hashMap.get(str);
                if (io5Var != null) {
                    ArrayList arrayList5 = io5Var.v;
                    hashMap.remove(str);
                    uo5Var.h.remove(str);
                    ArrayList arrayList6 = new ArrayList();
                    for (int i3 = 0; i3 < arrayList5.size(); i3++) {
                        String str2 = (String) io5Var.x.get(i3);
                        String str3 = (String) io5Var.y.get(i3);
                        int intValue = ((Integer) io5Var.z.get(i3)).intValue();
                        ImageReceiver imageReceiver = (ImageReceiver) arrayList5.get(i3);
                        int intValue2 = ((Integer) io5Var.w.get(i3)).intValue();
                        io5 io5Var2 = (io5) r6.get(str2);
                        if (io5Var2 == null) {
                            io5Var2 = new io5(uo5Var);
                            io5Var2.a = io5Var.a;
                            io5Var2.h = io5Var.h;
                            io5Var2.o = io5Var.o;
                            io5Var2.p = file;
                            io5Var2.j = io5Var.j;
                            io5Var2.c = io5Var.c;
                            io5Var2.d = str2;
                            io5Var2.n = io5Var.n;
                            io5Var2.i = io5Var.i;
                            io5Var2.m = intValue;
                            io5Var2.g = io5Var.g;
                            io5Var2.r = io5Var.r;
                            io5Var2.u = new jo5(uo5Var, io5Var2);
                            io5Var2.f = str3;
                            io5Var2.l = io5Var.l;
                            r6.put(str2, io5Var2);
                            uo5Var.j.add(uo5.j(str2));
                            arrayList6.add(io5Var2.u);
                        }
                        io5Var2.a(imageReceiver, str2, str3, intValue, intValue2);
                    }
                    for (int i4 = 0; i4 < arrayList6.size(); i4++) {
                        jo5 jo5Var = (jo5) arrayList6.get(i4);
                        io5 io5Var3 = jo5Var.c;
                        if (io5Var3.m == 1) {
                            uo5Var.q.b(jo5Var);
                        } else {
                            bw2 bw2Var = uo5Var.p;
                            boolean z = io5Var3.a;
                            if (!z) {
                                bw2Var.getClass();
                                jo5Var = new op3(z ? 1 : 0, jo5Var);
                            }
                            ((np3) bw2Var.b).execute(jo5Var);
                        }
                    }
                    break;
                }
                break;
            default:
                ?? r1 = (m76) this.c;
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
