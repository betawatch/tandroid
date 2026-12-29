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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qga implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ oha b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TLRPC.TL_error d;
    public final /* synthetic */ TLRPC.Message e;
    public final /* synthetic */ TLObject f;
    public final /* synthetic */ dc7 h;
    public final /* synthetic */ HashMap n;
    public final /* synthetic */ String r;
    public final /* synthetic */ TLMethod s;

    public /* synthetic */ qga(oha ohaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, dc7 dc7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = ohaVar;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = dc7Var;
        this.r = str;
        this.n = hashMap;
        this.c = z;
        this.s = tLMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:221:0x06bb  */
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
        dc7 dc7Var;
        TLRPC.Message message3;
        int i;
        TLMethod tLMethod;
        boolean z;
        oha ohaVar;
        String str;
        int i2;
        TLMethod tLMethod2;
        char c;
        dc7 dc7Var2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        ?? r10;
        int i5;
        boolean z4;
        int i6;
        oha ohaVar2;
        String str2;
        ArrayList arrayList;
        boolean z5;
        y1d y1dVar;
        TLMethod tLMethod3;
        ArrayList<rvc> arrayList2;
        TLRPC.MessageReplyHeader messageReplyHeader;
        long j;
        boolean z6;
        TLRPC.Message message4;
        oha ohaVar3;
        ArrayList arrayList3;
        boolean z7;
        switch (this.a) {
            case 0:
                oha ohaVar4 = this.b;
                TLRPC.TL_error tL_error = this.d;
                TLRPC.Message message5 = this.e;
                TLObject tLObject = this.f;
                dc7 dc7Var3 = this.h;
                String str3 = this.r;
                HashMap hashMap = this.n;
                boolean z8 = this.c;
                TLMethod tLMethod4 = this.s;
                if (tL_error != null) {
                    qk.c0(ohaVar4.currentAccount, tL_error, null, tLMethod4, new Object[0]);
                    ohaVar4.h0(message5.id, z8);
                    ohaVar4.k0(dc7Var3);
                    break;
                } else {
                    String str4 = message5.attachPath;
                    y1d y1dVar2 = (y1d) tLObject;
                    ArrayList<rvc> arrayList4 = y1dVar2.updates;
                    for (int i7 = 0; i7 < arrayList4.size(); i7++) {
                        rvc rvcVar = arrayList4.get(i7);
                        if (rvcVar instanceof pxc) {
                            message2 = ((pxc) rvcVar).message;
                        } else if (rvcVar instanceof mxc) {
                            message2 = ((mxc) rvcVar).message;
                        } else if (rvcVar instanceof bzc) {
                            message2 = ((bzc) rvcVar).message;
                        } else if (rvcVar instanceof wzc) {
                            jb9.f(ohaVar4.currentAccount).j(rvcVar, dc7.O1(message5), dc7.N1(message5));
                            message2 = ((wzc) rvcVar).message;
                        }
                        message = message2;
                        if (message != null) {
                            zt5.S(message);
                            ohaVar4.y0(dc7Var3, message, message.id, Collections.singletonList(str3), false, -1, hashMap);
                        }
                        Utilities.d.b(new yga(ohaVar4, y1dVar2, message5, z8, (byte) 1));
                        break;
                    }
                    message = null;
                    if (message != null) {
                    }
                    Utilities.d.b(new yga(ohaVar4, y1dVar2, message5, z8, (byte) 1));
                }
            default:
                oha ohaVar5 = this.b;
                boolean z9 = this.c;
                TLRPC.TL_error tL_error2 = this.d;
                TLRPC.Message message6 = this.e;
                TLObject tLObject2 = this.f;
                dc7 dc7Var4 = this.h;
                HashMap hashMap2 = this.n;
                String str5 = this.r;
                TLMethod tLMethod5 = this.s;
                if (tL_error2 == null) {
                    int i8 = message6.id;
                    ArrayList arrayList5 = new ArrayList();
                    boolean z10 = message6.date == 2147483646;
                    if (tLObject2 instanceof c2d) {
                        c2d c2dVar = (c2d) tLObject2;
                        i2 = i8;
                        ohaVar5.y0(dc7Var4, null, c2dVar.id, Collections.singletonList(null), false, -1, hashMap2);
                        oha ohaVar6 = ohaVar5;
                        int t1 = dc7Var4.t1();
                        int i9 = c2dVar.id;
                        message6.id = i9;
                        message6.local_id = i9;
                        message6.date = c2dVar.date;
                        message6.entities = c2dVar.entities;
                        message6.out = c2dVar.out;
                        if ((c2dVar.flags & 33554432) != 0) {
                            message6.ttl_period = c2dVar.ttl_period;
                            message6.flags |= 33554432;
                        }
                        TLRPC.MessageMedia messageMedia = c2dVar.media;
                        if (messageMedia != null) {
                            message6.media = messageMedia;
                            message6.flags |= 512;
                            zt5.S(message6);
                        }
                        TLRPC.MessageMedia messageMedia2 = c2dVar.media;
                        if (((messageMedia2 instanceof TLRPC.TL_messageMediaGame) || (messageMedia2 instanceof TLRPC.TL_messageMediaInvoice)) && !TextUtils.isEmpty(c2dVar.message)) {
                            message6.message = c2dVar.message;
                        }
                        if (!message6.entities.isEmpty()) {
                            message6.flags |= 128;
                        }
                        Integer num = (Integer) ohaVar6.getMessagesController().V.get(Long.valueOf(message6.dialog_id));
                        if (num == null) {
                            num = Integer.valueOf(ohaVar6.getMessagesStorage().W(message6.dialog_id, message6.out));
                            ohaVar6.getMessagesController().V.put(Long.valueOf(message6.dialog_id), num);
                        }
                        message6.unread = num.intValue() < message6.id;
                        Utilities.d.b(new t8a(ohaVar6, c2dVar, (byte) 5));
                        arrayList5.add(message6);
                        tLMethod2 = tLMethod5;
                        c = 5;
                        i4 = t1;
                        dc7Var2 = dc7Var4;
                        z3 = false;
                        i3 = 2;
                        z2 = false;
                        ohaVar3 = ohaVar6;
                    } else {
                        i2 = i8;
                        oha ohaVar7 = ohaVar5;
                        if (tLObject2 instanceof y1d) {
                            y1d y1dVar3 = (y1d) tLObject2;
                            ArrayList<rvc> arrayList6 = y1dVar3.updates;
                            ArrayList arrayList7 = new ArrayList();
                            boolean z11 = z9;
                            c = 5;
                            y1d y1dVar4 = y1dVar3;
                            TLRPC.Message message7 = null;
                            sp6 sp6Var = null;
                            int i10 = 0;
                            while (i10 < arrayList6.size()) {
                                rvc rvcVar2 = arrayList6.get(i10);
                                boolean z12 = z11;
                                if (rvcVar2 instanceof zyc) {
                                    zyc zycVar = (zyc) rvcVar2;
                                    TLRPC.Message message8 = zycVar.message;
                                    str2 = str5;
                                    if (message8.action != null) {
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        y1dVar = y1dVar4;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                        z11 = z12;
                                        i10++;
                                        arrayList6 = arrayList2;
                                        tLMethod5 = tLMethod3;
                                        str5 = str2;
                                        arrayList7 = arrayList;
                                        y1dVar4 = y1dVar;
                                        z10 = z5;
                                    } else {
                                        arrayList5.add(message8);
                                        Utilities.d.b(new gfa(ohaVar7, zycVar, (byte) 0));
                                        arrayList6.remove(i10);
                                        i10--;
                                        z5 = z10;
                                        y1dVar = y1dVar4;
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
                                        y1dVar4 = y1dVar;
                                        z10 = z5;
                                    }
                                } else {
                                    str2 = str5;
                                    if (rvcVar2 instanceof yyc) {
                                        yyc yycVar = (yyc) rvcVar2;
                                        message7 = v74.b(yycVar.message);
                                        arrayList5.add(message7);
                                        arrayList7.add(yycVar.message);
                                        arrayList6.remove(i10);
                                        i10--;
                                        arrayList = arrayList7;
                                        z5 = z10;
                                        y1dVar = y1dVar4;
                                        z11 = z12;
                                        tLMethod3 = tLMethod5;
                                        arrayList2 = arrayList6;
                                    } else {
                                        if (rvcVar2 instanceof wyc) {
                                            wyc wycVar = (wyc) rvcVar2;
                                            ArrayList arrayList8 = arrayList7;
                                            long W1 = mk7.W1(wycVar);
                                            bxb O0 = ohaVar7.getMessagesController().O0(Long.valueOf(W1));
                                            if (!(O0 == null || O0.megagroup) || (messageReplyHeader = wycVar.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                                j = W1;
                                                z6 = true;
                                            } else {
                                                if (sp6Var == null) {
                                                    sp6Var = new sp6();
                                                }
                                                j = W1;
                                                long E0 = dc7.E0(wycVar.message);
                                                SparseArray sparseArray = (SparseArray) sp6Var.f(E0);
                                                if (sparseArray == null) {
                                                    sparseArray = new SparseArray();
                                                    sp6Var.k(E0, sparseArray);
                                                }
                                                TLRPC.MessageReplyHeader messageReplyHeader2 = wycVar.message.reply_to;
                                                int i11 = messageReplyHeader2.reply_to_top_id;
                                                if (i11 == 0) {
                                                    i11 = messageReplyHeader2.reply_to_msg_id;
                                                }
                                                nic nicVar = (nic) sparseArray.get(i11);
                                                if (nicVar == null) {
                                                    nicVar = new oic();
                                                    sparseArray.put(i11, nicVar);
                                                }
                                                ukc ukcVar = wycVar.message.from_id;
                                                if (ukcVar != null) {
                                                    nicVar.recent_repliers.add(0, ukcVar);
                                                }
                                                z6 = true;
                                                nicVar.replies++;
                                            }
                                            sp6 sp6Var2 = sp6Var;
                                            TLRPC.Message message9 = wycVar.message;
                                            arrayList5.add(message9);
                                            Utilities.d.b(new hfa(ohaVar7, wycVar, (byte) 0));
                                            arrayList6.remove(i10);
                                            i10--;
                                            if (wycVar.message.pinned) {
                                                z5 = z10;
                                                y1dVar = y1dVar4;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                message4 = message9;
                                                long j2 = j;
                                                arrayList = arrayList8;
                                                Utilities.d.b(new ifa(ohaVar7, wycVar, j2, (byte) 0));
                                            } else {
                                                z5 = z10;
                                                y1dVar = y1dVar4;
                                                arrayList = arrayList8;
                                                tLMethod3 = tLMethod5;
                                                arrayList2 = arrayList6;
                                                message4 = message9;
                                            }
                                            sp6Var = sp6Var2;
                                            message7 = message4;
                                        } else {
                                            arrayList = arrayList7;
                                            z5 = z10;
                                            y1dVar = y1dVar4;
                                            tLMethod3 = tLMethod5;
                                            arrayList2 = arrayList6;
                                            if (rvcVar2 instanceof bzc) {
                                                bzc bzcVar = (bzc) rvcVar2;
                                                int i12 = 0;
                                                while (true) {
                                                    if (i12 < arrayList5.size()) {
                                                        if (((TLRPC.Message) arrayList5.get(i12)).id == bzcVar.message.id) {
                                                            arrayList5.remove(i12);
                                                        } else {
                                                            i12++;
                                                        }
                                                    }
                                                }
                                                message7 = bzcVar.message;
                                                arrayList5.add(message7);
                                                arrayList2.remove(i10);
                                                i10--;
                                                z11 = true;
                                            } else {
                                                if (rvcVar2 instanceof wzc) {
                                                    jb9.f(ohaVar7.currentAccount).j(rvcVar2, dc7.O1(dc7Var4.k), dc7.N1(dc7Var4.k));
                                                    message7 = ((wzc) rvcVar2).message;
                                                    arrayList5.add(message7);
                                                    arrayList2.remove(i10);
                                                    i10--;
                                                } else if (rvcVar2 instanceof fxc) {
                                                    fxc fxcVar = (fxc) rvcVar2;
                                                    if (dc7.E0(dc7Var4.k) == gj3.n(fxcVar.peer)) {
                                                        ArrayList<Integer> arrayList9 = fxcVar.messages;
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
                                    y1dVar4 = y1dVar;
                                    z10 = z5;
                                }
                            }
                            ArrayList arrayList11 = arrayList7;
                            boolean z13 = z11;
                            String str6 = str5;
                            boolean z14 = z10;
                            y1d y1dVar5 = y1dVar4;
                            tLMethod2 = tLMethod5;
                            ArrayList<rvc> arrayList12 = arrayList6;
                            if (arrayList11.isEmpty()) {
                                r10 = 1;
                            } else {
                                r10 = 1;
                                ohaVar7.getMessagesStorage().l1(arrayList11, true);
                            }
                            if (sp6Var != null) {
                                ohaVar7.getMessagesStorage().g1(null, null, sp6Var, r10);
                                ex7 notificationCenter = ohaVar7.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                objArr[0] = null;
                                objArr[r10] = null;
                                i5 = 2;
                                objArr[2] = sp6Var;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i5 = 2;
                            }
                            if (message7 != null) {
                                dc7.E0(message7);
                                if (z14 && message7.date != 2147483646) {
                                    z13 = false;
                                }
                                zt5.S(message7);
                                if (!z13) {
                                    Integer num3 = (Integer) ohaVar7.getMessagesController().V.get(Long.valueOf(message7.dialog_id));
                                    if (num3 == null) {
                                        num3 = Integer.valueOf(ohaVar7.getMessagesStorage().W(message7.dialog_id, message7.out));
                                        ohaVar7.getMessagesController().V.put(Long.valueOf(message7.dialog_id), num3);
                                    }
                                    message7.unread = num3.intValue() < message7.id ? r10 : false;
                                }
                                TLRPC.Message message10 = dc7Var4.k;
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
                                ohaVar7.y0(dc7Var4, message11, message7.id, Collections.singletonList(str6), false, -1, hashMap2);
                                ohaVar2 = ohaVar7;
                                dc7Var2 = dc7Var4;
                                i6 = dc7Var2.t1();
                                message6.id = message11.id;
                                z4 = false;
                            } else {
                                boolean z15 = r10;
                                dc7Var2 = dc7Var4;
                                i3 = i5;
                                if (z21.a) {
                                    StringBuilder sb = new StringBuilder();
                                    for (int i16 = 0; i16 < arrayList12.size(); i16++) {
                                        sb.append(arrayList12.get(i16).getName());
                                        sb.append(", ");
                                    }
                                    ug4.b("can't find message in updates " + ((Object) sb));
                                }
                                z4 = z15;
                                i6 = 0;
                                ohaVar2 = ohaVar7;
                            }
                            z2 = z13;
                            Utilities.d.b(new jfa(ohaVar2, y1dVar5, (byte) 0));
                            i4 = i6;
                            z3 = z4;
                            ohaVar3 = ohaVar2;
                        } else {
                            tLMethod2 = tLMethod5;
                            c = 5;
                            dc7Var2 = dc7Var4;
                            i3 = 2;
                            z2 = z9;
                            z3 = false;
                            i4 = 0;
                            ohaVar3 = ohaVar7;
                        }
                    }
                    if ((dc7.s1(message6) instanceof TLRPC.TL_messageMediaGeoLive) && message6.via_bot_id == 0 && TextUtils.isEmpty(message6.via_bot_name)) {
                        zk6 locationController = ohaVar3.getLocationController();
                        ArrayList arrayList13 = locationController.b;
                        sp6 sp6Var3 = locationController.a;
                        yk6 yk6Var = new yk6();
                        i = i3;
                        yk6Var.a = message6.dialog_id;
                        yk6Var.b = message6.id;
                        TLRPC.MessageMedia messageMedia3 = message6.media;
                        yk6Var.d = messageMedia3.period;
                        int i17 = messageMedia3.proximity_notification_radius;
                        yk6Var.f = i17;
                        yk6Var.g = i17;
                        int i18 = locationController.currentAccount;
                        yk6Var.e = i18;
                        yk6Var.h = new dc7(i18, message6, false, false);
                        if (yk6Var.d == Integer.MAX_VALUE) {
                            yk6Var.c = ConnectionsManager.DEFAULT_DATACENTER_ID;
                        } else {
                            yk6Var.c = locationController.getConnectionsManager().getCurrentTime() + yk6Var.d;
                        }
                        yk6 yk6Var2 = (yk6) sp6Var3.f(yk6Var.a);
                        arrayList3 = arrayList5;
                        sp6Var3.k(yk6Var.a, yk6Var);
                        if (yk6Var2 != null) {
                            arrayList13.remove(yk6Var2);
                        }
                        arrayList13.add(yk6Var);
                        locationController.l(yk6Var, 0);
                        locationController.w = SystemClock.elapsedRealtime() - 25000;
                        nm.h3(new hz5(locationController, yk6Var2, yk6Var, (byte) 25));
                    } else {
                        i = i3;
                        arrayList3 = arrayList5;
                    }
                    if (z3) {
                        z7 = z9;
                        dc7Var = dc7Var2;
                        message3 = message6;
                    } else {
                        ohaVar3.getStatsController().i(a.f(), 1, 1);
                        message6.send_state = 0;
                        message6.errorNewPriceStars = 0L;
                        message6.errorAllowedPriceStars = 0L;
                        if (z9 != z2) {
                            ArrayList arrayList14 = new ArrayList();
                            arrayList14.add(Integer.valueOf(i2));
                            ArrayList arrayList15 = new ArrayList();
                            arrayList15.add(new dc7(dc7Var2.K1, dc7Var2.k, true, true));
                            dc7Var = dc7Var2;
                            z7 = z9;
                            message3 = message6;
                            ohaVar3.getMessagesStorage().a.b(new eg1(ohaVar3, arrayList3, z9, z2, message6, arrayList14, arrayList15, i2));
                        } else {
                            boolean z16 = z9;
                            dc7Var = dc7Var2;
                            message3 = message6;
                            int i19 = i2;
                            ex7 notificationCenter2 = ohaVar3.getNotificationCenter();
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
                            ex7 notificationCenter3 = ohaVar3.getNotificationCenter();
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
                            ohaVar3.getMessagesStorage().a.b(new kfa(ohaVar3, z16, message3, i19, arrayList3, i4));
                            z7 = z16;
                        }
                    }
                    z = z3;
                    tLMethod = tLMethod2;
                    ohaVar = ohaVar3;
                    r6 = z7;
                } else {
                    r6 = z9;
                    dc7Var = dc7Var4;
                    oha ohaVar8 = ohaVar5;
                    message3 = message6;
                    i = 2;
                    tLMethod = tLMethod5;
                    qk.c0(ohaVar8.currentAccount, tL_error2, null, tLMethod, new Object[0]);
                    z = true;
                    ohaVar = ohaVar8;
                }
                if (z) {
                    ohaVar.getMessagesStorage().S0(r6, message3);
                    message3.send_state = i;
                    if (tL_error2 != null && (str = tL_error2.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                        h7b.v(ohaVar.currentAccount, false);
                        message3.errorAllowedPriceStars = h7b.l(tLMethod);
                        message3.errorNewPriceStars = Long.parseLong(tL_error2.text.substring(23));
                        h7b.v(ohaVar.currentAccount, false).e0(Arrays.asList(dc7Var));
                        ohaVar.getMessagesStorage().e2(dc7.E0(message3), message3);
                    }
                    ohaVar.getNotificationCenter().k(23, Integer.valueOf(message3.id));
                    ohaVar.c0(message3.id);
                    ohaVar.h0(message3.id, r6);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qga(oha ohaVar, boolean z, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, dc7 dc7Var, HashMap hashMap, String str, TLMethod tLMethod) {
        this.b = ohaVar;
        this.c = z;
        this.d = tL_error;
        this.e = message;
        this.f = tLObject;
        this.h = dc7Var;
        this.n = hashMap;
        this.r = str;
        this.s = tLMethod;
    }
}
