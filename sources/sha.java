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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class sha implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pia b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ fc7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ sha(pia piaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fc7 fc7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = piaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = fc7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x06ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x05ce  */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v82 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        TLRPC.Message message2;
        fc7 fc7Var;
        TLRPC.Message message3;
        int i;
        ?? r6;
        boolean z;
        pia piaVar;
        String str;
        fc7 fc7Var2;
        int i2;
        boolean z2;
        int i3;
        ?? r5;
        int i4;
        pia piaVar2;
        int i5;
        boolean z3;
        boolean z4;
        String str2;
        ArrayList<TLRPC.Update> arrayList;
        ArrayList arrayList2;
        kp6 kp6Var;
        TLRPC.Updates updates;
        pia piaVar3;
        TLRPC.MessageReplyHeader messageReplyHeader;
        kp6 kp6Var2;
        long j;
        SparseArray sparseArray;
        int i6;
        TLRPC.Message message4;
        pia piaVar4;
        int i7;
        boolean z5;
        pia piaVar5;
        switch (this.a) {
            case 0:
                pia piaVar6 = this.b;
                TLRPC.TL_error tL_error = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject = this.f;
                fc7 fc7Var3 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z6 = this.c;
                TLMethod tLMethod = this.s;
                if (tL_error != null) {
                    dk.c0(piaVar6.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    piaVar6.h0(message5.id, z6);
                    piaVar6.k0(fc7Var3);
                    break;
                } else {
                    String str4 = message5.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    ArrayList<TLRPC.Update> arrayList3 = updates2.updates;
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        TLRPC.Update update = arrayList3.get(i8);
                        if (update instanceof TL_update.TL_updateEditMessage) {
                            message2 = ((TL_update.TL_updateEditMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateEditChannelMessage) {
                            message2 = ((TL_update.TL_updateEditChannelMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateNewScheduledMessage) {
                            message2 = ((TL_update.TL_updateNewScheduledMessage) update).message;
                        } else if (update instanceof TL_update.TL_updateQuickReplyMessage) {
                            bc9.f(piaVar6.currentAccount).j(update, fc7.N1(message5), fc7.M1(message5));
                            message2 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                        }
                        message = message2;
                        if (message != null) {
                            fu5.S(message);
                            piaVar6.y0(fc7Var3, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new xha(piaVar6, updates2, message5, z6, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new xha(piaVar6, updates2, message5, z6, (byte) 1));
                }
            default:
                pia piaVar7 = this.b;
                boolean z7 = this.c;
                TLRPC.TL_error tL_error2 = this.d;
                TLRPC.Message message6 = this.e;
                TLObject tLObject2 = this.f;
                fc7 fc7Var4 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLMethod tLMethod2 = this.s;
                if (tL_error2 == null) {
                    int i9 = message6.id;
                    ArrayList arrayList4 = new ArrayList();
                    boolean z8 = message6.date == 2147483646;
                    if (tLObject2 instanceof TLRPC.TL_updateShortSentMessage) {
                        TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) tLObject2;
                        piaVar7.y0(fc7Var4, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        pia piaVar8 = piaVar7;
                        int s1 = fc7Var4.s1();
                        int i10 = tL_updateShortSentMessage.id;
                        message6.id = i10;
                        message6.local_id = i10;
                        message6.date = tL_updateShortSentMessage.date;
                        message6.entities = tL_updateShortSentMessage.entities;
                        message6.out = tL_updateShortSentMessage.out;
                        if ((tL_updateShortSentMessage.flags & 33554432) != 0) {
                            message6.ttl_period = tL_updateShortSentMessage.ttl_period;
                            message6.flags |= 33554432;
                        }
                        TLRPC.MessageMedia messageMedia = tL_updateShortSentMessage.media;
                        if (messageMedia != null) {
                            message6.media = messageMedia;
                            message6.flags |= 512;
                            fu5.S(message6);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message6.message = tL_updateShortSentMessage.message;
                        }
                        if (!message6.entities.isEmpty()) {
                            message6.flags |= 128;
                        }
                        Integer num = (Integer) piaVar8.getMessagesController().S.get(Long.valueOf(message6.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(piaVar8.getMessagesStorage().U(message6.dialog_id, message6.out));
                            piaVar8.getMessagesController().S.put(Long.valueOf(message6.dialog_id), num);
                        }
                        message6.unread = num.intValue() < message6.id;
                        Utilities.d.b(new ay9(piaVar8, tL_updateShortSentMessage, (byte) 23));
                        arrayList4.add(message6);
                        i3 = s1;
                        fc7Var2 = fc7Var4;
                        i2 = 2;
                        z2 = false;
                        piaVar5 = piaVar8;
                    } else {
                        pia piaVar9 = piaVar7;
                        if (tLObject2 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject2;
                            ArrayList<TLRPC.Update> arrayList5 = updates3.updates;
                            ArrayList arrayList6 = new ArrayList();
                            boolean z9 = z7;
                            TLRPC.Updates updates4 = updates3;
                            TLRPC.Message message7 = null;
                            kp6 kp6Var3 = null;
                            int i11 = 0;
                            pia piaVar10 = piaVar9;
                            while (i11 < arrayList5.size()) {
                                TLRPC.Update update2 = arrayList5.get(i11);
                                boolean z10 = z9;
                                if (update2 instanceof TL_update.TL_updateNewMessage) {
                                    TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update2;
                                    TLRPC.Message message8 = tL_updateNewMessage.message;
                                    str2 = str5;
                                    if (message8.action != null) {
                                        piaVar3 = piaVar10;
                                        arrayList = arrayList5;
                                        arrayList2 = arrayList6;
                                        kp6Var = kp6Var3;
                                        updates = updates4;
                                        kp6Var3 = kp6Var;
                                    } else {
                                        arrayList4.add(message8);
                                        Utilities.d.b(new gga(piaVar10, tL_updateNewMessage, (byte) 0));
                                        arrayList5.remove(i11);
                                        i11--;
                                        piaVar3 = piaVar10;
                                        arrayList = arrayList5;
                                        updates = updates4;
                                        z9 = z10;
                                        message7 = message8;
                                        arrayList2 = arrayList6;
                                        i11++;
                                        arrayList5 = arrayList;
                                        str5 = str2;
                                        arrayList6 = arrayList2;
                                        piaVar10 = piaVar3;
                                        updates4 = updates;
                                    }
                                } else {
                                    str2 = str5;
                                    if (update2 instanceof TL_update.TL_updateNewEphemeralMessage) {
                                        TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update2;
                                        message7 = l74.b(tL_updateNewEphemeralMessage.message);
                                        arrayList4.add(message7);
                                        arrayList6.add(tL_updateNewEphemeralMessage.message);
                                        arrayList5.remove(i11);
                                        i11--;
                                        piaVar3 = piaVar10;
                                        arrayList = arrayList5;
                                        arrayList2 = arrayList6;
                                        updates = updates4;
                                    } else {
                                        if (update2 instanceof TL_update.TL_updateNewChannelMessage) {
                                            TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update2;
                                            ArrayList arrayList7 = arrayList6;
                                            kp6 kp6Var4 = kp6Var3;
                                            long U1 = pk7.U1(tL_updateNewChannelMessage);
                                            TLRPC.Chat M0 = piaVar10.getMessagesController().M0(Long.valueOf(U1));
                                            if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = U1;
                                                kp6Var2 = kp6Var4;
                                            } else {
                                                kp6Var2 = kp6Var4 == null ? new kp6() : kp6Var4;
                                                long E0 = fc7.E0(tL_updateNewChannelMessage.message);
                                                SparseArray sparseArray2 = (SparseArray) kp6Var2.f(E0);
                                                j = U1;
                                                if (sparseArray2 == null) {
                                                    sparseArray = new SparseArray();
                                                    kp6Var2.k(E0, sparseArray);
                                                } else {
                                                    sparseArray = sparseArray2;
                                                }
                                                TLRPC.MessageReplyHeader messageReplyHeader2 = tL_updateNewChannelMessage.message.reply_to;
                                                int i12 = messageReplyHeader2.reply_to_top_id;
                                                if (i12 == 0) {
                                                    i12 = messageReplyHeader2.reply_to_msg_id;
                                                }
                                                TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray.get(i12);
                                                if (messageReplies == null) {
                                                    messageReplies = new TLRPC.TL_messageReplies();
                                                    sparseArray.put(i12, messageReplies);
                                                }
                                                TLRPC.Peer peer = tL_updateNewChannelMessage.message.from_id;
                                                if (peer != null) {
                                                    messageReplies.recent_repliers.add(0, peer);
                                                }
                                                messageReplies.replies++;
                                            }
                                            TLRPC.Message message9 = tL_updateNewChannelMessage.message;
                                            arrayList4.add(message9);
                                            Utilities.d.b(new hga(piaVar10, tL_updateNewChannelMessage, (byte) 0));
                                            arrayList5.remove(i11);
                                            int i13 = i11 - 1;
                                            if (tL_updateNewChannelMessage.message.pinned) {
                                                updates = updates4;
                                                arrayList2 = arrayList7;
                                                i6 = i13;
                                                message4 = message9;
                                                arrayList = arrayList5;
                                                Utilities.d.b(new iga(piaVar10, tL_updateNewChannelMessage, j, (byte) 0));
                                            } else {
                                                updates = updates4;
                                                arrayList2 = arrayList7;
                                                i6 = i13;
                                                message4 = message9;
                                                arrayList = arrayList5;
                                            }
                                            kp6Var3 = kp6Var2;
                                            piaVar3 = piaVar10;
                                            message7 = message4;
                                            i11 = i6;
                                        } else {
                                            arrayList = arrayList5;
                                            arrayList2 = arrayList6;
                                            kp6Var = kp6Var3;
                                            updates = updates4;
                                            if (update2 instanceof TL_update.TL_updateNewScheduledMessage) {
                                                TL_update.TL_updateNewScheduledMessage tL_updateNewScheduledMessage = (TL_update.TL_updateNewScheduledMessage) update2;
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 < arrayList4.size()) {
                                                        if (((TLRPC.Message) arrayList4.get(i14)).id == tL_updateNewScheduledMessage.message.id) {
                                                            arrayList4.remove(i14);
                                                        } else {
                                                            i14++;
                                                        }
                                                    }
                                                }
                                                message7 = tL_updateNewScheduledMessage.message;
                                                arrayList4.add(message7);
                                                arrayList.remove(i11);
                                                i11--;
                                                piaVar3 = piaVar10;
                                                kp6Var3 = kp6Var;
                                                z9 = true;
                                                i11++;
                                                arrayList5 = arrayList;
                                                str5 = str2;
                                                arrayList6 = arrayList2;
                                                piaVar10 = piaVar3;
                                                updates4 = updates;
                                            } else {
                                                if (update2 instanceof TL_update.TL_updateQuickReplyMessage) {
                                                    bc9.f(piaVar10.currentAccount).j(update2, fc7.N1(fc7Var4.k), fc7.M1(fc7Var4.k));
                                                    message7 = ((TL_update.TL_updateQuickReplyMessage) update2).message;
                                                    arrayList4.add(message7);
                                                    arrayList.remove(i11);
                                                    i11--;
                                                } else if (update2 instanceof TL_update.TL_updateDeleteScheduledMessages) {
                                                    TL_update.TL_updateDeleteScheduledMessages tL_updateDeleteScheduledMessages = (TL_update.TL_updateDeleteScheduledMessages) update2;
                                                    if (fc7.E0(fc7Var4.k) == qi3.n(tL_updateDeleteScheduledMessages.peer)) {
                                                        ArrayList<Integer> arrayList8 = tL_updateDeleteScheduledMessages.messages;
                                                        int size = arrayList8.size();
                                                        int i15 = 0;
                                                        pia piaVar11 = piaVar10;
                                                        while (i15 < size) {
                                                            Integer num2 = arrayList8.get(i15);
                                                            i15++;
                                                            int intValue = num2.intValue();
                                                            ArrayList<Integer> arrayList9 = arrayList8;
                                                            pia piaVar12 = piaVar11;
                                                            int i16 = 0;
                                                            while (true) {
                                                                if (i16 >= arrayList4.size()) {
                                                                    break;
                                                                } else if (((TLRPC.Message) arrayList4.get(i16)).id == intValue) {
                                                                    arrayList4.remove(i16);
                                                                } else {
                                                                    i16++;
                                                                }
                                                            }
                                                            arrayList8 = arrayList9;
                                                            piaVar11 = piaVar12;
                                                        }
                                                        piaVar3 = piaVar11;
                                                        arrayList.remove(i11);
                                                        i11--;
                                                        kp6Var3 = kp6Var;
                                                    }
                                                }
                                                piaVar3 = piaVar10;
                                                kp6Var3 = kp6Var;
                                            }
                                        }
                                        z9 = false;
                                        i11++;
                                        arrayList5 = arrayList;
                                        str5 = str2;
                                        arrayList6 = arrayList2;
                                        piaVar10 = piaVar3;
                                        updates4 = updates;
                                    }
                                }
                                z9 = z10;
                                i11++;
                                arrayList5 = arrayList;
                                str5 = str2;
                                arrayList6 = arrayList2;
                                piaVar10 = piaVar3;
                                updates4 = updates;
                            }
                            pia piaVar13 = piaVar10;
                            ArrayList arrayList10 = arrayList6;
                            boolean z11 = z9;
                            String str6 = str5;
                            TLRPC.Updates updates5 = updates4;
                            ArrayList<TLRPC.Update> arrayList11 = arrayList5;
                            kp6 kp6Var5 = kp6Var3;
                            if (arrayList10.isEmpty()) {
                                r5 = 1;
                            } else {
                                r5 = 1;
                                piaVar13.getMessagesStorage().j1(arrayList10, true);
                            }
                            if (kp6Var5 != null) {
                                piaVar13.getMessagesStorage().e1(null, null, kp6Var5, r5);
                                xw7 notificationCenter = piaVar13.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r5] = null;
                                i4 = 2;
                                objArr[2] = kp6Var5;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i4 = 2;
                            }
                            if (message7 != null) {
                                fc7.E0(message7);
                                if (z8 && message7.date != 2147483646) {
                                    z11 = false;
                                }
                                fu5.S(message7);
                                if (!z11) {
                                    Integer num3 = (Integer) piaVar13.getMessagesController().S.get(Long.valueOf(message7.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(piaVar13.getMessagesStorage().U(message7.dialog_id, message7.out));
                                        piaVar13.getMessagesController().S.put(Long.valueOf(message7.dialog_id), num3);
                                    }
                                    message7.unread = num3.intValue() < message7.id;
                                }
                                TLRPC.Message message10 = fc7Var4.k;
                                message10.post_author = message7.post_author;
                                if ((message7.flags & 33554432) != 0) {
                                    message10.ttl_period = message7.ttl_period;
                                    message10.flags |= 33554432;
                                }
                                message10.entities = message7.entities;
                                int i17 = message7.quick_reply_shortcut_id;
                                message10.quick_reply_shortcut_id = i17;
                                if (i17 != 0) {
                                    message10.flags |= TLObject.FLAG_30;
                                }
                                TLRPC.Message message11 = message7;
                                i2 = i4;
                                piaVar13.y0(fc7Var4, message11, message7.id, Collections.singletonList(str6), false, -1, hashMap2);
                                fc7Var2 = fc7Var4;
                                piaVar2 = piaVar13;
                                i5 = fc7Var2.s1();
                                message6.id = message11.id;
                                z3 = false;
                            } else {
                                fc7Var2 = fc7Var4;
                                i2 = i4;
                                piaVar2 = piaVar13;
                                if (l21.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i18 = 0; i18 < arrayList11.size(); i18++) {
                                        sb.append(arrayList11.get(i18).getClass().getSimpleName());
                                        sb.append(", ");
                                    }
                                    zf4.b("can't find message in updates " + ((Object) sb));
                                }
                                i5 = 0;
                                z3 = true;
                            }
                            Utilities.d.b(new jga(piaVar2, updates5, (byte) 0));
                            i3 = i5;
                            z4 = z3;
                            z2 = z11;
                            piaVar4 = piaVar2;
                            if (!(fc7.r1(message6) instanceof TLRPC.TL_messageMediaGeoLive) && message6.via_bot_id == 0 && TextUtils.isEmpty(message6.via_bot_name)) {
                                qk6 locationController = piaVar4.getLocationController();
                                ArrayList arrayList12 = locationController.b;
                                kp6 kp6Var6 = locationController.a;
                                pk6 pk6Var = new pk6();
                                i = i2;
                                fc7Var = fc7Var2;
                                pk6Var.a = message6.dialog_id;
                                pk6Var.b = message6.id;
                                TLRPC.MessageMedia messageMedia3 = message6.media;
                                pk6Var.d = messageMedia3.period;
                                int i19 = messageMedia3.proximity_notification_radius;
                                pk6Var.f = i19;
                                pk6Var.g = i19;
                                int i20 = locationController.currentAccount;
                                pk6Var.e = i20;
                                pk6Var.h = new fc7(i20, message6, false, false);
                                if (pk6Var.d == Integer.MAX_VALUE) {
                                    pk6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                } else {
                                    pk6Var.c = locationController.getConnectionsManager().getCurrentTime() + pk6Var.d;
                                }
                                pk6 pk6Var2 = (pk6) kp6Var6.f(pk6Var.a);
                                i7 = i3;
                                kp6Var6.k(pk6Var.a, pk6Var);
                                if (pk6Var2 != null) {
                                    arrayList12.remove(pk6Var2);
                                }
                                arrayList12.add(pk6Var);
                                locationController.l(pk6Var, 0);
                                locationController.w = SystemClock.elapsedRealtime() - 25000;
                                bm.g3(new sz5(locationController, pk6Var2, pk6Var, (byte) 23));
                            } else {
                                i = i2;
                                fc7Var = fc7Var2;
                                i7 = i3;
                            }
                            if (z4) {
                                piaVar4.getStatsController().i(a.f(), 1, 1);
                                message6.send_state = 0;
                                message6.errorNewPriceStars = 0L;
                                message6.errorAllowedPriceStars = 0L;
                                if (z7 != z2) {
                                    ArrayList arrayList13 = new ArrayList();
                                    arrayList13.add(Integer.valueOf(i9));
                                    ArrayList arrayList14 = new ArrayList();
                                    fc7 fc7Var5 = fc7Var;
                                    arrayList14.add(new fc7(fc7Var5.K1, fc7Var5.k, true, true));
                                    z5 = z7;
                                    message3 = message6;
                                    piaVar4.getMessagesStorage().a.b(new vf1(piaVar4, arrayList4, z7, z2, message6, arrayList13, arrayList14, i9));
                                } else {
                                    boolean z12 = z7;
                                    message3 = message6;
                                    xw7 notificationCenter2 = piaVar4.getNotificationCenter();
                                    Integer valueOf = Integer.valueOf(i9);
                                    Integer valueOf2 = Integer.valueOf(message3.id);
                                    Long valueOf3 = Long.valueOf(message3.dialog_id);
                                    Integer valueOf4 = Integer.valueOf(i7);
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
                                    xw7 notificationCenter3 = piaVar4.getNotificationCenter();
                                    Integer valueOf6 = Integer.valueOf(i9);
                                    Integer valueOf7 = Integer.valueOf(message3.id);
                                    int i21 = i7;
                                    Long valueOf8 = Long.valueOf(message3.dialog_id);
                                    Integer valueOf9 = Integer.valueOf(i21);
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
                                    piaVar4.getMessagesStorage().a.b(new kga(piaVar4, z12, message3, i9, arrayList4, i21));
                                    z5 = z12;
                                }
                            } else {
                                z5 = z7;
                                message3 = message6;
                            }
                            z = z4;
                            piaVar = piaVar4;
                            r6 = z5;
                        } else {
                            fc7Var2 = fc7Var4;
                            i2 = 2;
                            z2 = z7;
                            i3 = 0;
                            piaVar5 = piaVar9;
                        }
                    }
                    z4 = false;
                    piaVar4 = piaVar5;
                    if (!(fc7.r1(message6) instanceof TLRPC.TL_messageMediaGeoLive)) {
                    }
                    i = i2;
                    fc7Var = fc7Var2;
                    i7 = i3;
                    if (z4) {
                    }
                    z = z4;
                    piaVar = piaVar4;
                    r6 = z5;
                } else {
                    fc7Var = fc7Var4;
                    pia piaVar14 = piaVar7;
                    message3 = message6;
                    i = 2;
                    r6 = z7;
                    dk.c0(piaVar14.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    z = true;
                    piaVar = piaVar14;
                }
                if (z) {
                    piaVar.getMessagesStorage().Q0(r6, message3);
                    message3.send_state = i;
                    if (tL_error2 != null && (str = tL_error2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        a9b.v(piaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = a9b.l(tLMethod2);
                        message3.errorNewPriceStars = Long.parseLong(tL_error2.text.substring(23));
                        a9b.v(piaVar.currentAccount, false).e0(Arrays.asList(fc7Var));
                        piaVar.getMessagesStorage().c2(fc7.E0(message3), message3);
                    }
                    piaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    piaVar.c0(message3.id);
                    piaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ sha(pia piaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fc7 fc7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = piaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = fc7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
