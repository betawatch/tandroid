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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class rfa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ nga b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ xa7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLObject s;

    public /* synthetic */ rfa(nga ngaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = ngaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = xa7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0695  */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v91 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        TLRPC.Message message2;
        xa7 xa7Var;
        TLRPC.Message message3;
        int i;
        ?? r6;
        TLRPC.TL_error tL_error;
        boolean z;
        nga ngaVar;
        String str;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        ?? r62;
        TLRPC.Updates updates;
        int i5;
        boolean z4;
        nga ngaVar2;
        boolean z5;
        String str2;
        ArrayList<TLRPC.Update> arrayList;
        ArrayList arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        int i6;
        ArrayList<TLRPC.Update> arrayList3;
        nga ngaVar3;
        TLRPC.TL_error tL_error2;
        ArrayList arrayList4;
        boolean z6;
        switch (this.a) {
            case 0:
                nga ngaVar4 = this.b;
                TLRPC.TL_error tL_error3 = this.d;
                TLRPC.Message message4 = this.e;
                TLObject tLObject = this.f;
                xa7 xa7Var2 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z7 = this.c;
                TLObject tLObject2 = this.s;
                if (tL_error3 != null) {
                    dk.c0(ngaVar4.currentAccount, tL_error3, null, tLObject2, new Object[0]);
                    ngaVar4.h0(message4.id, z7);
                    ngaVar4.k0(xa7Var2);
                    break;
                } else {
                    String str4 = message4.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList5 = updates2.updates;
                    for (int i7 = 0; i7 < arrayList5.size(); i7++) {
                        TLRPC.Update update = arrayList5.get(i7);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            message2 = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            message2 = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                            message2 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                            aa9.f(ngaVar4.currentAccount).j(update, xa7.K1(message4), xa7.J1(message4));
                            message2 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                        }
                        message = message2;
                        if (message != null) {
                            pt5.S(message);
                            ngaVar4.y0(xa7Var2, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new zda(ngaVar4, updates2, message4, z7, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new zda(ngaVar4, updates2, message4, z7, (byte) 1));
                }
            default:
                nga ngaVar5 = this.b;
                boolean z8 = this.c;
                TLRPC.TL_error tL_error4 = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject3 = this.f;
                xa7 xa7Var3 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLObject tLObject4 = this.s;
                if (tL_error4 == null) {
                    int i8 = message5.id;
                    ArrayList arrayList6 = new ArrayList();
                    boolean z9 = message5.date == 2147483646;
                    if (tLObject3 instanceof TLRPC.TL_updateShortSentMessage) {
                        TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) tLObject3;
                        i2 = i8;
                        ngaVar5.y0(xa7Var3, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        nga ngaVar6 = ngaVar5;
                        int p1 = xa7Var3.p1();
                        int i9 = tL_updateShortSentMessage.id;
                        message5.id = i9;
                        message5.local_id = i9;
                        message5.date = tL_updateShortSentMessage.date;
                        message5.entities = tL_updateShortSentMessage.entities;
                        message5.out = tL_updateShortSentMessage.out;
                        if ((tL_updateShortSentMessage.flags & 33554432) != 0) {
                            message5.ttl_period = tL_updateShortSentMessage.ttl_period;
                            message5.flags |= 33554432;
                        }
                        TLRPC.MessageMedia messageMedia = tL_updateShortSentMessage.media;
                        if (messageMedia != null) {
                            message5.media = messageMedia;
                            message5.flags |= 512;
                            pt5.S(message5);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message5.message = tL_updateShortSentMessage.message;
                        }
                        if (!message5.entities.isEmpty()) {
                            message5.flags |= 128;
                        }
                        Integer num = (Integer) ngaVar6.getMessagesController().S.get(Long.valueOf(message5.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(ngaVar6.getMessagesStorage().U(message5.dialog_id, message5.out));
                            ngaVar6.getMessagesController().S.put(Long.valueOf(message5.dialog_id), num);
                        }
                        message5.unread = num.intValue() < message5.id;
                        Utilities.d.b(new ty9(ngaVar6, tL_updateShortSentMessage, (byte) 17));
                        arrayList6.add(message5);
                        i4 = p1;
                        xa7Var = xa7Var3;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        ngaVar3 = ngaVar6;
                    } else {
                        i2 = i8;
                        nga ngaVar7 = ngaVar5;
                        if (tLObject3 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject3;
                            ArrayList<TLRPC.Update> arrayList7 = updates3.updates;
                            ArrayList arrayList8 = new ArrayList();
                            boolean z10 = z8;
                            ro6 ro6Var = null;
                            TLRPC.Message message6 = null;
                            int i10 = 0;
                            while (i10 < arrayList7.size()) {
                                TLRPC.Update update2 = arrayList7.get(i10);
                                TLRPC.Updates updates4 = updates3;
                                if (update2 instanceof TL_update.TL_updateNewMessage) {
                                    TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update2;
                                    TLRPC.Message message7 = tL_updateNewMessage.message;
                                    z5 = z10;
                                    if (message7.action != null) {
                                        arrayList = arrayList7;
                                        arrayList2 = arrayList8;
                                        str2 = str5;
                                        z10 = z5;
                                        i10++;
                                        arrayList7 = arrayList;
                                        updates3 = updates4;
                                        arrayList8 = arrayList2;
                                        str5 = str2;
                                    } else {
                                        arrayList6.add(message7);
                                        str2 = str5;
                                        Utilities.d.b(new cea(ngaVar7, tL_updateNewMessage, (byte) 0));
                                        arrayList7.remove(i10);
                                        i10--;
                                        arrayList = arrayList7;
                                        z10 = z5;
                                        message6 = message7;
                                        arrayList2 = arrayList8;
                                        i10++;
                                        arrayList7 = arrayList;
                                        updates3 = updates4;
                                        arrayList8 = arrayList2;
                                        str5 = str2;
                                    }
                                } else {
                                    z5 = z10;
                                    str2 = str5;
                                    if (update2 instanceof TL_update.TL_updateNewEphemeralMessage) {
                                        TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update2;
                                        TLRPC.TL_message b = l74.b(tL_updateNewEphemeralMessage.message);
                                        arrayList6.add(b);
                                        arrayList8.add(tL_updateNewEphemeralMessage.message);
                                        arrayList7.remove(i10);
                                        i10--;
                                        message6 = b;
                                        arrayList = arrayList7;
                                        arrayList2 = arrayList8;
                                    } else {
                                        if (update2 instanceof TL_update.TL_updateNewChannelMessage) {
                                            TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update2;
                                            ArrayList arrayList9 = arrayList8;
                                            long S1 = ij7.S1(tL_updateNewChannelMessage);
                                            TLRPC.Chat M0 = ngaVar7.getMessagesController().M0(Long.valueOf(S1));
                                            if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = S1;
                                            } else {
                                                if (ro6Var == null) {
                                                    ro6Var = new ro6();
                                                }
                                                j = S1;
                                                long B0 = xa7.B0(tL_updateNewChannelMessage.message);
                                                SparseArray sparseArray = (SparseArray) ro6Var.f(B0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    ro6Var.k(B0, sparseArray);
                                                }
                                                TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                                int i11 = messageReplyHeader2.reply_to_top_id;
                                                if (i11 == 0) {
                                                    i11 = messageReplyHeader2.reply_to_msg_id;
                                                }
                                                TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray.get(i11);
                                                if (messageReplies == null) {
                                                    messageReplies = new TLRPC.TL_messageReplies();
                                                    sparseArray.put(i11, messageReplies);
                                                }
                                                TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                                if (peer != null) {
                                                    messageReplies.recent_repliers.add(0, peer);
                                                }
                                                messageReplies.replies++;
                                            }
                                            ro6 ro6Var2 = ro6Var;
                                            TLRPC.Message message8 = tL_updateNewChannelMessage.message;
                                            arrayList6.add(message8);
                                            Utilities.d.b(new dea(ngaVar7, tL_updateNewChannelMessage, (byte) 0));
                                            arrayList7.remove(i10);
                                            int i12 = i10 - 1;
                                            if (tL_updateNewChannelMessage.message.pinned) {
                                                arrayList3 = arrayList7;
                                                long j2 = j;
                                                i6 = i12;
                                                arrayList2 = arrayList9;
                                                message6 = message8;
                                                Utilities.d.b(new eea(ngaVar7, tL_updateNewChannelMessage, j2, (byte) 0));
                                            } else {
                                                i6 = i12;
                                                arrayList3 = arrayList7;
                                                arrayList2 = arrayList9;
                                                message6 = message8;
                                            }
                                            arrayList = arrayList3;
                                            ro6Var = ro6Var2;
                                            i10 = i6;
                                        } else {
                                            arrayList = arrayList7;
                                            arrayList2 = arrayList8;
                                            if (update2 instanceof TL_update.TL_updateNewScheduledMessage) {
                                                TL_update.TL_updateNewScheduledMessage tL_updateNewScheduledMessage = (TL_update.TL_updateNewScheduledMessage) update2;
                                                int i13 = 0;
                                                while (true) {
                                                    if (i13 < arrayList6.size()) {
                                                        if (((TLRPC.Message) arrayList6.get(i13)).id == tL_updateNewScheduledMessage.message.id) {
                                                            arrayList6.remove(i13);
                                                        } else {
                                                            i13++;
                                                        }
                                                    }
                                                }
                                                TLRPC.Message message9 = tL_updateNewScheduledMessage.message;
                                                arrayList6.add(message9);
                                                arrayList.remove(i10);
                                                i10--;
                                                z10 = true;
                                                message6 = message9;
                                                i10++;
                                                arrayList7 = arrayList;
                                                updates3 = updates4;
                                                arrayList8 = arrayList2;
                                                str5 = str2;
                                            } else if (update2 instanceof TL_update.TL_updateQuickReplyMessage) {
                                                aa9.f(ngaVar7.currentAccount).j(update2, xa7.K1(xa7Var3.k), xa7.J1(xa7Var3.k));
                                                TLRPC.Message message10 = ((TL_update.TL_updateQuickReplyMessage) update2).message;
                                                arrayList6.add(message10);
                                                arrayList.remove(i10);
                                                i10--;
                                                message6 = message10;
                                            } else if (update2 instanceof TL_update.TL_updateDeleteScheduledMessages) {
                                                TL_update.TL_updateDeleteScheduledMessages tL_updateDeleteScheduledMessages = (TL_update.TL_updateDeleteScheduledMessages) update2;
                                                if (xa7.B0(xa7Var3.k) == ri3.n(tL_updateDeleteScheduledMessages.peer)) {
                                                    ArrayList<Integer> arrayList10 = tL_updateDeleteScheduledMessages.messages;
                                                    int size = arrayList10.size();
                                                    int i14 = 0;
                                                    while (i14 < size) {
                                                        Integer num2 = arrayList10.get(i14);
                                                        i14++;
                                                        int intValue = num2.intValue();
                                                        ArrayList<Integer> arrayList11 = arrayList10;
                                                        int i15 = 0;
                                                        while (true) {
                                                            if (i15 >= arrayList6.size()) {
                                                                break;
                                                            } else if (((TLRPC.Message) arrayList6.get(i15)).id == intValue) {
                                                                arrayList6.remove(i15);
                                                            } else {
                                                                i15++;
                                                            }
                                                        }
                                                        arrayList10 = arrayList11;
                                                    }
                                                    arrayList.remove(i10);
                                                    i10--;
                                                }
                                            }
                                        }
                                        z10 = false;
                                        i10++;
                                        arrayList7 = arrayList;
                                        updates3 = updates4;
                                        arrayList8 = arrayList2;
                                        str5 = str2;
                                    }
                                    z10 = z5;
                                    i10++;
                                    arrayList7 = arrayList;
                                    updates3 = updates4;
                                    arrayList8 = arrayList2;
                                    str5 = str2;
                                }
                            }
                            TLRPC.Updates updates5 = updates3;
                            ArrayList<TLRPC.Update> arrayList12 = arrayList7;
                            ArrayList arrayList13 = arrayList8;
                            boolean z11 = z10;
                            String str6 = str5;
                            if (arrayList13.isEmpty()) {
                                r62 = 1;
                            } else {
                                r62 = 1;
                                ngaVar7.getMessagesStorage().i1(arrayList13, true);
                            }
                            if (ro6Var != null) {
                                ngaVar7.getMessagesStorage().d1(null, null, ro6Var, r62);
                                ov7 notificationCenter = ngaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r62] = null;
                                i3 = 2;
                                objArr[2] = ro6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i3 = 2;
                            }
                            TLRPC.Message message11 = message6;
                            if (message11 != null) {
                                xa7.B0(message11);
                                if (z9 && message11.date != 2147483646) {
                                    z11 = false;
                                }
                                pt5.S(message11);
                                if (!z11) {
                                    Integer num3 = (Integer) ngaVar7.getMessagesController().S.get(Long.valueOf(message11.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(ngaVar7.getMessagesStorage().U(message11.dialog_id, message11.out));
                                        ngaVar7.getMessagesController().S.put(Long.valueOf(message11.dialog_id), num3);
                                    }
                                    message11.unread = num3.intValue() < message11.id;
                                }
                                TLRPC.Message message12 = xa7Var3.k;
                                message12.post_author = message11.post_author;
                                if ((message11.flags & 33554432) != 0) {
                                    message12.ttl_period = message11.ttl_period;
                                    message12.flags |= 33554432;
                                }
                                message12.entities = message11.entities;
                                int i16 = message11.quick_reply_shortcut_id;
                                message12.quick_reply_shortcut_id = i16;
                                if (i16 != 0) {
                                    message12.flags |= TLObject.FLAG_30;
                                }
                                updates = updates5;
                                ngaVar7.y0(xa7Var3, message11, message11.id, Collections.singletonList(str6), false, -1, hashMap2);
                                xa7Var = xa7Var3;
                                ngaVar2 = ngaVar7;
                                i5 = xa7Var.p1();
                                message5.id = message11.id;
                                z4 = false;
                            } else {
                                xa7Var = xa7Var3;
                                updates = updates5;
                                if (o21.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i17 = 0; i17 < arrayList12.size(); i17++) {
                                        sb.append(arrayList12.get(i17).getClass().getSimpleName());
                                        sb.append(", ");
                                    }
                                    zf4.b("can't find message in updates " + ((Object) sb));
                                }
                                i5 = 0;
                                z4 = true;
                                ngaVar2 = ngaVar7;
                            }
                            z2 = z11;
                            Utilities.d.b(new fea(ngaVar2, updates, (byte) 0));
                            i4 = i5;
                            z3 = z4;
                            ngaVar3 = ngaVar2;
                        } else {
                            xa7Var = xa7Var3;
                            i3 = 2;
                            z2 = z8;
                            z3 = false;
                            i4 = 0;
                            ngaVar3 = ngaVar7;
                        }
                    }
                    i = i3;
                    if ((xa7.o1(message5) instanceof TLRPC.TL_messageMediaGeoLive) && message5.via_bot_id == 0 && TextUtils.isEmpty(message5.via_bot_name)) {
                        zj6 locationController = ngaVar3.getLocationController();
                        ArrayList arrayList14 = locationController.b;
                        ro6 ro6Var3 = locationController.a;
                        yj6 yj6Var = new yj6();
                        yj6Var.a = message5.dialog_id;
                        yj6Var.b = message5.id;
                        TLRPC.MessageMedia messageMedia3 = message5.media;
                        yj6Var.d = messageMedia3.period;
                        int i18 = messageMedia3.proximity_notification_radius;
                        yj6Var.f = i18;
                        yj6Var.g = i18;
                        int i19 = locationController.currentAccount;
                        yj6Var.e = i19;
                        yj6Var.h = new xa7(i19, message5, false, false);
                        if (yj6Var.d == Integer.MAX_VALUE) {
                            yj6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            yj6Var.c = locationController.getConnectionsManager().getCurrentTime() + yj6Var.d;
                        }
                        yj6 yj6Var2 = (yj6) ro6Var3.f(yj6Var.a);
                        tL_error2 = tL_error4;
                        arrayList4 = arrayList6;
                        ro6Var3.k(yj6Var.a, yj6Var);
                        if (yj6Var2 != null) {
                            arrayList14.remove(yj6Var2);
                        }
                        arrayList14.add(yj6Var);
                        locationController.l(yj6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        bm.f3(new pz5(locationController, yj6Var2, yj6Var, (byte) 21));
                    } else {
                        tL_error2 = tL_error4;
                        arrayList4 = arrayList6;
                    }
                    if (z3) {
                        z6 = z8;
                        message3 = message5;
                    } else {
                        ngaVar3.getStatsController().i(a.f(), 1, 1);
                        message5.send_state = 0;
                        message5.errorNewPriceStars = 0L;
                        message5.errorAllowedPriceStars = 0L;
                        if (z8 != z2) {
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(Integer.valueOf(i2));
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(new xa7(xa7Var.K1, xa7Var.k, true, true));
                            qr3 qr3Var = ngaVar3.getMessagesStorage().a;
                            yf1 yf1Var = new yf1(ngaVar3, arrayList4, z8, z2, message5, arrayList15, arrayList16, i2);
                            z6 = z8;
                            message3 = message5;
                            qr3Var.b(yf1Var);
                        } else {
                            boolean z12 = z8;
                            ArrayList arrayList17 = arrayList4;
                            message3 = message5;
                            int i20 = i2;
                            ov7 notificationCenter2 = ngaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i20);
                            Integer valueOf2 = Integer.valueOf(message3.id);
                            Long valueOf3 = Long.valueOf(message3.dialog_id);
                            Integer valueOf4 = Integer.valueOf(i4);
                            Boolean valueOf5 = Boolean.valueOf(z12);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[i] = message3;
                            objArr2[3] = valueOf3;
                            objArr2[4] = 0L;
                            objArr2[5] = valueOf4;
                            objArr2[6] = valueOf5;
                            notificationCenter2.k(21, objArr2);
                            ov7 notificationCenter3 = ngaVar3.getNotificationCenter();
                            Integer valueOf6 = Integer.valueOf(i20);
                            Integer valueOf7 = Integer.valueOf(message3.id);
                            Long valueOf8 = Long.valueOf(message3.dialog_id);
                            Integer valueOf9 = Integer.valueOf(i4);
                            Boolean valueOf10 = Boolean.valueOf(z12);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf6;
                            objArr3[1] = valueOf7;
                            objArr3[i] = message3;
                            objArr3[3] = valueOf8;
                            objArr3[4] = 0L;
                            objArr3[5] = valueOf9;
                            objArr3[6] = valueOf10;
                            notificationCenter3.k(22, objArr3);
                            ngaVar3.getMessagesStorage().a.b(new gea(ngaVar3, z12, message3, i20, arrayList17, i4));
                            z6 = z12;
                        }
                    }
                    z = z3;
                    tL_error = tL_error2;
                    ngaVar = ngaVar3;
                    r6 = z6;
                } else {
                    xa7Var = xa7Var3;
                    nga ngaVar8 = ngaVar5;
                    message3 = message5;
                    i = 2;
                    r6 = z8;
                    tL_error = tL_error4;
                    dk.c0(ngaVar8.currentAccount, tL_error, null, tLObject4, new Object[0]);
                    z = true;
                    ngaVar = ngaVar8;
                }
                if (z) {
                    ngaVar.getMessagesStorage().P0(r6, message3);
                    message3.send_state = i;
                    if (tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        a7b.v(ngaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = a7b.l(tLObject4);
                        message3.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                        a7b.v(ngaVar.currentAccount, false).e0(Arrays.asList(xa7Var));
                        ngaVar.getMessagesStorage().b2(xa7.B0(message3), message3);
                    }
                    ngaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    ngaVar.c0(message3.id);
                    ngaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rfa(nga ngaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = ngaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = xa7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
