// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ina implements Runnable {
    public final /* synthetic */ byte a = 5;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ina(tk2 tk2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = tk2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v55 */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r8;
        int i;
        boolean z;
        xoa xoaVar;
        String str;
        int i2;
        boolean z2;
        xoa xoaVar2;
        TLRPC.Message message;
        char c;
        final int i3;
        int i4;
        final hh7 hh7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        xoa xoaVar3;
        dv6 dv6Var;
        ArrayList arrayList3;
        ArrayList<p8c> arrayList4;
        int i5;
        String N1;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        dv6 dv6Var2;
        byte b;
        xoa xoaVar4;
        ArrayList arrayList5;
        int i7;
        byte b2 = 7;
        int i8 = 1;
        switch (this.a) {
            case 0:
                xoa xoaVar5 = (xoa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    dv6 dv6Var3 = new dv6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<p8c> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z5 = z4;
                    i = 2;
                    int i9 = 0;
                    dv6 dv6Var4 = null;
                    xoa xoaVar6 = xoaVar5;
                    while (i9 < arrayList8.size()) {
                        p8c p8cVar = arrayList8.get(i9);
                        if (p8cVar instanceof kbc) {
                            kbc kbcVar = (kbc) p8cVar;
                            dv6Var3.k(kbcVar.random_id, Integer.valueOf(kbcVar.id));
                            arrayList8.remove(i9);
                            i9--;
                            z3 = z4;
                            dv6Var = dv6Var3;
                            arrayList4 = arrayList8;
                            xoaVar3 = xoaVar6;
                            i6 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            xoa xoaVar7 = xoaVar6;
                            if (p8cVar instanceof wbc) {
                                wbc wbcVar = (wbc) p8cVar;
                                TLRPC.Message message4 = wbcVar.message;
                                sparseArray2.put(message4.id, message4);
                                z3 = z4;
                                Utilities.d.b(new pma(xoaVar7, wbcVar, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                xoaVar3 = xoaVar7;
                                dv6Var = dv6Var3;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z3 = z4;
                                if (p8cVar instanceof vbc) {
                                    vbc vbcVar = (vbc) p8cVar;
                                    TLRPC.TL_message b3 = jb4.b(vbcVar.message);
                                    sparseArray2.put(b3.id, b3);
                                    arrayList9.add(vbcVar.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    xoaVar3 = xoaVar7;
                                    dv6Var = dv6Var3;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (p8cVar instanceof tbc) {
                                    tbc tbcVar = (tbc) p8cVar;
                                    long W1 = wp7.W1(tbcVar);
                                    TLRPC.Chat O0 = xoaVar7.getMessagesController().O0(Long.valueOf(W1));
                                    if (!(O0 == null || O0.megagroup) || (messageReplyHeader = tbcVar.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        dv6Var2 = dv6Var3;
                                        b = 1;
                                    } else {
                                        if (dv6Var4 == null) {
                                            dv6Var4 = new dv6();
                                        }
                                        long E0 = hh7.E0(tbcVar.message);
                                        SparseArray sparseArray3 = (SparseArray) dv6Var4.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            dv6Var4.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tbcVar.message.reply_to;
                                        int i10 = messageReplyHeader2.reply_to_top_id;
                                        if (i10 == 0) {
                                            i10 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray3.get(i10);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray3.put(i10, messageReplies);
                                        }
                                        TLRPC.Peer peer = tbcVar.message.from_id;
                                        if (peer != null) {
                                            dv6Var2 = dv6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            dv6Var2 = dv6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    dv6 dv6Var5 = dv6Var4;
                                    TLRPC.Message message5 = tbcVar.message;
                                    sparseArray2.put(message5.id, message5);
                                    Utilities.d.b(new qma(xoaVar7, tbcVar, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tbcVar.message.pinned) {
                                        arrayList4 = arrayList8;
                                        dv6Var = dv6Var2;
                                        arrayList3 = arrayList9;
                                        xoaVar4 = xoaVar7;
                                        Utilities.d.b(new rma(xoaVar7, tbcVar, W1, (byte) 1));
                                    } else {
                                        xoaVar4 = xoaVar7;
                                        arrayList4 = arrayList8;
                                        dv6Var = dv6Var2;
                                        arrayList3 = arrayList9;
                                    }
                                    dv6Var4 = dv6Var5;
                                    i9 = i11;
                                    xoaVar3 = xoaVar4;
                                } else {
                                    xoaVar3 = xoaVar7;
                                    dv6Var = dv6Var3;
                                    ArrayList<p8c> arrayList10 = arrayList8;
                                    arrayList3 = arrayList9;
                                    if (p8cVar instanceof ybc) {
                                        TLRPC.Message message6 = ((ybc) p8cVar).message;
                                        sparseArray2.put(message6.id, message6);
                                        arrayList10.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList10;
                                        i6 = 1;
                                        z5 = true;
                                    } else if (p8cVar instanceof tcc) {
                                        qh9 f = qh9.f(xoaVar3.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            N1 = null;
                                            i5 = 0;
                                        } else {
                                            i5 = 0;
                                            N1 = hh7.N1(((hh7) arrayList6.get(0)).k);
                                        }
                                        f.j(p8cVar, N1, (arrayList6.isEmpty() ? null : Integer.valueOf(hh7.M1(((hh7) arrayList6.get(i5)).k))).intValue());
                                        TLRPC.Message message7 = ((tcc) p8cVar).message;
                                        sparseArray2.put(message7.id, message7);
                                        arrayList10.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList10;
                                        xoaVar3 = xoaVar3;
                                    } else {
                                        arrayList4 = arrayList10;
                                        xoaVar3 = xoaVar3;
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z5 = false;
                        }
                        i9 += i6;
                        i8 = i6;
                        dv6Var3 = dv6Var;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        z4 = z3;
                        xoaVar6 = xoaVar3;
                    }
                    final boolean z6 = z4;
                    int i12 = i8;
                    dv6 dv6Var6 = dv6Var3;
                    ArrayList arrayList11 = arrayList9;
                    if (!arrayList11.isEmpty()) {
                        xoaVar6.getMessagesStorage().k1(arrayList11, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (dv6Var4 != null) {
                        xoaVar6.getMessagesStorage().f1(null, null, dv6Var4, i12);
                        q28 notificationCenter = xoaVar6.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = dv6Var4;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i12];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList12 = new ArrayList();
                    int i13 = 0;
                    xoa xoaVar8 = xoaVar6;
                    while (i13 < arrayList6.size()) {
                        hh7 hh7Var2 = (hh7) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = hh7Var2.k;
                        int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList13 = new ArrayList();
                        final xoa xoaVar9 = xoaVar8;
                        final int[] iArr3 = iArr;
                        Integer num = (Integer) dv6Var6.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray2.get(num.intValue())) == null) {
                            xoaVar2 = xoaVar9;
                            z2 = z6;
                            z = true;
                            Utilities.d.b(new sma(xoaVar2, updates, (byte) 1));
                            xoaVar = xoaVar2;
                            r8 = z2;
                        } else {
                            hh7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = hh7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                hh7Var = hh7Var2;
                                ArrayList arrayList14 = arrayList7;
                                sparseArray = sparseArray2;
                                i3 = i14;
                                i4 = i13;
                                message2 = message8;
                                arrayList2 = arrayList12;
                                message3 = message;
                                xoaVar9.y0((hh7) arrayList6.get(0), message3, message.id, arrayList14, false, -1, message.params);
                                arrayList = arrayList14;
                            } else {
                                i3 = i14;
                                i4 = i13;
                                hh7Var = hh7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray2;
                                arrayList2 = arrayList12;
                                message3 = message;
                                xoaVar9.y0(hh7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int s1 = hh7Var.s1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z6) {
                                Integer num2 = (Integer) xoaVar9.getMessagesController().V.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(xoaVar9.getMessagesStorage().V(message3.dialog_id, message3.out));
                                    xoaVar9.getMessagesController().V.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i3));
                            xoaVar9.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            q28 notificationCenter2 = xoaVar9.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i3);
                            Integer valueOf2 = Integer.valueOf(message2.id);
                            Long valueOf3 = Long.valueOf(message2.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(s1);
                            Boolean valueOf6 = Boolean.valueOf(z5);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[2] = message2;
                            objArr2[c4] = valueOf3;
                            objArr2[c] = valueOf4;
                            objArr2[5] = valueOf5;
                            objArr2[6] = valueOf6;
                            notificationCenter2.k(21, objArr2);
                            q28 notificationCenter3 = xoaVar9.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i3);
                            Integer valueOf8 = Integer.valueOf(message2.id);
                            Long valueOf9 = Long.valueOf(message2.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(s1);
                            Boolean valueOf12 = Boolean.valueOf(z5);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf7;
                            objArr3[1] = valueOf8;
                            objArr3[2] = message2;
                            objArr3[c4] = valueOf9;
                            objArr3[c] = valueOf10;
                            objArr3[5] = valueOf11;
                            objArr3[6] = valueOf12;
                            notificationCenter3.k(22, objArr3);
                            iv3 iv3Var = xoaVar9.getMessagesStorage().a;
                            final TLRPC.Message message10 = message2;
                            arrayList12 = arrayList2;
                            Runnable runnable = new Runnable() { // from class: boa
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Removed duplicated region for block: B:7:0x0061  */
                                /* JADX WARN: Type inference failed for: r1v2 */
                                /* JADX WARN: Type inference failed for: r1v5 */
                                /* JADX WARN: Type inference failed for: r1v6 */
                                @Override // java.lang.Runnable
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final void run() {
                                    ?? r1;
                                    boolean z7;
                                    final TLRPC.Message message11 = message10;
                                    boolean p5 = hh7.p5(message11);
                                    final boolean z8 = z5;
                                    if (p5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z7 = z8;
                                            final xoa xoaVar10 = xoa.this;
                                            ms7 messagesStorage = xoaVar10.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long F1 = hh7.F1(message11.peer_id);
                                            final int i16 = i3;
                                            boolean z9 = z7;
                                            messagesStorage.g2(j2, F1, Integer.valueOf(i16), message11.id, 0, z9 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            xoaVar10.getMessagesStorage().o1(arrayList13, true, false, false, 0, false, z9 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (hh7.q3(message11)) {
                                                long F12 = hh7.F1(message11.peer_id);
                                                ArrayList arrayList15 = new ArrayList(1);
                                                arrayList15.add(Integer.valueOf(message11.id));
                                                xoaVar10.getMessagesStorage().T0(F12, arrayList15, false, false, z9 ? 1 : 0, (int) hh7.g2(xoaVar10.currentAccount, message11, 0));
                                                xoaVar10.getMessagesStorage().X1(F12, -F12, arrayList15, null);
                                                an.h3(new ima(xoaVar10, F12, arrayList15, (byte) 0));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z10 = z6;
                                            final hh7 hh7Var3 = hh7Var;
                                            final SparseArray sparseArray4 = sparseArray;
                                            final ArrayList arrayList16 = arrayList12;
                                            final long j3 = j;
                                            final int i17 = s1;
                                            an.h3(new Runnable() { // from class: jma
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11;
                                                    int i18;
                                                    int[] iArr6 = iArr4;
                                                    int i19 = iArr6[0] + 1;
                                                    iArr6[0] = i19;
                                                    int i20 = iArr5[0];
                                                    xoa xoaVar11 = xoa.this;
                                                    boolean z12 = z10;
                                                    boolean z13 = z8;
                                                    if (i19 != i20 || z12 == z13) {
                                                        z11 = z13;
                                                    } else {
                                                        long E02 = hh7.E0(hh7Var3.k);
                                                        if (z13) {
                                                            SparseArray sparseArray5 = sparseArray4;
                                                            if (sparseArray5.size() > 1) {
                                                                i18 = sparseArray5.keyAt(0);
                                                                z11 = z13;
                                                                xoaVar11.getMessagesController().Z(arrayList16, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                            }
                                                        }
                                                        i18 = 0;
                                                        z11 = z13;
                                                        xoaVar11.getMessagesController().Z(arrayList16, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                    }
                                                    c57 mediaDataController = xoaVar11.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.y0(message12.dialog_id);
                                                    q28 notificationCenter4 = xoaVar11.getNotificationCenter();
                                                    int i21 = i16;
                                                    Integer valueOf13 = Integer.valueOf(i21);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i22 = i17;
                                                    notificationCenter4.k(q28.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z11));
                                                    xoaVar11.getNotificationCenter().k(q28.K, Integer.valueOf(i21), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i22), Boolean.valueOf(z11));
                                                    xoaVar11.c0(i21);
                                                    xoaVar11.h0(i21, z12);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z7 = r1;
                                    final xoa xoaVar102 = xoa.this;
                                    ms7 messagesStorage2 = xoaVar102.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long F13 = hh7.F1(message11.peer_id);
                                    final int i162 = i3;
                                    boolean z92 = z7;
                                    messagesStorage2.g2(j22, F13, Integer.valueOf(i162), message11.id, 0, z92 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    xoaVar102.getMessagesStorage().o1(arrayList13, true, false, false, 0, false, z92 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (hh7.q3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z102 = z6;
                                    final hh7 hh7Var32 = hh7Var;
                                    final SparseArray sparseArray42 = sparseArray;
                                    final ArrayList arrayList162 = arrayList12;
                                    final long j32 = j;
                                    final int i172 = s1;
                                    an.h3(new Runnable() { // from class: jma
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z11;
                                            int i18;
                                            int[] iArr6 = iArr42;
                                            int i19 = iArr6[0] + 1;
                                            iArr6[0] = i19;
                                            int i20 = iArr52[0];
                                            xoa xoaVar11 = xoa.this;
                                            boolean z12 = z102;
                                            boolean z13 = z8;
                                            if (i19 != i20 || z12 == z13) {
                                                z11 = z13;
                                            } else {
                                                long E02 = hh7.E0(hh7Var32.k);
                                                if (z13) {
                                                    SparseArray sparseArray5 = sparseArray42;
                                                    if (sparseArray5.size() > 1) {
                                                        i18 = sparseArray5.keyAt(0);
                                                        z11 = z13;
                                                        xoaVar11.getMessagesController().Z(arrayList162, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                    }
                                                }
                                                i18 = 0;
                                                z11 = z13;
                                                xoaVar11.getMessagesController().Z(arrayList162, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                            }
                                            c57 mediaDataController = xoaVar11.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.y0(message12.dialog_id);
                                            q28 notificationCenter4 = xoaVar11.getNotificationCenter();
                                            int i21 = i162;
                                            Integer valueOf13 = Integer.valueOf(i21);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i22 = i172;
                                            notificationCenter4.k(q28.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z11));
                                            xoaVar11.getNotificationCenter().k(q28.K, Integer.valueOf(i21), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i22), Boolean.valueOf(z11));
                                            xoaVar11.c0(i21);
                                            xoaVar11.h0(i21, z12);
                                        }
                                    });
                                }
                            };
                            xoaVar8 = xoaVar9;
                            iv3Var.b(runnable);
                            i13 = i4 + 1;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray2 = sparseArray;
                            c3 = c;
                            arrayList7 = arrayList;
                            dv6Var6 = dv6Var6;
                        }
                    }
                    z2 = z6;
                    z = false;
                    xoaVar2 = xoaVar8;
                    Utilities.d.b(new sma(xoaVar2, updates, (byte) 1));
                    xoaVar = xoaVar2;
                    r8 = z2;
                } else {
                    r8 = z4;
                    i = 2;
                    dl.c0(xoaVar5.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                    xoaVar = xoaVar5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        hh7 hh7Var3 = (hh7) arrayList6.get(i16);
                        TLRPC.Message message11 = hh7Var3.k;
                        xoaVar.getMessagesStorage().R0(r8, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r8 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            tfb.v(xoaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = tfb.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            tfb.v(xoaVar.currentAccount, false).e0(Arrays.asList(hh7Var3));
                            xoaVar.getMessagesStorage().d2(hh7.E0(message11), message11);
                        }
                        xoaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        xoaVar.c0(message11.id);
                        xoaVar.h0(message11.id, r8);
                        i16++;
                        i = i17;
                    }
                    break;
                }
                break;
            case 1:
                xoa xoaVar10 = (xoa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                hh7 hh7Var4 = (hh7) this.n;
                boolean z7 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject2;
                    ArrayList<p8c> arrayList15 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    xoaVar10.getMessagesStorage().o1(arrayList16, false, true, false, 0, false, 0, 0L);
                    h1e h1eVar = xoaVar10.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) h1eVar.e.f(h1e.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        h1eVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new goa(xoaVar10, updates2, message12, z7, (byte) 0));
                    break;
                } else {
                    dl.c0(xoaVar10.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    xoaVar10.h0(message12.id, z7);
                    xoaVar10.k0(hh7Var4);
                    break;
                }
            case 2:
                ((tk2) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (TLRPC.User) this.f);
                break;
            case 3:
                r35 r35Var = (r35) this.b;
                n35 n35Var = (n35) this.c;
                boolean z8 = this.e;
                int[] iArr4 = (int[]) this.d;
                n35 n35Var2 = (n35) this.h;
                q35[] q35VarArr = (q35[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList17 = r35Var.c;
                r35Var.f = false;
                if (n35Var != null && (z8 || iArr4.length > 0)) {
                    if (n35Var2 != null) {
                        r35Var.d = n35Var;
                    }
                    for (int i18 = 0; i18 < q35VarArr.length; i18++) {
                        if (arrayList17.contains(q35VarArr[i18])) {
                            q35 q35Var = q35VarArr[i18];
                            Object obj = objArr4[i18];
                            q35Var.a(n35Var, iArr4);
                        }
                    }
                    for (q35 q35Var2 : (q35[]) arrayList17.toArray(new q35[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 >= q35VarArr.length) {
                                i19 = -1;
                            } else if (q35VarArr[i19] != q35Var2) {
                                i19++;
                            }
                        }
                        if (i19 < 0 && arrayList17.contains(q35Var2)) {
                            q35Var2.a(n35Var, iArr4);
                        }
                    }
                }
                r35Var.e();
                break;
            case 4:
                ud7 ud7Var = (ud7) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.h;
                boolean z9 = this.e;
                TLRPC.User user = (TLRPC.User) this.n;
                l7d l7dVar = (l7d) this.f;
                int i20 = ud7Var.k;
                ArrayList arrayList18 = ud7Var.e;
                e eVar = ud7Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        dl.c0(i20, tL_error3, eVar, l7dVar, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject3;
                        if (!tL_updates.chats.isEmpty()) {
                            wp7.w1(i20).j3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 < arrayList18.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList18.get(i21)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList18.remove(i21);
                                } else {
                                    i21++;
                                }
                            }
                        }
                        nd7 nd7Var = ud7Var.f;
                        ud7 ud7Var2 = nd7Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = ud7Var2.c;
                            if (i22 >= arrayList5.size()) {
                                i7 = -1;
                            } else if (((TLRPC.TL_chatInviteImporter) arrayList5.get(i22)).user_id == tL_chatInviteImporter.user_id) {
                                i7 = i22;
                            } else {
                                i22++;
                            }
                        }
                        if (i7 >= 0) {
                            arrayList5.remove(i7);
                            nd7Var.s((!nd7Var.c.B ? 1 : 0) + i7);
                            if (arrayList5.isEmpty()) {
                                nd7Var.s(1);
                            }
                        }
                        ud7Var.f(ud7Var.t, false, true);
                        if (z9) {
                            b51 b51Var = new b51(eVar.getParentActivity(), eVar.getResourceProvider());
                            vg0 vg0Var = b51Var.a;
                            vg0Var.setRoundRadius(an.M(15.0f));
                            vg0Var.g(user, new je0(0, user));
                            String k = nee.k(user, true);
                            String a0 = ud7Var.a ? oo6.a0("HasBeenAddedToChannel", null, 2131749006, k) : oo6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new wae(an.o()), indexOf, k.length() + indexOf, 18);
                            b51Var.b.setText(spannableStringBuilder);
                            if (arrayList18.isEmpty()) {
                                p51.g(eVar, b51Var, 2750).j();
                            } else {
                                p51.f(ud7Var.h, b51Var, 2750).j();
                            }
                        }
                        s6 y = eVar.getActionBar().y();
                        if (TextUtils.isEmpty(ud7Var.t) && ud7Var.l) {
                            y.i(0).setVisibility(arrayList18.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                d3b d3bVar = (d3b) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.h;
                sw9 sw9Var = (sw9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z10 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof TLRPC.Updates) {
                    Utilities.d.b(new iwa((Object) d3bVar, inputsimstatus.matched_subscription_id, tLObject4, (Object) str5, (byte) 5));
                    sw9Var.a("ok");
                    break;
                } else {
                    String str6 = tL_error4 != null ? tL_error4.text : null;
                    d3bVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new hxa((Object) d3bVar, (Object) tL_error4, str5, b2));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z10) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            sw9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            sw9Var.a(str6);
                            break;
                        } else {
                            sw9Var.a("fallback");
                            break;
                        }
                    } else {
                        d3bVar.u(null);
                        Utilities.d.c(new m59(d3bVar, str4, inputsimstatus, sw9Var), 2000L);
                        break;
                    }
                }
            case 6:
                File file = (File) this.b;
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                qx1 qx1Var = (qx1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.n;
                boolean z11 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new f17(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList19, 0, 11, false, new smb(), qx1Var);
                PhotoViewer.s0().V(document, z11 ? document : null, false, null);
                g13.e().T = z11 ? tL_messages_stickerSet : null;
                break;
            default:
                ((mae) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (TL_account.passwordInputSettings) this.f);
                break;
        }
    }

    public /* synthetic */ ina(r35 r35Var, n35 n35Var, boolean z, int[] iArr, n35 n35Var2, q35[] q35VarArr, n35 n35Var3, Object[] objArr) {
        this.b = r35Var;
        this.c = n35Var;
        this.e = z;
        this.d = iArr;
        this.h = n35Var2;
        this.n = q35VarArr;
        this.f = objArr;
    }

    public /* synthetic */ ina(ud7 ud7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, l7d l7dVar) {
        this.b = ud7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = l7dVar;
    }

    public /* synthetic */ ina(xoa xoaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = xoaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ ina(xoa xoaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, hh7 hh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = xoaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = hh7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ ina(d3b d3bVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, sw9 sw9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = d3bVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = sw9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ ina(mae maeVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = maeVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public /* synthetic */ ina(File file, ArrayList arrayList, e eVar, qx1 qx1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = qx1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
