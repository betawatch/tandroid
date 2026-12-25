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
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class pna implements Runnable {
    public final /* synthetic */ byte a = 4;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ pna(bl2 bl2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = bl2Var;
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
        epa epaVar;
        String str;
        int i2;
        boolean z2;
        epa epaVar2;
        TLRPC.Message message;
        char c;
        final int i3;
        int i4;
        final qh7 qh7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        epa epaVar3;
        jv6 jv6Var;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i5;
        String N1;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        jv6 jv6Var2;
        byte b;
        epa epaVar4;
        ArrayList arrayList5;
        int i7;
        byte b2 = 7;
        int i8 = 1;
        switch (this.a) {
            case 0:
                epa epaVar5 = (epa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    jv6 jv6Var3 = new jv6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z5 = z4;
                    i = 2;
                    int i9 = 0;
                    jv6 jv6Var4 = null;
                    epa epaVar6 = epaVar5;
                    while (i9 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i9);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            jv6Var3.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i9);
                            i9--;
                            z3 = z4;
                            jv6Var = jv6Var3;
                            arrayList4 = arrayList8;
                            epaVar3 = epaVar6;
                            i6 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            epa epaVar7 = epaVar6;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray2.put(message4.id, message4);
                                z3 = z4;
                                Utilities.d.b(new wma(epaVar7, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                epaVar3 = epaVar7;
                                jv6Var = jv6Var3;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z3 = z4;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b3 = ob4.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray2.put(b3.id, b3);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    epaVar3 = epaVar7;
                                    jv6Var = jv6Var3;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    long W1 = cq7.W1(tL_updateNewChannelMessage);
                                    TLRPC.Chat O0 = epaVar7.getMessagesController().O0(Long.valueOf(W1));
                                    if (!(O0 == null || O0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        jv6Var2 = jv6Var3;
                                        b = 1;
                                    } else {
                                        if (jv6Var4 == null) {
                                            jv6Var4 = new jv6();
                                        }
                                        long E0 = qh7.E0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray3 = (SparseArray) jv6Var4.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            jv6Var4.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i10 = messageReplyHeader2.reply_to_top_id;
                                        if (i10 == 0) {
                                            i10 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray3.get(i10);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray3.put(i10, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            jv6Var2 = jv6Var3;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            jv6Var2 = jv6Var3;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    jv6 jv6Var5 = jv6Var4;
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray2.put(message5.id, message5);
                                    Utilities.d.b(new xma(epaVar7, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        jv6Var = jv6Var2;
                                        arrayList3 = arrayList9;
                                        epaVar4 = epaVar7;
                                        Utilities.d.b(new yma(epaVar7, tL_updateNewChannelMessage, W1, (byte) 1));
                                    } else {
                                        epaVar4 = epaVar7;
                                        arrayList4 = arrayList8;
                                        jv6Var = jv6Var2;
                                        arrayList3 = arrayList9;
                                    }
                                    jv6Var4 = jv6Var5;
                                    i9 = i11;
                                    epaVar3 = epaVar4;
                                } else {
                                    epaVar3 = epaVar7;
                                    jv6Var = jv6Var3;
                                    ArrayList<TLRPC.Update> arrayList10 = arrayList8;
                                    arrayList3 = arrayList9;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray2.put(message6.id, message6);
                                        arrayList10.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList10;
                                        i6 = 1;
                                        z5 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        vh9 f = vh9.f(epaVar3.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            N1 = null;
                                            i5 = 0;
                                        } else {
                                            i5 = 0;
                                            N1 = qh7.N1(((qh7) arrayList6.get(0)).k);
                                        }
                                        f.j(update, N1, (arrayList6.isEmpty() ? null : Integer.valueOf(qh7.M1(((qh7) arrayList6.get(i5)).k))).intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray2.put(message7.id, message7);
                                        arrayList10.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList10;
                                        epaVar3 = epaVar3;
                                    } else {
                                        arrayList4 = arrayList10;
                                        epaVar3 = epaVar3;
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z5 = false;
                        }
                        i9 += i6;
                        i8 = i6;
                        jv6Var3 = jv6Var;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        z4 = z3;
                        epaVar6 = epaVar3;
                    }
                    final boolean z6 = z4;
                    int i12 = i8;
                    jv6 jv6Var6 = jv6Var3;
                    ArrayList arrayList11 = arrayList9;
                    if (!arrayList11.isEmpty()) {
                        epaVar6.getMessagesStorage().j1(arrayList11, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (jv6Var4 != null) {
                        epaVar6.getMessagesStorage().e1(null, null, jv6Var4, i12);
                        v28 notificationCenter = epaVar6.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = jv6Var4;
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
                    epa epaVar8 = epaVar6;
                    while (i13 < arrayList6.size()) {
                        qh7 qh7Var2 = (qh7) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = qh7Var2.k;
                        int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList13 = new ArrayList();
                        final epa epaVar9 = epaVar8;
                        final int[] iArr3 = iArr;
                        Integer num = (Integer) jv6Var6.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray2.get(num.intValue())) == null) {
                            epaVar2 = epaVar9;
                            z2 = z6;
                            z = true;
                            Utilities.d.b(new zma(epaVar2, updates, (byte) 1));
                            epaVar = epaVar2;
                            r8 = z2;
                        } else {
                            qh7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = qh7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                qh7Var = qh7Var2;
                                ArrayList arrayList14 = arrayList7;
                                sparseArray = sparseArray2;
                                i3 = i14;
                                i4 = i13;
                                message2 = message8;
                                arrayList2 = arrayList12;
                                message3 = message;
                                epaVar9.y0((qh7) arrayList6.get(0), message3, message.id, arrayList14, false, -1, message.params);
                                arrayList = arrayList14;
                            } else {
                                i3 = i14;
                                i4 = i13;
                                qh7Var = qh7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray2;
                                arrayList2 = arrayList12;
                                message3 = message;
                                epaVar9.y0(qh7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int s1 = qh7Var.s1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z6) {
                                Integer num2 = (Integer) epaVar9.getMessagesController().V.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(epaVar9.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    epaVar9.getMessagesController().V.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i3));
                            epaVar9.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            v28 notificationCenter2 = epaVar9.getNotificationCenter();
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
                            v28 notificationCenter3 = epaVar9.getNotificationCenter();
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
                            nv3 nv3Var = epaVar9.getMessagesStorage().a;
                            final TLRPC.Message message10 = message2;
                            arrayList12 = arrayList2;
                            Runnable runnable = new Runnable() { // from class: ioa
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
                                    boolean p5 = qh7.p5(message11);
                                    final boolean z8 = z5;
                                    if (p5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z7 = z8;
                                            final epa epaVar10 = epa.this;
                                            qs7 messagesStorage = epaVar10.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long F1 = qh7.F1(message11.peer_id);
                                            final int i16 = i3;
                                            boolean z9 = z7;
                                            messagesStorage.f2(j2, F1, Integer.valueOf(i16), message11.id, 0, z9 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            epaVar10.getMessagesStorage().n1(arrayList13, true, false, false, 0, false, z9 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (qh7.q3(message11)) {
                                                long F12 = qh7.F1(message11.peer_id);
                                                ArrayList arrayList15 = new ArrayList(1);
                                                arrayList15.add(Integer.valueOf(message11.id));
                                                epaVar10.getMessagesStorage().S0(F12, arrayList15, false, false, z9 ? 1 : 0, (int) qh7.g2(epaVar10.currentAccount, message11, 0));
                                                epaVar10.getMessagesStorage().W1(F12, -F12, arrayList15, null);
                                                cn.g3(new qma(epaVar10, F12, arrayList15, (byte) 0));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z10 = z6;
                                            final qh7 qh7Var3 = qh7Var;
                                            final SparseArray sparseArray4 = sparseArray;
                                            final ArrayList arrayList16 = arrayList12;
                                            final long j3 = j;
                                            final int i17 = s1;
                                            cn.g3(new Runnable() { // from class: rma
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11;
                                                    int i18;
                                                    int[] iArr6 = iArr4;
                                                    int i19 = iArr6[0] + 1;
                                                    iArr6[0] = i19;
                                                    int i20 = iArr5[0];
                                                    epa epaVar11 = epa.this;
                                                    boolean z12 = z10;
                                                    boolean z13 = z8;
                                                    if (i19 != i20 || z12 == z13) {
                                                        z11 = z13;
                                                    } else {
                                                        long E02 = qh7.E0(qh7Var3.k);
                                                        if (z13) {
                                                            SparseArray sparseArray5 = sparseArray4;
                                                            if (sparseArray5.size() > 1) {
                                                                i18 = sparseArray5.keyAt(0);
                                                                z11 = z13;
                                                                epaVar11.getMessagesController().Z(arrayList16, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                            }
                                                        }
                                                        i18 = 0;
                                                        z11 = z13;
                                                        epaVar11.getMessagesController().Z(arrayList16, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                    }
                                                    i57 mediaDataController = epaVar11.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.y0(message12.dialog_id);
                                                    v28 notificationCenter4 = epaVar11.getNotificationCenter();
                                                    int i21 = i16;
                                                    Integer valueOf13 = Integer.valueOf(i21);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i22 = i17;
                                                    notificationCenter4.k(v28.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z11));
                                                    epaVar11.getNotificationCenter().k(v28.K, Integer.valueOf(i21), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i22), Boolean.valueOf(z11));
                                                    epaVar11.c0(i21);
                                                    epaVar11.h0(i21, z12);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z7 = r1;
                                    final epa epaVar102 = epa.this;
                                    qs7 messagesStorage2 = epaVar102.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long F13 = qh7.F1(message11.peer_id);
                                    final int i162 = i3;
                                    boolean z92 = z7;
                                    messagesStorage2.f2(j22, F13, Integer.valueOf(i162), message11.id, 0, z92 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    epaVar102.getMessagesStorage().n1(arrayList13, true, false, false, 0, false, z92 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (qh7.q3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z102 = z6;
                                    final qh7 qh7Var32 = qh7Var;
                                    final SparseArray sparseArray42 = sparseArray;
                                    final ArrayList arrayList162 = arrayList12;
                                    final long j32 = j;
                                    final int i172 = s1;
                                    cn.g3(new Runnable() { // from class: rma
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z11;
                                            int i18;
                                            int[] iArr6 = iArr42;
                                            int i19 = iArr6[0] + 1;
                                            iArr6[0] = i19;
                                            int i20 = iArr52[0];
                                            epa epaVar11 = epa.this;
                                            boolean z12 = z102;
                                            boolean z13 = z8;
                                            if (i19 != i20 || z12 == z13) {
                                                z11 = z13;
                                            } else {
                                                long E02 = qh7.E0(qh7Var32.k);
                                                if (z13) {
                                                    SparseArray sparseArray5 = sparseArray42;
                                                    if (sparseArray5.size() > 1) {
                                                        i18 = sparseArray5.keyAt(0);
                                                        z11 = z13;
                                                        epaVar11.getMessagesController().Z(arrayList162, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                    }
                                                }
                                                i18 = 0;
                                                z11 = z13;
                                                epaVar11.getMessagesController().Z(arrayList162, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                            }
                                            i57 mediaDataController = epaVar11.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.y0(message12.dialog_id);
                                            v28 notificationCenter4 = epaVar11.getNotificationCenter();
                                            int i21 = i162;
                                            Integer valueOf13 = Integer.valueOf(i21);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i22 = i172;
                                            notificationCenter4.k(v28.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z11));
                                            epaVar11.getNotificationCenter().k(v28.K, Integer.valueOf(i21), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i22), Boolean.valueOf(z11));
                                            epaVar11.c0(i21);
                                            epaVar11.h0(i21, z12);
                                        }
                                    });
                                }
                            };
                            epaVar8 = epaVar9;
                            nv3Var.b(runnable);
                            i13 = i4 + 1;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray2 = sparseArray;
                            c3 = c;
                            arrayList7 = arrayList;
                            jv6Var6 = jv6Var6;
                        }
                    }
                    z2 = z6;
                    z = false;
                    epaVar2 = epaVar8;
                    Utilities.d.b(new zma(epaVar2, updates, (byte) 1));
                    epaVar = epaVar2;
                    r8 = z2;
                } else {
                    r8 = z4;
                    i = 2;
                    el.c0(epaVar5.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                    epaVar = epaVar5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        qh7 qh7Var3 = (qh7) arrayList6.get(i16);
                        TLRPC.Message message11 = qh7Var3.k;
                        epaVar.getMessagesStorage().Q0(r8, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r8 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            zfb.v(epaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = zfb.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            zfb.v(epaVar.currentAccount, false).e0(Arrays.asList(qh7Var3));
                            epaVar.getMessagesStorage().c2(qh7.E0(message11), message11);
                        }
                        epaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        epaVar.c0(message11.id);
                        epaVar.h0(message11.id, r8);
                        i16++;
                        i = i17;
                    }
                    break;
                }
                break;
            case 1:
                epa epaVar10 = (epa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                qh7 qh7Var4 = (qh7) this.n;
                boolean z7 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject2;
                    ArrayList<TLRPC.Update> arrayList15 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    epaVar10.getMessagesStorage().n1(arrayList16, false, true, false, 0, false, 0, 0L);
                    gic gicVar = epaVar10.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) gicVar.e.f(gic.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        gicVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new moa(epaVar10, updates2, message12, z7, (byte) 0));
                    break;
                } else {
                    el.c0(epaVar10.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    epaVar10.h0(message12.id, z7);
                    epaVar10.k0(qh7Var4);
                    break;
                }
            case 2:
                ((bl2) this.b).k0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (TLRPC.User) this.f);
                break;
            case 3:
                v35 v35Var = (v35) this.b;
                r35 r35Var = (r35) this.c;
                boolean z8 = this.e;
                int[] iArr4 = (int[]) this.d;
                r35 r35Var2 = (r35) this.h;
                u35[] u35VarArr = (u35[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList17 = v35Var.c;
                v35Var.f = false;
                if (r35Var != null && (z8 || iArr4.length > 0)) {
                    if (r35Var2 != null) {
                        v35Var.d = r35Var;
                    }
                    for (int i18 = 0; i18 < u35VarArr.length; i18++) {
                        if (arrayList17.contains(u35VarArr[i18])) {
                            u35 u35Var = u35VarArr[i18];
                            Object obj = objArr4[i18];
                            u35Var.a(r35Var, iArr4);
                        }
                    }
                    for (u35 u35Var2 : (u35[]) arrayList17.toArray(new u35[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 >= u35VarArr.length) {
                                i19 = -1;
                            } else if (u35VarArr[i19] != u35Var2) {
                                i19++;
                            }
                        }
                        if (i19 < 0 && arrayList17.contains(u35Var2)) {
                            u35Var2.a(r35Var, iArr4);
                        }
                    }
                }
                v35Var.e();
                break;
            case 4:
                be7 be7Var = (be7) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.h;
                boolean z9 = this.e;
                TLRPC.User user = (TLRPC.User) this.n;
                TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = (TLMethod_messages_hideChatJoinRequest) this.f;
                int i20 = be7Var.k;
                ArrayList arrayList18 = be7Var.e;
                e eVar = be7Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        el.c0(i20, tL_error3, eVar, tLMethod_messages_hideChatJoinRequest, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject3;
                        if (!tL_updates.chats.isEmpty()) {
                            cq7.w1(i20).j3(0, tL_updates.chats.get(0).id, true);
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
                        ud7 ud7Var = be7Var.f;
                        be7 be7Var2 = ud7Var.c;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = be7Var2.c;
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
                            ud7Var.s((!ud7Var.c.B ? 1 : 0) + i7);
                            if (arrayList5.isEmpty()) {
                                ud7Var.s(1);
                            }
                        }
                        be7Var.f(be7Var.t, false, true);
                        if (z9) {
                            g51 g51Var = new g51(eVar.getParentActivity(), eVar.getResourceProvider());
                            yg0 yg0Var = g51Var.a;
                            yg0Var.setRoundRadius(cn.M(15.0f));
                            yg0Var.g(user, new le0(0, user));
                            String k = lvc.k(user, true);
                            String a0 = be7Var.a ? uo6.a0("HasBeenAddedToChannel", null, 2131749006, k) : uo6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new vrc(cn.o()), indexOf, k.length() + indexOf, 18);
                            g51Var.b.setText(spannableStringBuilder);
                            if (arrayList18.isEmpty()) {
                                u51.g(eVar, g51Var, 2750).j();
                            } else {
                                u51.f(be7Var.h, g51Var, 2750).j();
                            }
                        }
                        s6 z10 = eVar.getActionBar().z();
                        if (TextUtils.isEmpty(be7Var.t) && be7Var.l) {
                            z10.i(0).setVisibility(arrayList18.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                k3b k3bVar = (k3b) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.h;
                yw9 yw9Var = (yw9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z11 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof TLRPC.Updates) {
                    Utilities.d.b(new qwa((Object) k3bVar, inputsimstatus.matched_subscription_id, tLObject4, (Object) str5, (byte) 5));
                    yw9Var.a("ok");
                    break;
                } else {
                    String str6 = tL_error4 != null ? tL_error4.text : null;
                    k3bVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new pxa((Object) k3bVar, (Object) tL_error4, str5, b2));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z11) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            yw9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            yw9Var.a(str6);
                            break;
                        } else {
                            yw9Var.a("fallback");
                            break;
                        }
                    } else {
                        k3bVar.u(null);
                        Utilities.d.c(new r59(k3bVar, str4, inputsimstatus, yw9Var), 2000L);
                        break;
                    }
                }
            case 6:
                File file = (File) this.b;
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                wx1 wx1Var = (wx1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.n;
                boolean z12 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new l17(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().p1(arrayList19, 0, 11, false, new zmb(), wx1Var);
                PhotoViewer.r0().V(document, z12 ? document : null, false, null);
                n13.e().T = z12 ? tL_messages_stickerSet : null;
                break;
            default:
                ((lrc) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (TL_account.passwordInputSettings) this.f);
                break;
        }
    }

    public /* synthetic */ pna(v35 v35Var, r35 r35Var, boolean z, int[] iArr, r35 r35Var2, u35[] u35VarArr, r35 r35Var3, Object[] objArr) {
        this.b = v35Var;
        this.c = r35Var;
        this.e = z;
        this.d = iArr;
        this.h = r35Var2;
        this.n = u35VarArr;
        this.f = objArr;
    }

    public /* synthetic */ pna(be7 be7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.b = be7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = tLMethod_messages_hideChatJoinRequest;
    }

    public /* synthetic */ pna(epa epaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = epaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ pna(epa epaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, qh7 qh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = epaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = qh7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ pna(k3b k3bVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, yw9 yw9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = k3bVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = yw9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ pna(lrc lrcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = lrcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public /* synthetic */ pna(File file, ArrayList arrayList, e eVar, wx1 wx1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = wx1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
