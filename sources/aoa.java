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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class aoa implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ hh7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ aoa(xoa xoaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, hh7 hh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = xoaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = hh7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0687  */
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
        hh7 hh7Var;
        TLRPC.Message message3;
        int i;
        ?? r6;
        boolean z;
        xoa xoaVar;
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
        xoa xoaVar2;
        boolean z5;
        String str2;
        ArrayList<p8c> arrayList;
        ArrayList arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        int i6;
        ArrayList<p8c> arrayList3;
        xoa xoaVar3;
        boolean z6;
        boolean z7;
        switch (this.a) {
            case 0:
                xoa xoaVar4 = this.b;
                TLRPC.TL_error tL_error = this.d;
                TLRPC.Message message4 = this.e;
                TLObject tLObject = this.f;
                hh7 hh7Var2 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLMethod tLMethod = this.s;
                if (tL_error != null) {
                    dl.c0(xoaVar4.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    xoaVar4.h0(message4.id, z8);
                    xoaVar4.k0(hh7Var2);
                    break;
                } else {
                    String str4 = message4.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject;
                    ArrayList<p8c> arrayList4 = updates2.updates;
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        p8c p8cVar = arrayList4.get(i7);
                        if (p8cVar instanceof nac) {
                            message2 = ((nac) p8cVar).message;
                        } else if (p8cVar instanceof kac) {
                            message2 = ((kac) p8cVar).message;
                        } else if (p8cVar instanceof ybc) {
                            message2 = ((ybc) p8cVar).message;
                        } else if (p8cVar instanceof tcc) {
                            qh9.f(xoaVar4.currentAccount).j(p8cVar, hh7.N1(message4), hh7.M1(message4));
                            message2 = ((tcc) p8cVar).message;
                        }
                        message = message2;
                        if (message != null) {
                            lz5.S(message);
                            xoaVar4.y0(hh7Var2, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new goa(xoaVar4, updates2, message4, z8, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new goa(xoaVar4, updates2, message4, z8, (byte) 1));
                }
            default:
                xoa xoaVar5 = this.b;
                boolean z9 = this.c;
                TLRPC.TL_error tL_error2 = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject2 = this.f;
                hh7 hh7Var3 = this.h;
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
                        xoaVar5.y0(hh7Var3, null, tL_updateShortSentMessage.id, Collections.singletonList(null), false, -1, hashMap2);
                        xoa xoaVar6 = xoaVar5;
                        int s1 = hh7Var3.s1();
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
                            lz5.S(message5);
                        }
                        TLRPC.MessageMedia messageMedia2 = tL_updateShortSentMessage.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(tL_updateShortSentMessage.message)) {
                            message5.message = tL_updateShortSentMessage.message;
                        }
                        if (!message5.entities.isEmpty()) {
                            message5.flags |= 128;
                        }
                        Integer num = (Integer) xoaVar6.getMessagesController().V.get(Long.valueOf(message5.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(xoaVar6.getMessagesStorage().V(message5.dialog_id, message5.out));
                            xoaVar6.getMessagesController().V.put(Long.valueOf(message5.dialog_id), num);
                        }
                        message5.unread = num.intValue() < message5.id;
                        Utilities.d.b(new oma(xoaVar6, tL_updateShortSentMessage, (byte) 0));
                        arrayList5.add(message5);
                        z3 = false;
                        z2 = false;
                        i4 = s1;
                        hh7Var = hh7Var3;
                        i3 = 2;
                        xoaVar3 = xoaVar6;
                    } else {
                        i2 = i8;
                        xoa xoaVar7 = xoaVar5;
                        if (tLObject2 instanceof TLRPC.Updates) {
                            TLRPC.Updates updates3 = (TLRPC.Updates) tLObject2;
                            ArrayList<p8c> arrayList6 = updates3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            int i10 = 0;
                            dv6 dv6Var = null;
                            TLRPC.Message message6 = null;
                            while (i10 < arrayList6.size()) {
                                p8c p8cVar2 = arrayList6.get(i10);
                                TLRPC.Updates updates4 = updates3;
                                if (p8cVar2 instanceof wbc) {
                                    wbc wbcVar = (wbc) p8cVar2;
                                    TLRPC.Message message7 = wbcVar.message;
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
                                        Utilities.d.b(new pma(xoaVar7, wbcVar, (byte) 0));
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
                                    if (p8cVar2 instanceof vbc) {
                                        vbc vbcVar = (vbc) p8cVar2;
                                        TLRPC.TL_message b = jb4.b(vbcVar.message);
                                        arrayList5.add(b);
                                        arrayList7.add(vbcVar.message);
                                        arrayList6.remove(i10);
                                        i10--;
                                        message6 = b;
                                        arrayList = arrayList6;
                                        arrayList2 = arrayList7;
                                    } else {
                                        if (p8cVar2 instanceof tbc) {
                                            tbc tbcVar = (tbc) p8cVar2;
                                            ArrayList arrayList8 = arrayList7;
                                            long W1 = wp7.W1(tbcVar);
                                            TLRPC.Chat O0 = xoaVar7.getMessagesController().O0(Long.valueOf(W1));
                                            if (!(O0 == null || O0.megagroup) || (messageReplyHeader = tbcVar.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = W1;
                                            } else {
                                                if (dv6Var == null) {
                                                    dv6Var = new dv6();
                                                }
                                                j = W1;
                                                long E0 = hh7.E0(tbcVar.message);
                                                SparseArray sparseArray = (SparseArray) dv6Var.f(E0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    dv6Var.k(E0, sparseArray);
                                                }
                                                TLRPC.MessageReplyHeader messageReplyHeader2 = tbcVar.message.reply_to;
                                                int i11 = messageReplyHeader2.reply_to_top_id;
                                                if (i11 == 0) {
                                                    i11 = messageReplyHeader2.reply_to_msg_id;
                                                }
                                                TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray.get(i11);
                                                if (messageReplies == null) {
                                                    messageReplies = new TLRPC.TL_messageReplies();
                                                    sparseArray.put(i11, messageReplies);
                                                }
                                                TLRPC.Peer peer = tbcVar.message.from_id;
                                                if (peer != null) {
                                                    messageReplies.recent_repliers.add(0, peer);
                                                }
                                                messageReplies.replies++;
                                            }
                                            dv6 dv6Var2 = dv6Var;
                                            TLRPC.Message message8 = tbcVar.message;
                                            arrayList5.add(message8);
                                            Utilities.d.b(new qma(xoaVar7, tbcVar, (byte) 0));
                                            arrayList6.remove(i10);
                                            int i12 = i10 - 1;
                                            if (tbcVar.message.pinned) {
                                                arrayList3 = arrayList6;
                                                long j2 = j;
                                                i6 = i12;
                                                arrayList2 = arrayList8;
                                                message6 = message8;
                                                Utilities.d.b(new rma(xoaVar7, tbcVar, j2, (byte) 0));
                                            } else {
                                                i6 = i12;
                                                arrayList3 = arrayList6;
                                                arrayList2 = arrayList8;
                                                message6 = message8;
                                            }
                                            arrayList = arrayList3;
                                            dv6Var = dv6Var2;
                                            i10 = i6;
                                        } else {
                                            arrayList = arrayList6;
                                            arrayList2 = arrayList7;
                                            if (p8cVar2 instanceof ybc) {
                                                ybc ybcVar = (ybc) p8cVar2;
                                                int i13 = 0;
                                                while (true) {
                                                    if (i13 < arrayList5.size()) {
                                                        if (((TLRPC.Message) arrayList5.get(i13)).id == ybcVar.message.id) {
                                                            arrayList5.remove(i13);
                                                        } else {
                                                            i13++;
                                                        }
                                                    }
                                                }
                                                TLRPC.Message message9 = ybcVar.message;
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
                                            } else if (p8cVar2 instanceof tcc) {
                                                qh9.f(xoaVar7.currentAccount).j(p8cVar2, hh7.N1(hh7Var3.k), hh7.M1(hh7Var3.k));
                                                TLRPC.Message message10 = ((tcc) p8cVar2).message;
                                                arrayList5.add(message10);
                                                arrayList.remove(i10);
                                                i10--;
                                                message6 = message10;
                                            } else if (p8cVar2 instanceof dac) {
                                                dac dacVar = (dac) p8cVar2;
                                                if (hh7.E0(hh7Var3.k) == cm3.n(dacVar.peer)) {
                                                    ArrayList<Integer> arrayList9 = dacVar.messages;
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
                            ArrayList<p8c> arrayList11 = arrayList6;
                            ArrayList arrayList12 = arrayList7;
                            boolean z12 = z11;
                            String str6 = str5;
                            if (arrayList12.isEmpty()) {
                                r62 = 1;
                            } else {
                                r62 = 1;
                                xoaVar7.getMessagesStorage().k1(arrayList12, true);
                            }
                            if (dv6Var != null) {
                                xoaVar7.getMessagesStorage().f1(null, null, dv6Var, r62);
                                q28 notificationCenter = xoaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r62] = null;
                                i3 = 2;
                                objArr[2] = dv6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i3 = 2;
                            }
                            TLRPC.Message message11 = message6;
                            if (message11 != null) {
                                hh7.E0(message11);
                                if (z10 && message11.date != 2147483646) {
                                    z12 = false;
                                }
                                lz5.S(message11);
                                if (!z12) {
                                    Integer num3 = (Integer) xoaVar7.getMessagesController().V.get(Long.valueOf(message11.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(xoaVar7.getMessagesStorage().V(message11.dialog_id, message11.out));
                                        xoaVar7.getMessagesController().V.put(Long.valueOf(message11.dialog_id), num3);
                                    }
                                    message11.unread = num3.intValue() < message11.id;
                                }
                                TLRPC.Message message12 = hh7Var3.k;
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
                                xoaVar7.y0(hh7Var3, message11, message11.id, Collections.singletonList(str6), false, -1, hashMap2);
                                hh7Var = hh7Var3;
                                xoaVar2 = xoaVar7;
                                i5 = hh7Var.s1();
                                message5.id = message11.id;
                                z4 = false;
                            } else {
                                hh7Var = hh7Var3;
                                updates = updates5;
                                if (z31.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i17 = 0; i17 < arrayList11.size(); i17++) {
                                        sb.append(arrayList11.get(i17).getName());
                                        sb.append(", ");
                                    }
                                    lk4.b("can't find message in updates " + ((Object) sb));
                                }
                                i5 = 0;
                                z4 = true;
                                xoaVar2 = xoaVar7;
                            }
                            z2 = z12;
                            Utilities.d.b(new sma(xoaVar2, updates, (byte) 0));
                            i4 = i5;
                            z3 = z4;
                            xoaVar3 = xoaVar2;
                        } else {
                            hh7Var = hh7Var3;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            xoaVar3 = xoaVar7;
                        }
                    }
                    if ((hh7.r1(message5) instanceof TLRPC.TL_messageMediaGeoLive) && message5.via_bot_id == 0 && TextUtils.isEmpty(message5.via_bot_name)) {
                        jq6 locationController = xoaVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        dv6 dv6Var3 = locationController.a;
                        iq6 iq6Var = new iq6();
                        i = i3;
                        iq6Var.a = message5.dialog_id;
                        iq6Var.b = message5.id;
                        TLRPC.MessageMedia messageMedia3 = message5.media;
                        iq6Var.d = messageMedia3.period;
                        int i18 = messageMedia3.proximity_notification_radius;
                        iq6Var.f = i18;
                        iq6Var.g = i18;
                        int i19 = locationController.currentAccount;
                        iq6Var.e = i19;
                        z6 = z3;
                        iq6Var.h = new hh7(i19, message5, false, false);
                        if (iq6Var.d == Integer.MAX_VALUE) {
                            iq6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            iq6Var.c = locationController.getConnectionsManager().getCurrentTime() + iq6Var.d;
                        }
                        iq6 iq6Var2 = (iq6) dv6Var3.f(iq6Var.a);
                        dv6Var3.k(iq6Var.a, iq6Var);
                        if (iq6Var2 != null) {
                            arrayList13.remove(iq6Var2);
                        }
                        arrayList13.add(iq6Var);
                        locationController.l(iq6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        an.h3(new a56(locationController, iq6Var2, iq6Var, (byte) 24));
                    } else {
                        z6 = z3;
                        i = i3;
                    }
                    if (z6) {
                        z7 = z9;
                        message3 = message5;
                    } else {
                        xoaVar3.getStatsController().i(a.f(), 1, 1);
                        message5.send_state = 0;
                        message5.errorNewPriceStars = 0L;
                        message5.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new hh7(hh7Var.K1, hh7Var.k, true, true));
                            z7 = z9;
                            message3 = message5;
                            xoaVar3.getMessagesStorage().a.b(new kh1(xoaVar3, arrayList5, z9, z2, message5, arrayList14, arrayList15, i2));
                        } else {
                            boolean z13 = z9;
                            message3 = message5;
                            int i20 = i2;
                            q28 notificationCenter2 = xoaVar3.getNotificationCenter();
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
                            q28 notificationCenter3 = xoaVar3.getNotificationCenter();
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
                            xoaVar3.getMessagesStorage().a.b(new tma(xoaVar3, z13, message3, i20, arrayList5, i4));
                            z7 = z13;
                        }
                    }
                    z = z6;
                    xoaVar = xoaVar3;
                    r6 = z7;
                } else {
                    hh7Var = hh7Var3;
                    xoa xoaVar8 = xoaVar5;
                    message3 = message5;
                    i = 2;
                    r6 = z9;
                    dl.c0(xoaVar8.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    z = true;
                    xoaVar = xoaVar8;
                }
                if (z) {
                    xoaVar.getMessagesStorage().R0(r6, message3);
                    message3.send_state = i;
                    if (tL_error2 != null && (str = tL_error2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        tfb.v(xoaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = tfb.l(tLMethod2);
                        message3.errorNewPriceStars = Long.parseLong(tL_error2.text.substring(23));
                        tfb.v(xoaVar.currentAccount, false).e0(Arrays.asList(hh7Var));
                        xoaVar.getMessagesStorage().d2(hh7.E0(message3), message3);
                    }
                    xoaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    xoaVar.c0(message3.id);
                    xoaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ aoa(xoa xoaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, hh7 hh7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = xoaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = hh7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
