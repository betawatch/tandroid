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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class rna implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ noa b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ ug7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLObject s;

    public /* synthetic */ rna(noa noaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, ug7 ug7Var, String str, HashMap hashMap, boolean z, TLObject tLObject2) {
        this.b = noaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = ug7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0693  */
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
        ug7 ug7Var;
        TLRPC.Message message3;
        int i;
        ?? r6;
        TLRPC.TL_error tL_error;
        boolean z;
        noa noaVar;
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
        noa noaVar2;
        boolean z5;
        String str2;
        ArrayList<TLRPC.Update> arrayList;
        ArrayList arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        int i6;
        ArrayList<TLRPC.Update> arrayList3;
        noa noaVar3;
        TLRPC.TL_error tL_error2;
        ArrayList arrayList4;
        boolean z6;
        switch (this.a) {
            case 0:
                noa noaVar4 = this.b;
                TLRPC.TL_error tL_error3 = this.d;
                TLRPC.Message message4 = this.e;
                TLObject tLObject = this.f;
                ug7 ug7Var2 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z7 = this.c;
                TLObject tLObject2 = this.s;
                if (tL_error3 != null) {
                    ek.c0(noaVar4.currentAccount, tL_error3, null, tLObject2, new Object[0]);
                    noaVar4.h0(message4.id, z7);
                    noaVar4.k0(ug7Var2);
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
                            bh9.f(noaVar4.currentAccount).j(update, ug7.K1(message4), ug7.J1(message4));
                            message2 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                        }
                        message = message2;
                        if (message != null) {
                            py5.S(message);
                            noaVar4.y0(ug7Var2, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new ama(noaVar4, updates2, message4, z7, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new ama(noaVar4, updates2, message4, z7, (byte) 1));
                }
            default:
                noa noaVar5 = this.b;
                boolean z8 = this.c;
                TLRPC.TL_error tL_error4 = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject3 = this.f;
                ug7 ug7Var3 = this.h;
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
                        noaVar5.y0(ug7Var3, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        noa noaVar6 = noaVar5;
                        int p1 = ug7Var3.p1();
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
                            py5.S(message5);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message5.message = tL_updateShortSentMessage.message;
                        }
                        if (!message5.entities.isEmpty()) {
                            message5.flags |= 128;
                        }
                        Integer num = (Integer) noaVar6.getMessagesController().V.get(Long.valueOf(message5.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(noaVar6.getMessagesStorage().U(message5.dialog_id, message5.out));
                            noaVar6.getMessagesController().V.put(Long.valueOf(message5.dialog_id), num);
                        }
                        message5.unread = num.intValue() < message5.id;
                        Utilities.d.b(new gka(noaVar6, tL_updateShortSentMessage, (byte) 1));
                        arrayList6.add(message5);
                        i4 = p1;
                        ug7Var = ug7Var3;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        noaVar3 = noaVar6;
                    } else {
                        i2 = i8;
                        noa noaVar7 = noaVar5;
                        if (tLObject3 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject3;
                            ArrayList<TLRPC.Update> arrayList7 = updates3.updates;
                            ArrayList arrayList8 = new ArrayList();
                            boolean z10 = z8;
                            cu6 cu6Var = null;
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
                                        Utilities.d.b(new dma(noaVar7, tL_updateNewMessage, (byte) 0));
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
                                        TLRPC.TL_message b = ja4.b(tL_updateNewEphemeralMessage.message);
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
                                            long S1 = ep7.S1(tL_updateNewChannelMessage);
                                            TLRPC.Chat M0 = noaVar7.getMessagesController().M0(Long.valueOf(S1));
                                            if (!(M0 == null || M0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = S1;
                                            } else {
                                                if (cu6Var == null) {
                                                    cu6Var = new cu6();
                                                }
                                                j = S1;
                                                long B0 = ug7.B0(tL_updateNewChannelMessage.message);
                                                SparseArray sparseArray = (SparseArray) cu6Var.f(B0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    cu6Var.k(B0, sparseArray);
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
                                            cu6 cu6Var2 = cu6Var;
                                            TLRPC.Message message8 = tL_updateNewChannelMessage.message;
                                            arrayList6.add(message8);
                                            Utilities.d.b(new ema(noaVar7, tL_updateNewChannelMessage, (byte) 0));
                                            arrayList7.remove(i10);
                                            int i12 = i10 - 1;
                                            if (tL_updateNewChannelMessage.message.pinned) {
                                                arrayList3 = arrayList7;
                                                long j2 = j;
                                                i6 = i12;
                                                arrayList2 = arrayList9;
                                                message6 = message8;
                                                Utilities.d.b(new fma(noaVar7, tL_updateNewChannelMessage, j2, (byte) 0));
                                            } else {
                                                i6 = i12;
                                                arrayList3 = arrayList7;
                                                arrayList2 = arrayList9;
                                                message6 = message8;
                                            }
                                            arrayList = arrayList3;
                                            cu6Var = cu6Var2;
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
                                                bh9.f(noaVar7.currentAccount).j(update2, ug7.K1(ug7Var3.k), ug7.J1(ug7Var3.k));
                                                TLRPC.Message message10 = ((TL_update.TL_updateQuickReplyMessage) update2).message;
                                                arrayList6.add(message10);
                                                arrayList.remove(i10);
                                                i10--;
                                                message6 = message10;
                                            } else if (update2 instanceof TL_update.TL_updateDeleteScheduledMessages) {
                                                TL_update.TL_updateDeleteScheduledMessages tL_updateDeleteScheduledMessages = (TL_update.TL_updateDeleteScheduledMessages) update2;
                                                if (ug7.B0(ug7Var3.k) == gl3.n(tL_updateDeleteScheduledMessages.peer)) {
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
                                noaVar7.getMessagesStorage().j1(arrayList13, true);
                            }
                            if (cu6Var != null) {
                                noaVar7.getMessagesStorage().e1(null, null, cu6Var, r62);
                                v18 notificationCenter = noaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r62] = null;
                                i3 = 2;
                                objArr[2] = cu6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i3 = 2;
                            }
                            TLRPC.Message message11 = message6;
                            if (message11 != null) {
                                ug7.B0(message11);
                                if (z9 && message11.date != 2147483646) {
                                    z11 = false;
                                }
                                py5.S(message11);
                                if (!z11) {
                                    Integer num3 = (Integer) noaVar7.getMessagesController().V.get(Long.valueOf(message11.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(noaVar7.getMessagesStorage().U(message11.dialog_id, message11.out));
                                        noaVar7.getMessagesController().V.put(Long.valueOf(message11.dialog_id), num3);
                                    }
                                    message11.unread = num3.intValue() < message11.id;
                                }
                                TLRPC.Message message12 = ug7Var3.k;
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
                                noaVar7.y0(ug7Var3, message11, message11.id, Collections.singletonList(str6), false, -1, hashMap2);
                                ug7Var = ug7Var3;
                                noaVar2 = noaVar7;
                                i5 = ug7Var.p1();
                                message5.id = message11.id;
                                z4 = false;
                            } else {
                                ug7Var = ug7Var3;
                                updates = updates5;
                                if (g31.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i17 = 0; i17 < arrayList12.size(); i17++) {
                                        sb.append(arrayList12.get(i17).getClass().getSimpleName());
                                        sb.append(", ");
                                    }
                                    pj4.b("can't find message in updates " + ((Object) sb));
                                }
                                i5 = 0;
                                z4 = true;
                                noaVar2 = noaVar7;
                            }
                            z2 = z11;
                            Utilities.d.b(new gma(noaVar2, updates, (byte) 0));
                            i4 = i5;
                            z3 = z4;
                            noaVar3 = noaVar2;
                        } else {
                            ug7Var = ug7Var3;
                            i3 = 2;
                            z2 = z8;
                            z3 = false;
                            i4 = 0;
                            noaVar3 = noaVar7;
                        }
                    }
                    i = i3;
                    if ((ug7.o1(message5) instanceof TLRPC.TL_messageMediaGeoLive) && message5.via_bot_id == 0 && TextUtils.isEmpty(message5.via_bot_name)) {
                        jp6 locationController = noaVar3.getLocationController();
                        ArrayList arrayList14 = locationController.b;
                        cu6 cu6Var3 = locationController.a;
                        ip6 ip6Var = new ip6();
                        ip6Var.a = message5.dialog_id;
                        ip6Var.b = message5.id;
                        TLRPC.MessageMedia messageMedia3 = message5.media;
                        ip6Var.d = messageMedia3.period;
                        int i18 = messageMedia3.proximity_notification_radius;
                        ip6Var.f = i18;
                        ip6Var.g = i18;
                        int i19 = locationController.currentAccount;
                        ip6Var.e = i19;
                        ip6Var.h = new ug7(i19, message5, false, false);
                        if (ip6Var.d == Integer.MAX_VALUE) {
                            ip6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            ip6Var.c = locationController.getConnectionsManager().getCurrentTime() + ip6Var.d;
                        }
                        ip6 ip6Var2 = (ip6) cu6Var3.f(ip6Var.a);
                        tL_error2 = tL_error4;
                        arrayList4 = arrayList6;
                        cu6Var3.k(ip6Var.a, ip6Var);
                        if (ip6Var2 != null) {
                            arrayList14.remove(ip6Var2);
                        }
                        arrayList14.add(ip6Var);
                        locationController.l(ip6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        cm.f3(new t46(locationController, ip6Var2, ip6Var, (byte) 22));
                    } else {
                        tL_error2 = tL_error4;
                        arrayList4 = arrayList6;
                    }
                    if (z3) {
                        z6 = z8;
                        message3 = message5;
                    } else {
                        noaVar3.getStatsController().i(a.f(), 1, 1);
                        message5.send_state = 0;
                        message5.errorNewPriceStars = 0L;
                        message5.errorAllowedPriceStars = 0L;
                        if (z8 != z2) {
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(Integer.valueOf(i2));
                            ArrayList arrayList16 = new ArrayList();
                            arrayList16.add(new ug7(ug7Var.K1, ug7Var.k, true, true));
                            iu3 iu3Var = noaVar3.getMessagesStorage().a;
                            sg1 sg1Var = new sg1(noaVar3, arrayList4, z8, z2, message5, arrayList15, arrayList16, i2);
                            z6 = z8;
                            message3 = message5;
                            iu3Var.b(sg1Var);
                        } else {
                            boolean z12 = z8;
                            ArrayList arrayList17 = arrayList4;
                            message3 = message5;
                            int i20 = i2;
                            v18 notificationCenter2 = noaVar3.getNotificationCenter();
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
                            v18 notificationCenter3 = noaVar3.getNotificationCenter();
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
                            noaVar3.getMessagesStorage().a.b(new hma(noaVar3, z12, message3, i20, arrayList17, i4));
                            z6 = z12;
                        }
                    }
                    z = z3;
                    tL_error = tL_error2;
                    noaVar = noaVar3;
                    r6 = z6;
                } else {
                    ug7Var = ug7Var3;
                    noa noaVar8 = noaVar5;
                    message3 = message5;
                    i = 2;
                    r6 = z8;
                    tL_error = tL_error4;
                    ek.c0(noaVar8.currentAccount, tL_error, null, tLObject4, new Object[0]);
                    z = true;
                    noaVar = noaVar8;
                }
                if (z) {
                    noaVar.getMessagesStorage().Q0(r6, message3);
                    message3.send_state = i;
                    if (tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        afb.v(noaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = afb.l(tLObject4);
                        message3.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                        afb.v(noaVar.currentAccount, false).e0(Arrays.asList(ug7Var));
                        noaVar.getMessagesStorage().c2(ug7.B0(message3), message3);
                    }
                    noaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    noaVar.c0(message3.id);
                    noaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ rna(noa noaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, ug7 ug7Var, HashMap hashMap, String str, TLObject tLObject2) {
        this.b = noaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = ug7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLObject2;
    }
}
