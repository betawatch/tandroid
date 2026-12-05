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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class oda implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kea b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ e97 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLObject s;

    public /* synthetic */ oda(kea keaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, e97 e97Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = keaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = e97Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x068c  */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v81 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        TLRPC.Message message2;
        e97 e97Var;
        TLRPC.Message message3;
        int i;
        ?? r6;
        boolean z;
        kea keaVar;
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
        kea keaVar2;
        boolean z5;
        String str2;
        ArrayList<TLRPC.Update> arrayList;
        ArrayList arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        int i6;
        ArrayList<TLRPC.Update> arrayList3;
        kea keaVar3;
        boolean z6;
        boolean z7;
        switch (this.a) {
            case 0:
                kea keaVar4 = this.b;
                TLRPC.TL_error tL_error = this.d;
                TLRPC.Message message4 = this.e;
                TLObject tLObject = this.f;
                e97 e97Var2 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLObject tLObject2 = this.s;
                if (tL_error != null) {
                    rj.c0(keaVar4.currentAccount, tL_error, null, tLObject2, new Object[0]);
                    keaVar4.h0(message4.id, z8);
                    keaVar4.k0(e97Var2);
                    break;
                } else {
                    String str4 = message4.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList4 = updates2.updates;
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        TLRPC.Update update = arrayList4.get(i7);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            message2 = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            message2 = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                            message2 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                            u79.f(keaVar4.currentAccount).j(update, e97.K1(message4), e97.J1(message4));
                            message2 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                        }
                        message = message2;
                        if (message != null) {
                            kr5.S(message);
                            keaVar4.y0(e97Var2, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new xba(keaVar4, updates2, message4, z8, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new xba(keaVar4, updates2, message4, z8, (byte) 1));
                }
            default:
                kea keaVar5 = this.b;
                boolean z9 = this.c;
                TLRPC.TL_error tL_error2 = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject3 = this.f;
                e97 e97Var3 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLObject tLObject4 = this.s;
                if (tL_error2 == null) {
                    int i8 = message5.id;
                    ArrayList arrayList5 = new ArrayList();
                    boolean z10 = message5.date == 2147483646;
                    if (tLObject3 instanceof TLRPC.TL_updateShortSentMessage) {
                        TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) tLObject3;
                        i2 = i8;
                        keaVar5.y0(e97Var3, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        kea keaVar6 = keaVar5;
                        int p1 = e97Var3.p1();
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
                            kr5.S(message5);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message5.message = tL_updateShortSentMessage.message;
                        }
                        if (!message5.entities.isEmpty()) {
                            message5.flags |= 128;
                        }
                        Integer num = (Integer) keaVar6.getMessagesController().S.get(Long.valueOf(message5.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(keaVar6.getMessagesStorage().U(message5.dialog_id, message5.out));
                            keaVar6.getMessagesController().S.put(Long.valueOf(message5.dialog_id), num);
                        }
                        message5.unread = num.intValue() < message5.id;
                        Utilities.d.b(new r3a(keaVar6, tL_updateShortSentMessage, (byte) 9));
                        arrayList5.add(message5);
                        i4 = p1;
                        e97Var = e97Var3;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        keaVar3 = keaVar6;
                    } else {
                        i2 = i8;
                        kea keaVar7 = keaVar5;
                        if (tLObject3 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject3;
                            ArrayList<TLRPC.Update> arrayList6 = updates3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            lm6 lm6Var = null;
                            TLRPC.Message message6 = null;
                            int i10 = 0;
                            while (i10 < arrayList6.size()) {
                                TLRPC.Update update2 = arrayList6.get(i10);
                                TLRPC.Updates updates4 = updates3;
                                if (update2 instanceof TL_update.TL_updateNewMessage) {
                                    TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update2;
                                    TLRPC.Message message7 = tL_updateNewMessage.message;
                                    z5 = z11;
                                    if (message7.action != null) {
                                        arrayList = arrayList6;
                                        arrayList2 = arrayList7;
                                        str2 = str5;
                                        z11 = z5;
                                        i10++;
                                        arrayList6 = arrayList;
                                        updates3 = updates4;
                                        arrayList7 = arrayList2;
                                        str5 = str2;
                                    } else {
                                        arrayList5.add(message7);
                                        str2 = str5;
                                        Utilities.d.b(new aca(keaVar7, tL_updateNewMessage, (byte) 0));
                                        arrayList6.remove(i10);
                                        i10--;
                                        arrayList = arrayList6;
                                        z11 = z5;
                                        message6 = message7;
                                        arrayList2 = arrayList7;
                                        i10++;
                                        arrayList6 = arrayList;
                                        updates3 = updates4;
                                        arrayList7 = arrayList2;
                                        str5 = str2;
                                    }
                                } else {
                                    z5 = z11;
                                    str2 = str5;
                                    if (update2 instanceof TL_update.TL_updateNewEphemeralMessage) {
                                        TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update2;
                                        TLRPC.TL_message b = q64.b(tL_updateNewEphemeralMessage.message);
                                        arrayList5.add(b);
                                        arrayList7.add(tL_updateNewEphemeralMessage.message);
                                        arrayList6.remove(i10);
                                        i10--;
                                        message6 = b;
                                        arrayList = arrayList6;
                                        arrayList2 = arrayList7;
                                    } else {
                                        if (update2 instanceof TL_update.TL_updateNewChannelMessage) {
                                            TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update2;
                                            ArrayList arrayList8 = arrayList7;
                                            long S1 = kh7.S1(tL_updateNewChannelMessage);
                                            TLRPC.Chat M0 = keaVar7.getMessagesController().M0(Long.valueOf(S1));
                                            if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = S1;
                                            } else {
                                                if (lm6Var == null) {
                                                    lm6Var = new lm6();
                                                }
                                                j = S1;
                                                long B0 = e97.B0(tL_updateNewChannelMessage.message);
                                                SparseArray sparseArray = (SparseArray) lm6Var.f(B0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    lm6Var.k(B0, sparseArray);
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
                                            lm6 lm6Var2 = lm6Var;
                                            TLRPC.Message message8 = tL_updateNewChannelMessage.message;
                                            arrayList5.add(message8);
                                            Utilities.d.b(new bca(keaVar7, tL_updateNewChannelMessage, (byte) 0));
                                            arrayList6.remove(i10);
                                            int i12 = i10 - 1;
                                            if (tL_updateNewChannelMessage.message.pinned) {
                                                arrayList3 = arrayList6;
                                                long j2 = j;
                                                i6 = i12;
                                                arrayList2 = arrayList8;
                                                message6 = message8;
                                                Utilities.d.b(new cca(keaVar7, tL_updateNewChannelMessage, j2, (byte) 0));
                                            } else {
                                                i6 = i12;
                                                arrayList3 = arrayList6;
                                                arrayList2 = arrayList8;
                                                message6 = message8;
                                            }
                                            arrayList = arrayList3;
                                            lm6Var = lm6Var2;
                                            i10 = i6;
                                        } else {
                                            arrayList = arrayList6;
                                            arrayList2 = arrayList7;
                                            if (update2 instanceof TL_update.TL_updateNewScheduledMessage) {
                                                TL_update.TL_updateNewScheduledMessage tL_updateNewScheduledMessage = (TL_update.TL_updateNewScheduledMessage) update2;
                                                int i13 = 0;
                                                while (true) {
                                                    if (i13 < arrayList5.size()) {
                                                        if (((TLRPC.Message) arrayList5.get(i13)).id == tL_updateNewScheduledMessage.message.id) {
                                                            arrayList5.remove(i13);
                                                        } else {
                                                            i13++;
                                                        }
                                                    }
                                                }
                                                TLRPC.Message message9 = tL_updateNewScheduledMessage.message;
                                                arrayList5.add(message9);
                                                arrayList.remove(i10);
                                                i10--;
                                                z11 = true;
                                                message6 = message9;
                                                i10++;
                                                arrayList6 = arrayList;
                                                updates3 = updates4;
                                                arrayList7 = arrayList2;
                                                str5 = str2;
                                            } else if (update2 instanceof TL_update.TL_updateQuickReplyMessage) {
                                                u79.f(keaVar7.currentAccount).j(update2, e97.K1(e97Var3.k), e97.J1(e97Var3.k));
                                                TLRPC.Message message10 = ((TL_update.TL_updateQuickReplyMessage) update2).message;
                                                arrayList5.add(message10);
                                                arrayList.remove(i10);
                                                i10--;
                                                message6 = message10;
                                            } else if (update2 instanceof TL_update.TL_updateDeleteScheduledMessages) {
                                                TL_update.TL_updateDeleteScheduledMessages tL_updateDeleteScheduledMessages = (TL_update.TL_updateDeleteScheduledMessages) update2;
                                                if (e97.B0(e97Var3.k) == uh3.n(tL_updateDeleteScheduledMessages.peer)) {
                                                    ArrayList<Integer> arrayList9 = tL_updateDeleteScheduledMessages.messages;
                                                    int size = arrayList9.size();
                                                    int i14 = 0;
                                                    while (i14 < size) {
                                                        Integer num2 = arrayList9.get(i14);
                                                        i14++;
                                                        int intValue = num2.intValue();
                                                        ArrayList<Integer> arrayList10 = arrayList9;
                                                        int i15 = 0;
                                                        while (true) {
                                                            if (i15 >= arrayList5.size()) {
                                                                break;
                                                            } else if (((TLRPC.Message) arrayList5.get(i15)).id == intValue) {
                                                                arrayList5.remove(i15);
                                                            } else {
                                                                i15++;
                                                            }
                                                        }
                                                        arrayList9 = arrayList10;
                                                    }
                                                    arrayList.remove(i10);
                                                    i10--;
                                                }
                                            }
                                        }
                                        z11 = false;
                                        i10++;
                                        arrayList6 = arrayList;
                                        updates3 = updates4;
                                        arrayList7 = arrayList2;
                                        str5 = str2;
                                    }
                                    z11 = z5;
                                    i10++;
                                    arrayList6 = arrayList;
                                    updates3 = updates4;
                                    arrayList7 = arrayList2;
                                    str5 = str2;
                                }
                            }
                            TLRPC.Updates updates5 = updates3;
                            ArrayList<TLRPC.Update> arrayList11 = arrayList6;
                            ArrayList arrayList12 = arrayList7;
                            boolean z12 = z11;
                            String str6 = str5;
                            if (arrayList12.isEmpty()) {
                                r62 = 1;
                            } else {
                                r62 = 1;
                                keaVar7.getMessagesStorage().h1(arrayList12, true);
                            }
                            if (lm6Var != null) {
                                keaVar7.getMessagesStorage().c1(null, null, lm6Var, r62);
                                rt7 notificationCenter = keaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r62] = null;
                                i3 = 2;
                                objArr[2] = lm6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i3 = 2;
                            }
                            TLRPC.Message message11 = message6;
                            if (message11 != null) {
                                e97.B0(message11);
                                if (z10 && message11.date != 2147483646) {
                                    z12 = false;
                                }
                                kr5.S(message11);
                                if (!z12) {
                                    Integer num3 = (Integer) keaVar7.getMessagesController().S.get(Long.valueOf(message11.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(keaVar7.getMessagesStorage().U(message11.dialog_id, message11.out));
                                        keaVar7.getMessagesController().S.put(Long.valueOf(message11.dialog_id), num3);
                                    }
                                    message11.unread = num3.intValue() < message11.id;
                                }
                                TLRPC.Message message12 = e97Var3.k;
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
                                keaVar7.y0(e97Var3, message11, message11.id, Collections.singletonList(str6), false, -1, hashMap2);
                                e97Var = e97Var3;
                                keaVar2 = keaVar7;
                                i5 = e97Var.p1();
                                message5.id = message11.id;
                                z4 = false;
                            } else {
                                e97Var = e97Var3;
                                updates = updates5;
                                if (e21.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i17 = 0; i17 < arrayList11.size(); i17++) {
                                        sb.append(arrayList11.get(i17).getClass().getSimpleName());
                                        sb.append(", ");
                                    }
                                    ef4.b("can't find message in updates " + ((Object) sb));
                                }
                                i5 = 0;
                                z4 = true;
                                keaVar2 = keaVar7;
                            }
                            z2 = z12;
                            Utilities.d.b(new dca(keaVar2, updates, (byte) 0));
                            i4 = i5;
                            z3 = z4;
                            keaVar3 = keaVar2;
                        } else {
                            e97Var = e97Var3;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            keaVar3 = keaVar7;
                        }
                    }
                    if ((e97.o1(message5) instanceof TLRPC.TL_messageMediaGeoLive) && message5.via_bot_id == 0 && TextUtils.isEmpty(message5.via_bot_name)) {
                        uh6 locationController = keaVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        lm6 lm6Var3 = locationController.a;
                        th6 th6Var = new th6();
                        i = i3;
                        th6Var.a = message5.dialog_id;
                        th6Var.b = message5.id;
                        TLRPC.MessageMedia messageMedia3 = message5.media;
                        th6Var.d = messageMedia3.period;
                        int i18 = messageMedia3.proximity_notification_radius;
                        th6Var.f = i18;
                        th6Var.g = i18;
                        int i19 = locationController.currentAccount;
                        th6Var.e = i19;
                        z6 = z3;
                        th6Var.h = new e97(i19, message5, false, false);
                        if (th6Var.d == Integer.MAX_VALUE) {
                            th6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            th6Var.c = locationController.getConnectionsManager().getCurrentTime() + th6Var.d;
                        }
                        th6 th6Var2 = (th6) lm6Var3.f(th6Var.a);
                        lm6Var3.k(th6Var.a, th6Var);
                        if (th6Var2 != null) {
                            arrayList13.remove(th6Var2);
                        }
                        arrayList13.add(th6Var);
                        locationController.l(th6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        pl.e3(new yw5(locationController, th6Var2, th6Var, (byte) 20));
                    } else {
                        z6 = z3;
                        i = i3;
                    }
                    if (z6) {
                        z7 = z9;
                        message3 = message5;
                    } else {
                        keaVar3.getStatsController().i(a.f(), 1, 1);
                        message5.send_state = 0;
                        message5.errorNewPriceStars = 0L;
                        message5.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new e97(e97Var.K1, e97Var.k, true, true));
                            z7 = z9;
                            message3 = message5;
                            keaVar3.getMessagesStorage().a.b(new mf1(keaVar3, arrayList5, z9, z2, message5, arrayList14, arrayList15, i2));
                        } else {
                            boolean z13 = z9;
                            message3 = message5;
                            int i20 = i2;
                            rt7 notificationCenter2 = keaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i20);
                            Integer valueOf2 = Integer.valueOf(message3.id);
                            Long valueOf3 = Long.valueOf(message3.dialog_id);
                            Integer valueOf4 = Integer.valueOf(i4);
                            Boolean valueOf5 = Boolean.valueOf(z13);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[i] = message3;
                            objArr2[3] = valueOf3;
                            objArr2[4] = 0L;
                            objArr2[5] = valueOf4;
                            objArr2[6] = valueOf5;
                            notificationCenter2.k(21, objArr2);
                            rt7 notificationCenter3 = keaVar3.getNotificationCenter();
                            Integer valueOf6 = Integer.valueOf(i20);
                            Integer valueOf7 = Integer.valueOf(message3.id);
                            Long valueOf8 = Long.valueOf(message3.dialog_id);
                            Integer valueOf9 = Integer.valueOf(i4);
                            Boolean valueOf10 = Boolean.valueOf(z13);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf6;
                            objArr3[1] = valueOf7;
                            objArr3[i] = message3;
                            objArr3[3] = valueOf8;
                            objArr3[4] = 0L;
                            objArr3[5] = valueOf9;
                            objArr3[6] = valueOf10;
                            notificationCenter3.k(22, objArr3);
                            keaVar3.getMessagesStorage().a.b(new eca(keaVar3, z13, message3, i20, arrayList5, i4));
                            z7 = z13;
                        }
                    }
                    z = z6;
                    keaVar = keaVar3;
                    r6 = z7;
                } else {
                    e97Var = e97Var3;
                    kea keaVar8 = keaVar5;
                    message3 = message5;
                    i = 2;
                    r6 = z9;
                    rj.c0(keaVar8.currentAccount, tL_error2, null, tLObject4, new Object[0]);
                    z = true;
                    keaVar = keaVar8;
                }
                if (z) {
                    keaVar.getMessagesStorage().O0(r6, message3);
                    message3.send_state = i;
                    if (tL_error2 != null && (str = tL_error2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        o4b.v(keaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = o4b.l(tLObject4);
                        message3.errorNewPriceStars = Long.parseLong(tL_error2.text.substring(23));
                        o4b.v(keaVar.currentAccount, false).e0(Arrays.asList(e97Var));
                        keaVar.getMessagesStorage().a2(e97.B0(message3), message3);
                    }
                    keaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    keaVar.c0(message3.id);
                    keaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ oda(kea keaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, e97 e97Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = keaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = e97Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
