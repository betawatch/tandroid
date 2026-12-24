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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class poa implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ poa(dl2 dl2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = dl2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e5  */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v82 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_error tL_error;
        ?? r1;
        TLMethod tLMethod;
        int i;
        boolean z;
        eqa eqaVar;
        String str;
        int i2;
        boolean z2;
        eqa eqaVar2;
        TLRPC.Message message;
        final ArrayList arrayList;
        final int[] iArr;
        int i3;
        final fi7 fi7Var;
        ArrayList arrayList2;
        final int i4;
        eqa eqaVar3;
        ArrayList arrayList3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        boolean z3;
        TLMethod tLMethod2;
        TLRPC.TL_error tL_error2;
        ArrayList arrayList4;
        int i5;
        String N1;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ArrayList arrayList5;
        byte b;
        mv6 mv6Var;
        eqa eqaVar4;
        ArrayList arrayList6;
        boolean z4;
        int i7;
        boolean z5;
        byte b2 = 8;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                eqa eqaVar5 = (eqa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z7 = this.e;
                ArrayList arrayList7 = (ArrayList) this.h;
                ArrayList arrayList8 = (ArrayList) this.n;
                TLMethod tLMethod3 = (TLMethod) this.f;
                if (tL_error3 == null) {
                    SparseArray sparseArray = new SparseArray();
                    mv6 mv6Var2 = new mv6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList9 = updates.updates;
                    ArrayList arrayList10 = new ArrayList();
                    final boolean z8 = z7;
                    int i8 = 0;
                    mv6 mv6Var3 = null;
                    eqa eqaVar6 = eqaVar5;
                    while (i8 < arrayList9.size()) {
                        TLRPC.Update update = arrayList9.get(i8);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            mv6Var2.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList9.remove(i8);
                            i8--;
                            tLMethod2 = tLMethod3;
                            arrayList4 = arrayList10;
                            z3 = z7;
                            sparseArray = sparseArray;
                            i6 = 1;
                            tL_error2 = tL_error3;
                        } else {
                            SparseArray sparseArray2 = sparseArray;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray = sparseArray2;
                                sparseArray.put(message4.id, message4);
                                z3 = z7;
                                Utilities.d.b(new wna(eqaVar6, tL_updateNewMessage, (byte) 1));
                                arrayList9.remove(i8);
                                i8--;
                                tLMethod2 = tLMethod3;
                                tL_error2 = tL_error3;
                                arrayList4 = arrayList10;
                            } else {
                                z3 = z7;
                                sparseArray = sparseArray2;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b3 = qb4.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray.put(b3.id, b3);
                                    arrayList10.add(tL_updateNewEphemeralMessage.message);
                                    arrayList9.remove(i8);
                                    i8--;
                                    tLMethod2 = tLMethod3;
                                    tL_error2 = tL_error3;
                                    arrayList4 = arrayList10;
                                    eqaVar6 = eqaVar6;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    long V1 = pq7.V1(tL_updateNewChannelMessage);
                                    TLRPC.Chat N0 = eqaVar6.getMessagesController().N0(Long.valueOf(V1));
                                    if (!(N0 == null || N0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        tLMethod2 = tLMethod3;
                                        tL_error2 = tL_error3;
                                        arrayList5 = arrayList10;
                                        b = 1;
                                    } else {
                                        if (mv6Var3 == null) {
                                            mv6Var3 = new mv6();
                                        }
                                        tLMethod2 = tLMethod3;
                                        tL_error2 = tL_error3;
                                        long E0 = fi7.E0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray3 = (SparseArray) mv6Var3.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            mv6Var3.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i9 = messageReplyHeader2.reply_to_top_id;
                                        if (i9 == 0) {
                                            i9 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray3.get(i9);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray3.put(i9, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            arrayList5 = arrayList10;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            arrayList5 = arrayList10;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    mv6 mv6Var4 = mv6Var3;
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray.put(message5.id, message5);
                                    Utilities.d.b(new xna(eqaVar6, tL_updateNewChannelMessage, b));
                                    arrayList9.remove(i8);
                                    int i10 = i8 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        eqa eqaVar7 = eqaVar6;
                                        mv6Var = mv6Var4;
                                        arrayList4 = arrayList5;
                                        eqaVar4 = eqaVar7;
                                        Utilities.d.b(new yna(eqaVar7, tL_updateNewChannelMessage, V1, (byte) 1));
                                    } else {
                                        mv6Var = mv6Var4;
                                        arrayList4 = arrayList5;
                                        eqaVar4 = eqaVar6;
                                    }
                                    i8 = i10;
                                    mv6Var3 = mv6Var;
                                    eqaVar6 = eqaVar4;
                                } else {
                                    tLMethod2 = tLMethod3;
                                    tL_error2 = tL_error3;
                                    arrayList4 = arrayList10;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray.put(message6.id, message6);
                                        arrayList9.remove(i8);
                                        i8--;
                                        i6 = 1;
                                        z8 = true;
                                    } else {
                                        eqaVar6 = eqaVar6;
                                        if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                            vi9 f = vi9.f(eqaVar6.currentAccount);
                                            if (arrayList7.isEmpty()) {
                                                N1 = null;
                                                i5 = 0;
                                            } else {
                                                i5 = 0;
                                                N1 = fi7.N1(((fi7) arrayList7.get(0)).k);
                                            }
                                            f.j(update, N1, (arrayList7.isEmpty() ? null : Integer.valueOf(fi7.M1(((fi7) arrayList7.get(i5)).k))).intValue());
                                            TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                            sparseArray.put(message7.id, message7);
                                            arrayList9.remove(i8);
                                            i8--;
                                        }
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z8 = false;
                        }
                        i8 += i6;
                        tL_error3 = tL_error2;
                        tLMethod3 = tLMethod2;
                        arrayList10 = arrayList4;
                        z7 = z3;
                        eqaVar6 = eqaVar6;
                    }
                    tLMethod = tLMethod3;
                    ArrayList arrayList11 = arrayList10;
                    final boolean z9 = z7;
                    i = 2;
                    tL_error = tL_error3;
                    if (!arrayList11.isEmpty()) {
                        eqaVar6.getMessagesStorage().j1(arrayList11, true);
                    }
                    char c = 3;
                    char c2 = 4;
                    if (mv6Var3 != null) {
                        eqaVar6.getMessagesStorage().e1(null, null, mv6Var3, true);
                        i2 = 0;
                        eqaVar6.getNotificationCenter().k(80, null, null, mv6Var3, Boolean.TRUE);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr2 = new int[1];
                    iArr2[i2] = i2;
                    final int[] iArr3 = {i2};
                    final ArrayList arrayList12 = new ArrayList();
                    int i11 = 0;
                    eqa eqaVar8 = eqaVar6;
                    while (i11 < arrayList7.size()) {
                        fi7 fi7Var2 = (fi7) arrayList7.get(i11);
                        String str2 = (String) arrayList8.get(i11);
                        TLRPC.Message message8 = fi7Var2.k;
                        int i12 = message8.id;
                        char c3 = c;
                        ArrayList arrayList13 = new ArrayList();
                        char c4 = c2;
                        eqa eqaVar9 = eqaVar8;
                        Integer num = (Integer) mv6Var2.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray.get(num.intValue())) == null) {
                            eqaVar2 = eqaVar9;
                            z2 = z9;
                            z = true;
                            Utilities.d.b(new zna(eqaVar2, updates, (byte) 1));
                            r1 = z2;
                            eqaVar = eqaVar2;
                        } else {
                            fi7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = fi7Var2.k;
                                arrayList = arrayList13;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                arrayList = arrayList13;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                fi7 fi7Var3 = (fi7) arrayList7.get(0);
                                fi7Var = fi7Var2;
                                int i13 = message.id;
                                ArrayList arrayList14 = arrayList8;
                                i4 = i12;
                                HashMap<String, String> hashMap = message.params;
                                iArr = iArr2;
                                i3 = i11;
                                arrayList3 = arrayList12;
                                message2 = message;
                                eqaVar3 = eqaVar9;
                                message3 = message8;
                                eqaVar3.y0(fi7Var3, message2, i13, arrayList14, false, -1, hashMap);
                                arrayList2 = arrayList14;
                            } else {
                                iArr = iArr2;
                                i3 = i11;
                                fi7Var = fi7Var2;
                                arrayList2 = arrayList8;
                                i4 = i12;
                                eqaVar3 = eqaVar9;
                                arrayList3 = arrayList12;
                                message2 = message;
                                message3 = message8;
                                eqaVar3.y0(fi7Var, message2, message2.id, Collections.singletonList(str2), false, -1, message2.params);
                            }
                            final int s1 = fi7Var.s1();
                            message3.id = message2.id;
                            int i14 = message2.quick_reply_shortcut_id;
                            message3.quick_reply_shortcut_id = i14;
                            if (i14 != 0) {
                                message3.flags |= TLObject.FLAG_30;
                            }
                            final long j = message2.grouped_id;
                            if (!z9) {
                                Integer num2 = (Integer) eqaVar3.getMessagesController().V.get(Long.valueOf(message2.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(eqaVar3.getMessagesStorage().U(message2.dialog_id, message2.out));
                                    eqaVar3.getMessagesController().V.put(Long.valueOf(message2.dialog_id), num2);
                                }
                                message2.unread = num2.intValue() < message2.id;
                            }
                            iArr[0] = iArr[0] + 1;
                            arrayList3.add(Integer.valueOf(i4));
                            eqaVar3.getStatsController().i(a.f(), 1, 1);
                            message3.send_state = 0;
                            message3.errorAllowedPriceStars = 0L;
                            message3.errorNewPriceStars = 0L;
                            j38 notificationCenter = eqaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i4);
                            Integer valueOf2 = Integer.valueOf(message3.id);
                            Long valueOf3 = Long.valueOf(message3.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(s1);
                            Boolean valueOf6 = Boolean.valueOf(z8);
                            arrayList12 = arrayList3;
                            final eqa eqaVar10 = eqaVar3;
                            Object[] objArr = new Object[7];
                            objArr[0] = valueOf;
                            objArr[1] = valueOf2;
                            objArr[2] = message3;
                            objArr[c3] = valueOf3;
                            objArr[c4] = valueOf4;
                            objArr[5] = valueOf5;
                            objArr[6] = valueOf6;
                            notificationCenter.k(21, objArr);
                            j38 notificationCenter2 = eqaVar10.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i4);
                            Integer valueOf8 = Integer.valueOf(message3.id);
                            Long valueOf9 = Long.valueOf(message3.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(s1);
                            Boolean valueOf12 = Boolean.valueOf(z8);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf7;
                            objArr2[1] = valueOf8;
                            objArr2[2] = message3;
                            objArr2[c3] = valueOf9;
                            objArr2[c4] = valueOf10;
                            objArr2[5] = valueOf11;
                            objArr2[6] = valueOf12;
                            notificationCenter2.k(22, objArr2);
                            pv3 pv3Var = eqaVar10.getMessagesStorage().a;
                            final SparseArray sparseArray4 = sparseArray;
                            final TLRPC.Message message10 = message3;
                            eqaVar8 = eqaVar10;
                            pv3Var.b(new Runnable() { // from class: ipa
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
                                    ?? r12;
                                    boolean z10;
                                    final TLRPC.Message message11 = message10;
                                    boolean p5 = fi7.p5(message11);
                                    final boolean z11 = z8;
                                    if (p5) {
                                        r12 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z10 = z11;
                                            final eqa eqaVar11 = eqa.this;
                                            et7 messagesStorage = eqaVar11.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long F1 = fi7.F1(message11.peer_id);
                                            final int i15 = i4;
                                            boolean z12 = z10;
                                            messagesStorage.f2(j2, F1, Integer.valueOf(i15), message11.id, 0, z12 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            eqaVar11.getMessagesStorage().n1(arrayList, true, false, false, 0, false, z12 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (fi7.q3(message11)) {
                                                long F12 = fi7.F1(message11.peer_id);
                                                ArrayList arrayList15 = new ArrayList(1);
                                                arrayList15.add(Integer.valueOf(message11.id));
                                                eqaVar11.getMessagesStorage().S0(F12, arrayList15, false, false, z12 ? 1 : 0, (int) fi7.g2(eqaVar11.currentAccount, message11, 0));
                                                eqaVar11.getMessagesStorage().W1(F12, -F12, arrayList15, null);
                                                cn.g3(new qna(eqaVar11, F12, arrayList15, (byte) 0));
                                            }
                                            final int[] iArr4 = iArr3;
                                            final int[] iArr5 = iArr;
                                            final boolean z13 = z9;
                                            final fi7 fi7Var4 = fi7Var;
                                            final SparseArray sparseArray5 = sparseArray4;
                                            final ArrayList arrayList16 = arrayList12;
                                            final long j3 = j;
                                            final int i16 = s1;
                                            cn.g3(new Runnable() { // from class: rna
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z14;
                                                    int i17;
                                                    int[] iArr6 = iArr4;
                                                    int i18 = iArr6[0] + 1;
                                                    iArr6[0] = i18;
                                                    int i19 = iArr5[0];
                                                    eqa eqaVar12 = eqa.this;
                                                    boolean z15 = z13;
                                                    boolean z16 = z11;
                                                    if (i18 != i19 || z15 == z16) {
                                                        z14 = z16;
                                                    } else {
                                                        long E02 = fi7.E0(fi7Var4.k);
                                                        if (z16) {
                                                            SparseArray sparseArray6 = sparseArray5;
                                                            if (sparseArray6.size() > 1) {
                                                                i17 = sparseArray6.keyAt(0);
                                                                z14 = z16;
                                                                eqaVar12.getMessagesController().Z(arrayList16, null, null, E02, false, z15 ? 1 : 0, false, 0L, null, 0, (z14 || z15) ? false : true, i17);
                                                            }
                                                        }
                                                        i17 = 0;
                                                        z14 = z16;
                                                        eqaVar12.getMessagesController().Z(arrayList16, null, null, E02, false, z15 ? 1 : 0, false, 0L, null, 0, (z14 || z15) ? false : true, i17);
                                                    }
                                                    x57 mediaDataController = eqaVar12.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.y0(message12.dialog_id);
                                                    j38 notificationCenter3 = eqaVar12.getNotificationCenter();
                                                    int i20 = i15;
                                                    Integer valueOf13 = Integer.valueOf(i20);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i21 = i16;
                                                    notificationCenter3.k(j38.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z14));
                                                    eqaVar12.getNotificationCenter().k(j38.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z14));
                                                    eqaVar12.c0(i20);
                                                    eqaVar12.h0(i20, z15);
                                                }
                                            });
                                        }
                                        r12 = 5;
                                    }
                                    z10 = r12;
                                    final eqa eqaVar112 = eqa.this;
                                    et7 messagesStorage2 = eqaVar112.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long F13 = fi7.F1(message11.peer_id);
                                    final int i152 = i4;
                                    boolean z122 = z10;
                                    messagesStorage2.f2(j22, F13, Integer.valueOf(i152), message11.id, 0, z122 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    eqaVar112.getMessagesStorage().n1(arrayList, true, false, false, 0, false, z122 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (fi7.q3(message11)) {
                                    }
                                    final int[] iArr42 = iArr3;
                                    final int[] iArr52 = iArr;
                                    final boolean z132 = z9;
                                    final fi7 fi7Var42 = fi7Var;
                                    final SparseArray sparseArray52 = sparseArray4;
                                    final ArrayList arrayList162 = arrayList12;
                                    final long j32 = j;
                                    final int i162 = s1;
                                    cn.g3(new Runnable() { // from class: rna
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z14;
                                            int i17;
                                            int[] iArr6 = iArr42;
                                            int i18 = iArr6[0] + 1;
                                            iArr6[0] = i18;
                                            int i19 = iArr52[0];
                                            eqa eqaVar12 = eqa.this;
                                            boolean z15 = z132;
                                            boolean z16 = z11;
                                            if (i18 != i19 || z15 == z16) {
                                                z14 = z16;
                                            } else {
                                                long E02 = fi7.E0(fi7Var42.k);
                                                if (z16) {
                                                    SparseArray sparseArray6 = sparseArray52;
                                                    if (sparseArray6.size() > 1) {
                                                        i17 = sparseArray6.keyAt(0);
                                                        z14 = z16;
                                                        eqaVar12.getMessagesController().Z(arrayList162, null, null, E02, false, z15 ? 1 : 0, false, 0L, null, 0, (z14 || z15) ? false : true, i17);
                                                    }
                                                }
                                                i17 = 0;
                                                z14 = z16;
                                                eqaVar12.getMessagesController().Z(arrayList162, null, null, E02, false, z15 ? 1 : 0, false, 0L, null, 0, (z14 || z15) ? false : true, i17);
                                            }
                                            x57 mediaDataController = eqaVar12.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.y0(message12.dialog_id);
                                            j38 notificationCenter3 = eqaVar12.getNotificationCenter();
                                            int i20 = i152;
                                            Integer valueOf13 = Integer.valueOf(i20);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i21 = i162;
                                            notificationCenter3.k(j38.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z14));
                                            eqaVar12.getNotificationCenter().k(j38.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z14));
                                            eqaVar12.c0(i20);
                                            eqaVar12.h0(i20, z15);
                                        }
                                    });
                                }
                            });
                            i11 = i3 + 1;
                            c = c3;
                            iArr2 = iArr;
                            c2 = c4;
                            arrayList8 = arrayList2;
                        }
                    }
                    z2 = z9;
                    z = false;
                    eqaVar2 = eqaVar8;
                    Utilities.d.b(new zna(eqaVar2, updates, (byte) 1));
                    r1 = z2;
                    eqaVar = eqaVar2;
                } else {
                    tL_error = tL_error3;
                    r1 = z7;
                    tLMethod = tLMethod3;
                    i = 2;
                    el.c0(eqaVar5.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                    eqaVar = eqaVar5;
                }
                if (z) {
                    int i15 = 0;
                    while (i15 < arrayList7.size()) {
                        fi7 fi7Var4 = (fi7) arrayList7.get(i15);
                        TLRPC.Message message11 = fi7Var4.k;
                        eqaVar.getMessagesStorage().Q0(r1, message11);
                        int i16 = i;
                        message11.send_state = i16;
                        if (r1 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            ygb.v(eqaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = ygb.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            ygb.v(eqaVar.currentAccount, false).e0(Arrays.asList(fi7Var4));
                            eqaVar.getMessagesStorage().c2(fi7.E0(message11), message11);
                        }
                        eqaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        eqaVar.c0(message11.id);
                        eqaVar.h0(message11.id, r1);
                        i15++;
                        i = i16;
                    }
                    break;
                }
                break;
            case 1:
                eqa eqaVar11 = (eqa) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                fi7 fi7Var5 = (fi7) this.n;
                boolean z10 = this.e;
                TLMethod tLMethod4 = (TLMethod) this.f;
                if (tL_error4 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject2;
                    ArrayList<TLRPC.Update> arrayList15 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    eqaVar11.getMessagesStorage().n1(arrayList16, false, true, false, 0, false, 0, 0L);
                    qjc qjcVar = eqaVar11.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) qjcVar.e.f(qjc.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        qjcVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new mpa(eqaVar11, updates2, message12, z10, (byte) 0));
                    break;
                } else {
                    el.c0(eqaVar11.currentAccount, tL_error4, null, tLMethod4, new Object[0]);
                    eqaVar11.h0(message12.id, z10);
                    eqaVar11.k0(fi7Var5);
                    break;
                }
            case 2:
                ((dl2) this.b).k0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (TLRPC.User) this.f);
                break;
            case 3:
                x35 x35Var = (x35) this.b;
                t35 t35Var = (t35) this.c;
                boolean z11 = this.e;
                int[] iArr4 = (int[]) this.d;
                t35 t35Var2 = (t35) this.h;
                w35[] w35VarArr = (w35[]) this.n;
                Object[] objArr3 = (Object[]) this.f;
                ArrayList arrayList17 = x35Var.c;
                x35Var.f = false;
                if (t35Var != null && (z11 || iArr4.length > 0)) {
                    if (t35Var2 != null) {
                        x35Var.d = t35Var;
                    }
                    for (int i17 = 0; i17 < w35VarArr.length; i17++) {
                        if (arrayList17.contains(w35VarArr[i17])) {
                            w35 w35Var = w35VarArr[i17];
                            Object obj = objArr3[i17];
                            w35Var.a(t35Var, iArr4);
                        }
                    }
                    for (w35 w35Var2 : (w35[]) arrayList17.toArray(new w35[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= w35VarArr.length) {
                                i18 = -1;
                            } else if (w35VarArr[i18] != w35Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList17.contains(w35Var2)) {
                            w35Var2.a(t35Var, iArr4);
                        }
                    }
                }
                x35Var.e();
                break;
            case 4:
                qe7 qe7Var = (qe7) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.h;
                boolean z12 = this.e;
                TLRPC.User user = (TLRPC.User) this.n;
                TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = (TLMethod_messages_hideChatJoinRequest) this.f;
                int i19 = qe7Var.k;
                ArrayList arrayList18 = qe7Var.e;
                e eVar = qe7Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error5 != null) {
                        el.c0(i19, tL_error5, eVar, tLMethod_messages_hideChatJoinRequest, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject3;
                        if (!tL_updates.chats.isEmpty()) {
                            pq7.v1(i19).i3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i20 = 0;
                        while (true) {
                            if (i20 < arrayList18.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList18.get(i20)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList18.remove(i20);
                                } else {
                                    i20++;
                                }
                            }
                        }
                        je7 je7Var = qe7Var.f;
                        qe7 qe7Var2 = je7Var.c;
                        int i21 = 0;
                        while (true) {
                            arrayList6 = qe7Var2.c;
                            if (i21 < arrayList6.size()) {
                                z4 = z6;
                                qe7 qe7Var3 = qe7Var2;
                                int i22 = i21;
                                if (((TLRPC.TL_chatInviteImporter) arrayList6.get(i21)).user_id == tL_chatInviteImporter.user_id) {
                                    i7 = i22;
                                } else {
                                    i21 = i22 + 1;
                                    qe7Var2 = qe7Var3;
                                    z6 = z4;
                                }
                            } else {
                                z4 = z6;
                                i7 = -1;
                            }
                        }
                        if (i7 >= 0) {
                            arrayList6.remove(i7);
                            je7Var.s((!je7Var.c.B ? 1 : 0) + i7);
                            if (arrayList6.isEmpty()) {
                                z5 = z4;
                                je7Var.s(z5 ? 1 : 0);
                                qe7Var.f(qe7Var.t, false, z5);
                                if (z12) {
                                    i51 i51Var = new i51(eVar.getParentActivity(), eVar.getResourceProvider());
                                    yg0 yg0Var = i51Var.a;
                                    yg0Var.setRoundRadius(cn.M(15.0f));
                                    yg0Var.g(user, new le0(0, user));
                                    String k = uwc.k(user, true);
                                    String a0 = qe7Var.a ? xo6.a0("HasBeenAddedToChannel", null, 2131749003, k) : xo6.a0("HasBeenAddedToGroup", null, 2131749002, k);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                                    int indexOf = a0.indexOf(k);
                                    spannableStringBuilder.setSpan(new etc(cn.o()), indexOf, k.length() + indexOf, 18);
                                    i51Var.b.setText(spannableStringBuilder);
                                    if (arrayList18.isEmpty()) {
                                        w51.g(eVar, i51Var, 2750).j();
                                    } else {
                                        w51.f(qe7Var.h, i51Var, 2750).j();
                                    }
                                }
                                s6 y = eVar.getActionBar().y();
                                if (!TextUtils.isEmpty(qe7Var.t) && qe7Var.l) {
                                    y.i(0).setVisibility(arrayList18.isEmpty() ? 8 : 0);
                                    break;
                                }
                            }
                        }
                        z5 = z4;
                        qe7Var.f(qe7Var.t, false, z5);
                        if (z12) {
                        }
                        s6 y2 = eVar.getActionBar().y();
                        if (!TextUtils.isEmpty(qe7Var.t)) {
                        }
                    }
                }
                break;
            case 5:
                k4b k4bVar = (k4b) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.h;
                fz9 fz9Var = (fz9) this.n;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                boolean z13 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof TLRPC.Updates) {
                    Utilities.d.b(new qxa((Object) k4bVar, inputsimstatus.matched_subscription_id, tLObject4, (Object) str5, (byte) 5));
                    fz9Var.a("ok");
                    break;
                } else {
                    String str6 = tL_error6 != null ? tL_error6.text : null;
                    k4bVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new sta(b2, k4bVar, tL_error6, str5));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z13) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            fz9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            fz9Var.a(str6);
                            break;
                        } else {
                            fz9Var.a("fallback");
                            break;
                        }
                    } else {
                        k4bVar.u(null);
                        Utilities.d.c(new q69(k4bVar, str4, inputsimstatus, fz9Var), 2000L);
                        break;
                    }
                }
            case 6:
                File file = (File) this.b;
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                yx1 yx1Var = (yx1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.n;
                boolean z14 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new a27(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().p1(arrayList19, 0, 11, false, new ynb(), yx1Var);
                PhotoViewer.r0().V(document, z14 ? document : null, false, null);
                p13.e().T = z14 ? tL_messages_stickerSet : null;
                break;
            default:
                ((usc) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (TL_account.passwordInputSettings) this.f);
                break;
        }
    }

    public /* synthetic */ poa(x35 x35Var, t35 t35Var, boolean z, int[] iArr, t35 t35Var2, w35[] w35VarArr, t35 t35Var3, Object[] objArr) {
        this.b = x35Var;
        this.c = t35Var;
        this.e = z;
        this.d = iArr;
        this.h = t35Var2;
        this.n = w35VarArr;
        this.f = objArr;
    }

    public /* synthetic */ poa(qe7 qe7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.b = qe7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = tLMethod_messages_hideChatJoinRequest;
    }

    public /* synthetic */ poa(eqa eqaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = eqaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ poa(eqa eqaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fi7 fi7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = eqaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = fi7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ poa(k4b k4bVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, fz9 fz9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = k4bVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = fz9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ poa(usc uscVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = uscVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public /* synthetic */ poa(File file, ArrayList arrayList, e eVar, yx1 yx1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = yx1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
