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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class hpa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ eqa b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ fi7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ hpa(eqa eqaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fi7 fi7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = eqaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = fi7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06bf  */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v87 */
    /* JADX WARN: Type inference failed for: r6v9, types: [boolean, int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Message message;
        TLRPC.Message message2;
        ?? r6;
        fi7 fi7Var;
        TLRPC.Message message3;
        int i;
        TLMethod tLMethod;
        boolean z;
        eqa eqaVar;
        String str;
        int i2;
        TLMethod tLMethod2;
        char c;
        fi7 fi7Var2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        ?? r10;
        int i5;
        boolean z4;
        int i6;
        eqa eqaVar2;
        String str2;
        ArrayList arrayList;
        boolean z5;
        TLRPC.Updates updates;
        TLMethod tLMethod3;
        ArrayList<TLRPC.Update> arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        boolean z6;
        TLRPC.Message message4;
        eqa eqaVar3;
        ArrayList arrayList3;
        boolean z7;
        switch (this.a) {
            case 0:
                eqa eqaVar4 = this.b;
                TLRPC.TL_error tL_error = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject = this.f;
                fi7 fi7Var3 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLMethod tLMethod4 = this.s;
                if (tL_error != null) {
                    el.c0(eqaVar4.currentAccount, tL_error, null, tLMethod4, new Object[0]);
                    eqaVar4.h0(message5.id, z8);
                    eqaVar4.k0(fi7Var3);
                    break;
                } else {
                    String str4 = message5.attachPath;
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
                            vi9.f(eqaVar4.currentAccount).j(update, fi7.N1(message5), fi7.M1(message5));
                            message2 = ((TL_update.TL_updateQuickReplyMessage) update).message;
                        }
                        message = message2;
                        if (message != null) {
                            wz5.S(message);
                            eqaVar4.y0(fi7Var3, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new mpa(eqaVar4, updates2, message5, z8, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new mpa(eqaVar4, updates2, message5, z8, (byte) 1));
                }
            default:
                eqa eqaVar5 = this.b;
                boolean z9 = this.c;
                TLRPC.TL_error tL_error2 = this.d;
                TLRPC.Message message6 = this.e;
                TLObject tLObject2 = this.f;
                fi7 fi7Var4 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLMethod tLMethod5 = this.s;
                if (tL_error2 == null) {
                    int i8 = message6.id;
                    ArrayList arrayList5 = new ArrayList();
                    boolean z10 = message6.date == 2147483646;
                    if (tLObject2 instanceof TLRPC.TL_updateShortSentMessage) {
                        TLRPC.TL_updateShortSentMessage tL_updateShortSentMessage = (TLRPC.TL_updateShortSentMessage) tLObject2;
                        i2 = i8;
                        eqaVar5.y0(fi7Var4, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        eqa eqaVar6 = eqaVar5;
                        int s1 = fi7Var4.s1();
                        int i9 = tL_updateShortSentMessage.id;
                        message6.id = i9;
                        message6.local_id = i9;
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
                            wz5.S(message6);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message6.message = tL_updateShortSentMessage.message;
                        }
                        if (!message6.entities.isEmpty()) {
                            message6.flags |= 128;
                        }
                        Integer num = (Integer) eqaVar6.getMessagesController().V.get(Long.valueOf(message6.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(eqaVar6.getMessagesStorage().U(message6.dialog_id, message6.out));
                            eqaVar6.getMessagesController().V.put(Long.valueOf(message6.dialog_id), num);
                        }
                        message6.unread = num.intValue() < message6.id;
                        Utilities.d.b(new aha(eqaVar6, tL_updateShortSentMessage, (byte) 5));
                        arrayList5.add(message6);
                        tLMethod2 = tLMethod5;
                        c = 5;
                        i4 = s1;
                        fi7Var2 = fi7Var4;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        eqaVar3 = eqaVar6;
                    } else {
                        i2 = i8;
                        eqa eqaVar7 = eqaVar5;
                        if (tLObject2 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject2;
                            ArrayList<TLRPC.Update> arrayList6 = updates3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            c = 5;
                            TLRPC.Updates updates4 = updates3;
                            TLRPC.Message message7 = null;
                            mv6 mv6Var = null;
                            int i10 = 0;
                            while (i10 < arrayList6.size()) {
                                TLRPC.Update update2 = arrayList6.get(i10);
                                boolean z12 = z11;
                                if (update2 instanceof TL_update.TL_updateNewMessage) {
                                    TL_update.TL_updateNewMessage tL_updateNewMessage = (TL_update.TL_updateNewMessage) update2;
                                    TLRPC.Message message8 = tL_updateNewMessage.message;
                                    str2 = str5;
                                    if (message8.action != null) {
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        updates = updates4;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        z11 = z12;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        updates4 = updates;
                                        z10 = z5;
                                    } else {
                                        arrayList5.add(message8);
                                        Utilities.d.b(new wna(eqaVar7, tL_updateNewMessage, (byte) 0));
                                        arrayList6.remove(i10);
                                        i10--;
                                        z5 = z10;
                                        updates = updates4;
                                        z11 = z12;
                                        message7 = message8;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        arrayList = arrayList7;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        updates4 = updates;
                                        z10 = z5;
                                    }
                                } else {
                                    str2 = str5;
                                    if (update2 instanceof TL_update.TL_updateNewEphemeralMessage) {
                                        TL_update.TL_updateNewEphemeralMessage tL_updateNewEphemeralMessage = (TL_update.TL_updateNewEphemeralMessage) update2;
                                        message7 = qb4.b(tL_updateNewEphemeralMessage.message);
                                        arrayList5.add(message7);
                                        arrayList7.add(tL_updateNewEphemeralMessage.message);
                                        arrayList6.remove(i10);
                                        i10--;
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        updates = updates4;
                                        z11 = z12;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                    } else {
                                        if (update2 instanceof TL_update.TL_updateNewChannelMessage) {
                                            TL_update.TL_updateNewChannelMessage tL_updateNewChannelMessage = (TL_update.TL_updateNewChannelMessage) update2;
                                            ArrayList arrayList8 = arrayList7;
                                            long V1 = pq7.V1(tL_updateNewChannelMessage);
                                            TLRPC.Chat N0 = eqaVar7.getMessagesController().N0(Long.valueOf(V1));
                                            if (!(N0 == null || N0.megagroup) || (messageReplyHeader = tL_updateNewChannelMessage.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = V1;
                                                z6 = true;
                                            } else {
                                                if (mv6Var == null) {
                                                    mv6Var = new mv6();
                                                }
                                                j = V1;
                                                long E0 = fi7.E0(tL_updateNewChannelMessage.message);
                                                SparseArray sparseArray = (SparseArray) mv6Var.f(E0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    mv6Var.k(E0, sparseArray);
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
                                                z6 = true;
                                                messageReplies.replies++;
                                            }
                                            mv6 mv6Var2 = mv6Var;
                                            TLRPC.Message message9 = tL_updateNewChannelMessage.message;
                                            arrayList5.add(message9);
                                            Utilities.d.b(new xna(eqaVar7, tL_updateNewChannelMessage, (byte) 0));
                                            arrayList6.remove(i10);
                                            i10--;
                                            if (tL_updateNewChannelMessage.message.pinned) {
                                                z5 = z10;
                                                updates = updates4;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                message4 = message9;
                                                long j2 = j;
                                                arrayList = arrayList8;
                                                Utilities.d.b(new yna(eqaVar7, tL_updateNewChannelMessage, j2, (byte) 0));
                                            } else {
                                                z5 = z10;
                                                updates = updates4;
                                                arrayList = arrayList8;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                message4 = message9;
                                            }
                                            mv6Var = mv6Var2;
                                            message7 = message4;
                                        } else {
                                            arrayList = arrayList7;
                                            z5 = z10;
                                            updates = updates4;
                                            tLMethod3 = tLMethod5;
                                            arrayList2 = arrayList6;
                                            if (update2 instanceof TL_update.TL_updateNewScheduledMessage) {
                                                TL_update.TL_updateNewScheduledMessage tL_updateNewScheduledMessage = (TL_update.TL_updateNewScheduledMessage) update2;
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 < arrayList5.size()) {
                                                        if (((TLRPC.Message) arrayList5.get(i12)).id == tL_updateNewScheduledMessage.message.id) {
                                                            arrayList5.remove(i12);
                                                        } else {
                                                            i12++;
                                                        }
                                                    }
                                                }
                                                message7 = tL_updateNewScheduledMessage.message;
                                                arrayList5.add(message7);
                                                arrayList2.remove(i10);
                                                i10--;
                                                z11 = true;
                                            } else {
                                                if (update2 instanceof TL_update.TL_updateQuickReplyMessage) {
                                                    vi9.f(eqaVar7.currentAccount).j(update2, fi7.N1(fi7Var4.k), fi7.M1(fi7Var4.k));
                                                    message7 = ((TL_update.TL_updateQuickReplyMessage) update2).message;
                                                    arrayList5.add(message7);
                                                    arrayList2.remove(i10);
                                                    i10--;
                                                } else if (update2 instanceof TL_update.TL_updateDeleteScheduledMessages) {
                                                    TL_update.TL_updateDeleteScheduledMessages tL_updateDeleteScheduledMessages = (TL_update.TL_updateDeleteScheduledMessages) update2;
                                                    if (fi7.E0(fi7Var4.k) == km3.n(tL_updateDeleteScheduledMessages.peer)) {
                                                        ArrayList<Integer> arrayList9 = tL_updateDeleteScheduledMessages.messages;
                                                        int size = arrayList9.size();
                                                        int i13 = 0;
                                                        while (i13 < size) {
                                                            Integer num2 = arrayList9.get(i13);
                                                            i13++;
                                                            int intValue = num2.intValue();
                                                            ArrayList<Integer> arrayList10 = arrayList9;
                                                            int i14 = 0;
                                                            while (true) {
                                                                if (i14 >= arrayList5.size()) {
                                                                    break;
                                                                } else if (((TLRPC.Message) arrayList5.get(i14)).id == intValue) {
                                                                    arrayList5.remove(i14);
                                                                } else {
                                                                    i14++;
                                                                }
                                                            }
                                                            arrayList9 = arrayList10;
                                                        }
                                                        arrayList2.remove(i10);
                                                        i10--;
                                                    }
                                                }
                                                z11 = z12;
                                            }
                                        }
                                        z11 = false;
                                    }
                                    i10++;
                                    arrayList6 = arrayList2;
                                    tLMethod5 = tLMethod3;
                                    str5 = str2;
                                    arrayList7 = arrayList;
                                    updates4 = updates;
                                    z10 = z5;
                                }
                            }
                            ArrayList arrayList11 = arrayList7;
                            boolean z13 = z11;
                            String str6 = str5;
                            boolean z14 = z10;
                            TLRPC.Updates updates5 = updates4;
                            tLMethod2 = tLMethod5;
                            ArrayList<TLRPC.Update> arrayList12 = arrayList6;
                            if (arrayList11.isEmpty()) {
                                r10 = 1;
                            } else {
                                r10 = 1;
                                eqaVar7.getMessagesStorage().j1(arrayList11, true);
                            }
                            if (mv6Var != null) {
                                eqaVar7.getMessagesStorage().e1(null, null, mv6Var, r10);
                                j38 notificationCenter = eqaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r10] = null;
                                i5 = 2;
                                objArr[2] = mv6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i5 = 2;
                            }
                            if (message7 != null) {
                                fi7.E0(message7);
                                if (z14 && message7.date != 2147483646) {
                                    z13 = false;
                                }
                                wz5.S(message7);
                                if (!z13) {
                                    Integer num3 = (Integer) eqaVar7.getMessagesController().V.get(Long.valueOf(message7.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(eqaVar7.getMessagesStorage().U(message7.dialog_id, message7.out));
                                        eqaVar7.getMessagesController().V.put(Long.valueOf(message7.dialog_id), num3);
                                    }
                                    message7.unread = num3.intValue() < message7.id ? r10 : false;
                                }
                                TLRPC.Message message10 = fi7Var4.k;
                                message10.post_author = message7.post_author;
                                if ((message7.flags & 33554432) != 0) {
                                    message10.ttl_period = message7.ttl_period;
                                    message10.flags |= 33554432;
                                }
                                message10.entities = message7.entities;
                                int i15 = message7.quick_reply_shortcut_id;
                                message10.quick_reply_shortcut_id = i15;
                                if (i15 != 0) {
                                    message10.flags |= TLObject.FLAG_30;
                                }
                                TLRPC.Message message11 = message7;
                                i3 = i5;
                                eqaVar7.y0(fi7Var4, message11, message7.id, Collections.singletonList(str6), false, -1, hashMap2);
                                eqaVar2 = eqaVar7;
                                fi7Var2 = fi7Var4;
                                i6 = fi7Var2.s1();
                                message6.id = message11.id;
                                z4 = false;
                            } else {
                                boolean z15 = r10;
                                fi7Var2 = fi7Var4;
                                i3 = i5;
                                if (g41.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i16 = 0; i16 < arrayList12.size(); i16++) {
                                        sb.append(arrayList12.get(i16).getClass().getSimpleName());
                                        sb.append(", ");
                                    }
                                    tk4.b("can't find message in updates " + ((Object) sb));
                                }
                                z4 = z15;
                                i6 = 0;
                                eqaVar2 = eqaVar7;
                            }
                            z2 = z13;
                            Utilities.d.b(new zna(eqaVar2, updates5, (byte) 0));
                            i4 = i6;
                            z3 = z4;
                            eqaVar3 = eqaVar2;
                        } else {
                            tLMethod2 = tLMethod5;
                            c = 5;
                            fi7Var2 = fi7Var4;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            eqaVar3 = eqaVar7;
                        }
                    }
                    if ((fi7.r1(message6) instanceof TLRPC.TL_messageMediaGeoLive) && message6.via_bot_id == 0 && TextUtils.isEmpty(message6.via_bot_name)) {
                        sq6 locationController = eqaVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        mv6 mv6Var3 = locationController.a;
                        rq6 rq6Var = new rq6();
                        i = i3;
                        rq6Var.a = message6.dialog_id;
                        rq6Var.b = message6.id;
                        TLRPC.MessageMedia messageMedia3 = message6.media;
                        rq6Var.d = messageMedia3.period;
                        int i17 = messageMedia3.proximity_notification_radius;
                        rq6Var.f = i17;
                        rq6Var.g = i17;
                        int i18 = locationController.currentAccount;
                        rq6Var.e = i18;
                        rq6Var.h = new fi7(i18, message6, false, false);
                        if (rq6Var.d == Integer.MAX_VALUE) {
                            rq6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            rq6Var.c = locationController.getConnectionsManager().getCurrentTime() + rq6Var.d;
                        }
                        rq6 rq6Var2 = (rq6) mv6Var3.f(rq6Var.a);
                        arrayList3 = arrayList5;
                        mv6Var3.k(rq6Var.a, rq6Var);
                        if (rq6Var2 != null) {
                            arrayList13.remove(rq6Var2);
                        }
                        arrayList13.add(rq6Var);
                        locationController.l(rq6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        cn.g3(new k56(locationController, rq6Var2, rq6Var, (byte) 24));
                    } else {
                        i = i3;
                        arrayList3 = arrayList5;
                    }
                    if (z3) {
                        z7 = z9;
                        fi7Var = fi7Var2;
                        message3 = message6;
                    } else {
                        eqaVar3.getStatsController().i(a.f(), 1, 1);
                        message6.send_state = 0;
                        message6.errorNewPriceStars = 0L;
                        message6.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new fi7(fi7Var2.K1, fi7Var2.k, true, true));
                            fi7Var = fi7Var2;
                            z7 = z9;
                            message3 = message6;
                            eqaVar3.getMessagesStorage().a.b(new qh1(eqaVar3, arrayList3, z9, z2, message6, arrayList14, arrayList15, i2));
                        } else {
                            boolean z16 = z9;
                            fi7Var = fi7Var2;
                            message3 = message6;
                            int i19 = i2;
                            j38 notificationCenter2 = eqaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i19);
                            Integer valueOf2 = Integer.valueOf(message3.id);
                            Long valueOf3 = Long.valueOf(message3.dialog_id);
                            Integer valueOf4 = Integer.valueOf(i4);
                            Boolean valueOf5 = Boolean.valueOf(z16);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[i] = message3;
                            objArr2[3] = valueOf3;
                            objArr2[4] = 0L;
                            objArr2[c] = valueOf4;
                            objArr2[6] = valueOf5;
                            notificationCenter2.k(21, objArr2);
                            j38 notificationCenter3 = eqaVar3.getNotificationCenter();
                            Integer valueOf6 = Integer.valueOf(i19);
                            Integer valueOf7 = Integer.valueOf(message3.id);
                            Long valueOf8 = Long.valueOf(message3.dialog_id);
                            Integer valueOf9 = Integer.valueOf(i4);
                            Boolean valueOf10 = Boolean.valueOf(z16);
                            Object[] objArr3 = new Object[7];
                            objArr3[0] = valueOf6;
                            objArr3[1] = valueOf7;
                            objArr3[i] = message3;
                            objArr3[3] = valueOf8;
                            objArr3[4] = 0L;
                            objArr3[c] = valueOf9;
                            objArr3[6] = valueOf10;
                            notificationCenter3.k(22, objArr3);
                            eqaVar3.getMessagesStorage().a.b(new aoa(eqaVar3, z16, message3, i19, arrayList3, i4));
                            z7 = z16;
                        }
                    }
                    z = z3;
                    tLMethod = tLMethod2;
                    eqaVar = eqaVar3;
                    r6 = z7;
                } else {
                    r6 = z9;
                    fi7Var = fi7Var4;
                    eqa eqaVar8 = eqaVar5;
                    message3 = message6;
                    i = 2;
                    tLMethod = tLMethod5;
                    el.c0(eqaVar8.currentAccount, tL_error2, null, tLMethod, new Object[0]);
                    z = true;
                    eqaVar = eqaVar8;
                }
                if (z) {
                    eqaVar.getMessagesStorage().Q0(r6, message3);
                    message3.send_state = i;
                    if (tL_error2 != null && (str = tL_error2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        ygb.v(eqaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = ygb.l(tLMethod);
                        message3.errorNewPriceStars = Long.parseLong(tL_error2.text.substring(23));
                        ygb.v(eqaVar.currentAccount, false).e0(Arrays.asList(fi7Var));
                        eqaVar.getMessagesStorage().c2(fi7.E0(message3), message3);
                    }
                    eqaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    eqaVar.c0(message3.id);
                    eqaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ hpa(eqa eqaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, fi7 fi7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = eqaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = fi7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
