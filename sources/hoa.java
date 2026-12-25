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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class hoa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ epa b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ qh7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ hoa(epa epaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, qh7 qh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = epaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = qh7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x068a  */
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
        qh7 qh7Var;
        TLRPC.Message message3;
        int i;
        ?? r6;
        boolean z;
        epa epaVar;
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
        epa epaVar2;
        boolean z5;
        String str2;
        ArrayList<TLRPC.Update> arrayList;
        ArrayList arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        int i6;
        ArrayList<TLRPC.Update> arrayList3;
        epa epaVar3;
        boolean z6;
        boolean z7;
        switch (this.a) {
            case 0:
                epa epaVar4 = this.b;
                TLRPC.TL_error tL_error = this.d;
                TLRPC.Message message4 = this.e;
                TLObject tLObject = this.f;
                qh7 qh7Var2 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLMethod tLMethod = this.s;
                if (tL_error != null) {
                    el.c0(epaVar4.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    epaVar4.h0(message4.id, z8);
                    epaVar4.k0(qh7Var2);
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
                            vh9.f(epaVar4.currentAccount).j(update, qh7.N1(message4), qh7.M1(message4));
                            message2 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                        }
                        message = message2;
                        if (message != null) {
                            sz5.S(message);
                            epaVar4.y0(qh7Var2, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new moa(epaVar4, updates2, message4, z8, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new moa(epaVar4, updates2, message4, z8, (byte) 1));
                }
            default:
                epa epaVar5 = this.b;
                boolean z9 = this.c;
                TLRPC.TL_error tL_error2 = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject2 = this.f;
                qh7 qh7Var3 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLMethod tLMethod2 = this.s;
                if (tL_error2 == null) {
                    int i8 = message5.id;
                    ArrayList arrayList5 = new ArrayList();
                    boolean z10 = message5.date == 2147483646;
                    if (tLObject2 instanceof TLRPC.TL_updateShortSentMessage) {
                        TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) tLObject2;
                        i2 = i8;
                        epaVar5.y0(qh7Var3, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        epa epaVar6 = epaVar5;
                        int s1 = qh7Var3.s1();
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
                            sz5.S(message5);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message5.message = tL_updateShortSentMessage.message;
                        }
                        if (!message5.entities.isEmpty()) {
                            message5.flags |= 128;
                        }
                        Integer num = (Integer) epaVar6.getMessagesController().V.get(Long.valueOf(message5.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(epaVar6.getMessagesStorage().U(message5.dialog_id, message5.out));
                            epaVar6.getMessagesController().V.put(Long.valueOf(message5.dialog_id), num);
                        }
                        message5.unread = num.intValue() < message5.id;
                        Utilities.d.b(new yka(epaVar6, tL_updateShortSentMessage, (byte) 1));
                        arrayList5.add(message5);
                        i4 = s1;
                        qh7Var = qh7Var3;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        epaVar3 = epaVar6;
                    } else {
                        i2 = i8;
                        epa epaVar7 = epaVar5;
                        if (tLObject2 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject2;
                            ArrayList<TLRPC.Update> arrayList6 = updates3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            jv6 jv6Var = null;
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
                                        Utilities.d.b(new wma(epaVar7, tL_updateNewMessage, (byte) 0));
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
                                        TLRPC.TL_message b = ob4.b(tL_updateNewEphemeralMessage.message);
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
                                            long W1 = cq7.W1(tL_updateNewChannelMessage);
                                            TLRPC.Chat O0 = epaVar7.getMessagesController().O0(Long.valueOf(W1));
                                            if (!(O0 == null || O0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = W1;
                                            } else {
                                                if (jv6Var == null) {
                                                    jv6Var = new jv6();
                                                }
                                                j = W1;
                                                long E0 = qh7.E0(tL_updateNewChannelMessage.message);
                                                SparseArray sparseArray = (SparseArray) jv6Var.f(E0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    jv6Var.k(E0, sparseArray);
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
                                            jv6 jv6Var2 = jv6Var;
                                            TLRPC.Message message8 = tL_updateNewChannelMessage.message;
                                            arrayList5.add(message8);
                                            Utilities.d.b(new xma(epaVar7, tL_updateNewChannelMessage, (byte) 0));
                                            arrayList6.remove(i10);
                                            int i12 = i10 - 1;
                                            if (tL_updateNewChannelMessage.message.pinned) {
                                                arrayList3 = arrayList6;
                                                long j2 = j;
                                                i6 = i12;
                                                arrayList2 = arrayList8;
                                                message6 = message8;
                                                Utilities.d.b(new yma(epaVar7, tL_updateNewChannelMessage, j2, (byte) 0));
                                            } else {
                                                i6 = i12;
                                                arrayList3 = arrayList6;
                                                arrayList2 = arrayList8;
                                                message6 = message8;
                                            }
                                            arrayList = arrayList3;
                                            jv6Var = jv6Var2;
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
                                                vh9.f(epaVar7.currentAccount).j(update2, qh7.N1(qh7Var3.k), qh7.M1(qh7Var3.k));
                                                TLRPC.Message message10 = ((TL_update.TL_updateQuickReplyMessage) update2).message;
                                                arrayList5.add(message10);
                                                arrayList.remove(i10);
                                                i10--;
                                                message6 = message10;
                                            } else if (update2 instanceof TL_update.TL_updateDeleteScheduledMessages) {
                                                TL_update.TL_updateDeleteScheduledMessages tL_updateDeleteScheduledMessages = (TL_update.TL_updateDeleteScheduledMessages) update2;
                                                if (qh7.E0(qh7Var3.k) == im3.n(tL_updateDeleteScheduledMessages.peer)) {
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
                                epaVar7.getMessagesStorage().j1(arrayList12, true);
                            }
                            if (jv6Var != null) {
                                epaVar7.getMessagesStorage().e1(null, null, jv6Var, r62);
                                v28 notificationCenter = epaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r62] = null;
                                i3 = 2;
                                objArr[2] = jv6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i3 = 2;
                            }
                            TLRPC.Message message11 = message6;
                            if (message11 != null) {
                                qh7.E0(message11);
                                if (z10 && message11.date != 2147483646) {
                                    z12 = false;
                                }
                                sz5.S(message11);
                                if (!z12) {
                                    Integer num3 = (Integer) epaVar7.getMessagesController().V.get(Long.valueOf(message11.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(epaVar7.getMessagesStorage().U(message11.dialog_id, message11.out));
                                        epaVar7.getMessagesController().V.put(Long.valueOf(message11.dialog_id), num3);
                                    }
                                    message11.unread = num3.intValue() < message11.id;
                                }
                                TLRPC.Message message12 = qh7Var3.k;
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
                                epaVar7.y0(qh7Var3, message11, message11.id, Collections.singletonList(str6), false, -1, hashMap2);
                                qh7Var = qh7Var3;
                                epaVar2 = epaVar7;
                                i5 = qh7Var.s1();
                                message5.id = message11.id;
                                z4 = false;
                            } else {
                                qh7Var = qh7Var3;
                                updates = updates5;
                                if (e41.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i17 = 0; i17 < arrayList11.size(); i17++) {
                                        sb.append(arrayList11.get(i17).getClass().getSimpleName());
                                        sb.append(", ");
                                    }
                                    rk4.b("can't find message in updates " + ((Object) sb));
                                }
                                i5 = 0;
                                z4 = true;
                                epaVar2 = epaVar7;
                            }
                            z2 = z12;
                            Utilities.d.b(new zma(epaVar2, updates, (byte) 0));
                            i4 = i5;
                            z3 = z4;
                            epaVar3 = epaVar2;
                        } else {
                            qh7Var = qh7Var3;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            epaVar3 = epaVar7;
                        }
                    }
                    if ((qh7.r1(message5) instanceof TLRPC.TL_messageMediaGeoLive) && message5.via_bot_id == 0 && TextUtils.isEmpty(message5.via_bot_name)) {
                        pq6 locationController = epaVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        jv6 jv6Var3 = locationController.a;
                        oq6 oq6Var = new oq6();
                        i = i3;
                        oq6Var.a = message5.dialog_id;
                        oq6Var.b = message5.id;
                        TLRPC.MessageMedia messageMedia3 = message5.media;
                        oq6Var.d = messageMedia3.period;
                        int i18 = messageMedia3.proximity_notification_radius;
                        oq6Var.f = i18;
                        oq6Var.g = i18;
                        int i19 = locationController.currentAccount;
                        oq6Var.e = i19;
                        z6 = z3;
                        oq6Var.h = new qh7(i19, message5, false, false);
                        if (oq6Var.d == Integer.MAX_VALUE) {
                            oq6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            oq6Var.c = locationController.getConnectionsManager().getCurrentTime() + oq6Var.d;
                        }
                        oq6 oq6Var2 = (oq6) jv6Var3.f(oq6Var.a);
                        jv6Var3.k(oq6Var.a, oq6Var);
                        if (oq6Var2 != null) {
                            arrayList13.remove(oq6Var2);
                        }
                        arrayList13.add(oq6Var);
                        locationController.l(oq6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        cn.g3(new h56(locationController, oq6Var2, oq6Var, (byte) 24));
                    } else {
                        z6 = z3;
                        i = i3;
                    }
                    if (z6) {
                        z7 = z9;
                        message3 = message5;
                    } else {
                        epaVar3.getStatsController().i(a.f(), 1, 1);
                        message5.send_state = 0;
                        message5.errorNewPriceStars = 0L;
                        message5.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new qh7(qh7Var.K1, qh7Var.k, true, true));
                            z7 = z9;
                            message3 = message5;
                            epaVar3.getMessagesStorage().a.b(new oh1(epaVar3, arrayList5, z9, z2, message5, arrayList14, arrayList15, i2));
                        } else {
                            boolean z13 = z9;
                            message3 = message5;
                            int i20 = i2;
                            v28 notificationCenter2 = epaVar3.getNotificationCenter();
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
                            v28 notificationCenter3 = epaVar3.getNotificationCenter();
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
                            epaVar3.getMessagesStorage().a.b(new ana(epaVar3, z13, message3, i20, arrayList5, i4));
                            z7 = z13;
                        }
                    }
                    z = z6;
                    epaVar = epaVar3;
                    r6 = z7;
                } else {
                    qh7Var = qh7Var3;
                    epa epaVar8 = epaVar5;
                    message3 = message5;
                    i = 2;
                    r6 = z9;
                    el.c0(epaVar8.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    z = true;
                    epaVar = epaVar8;
                }
                if (z) {
                    epaVar.getMessagesStorage().Q0(r6, message3);
                    message3.send_state = i;
                    if (tL_error2 != null && (str = tL_error2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        zfb.v(epaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = zfb.l(tLMethod2);
                        message3.errorNewPriceStars = Long.parseLong(tL_error2.text.substring(23));
                        zfb.v(epaVar.currentAccount, false).e0(Arrays.asList(qh7Var));
                        epaVar.getMessagesStorage().c2(qh7.E0(message3), message3);
                    }
                    epaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    epaVar.c0(message3.id);
                    epaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hoa(epa epaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, qh7 qh7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = epaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = qh7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
