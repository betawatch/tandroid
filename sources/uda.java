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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class uda implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ uda(ki2 ki2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = ki2Var;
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
        ifa ifaVar;
        ?? r3;
        String str;
        int i2;
        ifa ifaVar2;
        boolean z2;
        TLRPC.Message message;
        char c;
        vn6 vn6Var;
        int i3;
        final ca7 ca7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        ifa ifaVar3;
        vn6 vn6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String K1;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        vn6 vn6Var3;
        SparseArray sparseArray2;
        vn6 vn6Var4;
        byte b;
        ArrayList arrayList5;
        int i6;
        int i7 = 1;
        switch (this.a) {
            case 0:
                ifa ifaVar4 = (ifa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    vn6 vn6Var5 = new vn6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z5 = z4 ? 1 : 0;
                    int i8 = 0;
                    i = 2;
                    vn6 vn6Var6 = null;
                    boolean z6 = z4;
                    ifa ifaVar5 = ifaVar4;
                    while (i8 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i8);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            vn6Var5.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i8);
                            i8--;
                            z3 = z6;
                            vn6Var2 = vn6Var5;
                            arrayList4 = arrayList8;
                            ifaVar3 = ifaVar5;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            ifa ifaVar6 = ifaVar5;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z3 = z6;
                                Utilities.d.b(new yca(ifaVar6, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i8);
                                i8--;
                                vn6 vn6Var7 = vn6Var5;
                                ifaVar3 = ifaVar6;
                                vn6Var2 = vn6Var7;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z3 = z6;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = x64.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i8);
                                    i8--;
                                    vn6 vn6Var8 = vn6Var5;
                                    ifaVar3 = ifaVar6;
                                    vn6Var2 = vn6Var8;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    vn6 vn6Var9 = vn6Var6;
                                    long S1 = li7.S1(tL_updateNewChannelMessage);
                                    li7 messagesController = ifaVar6.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        vn6Var3 = vn6Var5;
                                        b = 1;
                                        vn6Var4 = vn6Var9;
                                    } else {
                                        vn6 vn6Var10 = vn6Var9 == null ? new vn6() : vn6Var9;
                                        long B0 = ca7.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) vn6Var10.f(B0);
                                        vn6Var3 = vn6Var5;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            vn6Var10.k(B0, sparseArray2);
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
                                            vn6Var4 = vn6Var10;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            vn6Var4 = vn6Var10;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.b(new zca(ifaVar6, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i8);
                                    int i10 = i8 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        ifaVar3 = ifaVar6;
                                        vn6Var2 = vn6Var3;
                                        Utilities.d.b(new ada(ifaVar3, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        ifaVar3 = ifaVar6;
                                        arrayList4 = arrayList8;
                                        vn6Var2 = vn6Var3;
                                    }
                                    i8 = i10;
                                    vn6Var6 = vn6Var4;
                                } else {
                                    vn6 vn6Var11 = vn6Var5;
                                    ifaVar3 = ifaVar6;
                                    vn6Var2 = vn6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    vn6 vn6Var12 = vn6Var6;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        vn6Var6 = vn6Var12;
                                        i5 = 1;
                                        z5 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        z89 f = z89.f(ifaVar3.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            K1 = null;
                                        } else {
                                            i4 = 0;
                                            K1 = ca7.K1(((ca7) arrayList6.get(0)).k);
                                        }
                                        f.j(update, K1, (arrayList6.isEmpty() ? null : Integer.valueOf(ca7.J1(((ca7) arrayList6.get(i4)).k))).intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        vn6Var6 = vn6Var12;
                                        z3 = z3;
                                    } else {
                                        arrayList4 = arrayList11;
                                        vn6Var6 = vn6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z5 = false;
                        }
                        i8 += i5;
                        i7 = i5;
                        ifaVar5 = ifaVar3;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        vn6Var5 = vn6Var2;
                        z6 = z3;
                    }
                    final boolean z7 = z6;
                    int i11 = i7;
                    vn6 vn6Var13 = vn6Var5;
                    ArrayList arrayList12 = arrayList9;
                    ifa ifaVar7 = ifaVar5;
                    vn6 vn6Var14 = vn6Var6;
                    if (!arrayList12.isEmpty()) {
                        ifaVar7.getMessagesStorage().h1(arrayList12, i11);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (vn6Var14 != null) {
                        ifaVar7.getMessagesStorage().c1(null, null, vn6Var14, i11);
                        ru7 notificationCenter = ifaVar7.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i11] = null;
                        objArr[2] = vn6Var14;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i11];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList13 = new ArrayList();
                    int i12 = 0;
                    while (i12 < arrayList6.size()) {
                        ca7 ca7Var2 = (ca7) arrayList6.get(i12);
                        String str2 = (String) arrayList7.get(i12);
                        TLRPC.Message message8 = ca7Var2.k;
                        final int i13 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final ifa ifaVar8 = ifaVar7;
                        Integer num = (Integer) vn6Var13.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray3.get(num.intValue())) == null) {
                            ifaVar2 = ifaVar8;
                            z2 = z7;
                            z = true;
                            Utilities.d.b(new bda(ifaVar2, updates, (byte) 1));
                            r3 = z2;
                            ifaVar = ifaVar2;
                        } else {
                            ca7.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = ca7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                ca7Var = ca7Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                vn6Var = vn6Var13;
                                i3 = i12;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ifaVar8.y0((ca7) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                vn6Var = vn6Var13;
                                i3 = i12;
                                ca7Var = ca7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                ifaVar8.y0(ca7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int p1 = ca7Var.p1();
                            message2.id = message3.id;
                            int i14 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i14;
                            if (i14 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z7) {
                                Integer num2 = (Integer) ifaVar8.getMessagesController().S.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(ifaVar8.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    ifaVar8.getMessagesController().S.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i13));
                            ifaVar8.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            ru7 notificationCenter2 = ifaVar8.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i13);
                            Integer valueOf2 = Integer.valueOf(message2.id);
                            Long valueOf3 = Long.valueOf(message2.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(p1);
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
                            ru7 notificationCenter3 = ifaVar8.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i13);
                            Integer valueOf8 = Integer.valueOf(message2.id);
                            Long valueOf9 = Long.valueOf(message2.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(p1);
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
                            ifaVar8.getMessagesStorage().a.b(new Runnable() { // from class: hea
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
                                    boolean d5 = ca7.d5(message11);
                                    final boolean z9 = z5;
                                    if (d5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z8 = z9;
                                            final ifa ifaVar9 = ifa.this;
                                            zk7 messagesStorage = ifaVar9.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long C1 = ca7.C1(message11.peer_id);
                                            final int i15 = i13;
                                            boolean z10 = z8;
                                            messagesStorage.d2(j2, C1, Integer.valueOf(i15), message11.id, 0, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            ifaVar9.getMessagesStorage().l1(arrayList14, true, false, false, 0, false, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (ca7.f3(message11)) {
                                                long C12 = ca7.C1(message11.peer_id);
                                                ArrayList arrayList16 = new ArrayList(1);
                                                arrayList16.add(Integer.valueOf(message11.id));
                                                ifaVar9.getMessagesStorage().Q0(C12, arrayList16, false, false, z10 ? 1 : 0, (int) ca7.a2(ifaVar9.currentAccount, message11, 0));
                                                ifaVar9.getMessagesStorage().U1(C12, -C12, arrayList16, null);
                                                am.f3(new gda(ifaVar9, C12, arrayList16, (byte) 2));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z11 = z7;
                                            final ca7 ca7Var3 = ca7Var;
                                            final SparseArray sparseArray5 = sparseArray;
                                            final ArrayList arrayList17 = arrayList13;
                                            final long j3 = j;
                                            final int i16 = p1;
                                            am.f3(new Runnable() { // from class: uca
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12;
                                                    int i17;
                                                    int[] iArr6 = iArr4;
                                                    int i18 = iArr6[0] + 1;
                                                    iArr6[0] = i18;
                                                    int i19 = iArr5[0];
                                                    ifa ifaVar10 = ifa.this;
                                                    boolean z13 = z11;
                                                    boolean z14 = z9;
                                                    if (i18 != i19 || z13 == z14) {
                                                        z12 = z14;
                                                    } else {
                                                        long B02 = ca7.B0(ca7Var3.k);
                                                        if (z14) {
                                                            SparseArray sparseArray6 = sparseArray5;
                                                            if (sparseArray6.size() > 1) {
                                                                i17 = sparseArray6.keyAt(0);
                                                                z12 = z14;
                                                                ifaVar10.getMessagesController().Z(arrayList17, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                            }
                                                        }
                                                        i17 = 0;
                                                        z12 = z14;
                                                        ifaVar10.getMessagesController().Z(arrayList17, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                    rx6 mediaDataController = ifaVar10.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.x0(message12.dialog_id);
                                                    ru7 notificationCenter4 = ifaVar10.getNotificationCenter();
                                                    int i20 = i15;
                                                    Integer valueOf13 = Integer.valueOf(i20);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i21 = i16;
                                                    notificationCenter4.k(ru7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    ifaVar10.getNotificationCenter().k(ru7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    ifaVar10.c0(i20);
                                                    ifaVar10.h0(i20, z13);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z8 = r1;
                                    final ifa ifaVar92 = ifa.this;
                                    zk7 messagesStorage2 = ifaVar92.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long C13 = ca7.C1(message11.peer_id);
                                    final int i152 = i13;
                                    boolean z102 = z8;
                                    messagesStorage2.d2(j22, C13, Integer.valueOf(i152), message11.id, 0, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    ifaVar92.getMessagesStorage().l1(arrayList14, true, false, false, 0, false, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (ca7.f3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z112 = z7;
                                    final ca7 ca7Var32 = ca7Var;
                                    final SparseArray sparseArray52 = sparseArray;
                                    final ArrayList arrayList172 = arrayList13;
                                    final long j32 = j;
                                    final int i162 = p1;
                                    am.f3(new Runnable() { // from class: uca
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z12;
                                            int i17;
                                            int[] iArr6 = iArr42;
                                            int i18 = iArr6[0] + 1;
                                            iArr6[0] = i18;
                                            int i19 = iArr52[0];
                                            ifa ifaVar10 = ifa.this;
                                            boolean z13 = z112;
                                            boolean z14 = z9;
                                            if (i18 != i19 || z13 == z14) {
                                                z12 = z14;
                                            } else {
                                                long B02 = ca7.B0(ca7Var32.k);
                                                if (z14) {
                                                    SparseArray sparseArray6 = sparseArray52;
                                                    if (sparseArray6.size() > 1) {
                                                        i17 = sparseArray6.keyAt(0);
                                                        z12 = z14;
                                                        ifaVar10.getMessagesController().Z(arrayList172, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                }
                                                i17 = 0;
                                                z12 = z14;
                                                ifaVar10.getMessagesController().Z(arrayList172, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                            }
                                            rx6 mediaDataController = ifaVar10.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.x0(message12.dialog_id);
                                            ru7 notificationCenter4 = ifaVar10.getNotificationCenter();
                                            int i20 = i152;
                                            Integer valueOf13 = Integer.valueOf(i20);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i21 = i162;
                                            notificationCenter4.k(ru7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                            ifaVar10.getNotificationCenter().k(ru7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                            ifaVar10.c0(i20);
                                            ifaVar10.h0(i20, z13);
                                        }
                                    });
                                }
                            });
                            i12 = i3 + 1;
                            ifaVar7 = ifaVar8;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            vn6Var13 = vn6Var;
                            arrayList7 = arrayList;
                        }
                    }
                    ifaVar2 = ifaVar7;
                    z2 = z7;
                    z = false;
                    Utilities.d.b(new bda(ifaVar2, updates, (byte) 1));
                    r3 = z2;
                    ifaVar = ifaVar2;
                } else {
                    i = 2;
                    ck.c0(ifaVar4.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z4;
                    ifaVar = ifaVar4;
                }
                if (z) {
                    int i15 = 0;
                    while (i15 < arrayList6.size()) {
                        ca7 ca7Var3 = (ca7) arrayList6.get(i15);
                        TLRPC.Message message11 = ca7Var3.k;
                        ifaVar.getMessagesStorage().O0(r3, message11);
                        int i16 = i;
                        message11.send_state = i16;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            o5b.v(ifaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = o5b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            o5b.v(ifaVar.currentAccount, false).e0(Arrays.asList(ca7Var3));
                            ifaVar.getMessagesStorage().a2(ca7.B0(message11), message11);
                        }
                        ifaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        ifaVar.c0(message11.id);
                        ifaVar.h0(message11.id, r3);
                        i15++;
                        i = i16;
                    }
                    break;
                }
                break;
            case 1:
                ifa ifaVar9 = (ifa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                ca7 ca7Var4 = (ca7) this.n;
                boolean z8 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    ifaVar9.getMessagesStorage().l1(arrayList17, false, true, false, 0, false, 0, 0L);
                    z6c z6cVar = ifaVar9.getMessagesController().j4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) z6cVar.e.f(z6c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        z6cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new vca(ifaVar9, updates2, message12, z8, (byte) 0));
                    break;
                } else {
                    ck.c0(ifaVar9.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                    ifaVar9.h0(message12.id, z8);
                    ifaVar9.k0(ca7Var4);
                    break;
                }
            case 2:
                ((ki2) this.b).e0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                break;
            case 3:
                zx4 zx4Var = (zx4) this.b;
                vx4 vx4Var = (vx4) this.c;
                boolean z9 = this.e;
                int[] iArr4 = (int[]) this.d;
                vx4 vx4Var2 = (vx4) this.f;
                yx4[] yx4VarArr = (yx4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = zx4Var.c;
                zx4Var.f = false;
                if (vx4Var != null && (z9 || iArr4.length > 0)) {
                    if (vx4Var2 != null) {
                        zx4Var.d = vx4Var;
                    }
                    for (int i17 = 0; i17 < yx4VarArr.length; i17++) {
                        if (arrayList18.contains(yx4VarArr[i17])) {
                            yx4 yx4Var = yx4VarArr[i17];
                            Object obj = objArr4[i17];
                            yx4Var.a(vx4Var, iArr4);
                        }
                    }
                    for (yx4 yx4Var2 : (yx4[]) arrayList18.toArray(new yx4[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= yx4VarArr.length) {
                                i18 = -1;
                            } else if (yx4VarArr[i18] != yx4Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList18.contains(yx4Var2)) {
                            yx4Var2.a(vx4Var, iArr4);
                        }
                    }
                }
                zx4Var.e();
                break;
            case 4:
                l67 l67Var = (l67) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z10 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i19 = l67Var.k;
                ArrayList arrayList19 = l67Var.e;
                e eVar = l67Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        ck.c0(i19, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            li7.s1(i19).e3(0, tL_updates.chats.get(0).id, true);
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
                        e67 e67Var = l67Var.f;
                        l67 l67Var2 = e67Var.c;
                        int i21 = 0;
                        while (true) {
                            arrayList5 = l67Var2.c;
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
                            e67Var.r((!e67Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                e67Var.r(1);
                            }
                        }
                        l67Var.f(l67Var.t, false, true);
                        if (z10) {
                            q31 q31Var = new q31(eVar.getParentActivity(), eVar.getResourceProvider());
                            lf0 lf0Var = q31Var.a;
                            lf0Var.setRoundRadius(am.M(15.0f));
                            lf0Var.g(user, new zc0(0, user));
                            String k = rjc.k(user, true);
                            String a0 = l67Var.a ? jh6.a0("HasBeenAddedToChannel", null, 2131749094, k) : jh6.a0("HasBeenAddedToGroup", null, 2131749093, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new dgc(am.o()), indexOf, k.length() + indexOf, 18);
                            q31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                e41.g(eVar, q31Var, 2750).j();
                            } else {
                                e41.f(l67Var.h, q31Var, 2750).j();
                            }
                        }
                        s6 x = eVar.getActionBar().x();
                        if (TextUtils.isEmpty(l67Var.t) && l67Var.l) {
                            x.i(0).setVisibility(arrayList19.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                File file = (File) this.b;
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                hw1 hw1Var = (hw1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                boolean z11 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new vt6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new qcb(), hw1Var);
                PhotoViewer.r0().V(document, z11 ? document : null, false, null);
                vy2.e().T = z11 ? tL_messages_stickerSet : null;
                break;
            default:
                ((tfc) this.b).u0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                break;
        }
    }

    public /* synthetic */ uda(zx4 zx4Var, vx4 vx4Var, boolean z, int[] iArr, vx4 vx4Var2, yx4[] yx4VarArr, vx4 vx4Var3, Object[] objArr) {
        this.b = zx4Var;
        this.c = vx4Var;
        this.e = z;
        this.d = iArr;
        this.f = vx4Var2;
        this.h = yx4VarArr;
        this.n = objArr;
    }

    public /* synthetic */ uda(l67 l67Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = l67Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ uda(ifa ifaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = ifaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public /* synthetic */ uda(ifa ifaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, ca7 ca7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ifaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = ca7Var;
        this.e = z;
        this.f = tLObject2;
    }

    public /* synthetic */ uda(tfc tfcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = tfcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public /* synthetic */ uda(File file, ArrayList arrayList, e eVar, hw1 hw1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = hw1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
