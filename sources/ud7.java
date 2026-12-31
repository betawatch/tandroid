// default package

import android.graphics.Typeface;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ud7 implements Runnable {
    public final /* synthetic */ gg7 a;
    public final /* synthetic */ gmd b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ gmd d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ Runnable r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ud7(gg7 gg7Var, gmd gmdVar, ArrayList arrayList, gmd gmdVar2, int i, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Runnable runnable) {
        this.a = gg7Var;
        this.b = gmdVar;
        this.c = arrayList;
        this.d = gmdVar2;
        this.e = i;
        this.f = arrayList2;
        this.h = arrayList3;
        this.n = arrayList4;
        this.r = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
    
        if (r10 != (-r5.id)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d5, code lost:
    
        r6 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        if (r5.migrated_to != null) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fe  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        gmd gmdVar;
        SparseArray sparseArray;
        s8d s8dVar;
        int i;
        iqb iqbVar;
        Integer num;
        Integer num2;
        ArrayList arrayList;
        fac facVar;
        int i2;
        ArrayList arrayList2;
        int i3;
        ArrayList arrayList3;
        long E0;
        final gg7 gg7Var = this.a;
        ConcurrentHashMap concurrentHashMap = gg7Var.V;
        ConcurrentHashMap concurrentHashMap2 = gg7Var.U;
        final bm6 bm6Var = new bm6();
        final bm6 bm6Var2 = new bm6();
        bm6 bm6Var3 = new bm6();
        bm6 bm6Var4 = new bm6();
        Integer num3 = 0;
        int i4 = 0;
        while (true) {
            gmdVar = this.b;
            if (i4 >= gmdVar.users.size()) {
                break;
            }
            s8d s8dVar2 = gmdVar.users.get(i4);
            bm6Var3.k(s8dVar2.id, s8dVar2);
            i4++;
        }
        for (int i5 = 0; i5 < gmdVar.chats.size(); i5++) {
            iqb iqbVar2 = gmdVar.chats.get(i5);
            bm6Var4.k(iqbVar2.id, iqbVar2);
        }
        ArrayList arrayList4 = this.c;
        if (arrayList4 != null) {
            sparseArray = new SparseArray();
            int size = arrayList4.size();
            for (int i6 = 0; i6 < size; i6++) {
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) arrayList4.get(i6);
                sparseArray.put(encryptedChat.id, encryptedChat);
            }
        } else {
            sparseArray = null;
        }
        SparseArray sparseArray2 = sparseArray;
        ArrayList arrayList5 = new ArrayList();
        int i7 = 0;
        while (i7 < gmdVar.messages.size()) {
            fac facVar2 = gmdVar.messages.get(i7);
            bnc bncVar = facVar2.peer_id;
            Integer num4 = num3;
            ArrayList arrayList6 = arrayList4;
            long j = bncVar.channel_id;
            if (j != 0) {
                iqb iqbVar3 = (iqb) bm6Var4.f(j);
                if (iqbVar3 == null || !iqbVar3.left) {
                    arrayList2 = arrayList5;
                    i3 = i7;
                } else {
                    arrayList3 = arrayList5;
                    i3 = i7;
                    long j2 = gg7Var.x2;
                    if (j2 != 0) {
                        arrayList2 = arrayList3;
                    }
                }
                arrayList3 = arrayList2;
                z77 z77Var = new z77(gg7Var.currentAccount, facVar2, bm6Var3, bm6Var4, false, false);
                arrayList3.add(z77Var);
                E0 = z77.E0(z77Var.k);
                if (bm6Var2.d(E0)) {
                    ArrayList arrayList7 = new ArrayList(1);
                    arrayList7.add(z77Var);
                    bm6Var2.k(E0, arrayList7);
                } else {
                    ((ArrayList) bm6Var2.f(E0)).add(z77Var);
                }
            } else {
                arrayList2 = arrayList5;
                i3 = i7;
                long j3 = bncVar.chat_id;
                if (j3 != 0) {
                    iqb iqbVar4 = (iqb) bm6Var4.f(j3);
                    if (iqbVar4 != null) {
                    }
                }
                arrayList3 = arrayList2;
                z77 z77Var2 = new z77(gg7Var.currentAccount, facVar2, bm6Var3, bm6Var4, false, false);
                arrayList3.add(z77Var2);
                E0 = z77.E0(z77Var2.k);
                if (bm6Var2.d(E0)) {
                }
            }
            i7 = i3 + 1;
            arrayList5 = arrayList3;
            num3 = num4;
            arrayList4 = arrayList6;
        }
        Integer num5 = num3;
        final ArrayList arrayList8 = arrayList4;
        for (int i8 = 0; i8 < gmdVar.dialogs.size(); i8 = i + 1) {
            qub qubVar = gmdVar.dialogs.get(i8);
            nth.w(qubVar);
            long j4 = qubVar.id;
            if (j4 == 0 || (nth.B(j4) && sparseArray2 != null && sparseArray2.get((int) (qubVar.id & 4294967295L)) == null)) {
                i = i8;
            } else {
                long j5 = gg7Var.x2;
                if (j5 != 0) {
                    i = i8;
                    if (j5 == qubVar.id) {
                        gg7Var.v2 = qubVar;
                    }
                } else {
                    i = i8;
                }
                if (qubVar.last_message_date == 0 && (arrayList = (ArrayList) bm6Var2.f(qubVar.id)) != null) {
                    int i9 = TLObject.FLAG_31;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        z77 z77Var3 = (z77) arrayList.get(i10);
                        if (z77Var3 != null && (facVar = z77Var3.k) != null && i9 < (i2 = facVar.date)) {
                            i9 = i2;
                        }
                    }
                    if (i9 > Integer.MIN_VALUE) {
                        qubVar.last_message_date = i9;
                    }
                }
                boolean x = nth.x(qubVar);
                long j6 = qubVar.id;
                if (x) {
                    iqb iqbVar5 = (iqb) bm6Var4.f(-j6);
                    if (iqbVar5 != null && iqbVar5.left) {
                        long j7 = gg7Var.x2;
                        if (j7 != 0) {
                            if (j7 != qubVar.id) {
                            }
                        }
                    }
                    gg7Var.U0.put(-qubVar.id, qubVar.pts);
                    bm6Var.k(qubVar.id, qubVar);
                    num = (Integer) concurrentHashMap2.get(Long.valueOf(qubVar.id));
                    if (num == null) {
                        num = num5;
                    }
                    concurrentHashMap2.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num.intValue(), qubVar.read_inbox_max_id)));
                    num2 = (Integer) concurrentHashMap.get(Long.valueOf(qubVar.id));
                    if (num2 == null) {
                        num2 = num5;
                    }
                    concurrentHashMap.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num2.intValue(), qubVar.read_outbox_max_id)));
                } else {
                    if (j6 < 0 && (iqbVar = (iqb) bm6Var4.f(-j6)) != null && iqbVar.migrated_to != null) {
                    }
                    bm6Var.k(qubVar.id, qubVar);
                    num = (Integer) concurrentHashMap2.get(Long.valueOf(qubVar.id));
                    if (num == null) {
                    }
                    concurrentHashMap2.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num.intValue(), qubVar.read_inbox_max_id)));
                    num2 = (Integer) concurrentHashMap.get(Long.valueOf(qubVar.id));
                    if (num2 == null) {
                    }
                    concurrentHashMap.put(Long.valueOf(qubVar.id), Integer.valueOf(Math.max(num2.intValue(), qubVar.read_outbox_max_id)));
                }
            }
        }
        final gmd gmdVar2 = this.d;
        if (gmdVar2 != null && !gmdVar2.dialogs.isEmpty()) {
            sq5.T(gmdVar2.messages);
            for (int i11 = 0; i11 < gmdVar2.messages.size(); i11++) {
                fac facVar3 = gmdVar2.messages.get(i11);
                gac gacVar = facVar3.action;
                if ((gacVar instanceof wac) && (s8dVar = (s8d) bm6Var3.f(gacVar.user_id)) != null && s8dVar.bot) {
                    facVar3.reply_markup = new TLRPC.TL_replyKeyboardHide();
                    facVar3.flags |= 64;
                }
                gac gacVar2 = facVar3.action;
                if ((gacVar2 instanceof ebc) || (gacVar2 instanceof oac)) {
                    facVar3.unread = false;
                    facVar3.media_unread = false;
                } else {
                    ConcurrentHashMap concurrentHashMap3 = facVar3.out ? concurrentHashMap : concurrentHashMap2;
                    Integer num6 = (Integer) concurrentHashMap3.get(Long.valueOf(facVar3.dialog_id));
                    if (num6 == null) {
                        num6 = Integer.valueOf(gg7Var.getMessagesStorage().W(facVar3.dialog_id, facVar3.out));
                        concurrentHashMap3.put(Long.valueOf(facVar3.dialog_id), num6);
                    }
                    facVar3.unread = num6.intValue() < facVar3.id;
                }
            }
            gg7Var.getMessagesStorage().j1(gmdVar2, 0);
        }
        final byte b = this.e;
        final ArrayList arrayList9 = this.f;
        final ArrayList arrayList10 = this.h;
        final ArrayList arrayList11 = this.n;
        final Runnable runnable = this.r;
        pm.h3(new Runnable() { // from class: ke7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v4 */
            @Override // java.lang.Runnable
            public final void run() {
                gg7 gg7Var2;
                byte b2;
                int i12;
                gmd gmdVar3;
                byte b3;
                gg7 gg7Var3;
                int i13;
                gg7 gg7Var4;
                ke7 ke7Var = this;
                gg7 gg7Var5 = gg7.this;
                ArrayList arrayList12 = gg7Var5.y;
                ecf ecfVar = gg7Var5.o4;
                SparseArray sparseArray3 = gg7Var5.O0;
                bm6 bm6Var5 = gg7Var5.X;
                bm6 bm6Var6 = gg7Var5.Y;
                SparseArray sparseArray4 = gg7Var5.a0;
                bm6 bm6Var7 = gg7Var5.W;
                byte b4 = b;
                boolean z = true;
                if (b4 != 2) {
                    gg7Var5.L0 = arrayList9;
                    sparseArray3.clear();
                    int size2 = gg7Var5.L0.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        mf7 mf7Var = (mf7) gg7Var5.L0.get(i14);
                        sparseArray3.put(mf7Var.a, mf7Var);
                    }
                    Iterator it = gg7Var5.u4.iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (intValue != 0 && sparseArray3.get(intValue) == null) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        gg7Var5.P4();
                    }
                    Collections.sort(gg7Var5.L0, new ic6((byte) 26));
                    gg7Var5.o4(arrayList10, true);
                    gg7Var5.h4(arrayList11, true);
                    gg7Var5.Q0 = true;
                    gg7Var5.getNotificationCenter().k(ws7.P2, new Object[0]);
                    if (b4 == 0) {
                        gg7Var5.n3(false, null);
                    }
                    gmd gmdVar4 = gmdVar2;
                    if (gmdVar4 != null && !gmdVar4.dialogs.isEmpty()) {
                        gg7Var5.n(gmdVar4.dialogs);
                    }
                    ArrayList arrayList13 = arrayList8;
                    if (arrayList13 != null) {
                        int i15 = 0;
                        while (i15 < arrayList13.size()) {
                            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList13.get(i15);
                            if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                int i16 = encryptedChat2.layer;
                                Typeface typeface = pm.a;
                                if ((i16 & 65535) < 151) {
                                    gg7Var5.getSecretChatHelper().w(encryptedChat2, null);
                                }
                                z = true;
                            }
                            gg7Var5.k4(encryptedChat2, z);
                            i15++;
                            z = true;
                        }
                    }
                    int i17 = 0;
                    while (true) {
                        bm6 bm6Var8 = bm6Var;
                        if (i17 >= bm6Var8.m()) {
                            break;
                        }
                        long j8 = bm6Var8.j(i17);
                        qub qubVar2 = (qub) bm6Var8.n(i17);
                        qub qubVar3 = (qub) bm6Var7.f(j8);
                        if (gmdVar4 == null || !gmdVar4.dialogs.contains(qubVar2)) {
                            gmdVar3 = gmdVar4;
                            b3 = b4;
                        } else {
                            gmdVar3 = gmdVar4;
                            b3 = b4;
                            gg7Var5.getMediaDataController().D1(qubVar2.id, 0L, qubVar2.draft);
                            if (qubVar2.draft instanceof tvb) {
                                gg7Var5.getMediaDataController().V1(qubVar2.id, 0L, qubVar2.draft, null, false);
                            }
                            if (qubVar3 != null) {
                                qubVar3.notify_settings = qubVar2.notify_settings;
                            }
                        }
                        ArrayList arrayList14 = (ArrayList) bm6Var2.f(qubVar2.id);
                        if (qubVar3 == null) {
                            bm6Var7.k(j8, qubVar2);
                            bm6Var5.k(j8, arrayList14);
                            if (arrayList14 != null) {
                                for (int i18 = 0; i18 < arrayList14.size(); i18++) {
                                    z77 z77Var4 = (z77) arrayList14.get(i18);
                                    if (z77Var4 != null && z77Var4.k.peer_id.channel_id == 0) {
                                        sparseArray4.put(z77Var4.j1(), z77Var4);
                                        long j9 = z77Var4.k.random_id;
                                        if (j9 != 0) {
                                            bm6Var6.k(j9, z77Var4);
                                        }
                                    }
                                }
                            }
                            ecfVar.f(j8);
                            gg7Var3 = gg7Var5;
                            i13 = i17;
                        } else {
                            qubVar3.pinned = qubVar2.pinned;
                            qubVar3.pinnedNum = qubVar2.pinnedNum;
                            ArrayList arrayList15 = (ArrayList) bm6Var5.f(j8);
                            int i19 = 0;
                            while (arrayList15 != null) {
                                i13 = i17;
                                if (i19 < arrayList15.size()) {
                                    if (arrayList15.get(i19) == null || !((z77) arrayList15.get(i19)).Z) {
                                        i19++;
                                        i17 = i13;
                                    }
                                } else if (qubVar3.top_message <= 0) {
                                    bm6Var7.k(j8, qubVar2);
                                    bm6Var5.k(j8, arrayList14);
                                    int i20 = 0;
                                    while (i20 < arrayList15.size()) {
                                        z77 z77Var5 = (z77) arrayList15.get(i20);
                                        if (z77Var5 == null) {
                                            gg7Var4 = gg7Var5;
                                        } else {
                                            gg7Var4 = gg7Var5;
                                            if (z77Var5.k.peer_id.channel_id == 0) {
                                                sparseArray4.remove(z77Var5.j1());
                                            }
                                            long j10 = z77Var5.k.random_id;
                                            if (j10 != 0) {
                                                bm6Var6.l(j10);
                                            }
                                        }
                                        i20++;
                                        gg7Var5 = gg7Var4;
                                    }
                                    gg7Var3 = gg7Var5;
                                    if (arrayList14 != null) {
                                        for (int i21 = 0; i21 < arrayList14.size(); i21++) {
                                            z77 z77Var6 = (z77) arrayList14.get(i21);
                                            if (z77Var6 != null && z77Var6.k.peer_id.channel_id == 0) {
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 >= arrayList15.size()) {
                                                        break;
                                                    }
                                                    z77 z77Var7 = (z77) arrayList15.get(i22);
                                                    if (z77Var7 != null && z77Var7.j1() == z77Var6.j1()) {
                                                        z77Var6.Z = z77Var7.Z;
                                                        break;
                                                    }
                                                    i22++;
                                                }
                                                sparseArray4.put(z77Var6.j1(), z77Var6);
                                                long j11 = z77Var6.k.random_id;
                                                if (j11 != 0) {
                                                    bm6Var6.k(j11, z77Var6);
                                                }
                                            }
                                        }
                                    }
                                    ecfVar.f(j8);
                                }
                                gg7Var3 = gg7Var5;
                                break;
                            }
                            gg7Var3 = gg7Var5;
                            i13 = i17;
                            if (qubVar2.top_message < qubVar3.top_message) {
                                if ((arrayList15 == null) == (arrayList14 == null)) {
                                    if (arrayList15 != null) {
                                        if (arrayList14 != null) {
                                            if (arrayList15.size() == arrayList14.size()) {
                                            }
                                        }
                                    }
                                }
                            }
                            bm6Var7.k(j8, qubVar2);
                            bm6Var5.k(j8, arrayList14);
                            if (arrayList15 != null) {
                                for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                                    z77 z77Var8 = (z77) arrayList15.get(i23);
                                    if (z77Var8 != null) {
                                        if (z77Var8.k.peer_id.channel_id == 0) {
                                            sparseArray4.remove(z77Var8.j1());
                                        }
                                        long j12 = z77Var8.k.random_id;
                                        if (j12 != 0) {
                                            bm6Var6.l(j12);
                                        }
                                    }
                                }
                            }
                            if (arrayList14 != null) {
                                for (int i24 = 0; i24 < arrayList14.size(); i24++) {
                                    z77 z77Var9 = (z77) arrayList14.get(i24);
                                    if (z77Var9 != null && z77Var9.k.peer_id.channel_id == 0) {
                                        int i25 = 0;
                                        while (true) {
                                            if (arrayList15 == null || i25 >= arrayList15.size()) {
                                                break;
                                            }
                                            z77 z77Var10 = (z77) arrayList15.get(i25);
                                            if (z77Var10 != null && z77Var10.j1() == z77Var9.j1()) {
                                                z77Var9.Z = z77Var10.Z;
                                                break;
                                            }
                                            i25++;
                                        }
                                        sparseArray4.put(z77Var9.j1(), z77Var9);
                                        long j13 = z77Var9.k.random_id;
                                        if (j13 != 0) {
                                            bm6Var6.k(j13, z77Var9);
                                        }
                                    }
                                }
                            }
                            ecfVar.f(j8);
                        }
                        i17 = i13 + 1;
                        ke7Var = this;
                        gg7Var5 = gg7Var3;
                        gmdVar4 = gmdVar3;
                        b4 = b3;
                    }
                    gg7 gg7Var6 = gg7Var5;
                    b2 = b4;
                    arrayList12.clear();
                    int m = bm6Var7.m();
                    int i26 = 0;
                    while (i26 < m) {
                        qub qubVar4 = (qub) bm6Var7.n(i26);
                        gg7 gg7Var7 = gg7Var6;
                        if (gg7Var7.z0.h(qubVar4.id) < 0) {
                            arrayList12.add(qubVar4);
                        }
                        i26++;
                        gg7Var6 = gg7Var7;
                    }
                    gg7Var2 = gg7Var6;
                    gg7Var2.m5(null);
                    i12 = 0;
                    gg7Var2.getNotificationCenter().k(ws7.r, new Object[0]);
                } else {
                    gg7Var2 = gg7Var5;
                    b2 = b4;
                    i12 = 0;
                }
                if (b2 != 0) {
                    gg7Var2.getUserConfig().T = true;
                    gg7Var2.getUserConfig().u(i12);
                    gg7Var2.getNotificationCenter().k(ws7.S2, new Object[i12]);
                }
                gg7Var2.t3();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
