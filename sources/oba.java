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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class oba implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ oba(bi2 bi2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = bi2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = iArr;
        this.h = arrayList;
        this.e = z;
        this.n = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v62 */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        boolean z;
        dda ddaVar;
        ?? r3;
        String str;
        int i2;
        dda ddaVar2;
        boolean z2;
        TLRPC.Message message;
        char c;
        am6 am6Var;
        int i3;
        final t87 t87Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        dda ddaVar3;
        am6 am6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String J1;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        am6 am6Var3;
        SparseArray sparseArray2;
        am6 am6Var4;
        byte b;
        ArrayList arrayList5;
        int i6;
        int i7 = 1;
        switch (this.a) {
            case 0:
                dda ddaVar4 = (dda) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    am6 am6Var5 = new am6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z5 = z4 ? 1 : 0;
                    int i8 = 0;
                    i = 2;
                    am6 am6Var6 = null;
                    boolean z6 = z4;
                    dda ddaVar5 = ddaVar4;
                    while (i8 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i8);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            am6Var5.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i8);
                            i8--;
                            z3 = z6;
                            am6Var2 = am6Var5;
                            arrayList4 = arrayList8;
                            ddaVar3 = ddaVar5;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            dda ddaVar6 = ddaVar5;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z3 = z6;
                                Utilities.d.c(new saa(ddaVar6, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i8);
                                i8--;
                                am6 am6Var7 = am6Var5;
                                ddaVar3 = ddaVar6;
                                am6Var2 = am6Var7;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z3 = z6;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = q64.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i8);
                                    i8--;
                                    am6 am6Var8 = am6Var5;
                                    ddaVar3 = ddaVar6;
                                    am6Var2 = am6Var8;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    am6 am6Var9 = am6Var6;
                                    long S1 = zg7.S1(tL_updateNewChannelMessage);
                                    zg7 messagesController = ddaVar6.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        am6Var3 = am6Var5;
                                        b = 1;
                                        am6Var4 = am6Var9;
                                    } else {
                                        am6 am6Var10 = am6Var9 == null ? new am6() : am6Var9;
                                        long B0 = t87.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) am6Var10.f(B0);
                                        am6Var3 = am6Var5;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            am6Var10.k(B0, sparseArray2);
                                        } else {
                                            sparseArray2 = sparseArray4;
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                        int i9 = messageReplyHeader2.reply_to_top_id;
                                        if (i9 == 0) {
                                            i9 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray2.get(i9);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray2.put(i9, messageReplies);
                                        }
                                        TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                        if (peer != null) {
                                            am6Var4 = am6Var10;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            am6Var4 = am6Var10;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.c(new taa(ddaVar6, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i8);
                                    int i10 = i8 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        ddaVar3 = ddaVar6;
                                        am6Var2 = am6Var3;
                                        Utilities.d.c(new uaa(ddaVar3, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        ddaVar3 = ddaVar6;
                                        arrayList4 = arrayList8;
                                        am6Var2 = am6Var3;
                                    }
                                    i8 = i10;
                                    am6Var6 = am6Var4;
                                } else {
                                    am6 am6Var11 = am6Var5;
                                    ddaVar3 = ddaVar6;
                                    am6Var2 = am6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    am6 am6Var12 = am6Var6;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        am6Var6 = am6Var12;
                                        i5 = 1;
                                        z5 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        l69 f = l69.f(ddaVar3.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            J1 = null;
                                        } else {
                                            i4 = 0;
                                            J1 = t87.J1(((t87) arrayList6.get(0)).k);
                                        }
                                        f.j(update, J1, (arrayList6.isEmpty() ? null : Integer.valueOf(t87.I1(((t87) arrayList6.get(i4)).k))).intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        am6Var6 = am6Var12;
                                        z3 = z3;
                                    } else {
                                        arrayList4 = arrayList11;
                                        am6Var6 = am6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z5 = false;
                        }
                        i8 += i5;
                        i7 = i5;
                        ddaVar5 = ddaVar3;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        am6Var5 = am6Var2;
                        z6 = z3;
                    }
                    final boolean z7 = z6;
                    int i11 = i7;
                    am6 am6Var13 = am6Var5;
                    ArrayList arrayList12 = arrayList9;
                    dda ddaVar7 = ddaVar5;
                    am6 am6Var14 = am6Var6;
                    if (!arrayList12.isEmpty()) {
                        ddaVar7.getMessagesStorage().g1(arrayList12, i11);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (am6Var14 != null) {
                        ddaVar7.getMessagesStorage().b1(null, null, am6Var14, i11);
                        es7 notificationCenter = ddaVar7.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i11] = null;
                        objArr[2] = am6Var14;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(78, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i11];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList13 = new ArrayList();
                    int i12 = 0;
                    while (i12 < arrayList6.size()) {
                        t87 t87Var2 = (t87) arrayList6.get(i12);
                        String str2 = (String) arrayList7.get(i12);
                        TLRPC.Message message8 = t87Var2.k;
                        final int i13 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final dda ddaVar8 = ddaVar7;
                        Integer num = (Integer) am6Var13.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray3.get(num.intValue())) == null) {
                            ddaVar2 = ddaVar8;
                            z2 = z7;
                            z = true;
                            Utilities.d.c(new vaa(ddaVar2, updates, (byte) 1));
                            r3 = z2;
                            ddaVar = ddaVar2;
                        } else {
                            t87.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = t87Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                t87Var = t87Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                am6Var = am6Var13;
                                i3 = i12;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ddaVar8.y0((t87) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                am6Var = am6Var13;
                                i3 = i12;
                                t87Var = t87Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ddaVar8.y0(t87Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int o1 = t87Var.o1();
                            message2.id = message3.id;
                            int i14 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i14;
                            if (i14 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z7) {
                                Integer num2 = (Integer) ddaVar8.getMessagesController().Q.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(ddaVar8.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    ddaVar8.getMessagesController().Q.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i13));
                            ddaVar8.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            es7 notificationCenter2 = ddaVar8.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i13);
                            Integer valueOf2 = Integer.valueOf(message2.id);
                            Long valueOf3 = Long.valueOf(message2.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(o1);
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
                            es7 notificationCenter3 = ddaVar8.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i13);
                            Integer valueOf8 = Integer.valueOf(message2.id);
                            Long valueOf9 = Long.valueOf(message2.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(o1);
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
                            final TLRPC.Message message10 = message2;
                            arrayList13 = arrayList2;
                            ddaVar8.getMessagesStorage().a.c(new Runnable() { // from class: bca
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
                                    boolean z8;
                                    final TLRPC.Message message11 = message10;
                                    boolean c5 = t87.c5(message11);
                                    final boolean z9 = z5;
                                    if (c5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z8 = z9;
                                            final dda ddaVar9 = dda.this;
                                            pj7 messagesStorage = ddaVar9.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long B1 = t87.B1(message11.peer_id);
                                            final int i15 = i13;
                                            boolean z10 = z8;
                                            messagesStorage.c2(j2, B1, Integer.valueOf(i15), message11.id, 0, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            ddaVar9.getMessagesStorage().k1(arrayList14, true, false, false, 0, false, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (t87.e3(message11)) {
                                                long B12 = t87.B1(message11.peer_id);
                                                ArrayList arrayList16 = new ArrayList(1);
                                                arrayList16.add(Integer.valueOf(message11.id));
                                                ddaVar9.getMessagesStorage().P0(B12, arrayList16, false, false, z10 ? 1 : 0, (int) t87.Z1(ddaVar9.currentAccount, message11, 0));
                                                ddaVar9.getMessagesStorage().T1(B12, -B12, arrayList16, null);
                                                ol.d3(new aba(ddaVar9, B12, arrayList16, (byte) 2));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z11 = z7;
                                            final t87 t87Var3 = t87Var;
                                            final SparseArray sparseArray5 = sparseArray;
                                            final ArrayList arrayList17 = arrayList13;
                                            final long j3 = j;
                                            final int i16 = o1;
                                            ol.d3(new Runnable() { // from class: oaa
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12;
                                                    int i17;
                                                    int[] iArr6 = iArr4;
                                                    int i18 = iArr6[0] + 1;
                                                    iArr6[0] = i18;
                                                    int i19 = iArr5[0];
                                                    dda ddaVar10 = dda.this;
                                                    boolean z13 = z11;
                                                    boolean z14 = z9;
                                                    if (i18 != i19 || z13 == z14) {
                                                        z12 = z14;
                                                    } else {
                                                        long B02 = t87.B0(t87Var3.k);
                                                        if (z14) {
                                                            SparseArray sparseArray6 = sparseArray5;
                                                            if (sparseArray6.size() > 1) {
                                                                i17 = sparseArray6.keyAt(0);
                                                                z12 = z14;
                                                                ddaVar10.getMessagesController().Z(arrayList17, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                            }
                                                        }
                                                        i17 = 0;
                                                        z12 = z14;
                                                        ddaVar10.getMessagesController().Z(arrayList17, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                    hw6 mediaDataController = ddaVar10.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.x0(message12.dialog_id);
                                                    es7 notificationCenter4 = ddaVar10.getNotificationCenter();
                                                    int i20 = i15;
                                                    Integer valueOf13 = Integer.valueOf(i20);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i21 = i16;
                                                    notificationCenter4.k(es7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    ddaVar10.getNotificationCenter().k(es7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    ddaVar10.c0(i20);
                                                    ddaVar10.h0(i20, z13);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z8 = r1;
                                    final dda ddaVar92 = dda.this;
                                    pj7 messagesStorage2 = ddaVar92.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long B13 = t87.B1(message11.peer_id);
                                    final int i152 = i13;
                                    boolean z102 = z8;
                                    messagesStorage2.c2(j22, B13, Integer.valueOf(i152), message11.id, 0, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    ddaVar92.getMessagesStorage().k1(arrayList14, true, false, false, 0, false, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (t87.e3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z112 = z7;
                                    final t87 t87Var32 = t87Var;
                                    final SparseArray sparseArray52 = sparseArray;
                                    final ArrayList arrayList172 = arrayList13;
                                    final long j32 = j;
                                    final int i162 = o1;
                                    ol.d3(new Runnable() { // from class: oaa
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z12;
                                            int i17;
                                            int[] iArr6 = iArr42;
                                            int i18 = iArr6[0] + 1;
                                            iArr6[0] = i18;
                                            int i19 = iArr52[0];
                                            dda ddaVar10 = dda.this;
                                            boolean z13 = z112;
                                            boolean z14 = z9;
                                            if (i18 != i19 || z13 == z14) {
                                                z12 = z14;
                                            } else {
                                                long B02 = t87.B0(t87Var32.k);
                                                if (z14) {
                                                    SparseArray sparseArray6 = sparseArray52;
                                                    if (sparseArray6.size() > 1) {
                                                        i17 = sparseArray6.keyAt(0);
                                                        z12 = z14;
                                                        ddaVar10.getMessagesController().Z(arrayList172, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                }
                                                i17 = 0;
                                                z12 = z14;
                                                ddaVar10.getMessagesController().Z(arrayList172, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                            }
                                            hw6 mediaDataController = ddaVar10.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.x0(message12.dialog_id);
                                            es7 notificationCenter4 = ddaVar10.getNotificationCenter();
                                            int i20 = i152;
                                            Integer valueOf13 = Integer.valueOf(i20);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i21 = i162;
                                            notificationCenter4.k(es7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                            ddaVar10.getNotificationCenter().k(es7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                            ddaVar10.c0(i20);
                                            ddaVar10.h0(i20, z13);
                                        }
                                    });
                                }
                            });
                            i12 = i3 + 1;
                            ddaVar7 = ddaVar8;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            am6Var13 = am6Var;
                            arrayList7 = arrayList;
                        }
                    }
                    ddaVar2 = ddaVar7;
                    z2 = z7;
                    z = false;
                    Utilities.d.c(new vaa(ddaVar2, updates, (byte) 1));
                    r3 = z2;
                    ddaVar = ddaVar2;
                } else {
                    i = 2;
                    qj.c0(ddaVar4.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z4;
                    ddaVar = ddaVar4;
                }
                if (z) {
                    int i15 = 0;
                    while (i15 < arrayList6.size()) {
                        t87 t87Var3 = (t87) arrayList6.get(i15);
                        TLRPC.Message message11 = t87Var3.k;
                        ddaVar.getMessagesStorage().N0(r3, message11);
                        int i16 = i;
                        message11.send_state = i16;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            c3b.v(ddaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = c3b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            c3b.v(ddaVar.currentAccount, false).e0(Arrays.asList(t87Var3));
                            ddaVar.getMessagesStorage().Z1(t87.B0(message11), message11);
                        }
                        ddaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        ddaVar.c0(message11.id);
                        ddaVar.h0(message11.id, r3);
                        i15++;
                        i = i16;
                    }
                    break;
                }
                break;
            case 1:
                dda ddaVar9 = (dda) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                t87 t87Var4 = (t87) this.n;
                boolean z8 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    ddaVar9.getMessagesStorage().k1(arrayList17, false, true, false, 0, false, 0, 0L);
                    q4c q4cVar = ddaVar9.getMessagesController().h4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) q4cVar.e.f(q4c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        q4cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.c(new paa(ddaVar9, updates2, message12, z8, (byte) 0));
                    break;
                } else {
                    qj.c0(ddaVar9.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                    ddaVar9.h0(message12.id, z8);
                    ddaVar9.k0(t87Var4);
                    break;
                }
            case 2:
                ((bi2) this.b).d0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                break;
            case 3:
                ix4 ix4Var = (ix4) this.b;
                ex4 ex4Var = (ex4) this.c;
                boolean z9 = this.e;
                int[] iArr4 = (int[]) this.d;
                ex4 ex4Var2 = (ex4) this.f;
                hx4[] hx4VarArr = (hx4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = ix4Var.c;
                ix4Var.f = false;
                if (ex4Var != null && (z9 || iArr4.length > 0)) {
                    if (ex4Var2 != null) {
                        ix4Var.d = ex4Var;
                    }
                    for (int i17 = 0; i17 < hx4VarArr.length; i17++) {
                        if (arrayList18.contains(hx4VarArr[i17])) {
                            hx4 hx4Var = hx4VarArr[i17];
                            Object obj = objArr4[i17];
                            hx4Var.a(ex4Var, iArr4);
                        }
                    }
                    for (hx4 hx4Var2 : (hx4[]) arrayList18.toArray(new hx4[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= hx4VarArr.length) {
                                i18 = -1;
                            } else if (hx4VarArr[i18] != hx4Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList18.contains(hx4Var2)) {
                            hx4Var2.a(ex4Var, iArr4);
                        }
                    }
                }
                ix4Var.e();
                break;
            case 4:
                c57 c57Var = (c57) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z10 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i19 = c57Var.k;
                ArrayList arrayList19 = c57Var.e;
                e eVar = c57Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        qj.c0(i19, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            zg7.s1(i19).d3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i20 = 0;
                        while (true) {
                            if (i20 < arrayList19.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList19.get(i20)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList19.remove(i20);
                                } else {
                                    i20++;
                                }
                            }
                        }
                        v47 v47Var = c57Var.f;
                        c57 c57Var2 = v47Var.c;
                        int i21 = 0;
                        while (true) {
                            arrayList5 = c57Var2.c;
                            if (i21 >= arrayList5.size()) {
                                i6 = -1;
                            } else if (((TLRPC.TL_chatInviteImporter) arrayList5.get(i21)).user_id == tL_chatInviteImporter.user_id) {
                                i6 = i21;
                            } else {
                                i21++;
                            }
                        }
                        if (i6 >= 0) {
                            arrayList5.remove(i6);
                            v47Var.s((!v47Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                v47Var.s(1);
                            }
                        }
                        c57Var.f(c57Var.t, false, true);
                        if (z10) {
                            f31 f31Var = new f31(eVar.getParentActivity(), eVar.getResourceProvider());
                            af0 af0Var = f31Var.a;
                            af0Var.setRoundRadius(ol.M(15.0f));
                            af0Var.g(user, new oc0(0, user));
                            String k = mhc.k(user, true);
                            String a0 = c57Var.a ? pf6.a0("HasBeenAddedToChannel", null, 2131749110, k) : pf6.a0("HasBeenAddedToGroup", null, 2131749109, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new zdc(ol.o()), indexOf, k.length() + indexOf, 18);
                            f31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                t31.g(eVar, f31Var, 2750).j();
                            } else {
                                t31.f(c57Var.h, f31Var, 2750).j();
                            }
                        }
                        r6 w = eVar.getActionBar().w();
                        if (TextUtils.isEmpty(c57Var.t) && c57Var.l) {
                            w.j(0).setVisibility(arrayList19.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                File file = (File) this.b;
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                bw1 bw1Var = (bw1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                boolean z11 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new ls6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new dab(), bw1Var);
                PhotoViewer.r0().V(document, z11 ? document : null, false, null);
                oy2.e().T = z11 ? tL_messages_stickerSet : null;
                break;
            default:
                ((pdc) this.b).z0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                break;
        }
    }

    public /* synthetic */ oba(ix4 ix4Var, ex4 ex4Var, boolean z, int[] iArr, ex4 ex4Var2, hx4[] hx4VarArr, ex4 ex4Var3, Object[] objArr) {
        this.b = ix4Var;
        this.c = ex4Var;
        this.e = z;
        this.d = iArr;
        this.f = ex4Var2;
        this.h = hx4VarArr;
        this.n = objArr;
    }

    public /* synthetic */ oba(c57 c57Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = c57Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ oba(dda ddaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = ddaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public /* synthetic */ oba(dda ddaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, t87 t87Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ddaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = t87Var;
        this.e = z;
        this.f = tLObject2;
    }

    public /* synthetic */ oba(pdc pdcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = pdcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public /* synthetic */ oba(File file, ArrayList arrayList, e eVar, bw1 bw1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = bw1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
