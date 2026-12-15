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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ffa implements Runnable {
    public final /* synthetic */ byte a = 5;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ ffa(wi2 wi2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = wi2Var;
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
        tga tgaVar;
        ?? r3;
        String str;
        int i2;
        tga tgaVar2;
        boolean z2;
        TLRPC.Message message;
        char c;
        wo6 wo6Var;
        int i3;
        final db7 db7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        tga tgaVar3;
        wo6 wo6Var2;
        ArrayList arrayList3;
        ArrayList<TLRPC.Update> arrayList4;
        int i4;
        String K1;
        int i5;
        TLRPC.MessageReplyHeader messageReplyHeader;
        wo6 wo6Var3;
        SparseArray sparseArray2;
        wo6 wo6Var4;
        byte b;
        ArrayList arrayList5;
        int i6;
        int i7 = 1;
        switch (this.a) {
            case 0:
                tga tgaVar4 = (tga) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLObject tLObject2 = (TLObject) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray3 = new SparseArray();
                    wo6 wo6Var5 = new wo6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList8 = updates.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z5 = z4 ? 1 : 0;
                    int i8 = 0;
                    i = 2;
                    wo6 wo6Var6 = null;
                    boolean z6 = z4;
                    tga tgaVar5 = tgaVar4;
                    while (i8 < arrayList8.size()) {
                        TLRPC.Update update = arrayList8.get(i8);
                        if (update instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) update;
                            wo6Var5.k(tL_updateMessageID.random_id, Integer.valueOf(tL_updateMessageID.id));
                            arrayList8.remove(i8);
                            i8--;
                            z3 = z6;
                            wo6Var2 = wo6Var5;
                            arrayList4 = arrayList8;
                            tgaVar3 = tgaVar5;
                            i5 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            tga tgaVar6 = tgaVar5;
                            if (update instanceof TL_update.TL_updateNewMessage) {
                                TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update;
                                TLRPC.Message message4 = tL_updateNewMessage.message;
                                sparseArray3.put(message4.id, message4);
                                z3 = z6;
                                Utilities.d.b(new iea(tgaVar6, tL_updateNewMessage, (byte) 1));
                                arrayList8.remove(i8);
                                i8--;
                                wo6 wo6Var7 = wo6Var5;
                                tgaVar3 = tgaVar6;
                                wo6Var2 = wo6Var7;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z3 = z6;
                                if (update instanceof TL_update.TL_updateNewEphemeralMessage) {
                                    TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update;
                                    TLRPC.TL_message b2 = o74.b(tL_updateNewEphemeralMessage.message);
                                    sparseArray3.put(b2.id, b2);
                                    arrayList9.add(tL_updateNewEphemeralMessage.message);
                                    arrayList8.remove(i8);
                                    i8--;
                                    wo6 wo6Var8 = wo6Var5;
                                    tgaVar3 = tgaVar6;
                                    wo6Var2 = wo6Var8;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update;
                                    ArrayList arrayList10 = arrayList9;
                                    wo6 wo6Var9 = wo6Var6;
                                    long S1 = oj7.S1(tL_updateNewChannelMessage);
                                    oj7 messagesController = tgaVar6.getMessagesController();
                                    arrayList3 = arrayList10;
                                    TLRPC.Chat M0 = messagesController.M0(Long.valueOf(S1));
                                    if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        wo6Var3 = wo6Var5;
                                        b = 1;
                                        wo6Var4 = wo6Var9;
                                    } else {
                                        wo6 wo6Var10 = wo6Var9 == null ? new wo6() : wo6Var9;
                                        long B0 = db7.B0(tL_updateNewChannelMessage.message);
                                        SparseArray sparseArray4 = (SparseArray) wo6Var10.f(B0);
                                        wo6Var3 = wo6Var5;
                                        if (sparseArray4 == null) {
                                            sparseArray2 = new SparseArray();
                                            wo6Var10.k(B0, sparseArray2);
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
                                            wo6Var4 = wo6Var10;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            wo6Var4 = wo6Var10;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    TLRPC.Message message5 = tL_updateNewChannelMessage.message;
                                    sparseArray3.put(message5.id, message5);
                                    Utilities.d.b(new jea(tgaVar6, tL_updateNewChannelMessage, b));
                                    arrayList8.remove(i8);
                                    int i10 = i8 - 1;
                                    if (tL_updateNewChannelMessage.message.pinned) {
                                        arrayList4 = arrayList8;
                                        tgaVar3 = tgaVar6;
                                        wo6Var2 = wo6Var3;
                                        Utilities.d.b(new kea(tgaVar3, tL_updateNewChannelMessage, S1, (byte) 1));
                                    } else {
                                        tgaVar3 = tgaVar6;
                                        arrayList4 = arrayList8;
                                        wo6Var2 = wo6Var3;
                                    }
                                    i8 = i10;
                                    wo6Var6 = wo6Var4;
                                } else {
                                    wo6 wo6Var11 = wo6Var5;
                                    tgaVar3 = tgaVar6;
                                    wo6Var2 = wo6Var11;
                                    ArrayList<TLRPC.Update> arrayList11 = arrayList8;
                                    arrayList3 = arrayList9;
                                    wo6 wo6Var12 = wo6Var6;
                                    if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                                        TLRPC.Message message6 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                                        sparseArray3.put(message6.id, message6);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        wo6Var6 = wo6Var12;
                                        i5 = 1;
                                        z5 = true;
                                    } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                                        ga9 f = ga9.f(tgaVar3.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            i4 = 0;
                                            K1 = null;
                                        } else {
                                            i4 = 0;
                                            K1 = db7.K1(((db7) arrayList6.get(0)).k);
                                        }
                                        f.j(update, K1, (arrayList6.isEmpty() ? null : Integer.valueOf(db7.J1(((db7) arrayList6.get(i4)).k))).intValue());
                                        TLRPC.Message message7 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                                        sparseArray3.put(message7.id, message7);
                                        arrayList11.remove(i8);
                                        i8--;
                                        arrayList4 = arrayList11;
                                        wo6Var6 = wo6Var12;
                                        z3 = z3;
                                    } else {
                                        arrayList4 = arrayList11;
                                        wo6Var6 = wo6Var12;
                                    }
                                }
                                i5 = 1;
                            }
                            i5 = 1;
                            z5 = false;
                        }
                        i8 += i5;
                        i7 = i5;
                        tgaVar5 = tgaVar3;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        wo6Var5 = wo6Var2;
                        z6 = z3;
                    }
                    final boolean z7 = z6;
                    int i11 = i7;
                    wo6 wo6Var13 = wo6Var5;
                    ArrayList arrayList12 = arrayList9;
                    tga tgaVar7 = tgaVar5;
                    wo6 wo6Var14 = wo6Var6;
                    if (!arrayList12.isEmpty()) {
                        tgaVar7.getMessagesStorage().j1(arrayList12, i11);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (wo6Var14 != null) {
                        tgaVar7.getMessagesStorage().e1(null, null, wo6Var14, i11);
                        uv7 notificationCenter = tgaVar7.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i11] = null;
                        objArr[2] = wo6Var14;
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
                        db7 db7Var2 = (db7) arrayList6.get(i12);
                        String str2 = (String) arrayList7.get(i12);
                        TLRPC.Message message8 = db7Var2.k;
                        final int i13 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList14 = new ArrayList();
                        final int[] iArr3 = iArr;
                        final tga tgaVar8 = tgaVar7;
                        Integer num = (Integer) wo6Var13.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray3.get(num.intValue())) == null) {
                            tgaVar2 = tgaVar8;
                            z2 = z7;
                            z = true;
                            Utilities.d.b(new lea(tgaVar2, updates, (byte) 1));
                            r3 = z2;
                            tgaVar = tgaVar2;
                        } else {
                            db7.B0(message);
                            arrayList14.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = db7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLObject2 instanceof TLRPC.TL_messages_sendMedia) {
                                db7Var = db7Var2;
                                ArrayList arrayList15 = arrayList7;
                                sparseArray = sparseArray3;
                                wo6Var = wo6Var13;
                                i3 = i12;
                                message2 = message8;
                                arrayList2 = arrayList13;
                                message3 = message;
                                tgaVar8.y0((db7) arrayList6.get(0), message3, message.id, arrayList15, false, -1, message.params);
                                arrayList = arrayList15;
                            } else {
                                wo6Var = wo6Var13;
                                i3 = i12;
                                db7Var = db7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray3;
                                arrayList2 = arrayList13;
                                message3 = message;
                                tgaVar8.y0(db7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int p1 = db7Var.p1();
                            message2.id = message3.id;
                            int i14 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i14;
                            if (i14 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z7) {
                                Integer num2 = (Integer) tgaVar8.getMessagesController().S.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(tgaVar8.getMessagesStorage().U(message3.dialog_id, message3.out));
                                    tgaVar8.getMessagesController().S.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i13));
                            tgaVar8.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            uv7 notificationCenter2 = tgaVar8.getNotificationCenter();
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
                            uv7 notificationCenter3 = tgaVar8.getNotificationCenter();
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
                            tgaVar8.getMessagesStorage().a.b(new Runnable() { // from class: sfa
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
                                    boolean f5 = db7.f5(message11);
                                    final boolean z9 = z5;
                                    if (f5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z8 = z9;
                                            final tga tgaVar9 = tga.this;
                                            cm7 messagesStorage = tgaVar9.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long C1 = db7.C1(message11.peer_id);
                                            final int i15 = i13;
                                            boolean z10 = z8;
                                            messagesStorage.f2(j2, C1, Integer.valueOf(i15), message11.id, 0, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            tgaVar9.getMessagesStorage().n1(arrayList14, true, false, false, 0, false, z10 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (db7.g3(message11)) {
                                                long C12 = db7.C1(message11.peer_id);
                                                ArrayList arrayList16 = new ArrayList(1);
                                                arrayList16.add(Integer.valueOf(message11.id));
                                                tgaVar9.getMessagesStorage().S0(C12, arrayList16, false, false, z10 ? 1 : 0, (int) db7.a2(tgaVar9.currentAccount, message11, 0));
                                                tgaVar9.getMessagesStorage().W1(C12, -C12, arrayList16, null);
                                                bm.f3(new qea(tgaVar9, C12, arrayList16, (byte) 2));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z11 = z7;
                                            final db7 db7Var3 = db7Var;
                                            final SparseArray sparseArray5 = sparseArray;
                                            final ArrayList arrayList17 = arrayList13;
                                            final long j3 = j;
                                            final int i16 = p1;
                                            bm.f3(new Runnable() { // from class: eea
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z12;
                                                    int i17;
                                                    int[] iArr6 = iArr4;
                                                    int i18 = iArr6[0] + 1;
                                                    iArr6[0] = i18;
                                                    int i19 = iArr5[0];
                                                    tga tgaVar10 = tga.this;
                                                    boolean z13 = z11;
                                                    boolean z14 = z9;
                                                    if (i18 != i19 || z13 == z14) {
                                                        z12 = z14;
                                                    } else {
                                                        long B02 = db7.B0(db7Var3.k);
                                                        if (z14) {
                                                            SparseArray sparseArray6 = sparseArray5;
                                                            if (sparseArray6.size() > 1) {
                                                                i17 = sparseArray6.keyAt(0);
                                                                z12 = z14;
                                                                tgaVar10.getMessagesController().Z(arrayList17, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                            }
                                                        }
                                                        i17 = 0;
                                                        z12 = z14;
                                                        tgaVar10.getMessagesController().Z(arrayList17, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                    sy6 mediaDataController = tgaVar10.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.x0(message12.dialog_id);
                                                    uv7 notificationCenter4 = tgaVar10.getNotificationCenter();
                                                    int i20 = i15;
                                                    Integer valueOf13 = Integer.valueOf(i20);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i21 = i16;
                                                    notificationCenter4.k(uv7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    tgaVar10.getNotificationCenter().k(uv7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                                    tgaVar10.c0(i20);
                                                    tgaVar10.h0(i20, z13);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z8 = r1;
                                    final tga tgaVar92 = tga.this;
                                    cm7 messagesStorage2 = tgaVar92.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long C13 = db7.C1(message11.peer_id);
                                    final int i152 = i13;
                                    boolean z102 = z8;
                                    messagesStorage2.f2(j22, C13, Integer.valueOf(i152), message11.id, 0, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    tgaVar92.getMessagesStorage().n1(arrayList14, true, false, false, 0, false, z102 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (db7.g3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z112 = z7;
                                    final db7 db7Var32 = db7Var;
                                    final SparseArray sparseArray52 = sparseArray;
                                    final ArrayList arrayList172 = arrayList13;
                                    final long j32 = j;
                                    final int i162 = p1;
                                    bm.f3(new Runnable() { // from class: eea
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z12;
                                            int i17;
                                            int[] iArr6 = iArr42;
                                            int i18 = iArr6[0] + 1;
                                            iArr6[0] = i18;
                                            int i19 = iArr52[0];
                                            tga tgaVar10 = tga.this;
                                            boolean z13 = z112;
                                            boolean z14 = z9;
                                            if (i18 != i19 || z13 == z14) {
                                                z12 = z14;
                                            } else {
                                                long B02 = db7.B0(db7Var32.k);
                                                if (z14) {
                                                    SparseArray sparseArray6 = sparseArray52;
                                                    if (sparseArray6.size() > 1) {
                                                        i17 = sparseArray6.keyAt(0);
                                                        z12 = z14;
                                                        tgaVar10.getMessagesController().Z(arrayList172, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                                    }
                                                }
                                                i17 = 0;
                                                z12 = z14;
                                                tgaVar10.getMessagesController().Z(arrayList172, null, null, B02, false, z13 ? 1 : 0, false, 0L, null, 0, (z12 || z13) ? false : true, i17);
                                            }
                                            sy6 mediaDataController = tgaVar10.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.x0(message12.dialog_id);
                                            uv7 notificationCenter4 = tgaVar10.getNotificationCenter();
                                            int i20 = i152;
                                            Integer valueOf13 = Integer.valueOf(i20);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i21 = i162;
                                            notificationCenter4.k(uv7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z12));
                                            tgaVar10.getNotificationCenter().k(uv7.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z12));
                                            tgaVar10.c0(i20);
                                            tgaVar10.h0(i20, z13);
                                        }
                                    });
                                }
                            });
                            i12 = i3 + 1;
                            tgaVar7 = tgaVar8;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray3 = sparseArray;
                            c3 = c;
                            wo6Var13 = wo6Var;
                            arrayList7 = arrayList;
                        }
                    }
                    tgaVar2 = tgaVar7;
                    z2 = z7;
                    z = false;
                    Utilities.d.b(new lea(tgaVar2, updates, (byte) 1));
                    r3 = z2;
                    tgaVar = tgaVar2;
                } else {
                    i = 2;
                    dk.c0(tgaVar4.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    z = true;
                    r3 = z4;
                    tgaVar = tgaVar4;
                }
                if (z) {
                    int i15 = 0;
                    while (i15 < arrayList6.size()) {
                        db7 db7Var3 = (db7) arrayList6.get(i15);
                        TLRPC.Message message11 = db7Var3.k;
                        tgaVar.getMessagesStorage().Q0(r3, message11);
                        int i16 = i;
                        message11.send_state = i16;
                        if (r3 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            g7b.v(tgaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = g7b.l(tLObject2);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            g7b.v(tgaVar.currentAccount, false).e0(Arrays.asList(db7Var3));
                            tgaVar.getMessagesStorage().c2(db7.B0(message11), message11);
                        }
                        tgaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        tgaVar.c0(message11.id);
                        tgaVar.h0(message11.id, r3);
                        i15++;
                        i = i16;
                    }
                    break;
                }
                break;
            case 1:
                tga tgaVar9 = (tga) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject3 = (TLObject) this.d;
                db7 db7Var4 = (db7) this.n;
                boolean z8 = this.e;
                TLObject tLObject4 = (TLObject) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject3;
                    ArrayList<TLRPC.Update> arrayList16 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(message12);
                    tgaVar9.getMessagesStorage().n1(arrayList17, false, true, false, 0, false, 0, 0L);
                    d9c d9cVar = tgaVar9.getMessagesController().j4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) d9cVar.e.f(d9c.p(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        d9cVar.y(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new fea(tgaVar9, updates2, message12, z8, (byte) 0));
                    break;
                } else {
                    dk.c0(tgaVar9.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                    tgaVar9.h0(message12.id, z8);
                    tgaVar9.k0(db7Var4);
                    break;
                }
            case 2:
                ((wi2) this.b).e0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.f, (ArrayList) this.h, this.e, (TLRPC.User) this.n);
                break;
            case 3:
                sy4 sy4Var = (sy4) this.b;
                oy4 oy4Var = (oy4) this.c;
                boolean z9 = this.e;
                int[] iArr4 = (int[]) this.d;
                oy4 oy4Var2 = (oy4) this.f;
                ry4[] ry4VarArr = (ry4[]) this.h;
                Object[] objArr4 = (Object[]) this.n;
                ArrayList arrayList18 = sy4Var.c;
                sy4Var.f = false;
                if (oy4Var != null && (z9 || iArr4.length > 0)) {
                    if (oy4Var2 != null) {
                        sy4Var.d = oy4Var;
                    }
                    for (int i17 = 0; i17 < ry4VarArr.length; i17++) {
                        if (arrayList18.contains(ry4VarArr[i17])) {
                            ry4 ry4Var = ry4VarArr[i17];
                            Object obj = objArr4[i17];
                            ry4Var.a(oy4Var, iArr4);
                        }
                    }
                    for (ry4 ry4Var2 : (ry4[]) arrayList18.toArray(new ry4[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= ry4VarArr.length) {
                                i18 = -1;
                            } else if (ry4VarArr[i18] != ry4Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList18.contains(ry4Var2)) {
                            ry4Var2.a(oy4Var, iArr4);
                        }
                    }
                }
                sy4Var.e();
                break;
            case 4:
                m77 m77Var = (m77) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.f;
                boolean z10 = this.e;
                TLRPC.User user = (TLRPC.User) this.h;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.n;
                int i19 = m77Var.k;
                ArrayList arrayList19 = m77Var.e;
                e eVar = m77Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        dk.c0(i19, tL_error3, eVar, tL_messages_hideChatJoinRequest, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject5;
                        if (!tL_updates.chats.isEmpty()) {
                            oj7.s1(i19).e3(0, tL_updates.chats.get(0).id, true);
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
                        f77 f77Var = m77Var.f;
                        m77 m77Var2 = f77Var.c;
                        int i21 = 0;
                        while (true) {
                            arrayList5 = m77Var2.c;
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
                            f77Var.s((!f77Var.c.B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                f77Var.s(1);
                            }
                        }
                        m77Var.f(m77Var.t, false, true);
                        if (z10) {
                            q31 q31Var = new q31(eVar.getParentActivity(), eVar.getResourceProvider());
                            mf0 mf0Var = q31Var.a;
                            mf0Var.setRoundRadius(bm.M(15.0f));
                            mf0Var.g(user, new ad0(0, user));
                            String k = wlc.k(user, true);
                            String a0 = m77Var.a ? ki6.a0("HasBeenAddedToChannel", null, 2131749085, k) : ki6.a0("HasBeenAddedToGroup", null, 2131749084, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new hic(bm.o()), indexOf, k.length() + indexOf, 18);
                            q31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                e41.g(eVar, q31Var, 2750).j();
                            } else {
                                e41.f(m77Var.h, q31Var, 2750).j();
                            }
                        }
                        s6 x = eVar.getActionBar().x();
                        if (TextUtils.isEmpty(m77Var.t) && m77Var.l) {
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
                gw1 gw1Var = (gw1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                boolean z11 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.n;
                arrayList20.add(new wu6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.r0().T1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.r0().o1(arrayList20, 0, 11, false, new ieb(), gw1Var);
                PhotoViewer.r0().V(document, z11 ? document : null, false, null);
                iz2.e().T = z11 ? tL_messages_stickerSet : null;
                break;
            default:
                ((xhc) this.b).u0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.f, (String) this.h, (TL_account.passwordInputSettings) this.n);
                break;
        }
    }

    public /* synthetic */ ffa(sy4 sy4Var, oy4 oy4Var, boolean z, int[] iArr, oy4 oy4Var2, ry4[] ry4VarArr, oy4 oy4Var3, Object[] objArr) {
        this.b = sy4Var;
        this.c = oy4Var;
        this.e = z;
        this.d = iArr;
        this.f = oy4Var2;
        this.h = ry4VarArr;
        this.n = objArr;
    }

    public /* synthetic */ ffa(m77 m77Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.b = m77Var;
        this.c = tL_error;
        this.d = tLObject;
        this.f = tL_chatInviteImporter;
        this.e = z;
        this.h = user;
        this.n = tL_messages_hideChatJoinRequest;
    }

    public /* synthetic */ ffa(tga tgaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLObject tLObject2) {
        this.b = tgaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLObject2;
    }

    public /* synthetic */ ffa(tga tgaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, db7 db7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = tgaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = db7Var;
        this.e = z;
        this.f = tLObject2;
    }

    public /* synthetic */ ffa(xhc xhcVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = xhcVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.f = bArr;
        this.h = str;
        this.n = passwordinputsettings;
    }

    public /* synthetic */ ffa(File file, ArrayList arrayList, e eVar, gw1 gw1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = gw1Var;
        this.f = document;
        this.e = z;
        this.n = tL_messages_stickerSet;
    }
}
