// default package

import android.graphics.Typeface;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ci7 implements Runnable {
    public final /* synthetic */ mk7 a;
    public final /* synthetic */ zdd b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ zdd d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ ArrayList f;
    public final /* synthetic */ ArrayList h;
    public final /* synthetic */ ArrayList n;
    public final /* synthetic */ Runnable r;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ci7(mk7 mk7Var, zdd zddVar, ArrayList arrayList, zdd zddVar2, int i, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, Runnable runnable) {
        this.a = mk7Var;
        this.b = zddVar;
        this.c = arrayList;
        this.d = zddVar2;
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
        zdd zddVar;
        SparseArray sparseArray;
        k2d k2dVar;
        int i;
        bxb bxbVar;
        Integer num;
        Integer num2;
        ArrayList arrayList;
        TLRPC.Message message;
        int i2;
        ArrayList arrayList2;
        int i3;
        ArrayList arrayList3;
        long E0;
        final mk7 mk7Var = this.a;
        ConcurrentHashMap concurrentHashMap = mk7Var.V;
        ConcurrentHashMap concurrentHashMap2 = mk7Var.U;
        final sp6 sp6Var = new sp6();
        final sp6 sp6Var2 = new sp6();
        sp6 sp6Var3 = new sp6();
        sp6 sp6Var4 = new sp6();
        Integer num3 = 0;
        int i4 = 0;
        while (true) {
            zddVar = this.b;
            if (i4 >= zddVar.users.size()) {
                break;
            }
            k2d k2dVar2 = zddVar.users.get(i4);
            sp6Var3.k(k2dVar2.id, k2dVar2);
            i4++;
        }
        for (int i5 = 0; i5 < zddVar.chats.size(); i5++) {
            bxb bxbVar2 = zddVar.chats.get(i5);
            sp6Var4.k(bxbVar2.id, bxbVar2);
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
        while (i7 < zddVar.messages.size()) {
            TLRPC.Message message2 = zddVar.messages.get(i7);
            ukc ukcVar = message2.peer_id;
            Integer num4 = num3;
            ArrayList arrayList6 = arrayList4;
            long j = ukcVar.channel_id;
            if (j != 0) {
                bxb bxbVar3 = (bxb) sp6Var4.f(j);
                if (bxbVar3 == null || !bxbVar3.left) {
                    arrayList2 = arrayList5;
                    i3 = i7;
                } else {
                    arrayList3 = arrayList5;
                    i3 = i7;
                    long j2 = mk7Var.x2;
                    if (j2 != 0) {
                        arrayList2 = arrayList3;
                    }
                }
                arrayList3 = arrayList2;
                dc7 dc7Var = new dc7(mk7Var.currentAccount, message2, sp6Var3, sp6Var4, false, false);
                arrayList3.add(dc7Var);
                E0 = dc7.E0(dc7Var.k);
                if (sp6Var2.d(E0)) {
                    ArrayList arrayList7 = new ArrayList(1);
                    arrayList7.add(dc7Var);
                    sp6Var2.k(E0, arrayList7);
                } else {
                    ((ArrayList) sp6Var2.f(E0)).add(dc7Var);
                }
            } else {
                arrayList2 = arrayList5;
                i3 = i7;
                long j3 = ukcVar.chat_id;
                if (j3 != 0) {
                    bxb bxbVar4 = (bxb) sp6Var4.f(j3);
                    if (bxbVar4 != null) {
                    }
                }
                arrayList3 = arrayList2;
                dc7 dc7Var2 = new dc7(mk7Var.currentAccount, message2, sp6Var3, sp6Var4, false, false);
                arrayList3.add(dc7Var2);
                E0 = dc7.E0(dc7Var2.k);
                if (sp6Var2.d(E0)) {
                }
            }
            i7 = i3 + 1;
            arrayList5 = arrayList3;
            num3 = num4;
            arrayList4 = arrayList6;
        }
        Integer num5 = num3;
        final ArrayList arrayList8 = arrayList4;
        for (int i8 = 0; i8 < zddVar.dialogs.size(); i8 = i + 1) {
            g0c g0cVar = zddVar.dialogs.get(i8);
            gj3.w(g0cVar);
            long j4 = g0cVar.id;
            if (j4 == 0 || (gj3.B(j4) && sparseArray2 != null && sparseArray2.get((int) (g0cVar.id & 4294967295L)) == null)) {
                i = i8;
            } else {
                long j5 = mk7Var.x2;
                if (j5 != 0) {
                    i = i8;
                    if (j5 == g0cVar.id) {
                        mk7Var.v2 = g0cVar;
                    }
                } else {
                    i = i8;
                }
                if (g0cVar.last_message_date == 0 && (arrayList = (ArrayList) sp6Var2.f(g0cVar.id)) != null) {
                    int i9 = TLObject.FLAG_31;
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        dc7 dc7Var3 = (dc7) arrayList.get(i10);
                        if (dc7Var3 != null && (message = dc7Var3.k) != null && i9 < (i2 = message.date)) {
                            i9 = i2;
                        }
                    }
                    if (i9 > Integer.MIN_VALUE) {
                        g0cVar.last_message_date = i9;
                    }
                }
                boolean x = gj3.x(g0cVar);
                long j6 = g0cVar.id;
                if (x) {
                    bxb bxbVar5 = (bxb) sp6Var4.f(-j6);
                    if (bxbVar5 != null && bxbVar5.left) {
                        long j7 = mk7Var.x2;
                        if (j7 != 0) {
                            if (j7 != g0cVar.id) {
                            }
                        }
                    }
                    mk7Var.U0.put(-g0cVar.id, g0cVar.pts);
                    sp6Var.k(g0cVar.id, g0cVar);
                    num = (Integer) concurrentHashMap2.get(Long.valueOf(g0cVar.id));
                    if (num == null) {
                        num = num5;
                    }
                    concurrentHashMap2.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num.intValue(), g0cVar.read_inbox_max_id)));
                    num2 = (Integer) concurrentHashMap.get(Long.valueOf(g0cVar.id));
                    if (num2 == null) {
                        num2 = num5;
                    }
                    concurrentHashMap.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num2.intValue(), g0cVar.read_outbox_max_id)));
                } else {
                    if (j6 < 0 && (bxbVar = (bxb) sp6Var4.f(-j6)) != null && bxbVar.migrated_to != null) {
                    }
                    sp6Var.k(g0cVar.id, g0cVar);
                    num = (Integer) concurrentHashMap2.get(Long.valueOf(g0cVar.id));
                    if (num == null) {
                    }
                    concurrentHashMap2.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num.intValue(), g0cVar.read_inbox_max_id)));
                    num2 = (Integer) concurrentHashMap.get(Long.valueOf(g0cVar.id));
                    if (num2 == null) {
                    }
                    concurrentHashMap.put(Long.valueOf(g0cVar.id), Integer.valueOf(Math.max(num2.intValue(), g0cVar.read_outbox_max_id)));
                }
            }
        }
        final zdd zddVar2 = this.d;
        if (zddVar2 != null && !zddVar2.dialogs.isEmpty()) {
            zt5.T(zddVar2.messages);
            for (int i11 = 0; i11 < zddVar2.messages.size(); i11++) {
                TLRPC.Message message3 = zddVar2.messages.get(i11);
                aec aecVar = message3.action;
                if ((aecVar instanceof oec) && (k2dVar = (k2d) sp6Var3.f(aecVar.user_id)) != null && k2dVar.bot) {
                    message3.reply_markup = new TLRPC.TL_replyKeyboardHide();
                    message3.flags |= 64;
                }
                aec aecVar2 = message3.action;
                if ((aecVar2 instanceof wec) || (aecVar2 instanceof gec)) {
                    message3.unread = false;
                    message3.media_unread = false;
                } else {
                    ConcurrentHashMap concurrentHashMap3 = message3.out ? concurrentHashMap : concurrentHashMap2;
                    Integer num6 = (Integer) concurrentHashMap3.get(Long.valueOf(message3.dialog_id));
                    if (num6 == null) {
                        num6 = Integer.valueOf(mk7Var.getMessagesStorage().W(message3.dialog_id, message3.out));
                        concurrentHashMap3.put(Long.valueOf(message3.dialog_id), num6);
                    }
                    message3.unread = num6.intValue() < message3.id;
                }
            }
            mk7Var.getMessagesStorage().j1(zddVar2, 0);
        }
        final byte b = this.e;
        final ArrayList arrayList9 = this.f;
        final ArrayList arrayList10 = this.h;
        final ArrayList arrayList11 = this.n;
        final Runnable runnable = this.r;
        nm.h3(new Runnable() { // from class: oi7
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v4 */
            @Override // java.lang.Runnable
            public final void run() {
                mk7 mk7Var2;
                byte b2;
                int i12;
                zdd zddVar3;
                byte b3;
                mk7 mk7Var3;
                int i13;
                mk7 mk7Var4;
                oi7 oi7Var = this;
                mk7 mk7Var5 = mk7.this;
                ArrayList arrayList12 = mk7Var5.y;
                x3f x3fVar = mk7Var5.o4;
                SparseArray sparseArray3 = mk7Var5.O0;
                sp6 sp6Var5 = mk7Var5.X;
                sp6 sp6Var6 = mk7Var5.Y;
                SparseArray sparseArray4 = mk7Var5.a0;
                sp6 sp6Var7 = mk7Var5.W;
                byte b4 = b;
                boolean z = true;
                if (b4 != 2) {
                    mk7Var5.L0 = arrayList9;
                    sparseArray3.clear();
                    int size2 = mk7Var5.L0.size();
                    for (int i14 = 0; i14 < size2; i14++) {
                        sj7 sj7Var = (sj7) mk7Var5.L0.get(i14);
                        sparseArray3.put(sj7Var.a, sj7Var);
                    }
                    Iterator it = mk7Var5.u4.iterator();
                    boolean z2 = false;
                    while (it.hasNext()) {
                        int intValue = ((Integer) it.next()).intValue();
                        if (intValue != 0 && sparseArray3.get(intValue) == null) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        mk7Var5.P4();
                    }
                    Collections.sort(mk7Var5.L0, new wf6((byte) 26));
                    mk7Var5.o4(arrayList10, true);
                    mk7Var5.h4(arrayList11, true);
                    mk7Var5.Q0 = true;
                    mk7Var5.getNotificationCenter().k(ex7.P2, new Object[0]);
                    if (b4 == 0) {
                        mk7Var5.n3(false, null);
                    }
                    zdd zddVar4 = zddVar2;
                    if (zddVar4 != null && !zddVar4.dialogs.isEmpty()) {
                        mk7Var5.n(zddVar4.dialogs);
                    }
                    ArrayList arrayList13 = arrayList8;
                    if (arrayList13 != null) {
                        int i15 = 0;
                        while (i15 < arrayList13.size()) {
                            TLRPC.EncryptedChat encryptedChat2 = (TLRPC.EncryptedChat) arrayList13.get(i15);
                            if (encryptedChat2 instanceof TLRPC.TL_encryptedChat) {
                                int i16 = encryptedChat2.layer;
                                Typeface typeface = nm.a;
                                if ((i16 & 65535) < 151) {
                                    mk7Var5.getSecretChatHelper().w(encryptedChat2, null);
                                }
                                z = true;
                            }
                            mk7Var5.k4(encryptedChat2, z);
                            i15++;
                            z = true;
                        }
                    }
                    int i17 = 0;
                    while (true) {
                        sp6 sp6Var8 = sp6Var;
                        if (i17 >= sp6Var8.m()) {
                            break;
                        }
                        long j8 = sp6Var8.j(i17);
                        g0c g0cVar2 = (g0c) sp6Var8.n(i17);
                        g0c g0cVar3 = (g0c) sp6Var7.f(j8);
                        if (zddVar4 == null || !zddVar4.dialogs.contains(g0cVar2)) {
                            zddVar3 = zddVar4;
                            b3 = b4;
                        } else {
                            zddVar3 = zddVar4;
                            b3 = b4;
                            mk7Var5.getMediaDataController().D1(g0cVar2.id, 0L, g0cVar2.draft);
                            if (g0cVar2.draft instanceof e1c) {
                                mk7Var5.getMediaDataController().V1(g0cVar2.id, 0L, g0cVar2.draft, null, false);
                            }
                            if (g0cVar3 != null) {
                                g0cVar3.notify_settings = g0cVar2.notify_settings;
                            }
                        }
                        ArrayList arrayList14 = (ArrayList) sp6Var2.f(g0cVar2.id);
                        if (g0cVar3 == null) {
                            sp6Var7.k(j8, g0cVar2);
                            sp6Var5.k(j8, arrayList14);
                            if (arrayList14 != null) {
                                for (int i18 = 0; i18 < arrayList14.size(); i18++) {
                                    dc7 dc7Var4 = (dc7) arrayList14.get(i18);
                                    if (dc7Var4 != null && dc7Var4.k.peer_id.channel_id == 0) {
                                        sparseArray4.put(dc7Var4.j1(), dc7Var4);
                                        long j9 = dc7Var4.k.random_id;
                                        if (j9 != 0) {
                                            sp6Var6.k(j9, dc7Var4);
                                        }
                                    }
                                }
                            }
                            x3fVar.f(j8);
                            mk7Var3 = mk7Var5;
                            i13 = i17;
                        } else {
                            g0cVar3.pinned = g0cVar2.pinned;
                            g0cVar3.pinnedNum = g0cVar2.pinnedNum;
                            ArrayList arrayList15 = (ArrayList) sp6Var5.f(j8);
                            int i19 = 0;
                            while (arrayList15 != null) {
                                i13 = i17;
                                if (i19 < arrayList15.size()) {
                                    if (arrayList15.get(i19) == null || !((dc7) arrayList15.get(i19)).Z) {
                                        i19++;
                                        i17 = i13;
                                    }
                                } else if (g0cVar3.top_message <= 0) {
                                    sp6Var7.k(j8, g0cVar2);
                                    sp6Var5.k(j8, arrayList14);
                                    int i20 = 0;
                                    while (i20 < arrayList15.size()) {
                                        dc7 dc7Var5 = (dc7) arrayList15.get(i20);
                                        if (dc7Var5 == null) {
                                            mk7Var4 = mk7Var5;
                                        } else {
                                            mk7Var4 = mk7Var5;
                                            if (dc7Var5.k.peer_id.channel_id == 0) {
                                                sparseArray4.remove(dc7Var5.j1());
                                            }
                                            long j10 = dc7Var5.k.random_id;
                                            if (j10 != 0) {
                                                sp6Var6.l(j10);
                                            }
                                        }
                                        i20++;
                                        mk7Var5 = mk7Var4;
                                    }
                                    mk7Var3 = mk7Var5;
                                    if (arrayList14 != null) {
                                        for (int i21 = 0; i21 < arrayList14.size(); i21++) {
                                            dc7 dc7Var6 = (dc7) arrayList14.get(i21);
                                            if (dc7Var6 != null && dc7Var6.k.peer_id.channel_id == 0) {
                                                int i22 = 0;
                                                while (true) {
                                                    if (i22 >= arrayList15.size()) {
                                                        break;
                                                    }
                                                    dc7 dc7Var7 = (dc7) arrayList15.get(i22);
                                                    if (dc7Var7 != null && dc7Var7.j1() == dc7Var6.j1()) {
                                                        dc7Var6.Z = dc7Var7.Z;
                                                        break;
                                                    }
                                                    i22++;
                                                }
                                                sparseArray4.put(dc7Var6.j1(), dc7Var6);
                                                long j11 = dc7Var6.k.random_id;
                                                if (j11 != 0) {
                                                    sp6Var6.k(j11, dc7Var6);
                                                }
                                            }
                                        }
                                    }
                                    x3fVar.f(j8);
                                }
                                mk7Var3 = mk7Var5;
                                break;
                            }
                            mk7Var3 = mk7Var5;
                            i13 = i17;
                            if (g0cVar2.top_message < g0cVar3.top_message) {
                                if ((arrayList15 == null) == (arrayList14 == null)) {
                                    if (arrayList15 != null) {
                                        if (arrayList14 != null) {
                                            if (arrayList15.size() == arrayList14.size()) {
                                            }
                                        }
                                    }
                                }
                            }
                            sp6Var7.k(j8, g0cVar2);
                            sp6Var5.k(j8, arrayList14);
                            if (arrayList15 != null) {
                                for (int i23 = 0; i23 < arrayList15.size(); i23++) {
                                    dc7 dc7Var8 = (dc7) arrayList15.get(i23);
                                    if (dc7Var8 != null) {
                                        if (dc7Var8.k.peer_id.channel_id == 0) {
                                            sparseArray4.remove(dc7Var8.j1());
                                        }
                                        long j12 = dc7Var8.k.random_id;
                                        if (j12 != 0) {
                                            sp6Var6.l(j12);
                                        }
                                    }
                                }
                            }
                            if (arrayList14 != null) {
                                for (int i24 = 0; i24 < arrayList14.size(); i24++) {
                                    dc7 dc7Var9 = (dc7) arrayList14.get(i24);
                                    if (dc7Var9 != null && dc7Var9.k.peer_id.channel_id == 0) {
                                        int i25 = 0;
                                        while (true) {
                                            if (arrayList15 == null || i25 >= arrayList15.size()) {
                                                break;
                                            }
                                            dc7 dc7Var10 = (dc7) arrayList15.get(i25);
                                            if (dc7Var10 != null && dc7Var10.j1() == dc7Var9.j1()) {
                                                dc7Var9.Z = dc7Var10.Z;
                                                break;
                                            }
                                            i25++;
                                        }
                                        sparseArray4.put(dc7Var9.j1(), dc7Var9);
                                        long j13 = dc7Var9.k.random_id;
                                        if (j13 != 0) {
                                            sp6Var6.k(j13, dc7Var9);
                                        }
                                    }
                                }
                            }
                            x3fVar.f(j8);
                        }
                        i17 = i13 + 1;
                        oi7Var = this;
                        mk7Var5 = mk7Var3;
                        zddVar4 = zddVar3;
                        b4 = b3;
                    }
                    mk7 mk7Var6 = mk7Var5;
                    b2 = b4;
                    arrayList12.clear();
                    int m = sp6Var7.m();
                    int i26 = 0;
                    while (i26 < m) {
                        g0c g0cVar4 = (g0c) sp6Var7.n(i26);
                        mk7 mk7Var7 = mk7Var6;
                        if (mk7Var7.z0.h(g0cVar4.id) < 0) {
                            arrayList12.add(g0cVar4);
                        }
                        i26++;
                        mk7Var6 = mk7Var7;
                    }
                    mk7Var2 = mk7Var6;
                    mk7Var2.m5(null);
                    i12 = 0;
                    mk7Var2.getNotificationCenter().k(ex7.r, new Object[0]);
                } else {
                    mk7Var2 = mk7Var5;
                    b2 = b4;
                    i12 = 0;
                }
                if (b2 != 0) {
                    mk7Var2.getUserConfig().T = true;
                    mk7Var2.getUserConfig().u(i12);
                    mk7Var2.getNotificationCenter().k(ex7.S2, new Object[i12]);
                }
                mk7Var2.t3();
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }
}
