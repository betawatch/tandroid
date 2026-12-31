// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class kaa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ hba b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ jxb d;
    public final /* synthetic */ fac e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ z77 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ kaa(hba hbaVar, jxb jxbVar, fac facVar, TLObject tLObject, z77 z77Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = hbaVar;
        this.d = jxbVar;
        this.e = facVar;
        this.f = tLObject;
        this.h = z77Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06bb  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v87 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fac facVar;
        fac facVar2;
        ?? r6;
        z77 z77Var;
        fac facVar3;
        int i;
        TLMethod tLMethod;
        boolean z;
        hba hbaVar;
        String str;
        int i2;
        TLMethod tLMethod2;
        char c;
        z77 z77Var2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        ?? r10;
        int i5;
        boolean z4;
        int i6;
        hba hbaVar2;
        String str2;
        ArrayList arrayList;
        boolean z5;
        g8d g8dVar;
        TLMethod tLMethod3;
        ArrayList<a2d> arrayList2;
        ihc ihcVar;
        long j;
        boolean z6;
        fac facVar4;
        hba hbaVar3;
        ArrayList arrayList3;
        boolean z7;
        switch (this.a) {
            case 0:
                hba hbaVar4 = this.b;
                jxb jxbVar = this.d;
                fac facVar5 = this.e;
                TLObject tLObject = this.f;
                z77 z77Var3 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLMethod tLMethod4 = this.s;
                if (jxbVar != null) {
                    sk.c0(hbaVar4.currentAccount, jxbVar, null, tLMethod4, new Object[0]);
                    hbaVar4.h0(facVar5.id, z8);
                    hbaVar4.k0(z77Var3);
                    break;
                } else {
                    String str4 = facVar5.attachPath;
                    g8d g8dVar2 = (g8d) tLObject;
                    ArrayList<a2d> arrayList4 = g8dVar2.updates;
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        a2d a2dVar = arrayList4.get(i7);
                        if (a2dVar instanceof y3d) {
                            facVar2 = ((y3d) a2dVar).message;
                        } else if (a2dVar instanceof v3d) {
                            facVar2 = ((v3d) a2dVar).message;
                        } else if (a2dVar instanceof j5d) {
                            facVar2 = ((j5d) a2dVar).message;
                        } else if (a2dVar instanceof e6d) {
                            c69.f(hbaVar4.currentAccount).j(a2dVar, z77.O1(facVar5), z77.N1(facVar5));
                            facVar2 = ((e6d) a2dVar).message;
                        }
                        facVar = facVar2;
                        if (facVar != null) {
                            sq5.S(facVar);
                            hbaVar4.y0(z77Var3, facVar, facVar.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new g9a(hbaVar4, g8dVar2, facVar5, z8, (byte) 0));
                        break;
                    }
                    facVar = null;
                    if (facVar != null) {
                    }
                    Utilities.d.b(new g9a(hbaVar4, g8dVar2, facVar5, z8, (byte) 0));
                }
            default:
                hba hbaVar5 = this.b;
                boolean z9 = this.c;
                jxb jxbVar2 = this.d;
                fac facVar6 = this.e;
                TLObject tLObject2 = this.f;
                z77 z77Var4 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLMethod tLMethod5 = this.s;
                if (jxbVar2 == null) {
                    int i8 = facVar6.id;
                    ArrayList arrayList5 = new ArrayList();
                    boolean z10 = facVar6.date == 2147483646;
                    if (tLObject2 instanceof k8d) {
                        k8d k8dVar = (k8d) tLObject2;
                        i2 = i8;
                        hbaVar5.y0(z77Var4, null, k8dVar.id, Collections.singletonList(null), false, -1, hashMap2);
                        hba hbaVar6 = hbaVar5;
                        int t1 = z77Var4.t1();
                        int i9 = k8dVar.id;
                        facVar6.id = i9;
                        facVar6.local_id = i9;
                        facVar6.date = k8dVar.date;
                        facVar6.entities = k8dVar.entities;
                        facVar6.out = k8dVar.out;
                        if ((k8dVar.flags & 33554432) != 0) {
                            facVar6.ttl_period = k8dVar.ttl_period;
                            facVar6.flags |= 33554432;
                        }
                        mfc mfcVar = k8dVar.media;
                        if (mfcVar != null) {
                            facVar6.media = mfcVar;
                            facVar6.flags |= 512;
                            sq5.S(facVar6);
                        }
                        mfc mfcVar2 = k8dVar.media;
                        if (((mfcVar2 instanceof wfc) || (mfcVar2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(k8dVar.message)) {
                            facVar6.message = k8dVar.message;
                        }
                        if (!facVar6.entities.isEmpty()) {
                            facVar6.flags |= 128;
                        }
                        Integer num = (Integer) hbaVar6.getMessagesController().V.get(Long.valueOf(facVar6.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(hbaVar6.getMessagesStorage().W(facVar6.dialog_id, facVar6.out));
                            hbaVar6.getMessagesController().V.put(Long.valueOf(facVar6.dialog_id), num);
                        }
                        facVar6.unread = num.intValue() < facVar6.id;
                        Utilities.d.b(new s2a(hbaVar6, k8dVar, (byte) 5));
                        arrayList5.add(facVar6);
                        tLMethod2 = tLMethod5;
                        c = 5;
                        i4 = t1;
                        z77Var2 = z77Var4;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        hbaVar3 = hbaVar6;
                    } else {
                        i2 = i8;
                        hba hbaVar7 = hbaVar5;
                        if (tLObject2 instanceof g8d) {
                            g8d g8dVar3 = (g8d) tLObject2;
                            ArrayList<a2d> arrayList6 = g8dVar3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            c = 5;
                            g8d g8dVar4 = g8dVar3;
                            fac facVar7 = null;
                            bm6 bm6Var = null;
                            int i10 = 0;
                            while (i10 < arrayList6.size()) {
                                a2d a2dVar2 = arrayList6.get(i10);
                                boolean z12 = z11;
                                if (a2dVar2 instanceof h5d) {
                                    h5d h5dVar = (h5d) a2dVar2;
                                    fac facVar8 = h5dVar.message;
                                    str2 = str5;
                                    if (facVar8.action != null) {
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        g8dVar = g8dVar4;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        z11 = z12;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        g8dVar4 = g8dVar;
                                        z10 = z5;
                                    } else {
                                        arrayList5.add(facVar8);
                                        Utilities.d.b(new b9a(hbaVar7, h5dVar, (byte) 0));
                                        arrayList6.remove(i10);
                                        i10--;
                                        z5 = z10;
                                        g8dVar = g8dVar4;
                                        z11 = z12;
                                        facVar7 = facVar8;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        arrayList = arrayList7;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        g8dVar4 = g8dVar;
                                        z10 = z5;
                                    }
                                } else {
                                    str2 = str5;
                                    if (a2dVar2 instanceof g5d) {
                                        g5d g5dVar = (g5d) a2dVar2;
                                        facVar7 = u54.b(g5dVar.message);
                                        arrayList5.add(facVar7);
                                        arrayList7.add(g5dVar.message);
                                        arrayList6.remove(i10);
                                        i10--;
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        g8dVar = g8dVar4;
                                        z11 = z12;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                    } else {
                                        if (a2dVar2 instanceof e5d) {
                                            e5d e5dVar = (e5d) a2dVar2;
                                            ArrayList arrayList8 = arrayList7;
                                            long W1 = gg7.W1(e5dVar);
                                            iqb O0 = hbaVar7.getMessagesController().O0(Long.valueOf(W1));
                                            if (!(O0 == null || O0.megagroup) || (ihcVar = e5dVar.message.reply_to) == null || (ihcVar.reply_to_top_id == 0 && ihcVar.reply_to_msg_id == 0)) {
                                                j = W1;
                                                z6 = true;
                                            } else {
                                                if (bm6Var == null) {
                                                    bm6Var = new bm6();
                                                }
                                                j = W1;
                                                long E0 = z77.E0(e5dVar.message);
                                                SparseArray sparseArray = (SparseArray) bm6Var.f(E0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    bm6Var.k(E0, sparseArray);
                                                }
                                                ihc ihcVar2 = e5dVar.message.reply_to;
                                                int i11 = ihcVar2.reply_to_top_id;
                                                if (i11 == 0) {
                                                    i11 = ihcVar2.reply_to_msg_id;
                                                }
                                                fhc fhcVar = (fhc) sparseArray.get(i11);
                                                if (fhcVar == null) {
                                                    fhcVar = new ghc();
                                                    sparseArray.put(i11, fhcVar);
                                                }
                                                bnc bncVar = e5dVar.message.from_id;
                                                if (bncVar != null) {
                                                    fhcVar.recent_repliers.add(0, bncVar);
                                                }
                                                z6 = true;
                                                fhcVar.replies++;
                                            }
                                            bm6 bm6Var2 = bm6Var;
                                            fac facVar9 = e5dVar.message;
                                            arrayList5.add(facVar9);
                                            Utilities.d.b(new c9a(hbaVar7, e5dVar, (byte) 0));
                                            arrayList6.remove(i10);
                                            i10--;
                                            if (e5dVar.message.pinned) {
                                                z5 = z10;
                                                g8dVar = g8dVar4;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                facVar4 = facVar9;
                                                long j2 = j;
                                                arrayList = arrayList8;
                                                Utilities.d.b(new d9a(hbaVar7, e5dVar, j2, (byte) 0));
                                            } else {
                                                z5 = z10;
                                                g8dVar = g8dVar4;
                                                arrayList = arrayList8;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                facVar4 = facVar9;
                                            }
                                            bm6Var = bm6Var2;
                                            facVar7 = facVar4;
                                        } else {
                                            arrayList = arrayList7;
                                            z5 = z10;
                                            g8dVar = g8dVar4;
                                            tLMethod3 = tLMethod5;
                                            arrayList2 = arrayList6;
                                            if (a2dVar2 instanceof j5d) {
                                                j5d j5dVar = (j5d) a2dVar2;
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 < arrayList5.size()) {
                                                        if (((fac) arrayList5.get(i12)).id == j5dVar.message.id) {
                                                            arrayList5.remove(i12);
                                                        } else {
                                                            i12++;
                                                        }
                                                    }
                                                }
                                                facVar7 = j5dVar.message;
                                                arrayList5.add(facVar7);
                                                arrayList2.remove(i10);
                                                i10--;
                                                z11 = true;
                                            } else {
                                                if (a2dVar2 instanceof e6d) {
                                                    c69.f(hbaVar7.currentAccount).j(a2dVar2, z77.O1(z77Var4.k), z77.N1(z77Var4.k));
                                                    facVar7 = ((e6d) a2dVar2).message;
                                                    arrayList5.add(facVar7);
                                                    arrayList2.remove(i10);
                                                    i10--;
                                                } else if (a2dVar2 instanceof o3d) {
                                                    o3d o3dVar = (o3d) a2dVar2;
                                                    if (z77.E0(z77Var4.k) == nth.n(o3dVar.peer)) {
                                                        ArrayList<Integer> arrayList9 = o3dVar.messages;
                                                        int size = arrayList9.size();
                                                        int i13 = 0;
                                                        while (i13 < size) {
                                                            Integer num2 = arrayList9.get(i13);
                                                            i13++;
                                                            int intValue = num2.intValue();
                                                            ArrayList<Integer> arrayList10 = arrayList9;
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= arrayList5.size()) {
                                                                    break;
                                                                } else if (((fac) arrayList5.get(i14)).id == intValue) {
                                                                    arrayList5.remove(i14);
                                                                } else {
                                                                    i14++;
                                                                }
                                                            }
                                                            arrayList9 = arrayList10;
                                                        }
                                                        arrayList2.remove(i10);
                                                        i10--;
                                                    }
                                                }
                                                z11 = z12;
                                            }
                                        }
                                        z11 = false;
                                    }
                                    i10++;
                                    arrayList6 = arrayList2;
                                    tLMethod5 = tLMethod3;
                                    str5 = str2;
                                    arrayList7 = arrayList;
                                    g8dVar4 = g8dVar;
                                    z10 = z5;
                                }
                            }
                            ArrayList arrayList11 = arrayList7;
                            boolean z13 = z11;
                            String str6 = str5;
                            boolean z14 = z10;
                            g8d g8dVar5 = g8dVar4;
                            tLMethod2 = tLMethod5;
                            ArrayList<a2d> arrayList12 = arrayList6;
                            if (arrayList11.isEmpty()) {
                                r10 = 1;
                            } else {
                                r10 = 1;
                                hbaVar7.getMessagesStorage().l1(arrayList11, true);
                            }
                            if (bm6Var != null) {
                                hbaVar7.getMessagesStorage().g1(null, null, bm6Var, r10);
                                ws7 notificationCenter = hbaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r10] = null;
                                i5 = 2;
                                objArr[2] = bm6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i5 = 2;
                            }
                            if (facVar7 != null) {
                                z77.E0(facVar7);
                                if (z14 && facVar7.date != 2147483646) {
                                    z13 = false;
                                }
                                sq5.S(facVar7);
                                if (!z13) {
                                    Integer num3 = (Integer) hbaVar7.getMessagesController().V.get(Long.valueOf(facVar7.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(hbaVar7.getMessagesStorage().W(facVar7.dialog_id, facVar7.out));
                                        hbaVar7.getMessagesController().V.put(Long.valueOf(facVar7.dialog_id), num3);
                                    }
                                    facVar7.unread = num3.intValue() < facVar7.id ? r10 : false;
                                }
                                fac facVar10 = z77Var4.k;
                                facVar10.post_author = facVar7.post_author;
                                if ((facVar7.flags & 33554432) != 0) {
                                    facVar10.ttl_period = facVar7.ttl_period;
                                    facVar10.flags |= 33554432;
                                }
                                facVar10.entities = facVar7.entities;
                                int i15 = facVar7.quick_reply_shortcut_id;
                                facVar10.quick_reply_shortcut_id = i15;
                                if (i15 != 0) {
                                    facVar10.flags |= TLObject.FLAG_30;
                                }
                                fac facVar11 = facVar7;
                                i3 = i5;
                                hbaVar7.y0(z77Var4, facVar11, facVar7.id, Collections.singletonList(str6), false, -1, hashMap2);
                                hbaVar2 = hbaVar7;
                                z77Var2 = z77Var4;
                                i6 = z77Var2.t1();
                                facVar6.id = facVar11.id;
                                z4 = false;
                            } else {
                                boolean z15 = r10;
                                z77Var2 = z77Var4;
                                i3 = i5;
                                if (n21.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i16 = 0; i16 < arrayList12.size(); i16++) {
                                        sb.append(arrayList12.get(i16).getName());
                                        sb.append(", ");
                                    }
                                    qe4.b("can't find message in updates " + ((Object) sb));
                                }
                                z4 = z15;
                                i6 = 0;
                                hbaVar2 = hbaVar7;
                            }
                            z2 = z13;
                            Utilities.d.b(new e9a(hbaVar2, g8dVar5, (byte) 0));
                            i4 = i6;
                            z3 = z4;
                            hbaVar3 = hbaVar2;
                        } else {
                            tLMethod2 = tLMethod5;
                            c = 5;
                            z77Var2 = z77Var4;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            hbaVar3 = hbaVar7;
                        }
                    }
                    if ((z77.s1(facVar6) instanceof yfc) && facVar6.via_bot_id == 0 && TextUtils.isEmpty(facVar6.via_bot_name)) {
                        ih6 locationController = hbaVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        bm6 bm6Var3 = locationController.a;
                        hh6 hh6Var = new hh6();
                        i = i3;
                        hh6Var.a = facVar6.dialog_id;
                        hh6Var.b = facVar6.id;
                        mfc mfcVar3 = facVar6.media;
                        hh6Var.d = mfcVar3.period;
                        int i17 = mfcVar3.proximity_notification_radius;
                        hh6Var.f = i17;
                        hh6Var.g = i17;
                        int i18 = locationController.currentAccount;
                        hh6Var.e = i18;
                        hh6Var.h = new z77(i18, facVar6, false, false);
                        if (hh6Var.d == Integer.MAX_VALUE) {
                            hh6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            hh6Var.c = locationController.getConnectionsManager().getCurrentTime() + hh6Var.d;
                        }
                        hh6 hh6Var2 = (hh6) bm6Var3.f(hh6Var.a);
                        arrayList3 = arrayList5;
                        bm6Var3.k(hh6Var.a, hh6Var);
                        if (hh6Var2 != null) {
                            arrayList13.remove(hh6Var2);
                        }
                        arrayList13.add(hh6Var);
                        locationController.l(hh6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        pm.h3(new vv5(locationController, hh6Var2, hh6Var, (byte) 25));
                    } else {
                        i = i3;
                        arrayList3 = arrayList5;
                    }
                    if (z3) {
                        z7 = z9;
                        z77Var = z77Var2;
                        facVar3 = facVar6;
                    } else {
                        hbaVar3.getStatsController().i(a.f(), 1, 1);
                        facVar6.send_state = 0;
                        facVar6.errorNewPriceStars = 0L;
                        facVar6.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new z77(z77Var2.K1, z77Var2.k, true, true));
                            z77Var = z77Var2;
                            z7 = z9;
                            facVar3 = facVar6;
                            hbaVar3.getMessagesStorage().a.b(new pf1(hbaVar3, arrayList3, z9, z2, facVar6, arrayList14, arrayList15, i2));
                        } else {
                            boolean z16 = z9;
                            z77Var = z77Var2;
                            facVar3 = facVar6;
                            int i19 = i2;
                            ws7 notificationCenter2 = hbaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i19);
                            Integer valueOf2 = Integer.valueOf(facVar3.id);
                            Long valueOf3 = Long.valueOf(facVar3.dialog_id);
                            Integer valueOf4 = Integer.valueOf(i4);
                            Boolean valueOf5 = Boolean.valueOf(z16);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[i] = facVar3;
                            objArr2[3] = valueOf3;
                            objArr2[4] = 0L;
                            objArr2[c] = valueOf4;
                            objArr2[6] = valueOf5;
                            notificationCenter2.k(21, objArr2);
                            ws7 notificationCenter3 = hbaVar3.getNotificationCenter();
                            Integer valueOf6 = Integer.valueOf(i19);
                            Integer valueOf7 = Integer.valueOf(facVar3.id);
                            Long valueOf8 = Long.valueOf(facVar3.dialog_id);
                            Integer valueOf9 = Integer.valueOf(i4);
                            Boolean valueOf10 = Boolean.valueOf(z16);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf6;
                            objArr3[1] = valueOf7;
                            objArr3[i] = facVar3;
                            objArr3[3] = valueOf8;
                            objArr3[4] = 0L;
                            objArr3[c] = valueOf9;
                            objArr3[6] = valueOf10;
                            notificationCenter3.k(22, objArr3);
                            hbaVar3.getMessagesStorage().a.b(new f9a(hbaVar3, z16, facVar3, i19, arrayList3, i4));
                            z7 = z16;
                        }
                    }
                    z = z3;
                    tLMethod = tLMethod2;
                    hbaVar = hbaVar3;
                    r6 = z7;
                } else {
                    r6 = z9;
                    z77Var = z77Var4;
                    hba hbaVar8 = hbaVar5;
                    facVar3 = facVar6;
                    i = 2;
                    tLMethod = tLMethod5;
                    sk.c0(hbaVar8.currentAccount, jxbVar2, null, tLMethod, new Object[0]);
                    z = true;
                    hbaVar = hbaVar8;
                }
                if (z) {
                    hbaVar.getMessagesStorage().S0(r6, facVar3);
                    facVar3.send_state = i;
                    if (jxbVar2 != null && (str = jxbVar2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        l0b.v(hbaVar.currentAccount, false);
                        facVar3.errorAllowedPriceStars = l0b.l(tLMethod);
                        facVar3.errorNewPriceStars = Long.parseLong(jxbVar2.text.substring(23));
                        l0b.v(hbaVar.currentAccount, false).e0(Arrays.asList(z77Var));
                        hbaVar.getMessagesStorage().e2(z77.E0(facVar3), facVar3);
                    }
                    hbaVar.getNotificationCenter().k(23, Integer.valueOf(facVar3.id));
                    hbaVar.c0(facVar3.id);
                    hbaVar.h0(facVar3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kaa(hba hbaVar, boolean z, jxb jxbVar, fac facVar, TLObject tLObject, z77 z77Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = hbaVar;
        this.c = z;
        this.d = jxbVar;
        this.e = facVar;
        this.f = tLObject;
        this.h = z77Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
