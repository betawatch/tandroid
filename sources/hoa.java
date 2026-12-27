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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class hoa implements Runnable {
    public final /* synthetic */ byte a = 5;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ hoa(uk2 uk2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.b = uk2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e5  */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v82 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.TL_error tL_error;
        ?? r1;
        TLMethod tLMethod;
        int i;
        boolean z;
        wpa wpaVar;
        String str;
        int i2;
        boolean z2;
        wpa wpaVar2;
        TLRPC.Message message;
        final ArrayList arrayList;
        final int[] iArr;
        int i3;
        final vh7 vh7Var;
        ArrayList arrayList2;
        final int i4;
        wpa wpaVar3;
        ArrayList arrayList3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        boolean z3;
        TLMethod tLMethod2;
        TLRPC.TL_error tL_error2;
        ArrayList arrayList4;
        int i5;
        String N1;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        ArrayList arrayList5;
        byte b;
        fv6 fv6Var;
        wpa wpaVar4;
        ArrayList arrayList6;
        boolean z4;
        int i7;
        boolean z5;
        byte b2 = 8;
        boolean z6 = true;
        switch (this.a) {
            case 0:
                wpa wpaVar5 = (wpa) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z7 = this.e;
                ArrayList arrayList7 = (ArrayList) this.h;
                ArrayList arrayList8 = (ArrayList) this.n;
                TLMethod tLMethod3 = (TLMethod) this.f;
                if (tL_error3 == null) {
                    SparseArray sparseArray = new SparseArray();
                    fv6 fv6Var2 = new fv6();
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    ArrayList<x9c> arrayList9 = updates.updates;
                    ArrayList arrayList10 = new ArrayList();
                    final boolean z8 = z7;
                    int i8 = 0;
                    fv6 fv6Var3 = null;
                    wpa wpaVar6 = wpaVar5;
                    while (i8 < arrayList9.size()) {
                        x9c x9cVar = arrayList9.get(i8);
                        if (x9cVar instanceof scc) {
                            scc sccVar = (scc) x9cVar;
                            fv6Var2.k(sccVar.random_id, Integer.valueOf(sccVar.id));
                            arrayList9.remove(i8);
                            i8--;
                            tLMethod2 = tLMethod3;
                            arrayList4 = arrayList10;
                            z3 = z7;
                            sparseArray = sparseArray;
                            i6 = 1;
                            tL_error2 = tL_error3;
                        } else {
                            SparseArray sparseArray2 = sparseArray;
                            if (x9cVar instanceof edc) {
                                edc edcVar = (edc) x9cVar;
                                TLRPC.Message message4 = edcVar.message;
                                sparseArray = sparseArray2;
                                sparseArray.put(message4.id, message4);
                                z3 = z7;
                                Utilities.d.b(new ona(wpaVar6, edcVar, (byte) 1));
                                arrayList9.remove(i8);
                                i8--;
                                tLMethod2 = tLMethod3;
                                tL_error2 = tL_error3;
                                arrayList4 = arrayList10;
                            } else {
                                z3 = z7;
                                sparseArray = sparseArray2;
                                if (x9cVar instanceof ddc) {
                                    ddc ddcVar = (ddc) x9cVar;
                                    TLRPC.TL_message b3 = kb4.b(ddcVar.message);
                                    sparseArray.put(b3.id, b3);
                                    arrayList10.add(ddcVar.message);
                                    arrayList9.remove(i8);
                                    i8--;
                                    tLMethod2 = tLMethod3;
                                    tL_error2 = tL_error3;
                                    arrayList4 = arrayList10;
                                    wpaVar6 = wpaVar6;
                                } else if (x9cVar instanceof bdc) {
                                    bdc bdcVar = (bdc) x9cVar;
                                    long W1 = kq7.W1(bdcVar);
                                    TLRPC.Chat O0 = wpaVar6.getMessagesController().O0(Long.valueOf(W1));
                                    if (!(O0 == null || O0.megagroup) || (messageReplyHeader = bdcVar.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        tLMethod2 = tLMethod3;
                                        tL_error2 = tL_error3;
                                        arrayList5 = arrayList10;
                                        b = 1;
                                    } else {
                                        if (fv6Var3 == null) {
                                            fv6Var3 = new fv6();
                                        }
                                        tLMethod2 = tLMethod3;
                                        tL_error2 = tL_error3;
                                        long E0 = vh7.E0(bdcVar.message);
                                        SparseArray sparseArray3 = (SparseArray) fv6Var3.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            fv6Var3.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = bdcVar.message.reply_to;
                                        int i9 = messageReplyHeader2.reply_to_top_id;
                                        if (i9 == 0) {
                                            i9 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        TLRPC.MessageReplies messageReplies = (TLRPC.MessageReplies) sparseArray3.get(i9);
                                        if (messageReplies == null) {
                                            messageReplies = new TLRPC.TL_messageReplies();
                                            sparseArray3.put(i9, messageReplies);
                                        }
                                        TLRPC.Peer peer = bdcVar.message.from_id;
                                        if (peer != null) {
                                            arrayList5 = arrayList10;
                                            messageReplies.recent_repliers.add(0, peer);
                                        } else {
                                            arrayList5 = arrayList10;
                                        }
                                        b = 1;
                                        messageReplies.replies++;
                                    }
                                    fv6 fv6Var4 = fv6Var3;
                                    TLRPC.Message message5 = bdcVar.message;
                                    sparseArray.put(message5.id, message5);
                                    Utilities.d.b(new pna(wpaVar6, bdcVar, b));
                                    arrayList9.remove(i8);
                                    int i10 = i8 - 1;
                                    if (bdcVar.message.pinned) {
                                        wpa wpaVar7 = wpaVar6;
                                        fv6Var = fv6Var4;
                                        arrayList4 = arrayList5;
                                        wpaVar4 = wpaVar7;
                                        Utilities.d.b(new qna(wpaVar7, bdcVar, W1, (byte) 1));
                                    } else {
                                        fv6Var = fv6Var4;
                                        arrayList4 = arrayList5;
                                        wpaVar4 = wpaVar6;
                                    }
                                    i8 = i10;
                                    fv6Var3 = fv6Var;
                                    wpaVar6 = wpaVar4;
                                } else {
                                    tLMethod2 = tLMethod3;
                                    tL_error2 = tL_error3;
                                    arrayList4 = arrayList10;
                                    if (x9cVar instanceof gdc) {
                                        TLRPC.Message message6 = ((gdc) x9cVar).message;
                                        sparseArray.put(message6.id, message6);
                                        arrayList9.remove(i8);
                                        i8--;
                                        i6 = 1;
                                        z8 = true;
                                    } else {
                                        wpaVar6 = wpaVar6;
                                        if (x9cVar instanceof bec) {
                                            pi9 f = pi9.f(wpaVar6.currentAccount);
                                            if (arrayList7.isEmpty()) {
                                                N1 = null;
                                                i5 = 0;
                                            } else {
                                                i5 = 0;
                                                N1 = vh7.N1(((vh7) arrayList7.get(0)).k);
                                            }
                                            f.j(x9cVar, N1, (arrayList7.isEmpty() ? null : Integer.valueOf(vh7.M1(((vh7) arrayList7.get(i5)).k))).intValue());
                                            TLRPC.Message message7 = ((bec) x9cVar).message;
                                            sparseArray.put(message7.id, message7);
                                            arrayList9.remove(i8);
                                            i8--;
                                        }
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z8 = false;
                        }
                        i8 += i6;
                        tL_error3 = tL_error2;
                        tLMethod3 = tLMethod2;
                        arrayList10 = arrayList4;
                        z7 = z3;
                        wpaVar6 = wpaVar6;
                    }
                    tLMethod = tLMethod3;
                    ArrayList arrayList11 = arrayList10;
                    final boolean z9 = z7;
                    i = 2;
                    tL_error = tL_error3;
                    if (!arrayList11.isEmpty()) {
                        wpaVar6.getMessagesStorage().k1(arrayList11, true);
                    }
                    char c = 3;
                    char c2 = 4;
                    if (fv6Var3 != null) {
                        wpaVar6.getMessagesStorage().f1(null, null, fv6Var3, true);
                        i2 = 0;
                        wpaVar6.getNotificationCenter().k(80, null, null, fv6Var3, Boolean.TRUE);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr2 = new int[1];
                    iArr2[i2] = i2;
                    final int[] iArr3 = {i2};
                    final ArrayList arrayList12 = new ArrayList();
                    int i11 = 0;
                    wpa wpaVar8 = wpaVar6;
                    while (i11 < arrayList7.size()) {
                        vh7 vh7Var2 = (vh7) arrayList7.get(i11);
                        String str2 = (String) arrayList8.get(i11);
                        TLRPC.Message message8 = vh7Var2.k;
                        int i12 = message8.id;
                        char c3 = c;
                        ArrayList arrayList13 = new ArrayList();
                        char c4 = c2;
                        wpa wpaVar9 = wpaVar8;
                        Integer num = (Integer) fv6Var2.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray.get(num.intValue())) == null) {
                            wpaVar2 = wpaVar9;
                            z2 = z9;
                            z = true;
                            Utilities.d.b(new rna(wpaVar2, updates, (byte) 1));
                            r1 = z2;
                            wpaVar = wpaVar2;
                        } else {
                            vh7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = vh7Var2.k;
                                arrayList = arrayList13;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                arrayList = arrayList13;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                vh7 vh7Var3 = (vh7) arrayList7.get(0);
                                vh7Var = vh7Var2;
                                int i13 = message.id;
                                ArrayList arrayList14 = arrayList8;
                                i4 = i12;
                                HashMap<String, String> hashMap = message.params;
                                iArr = iArr2;
                                i3 = i11;
                                arrayList3 = arrayList12;
                                message2 = message;
                                wpaVar3 = wpaVar9;
                                message3 = message8;
                                wpaVar3.y0(vh7Var3, message2, i13, arrayList14, false, -1, hashMap);
                                arrayList2 = arrayList14;
                            } else {
                                iArr = iArr2;
                                i3 = i11;
                                vh7Var = vh7Var2;
                                arrayList2 = arrayList8;
                                i4 = i12;
                                wpaVar3 = wpaVar9;
                                arrayList3 = arrayList12;
                                message2 = message;
                                message3 = message8;
                                wpaVar3.y0(vh7Var, message2, message2.id, Collections.singletonList(str2), false, -1, message2.params);
                            }
                            final int s1 = vh7Var.s1();
                            message3.id = message2.id;
                            int i14 = message2.quick_reply_shortcut_id;
                            message3.quick_reply_shortcut_id = i14;
                            if (i14 != 0) {
                                message3.flags |= TLObject.FLAG_30;
                            }
                            final long j = message2.grouped_id;
                            if (!z9) {
                                Integer num2 = (Integer) wpaVar3.getMessagesController().V.get(Long.valueOf(message2.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(wpaVar3.getMessagesStorage().V(message2.dialog_id, message2.out));
                                    wpaVar3.getMessagesController().V.put(Long.valueOf(message2.dialog_id), num2);
                                }
                                message2.unread = num2.intValue() < message2.id;
                            }
                            iArr[0] = iArr[0] + 1;
                            arrayList3.add(Integer.valueOf(i4));
                            wpaVar3.getStatsController().i(a.f(), 1, 1);
                            message3.send_state = 0;
                            message3.errorAllowedPriceStars = 0L;
                            message3.errorNewPriceStars = 0L;
                            e38 notificationCenter = wpaVar3.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i4);
                            Integer valueOf2 = Integer.valueOf(message3.id);
                            Long valueOf3 = Long.valueOf(message3.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(s1);
                            Boolean valueOf6 = Boolean.valueOf(z8);
                            arrayList12 = arrayList3;
                            final wpa wpaVar10 = wpaVar3;
                            Object[] objArr = new Object[7];
                            objArr[0] = valueOf;
                            objArr[1] = valueOf2;
                            objArr[2] = message3;
                            objArr[c3] = valueOf3;
                            objArr[c4] = valueOf4;
                            objArr[5] = valueOf5;
                            objArr[6] = valueOf6;
                            notificationCenter.k(21, objArr);
                            e38 notificationCenter2 = wpaVar10.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i4);
                            Integer valueOf8 = Integer.valueOf(message3.id);
                            Long valueOf9 = Long.valueOf(message3.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(s1);
                            Boolean valueOf12 = Boolean.valueOf(z8);
                            Object[] objArr2 = new Object[7];
                            objArr2[0] = valueOf7;
                            objArr2[1] = valueOf8;
                            objArr2[2] = message3;
                            objArr2[c3] = valueOf9;
                            objArr2[c4] = valueOf10;
                            objArr2[5] = valueOf11;
                            objArr2[6] = valueOf12;
                            notificationCenter2.k(22, objArr2);
                            jv3 jv3Var = wpaVar10.getMessagesStorage().a;
                            final SparseArray sparseArray4 = sparseArray;
                            final TLRPC.Message message10 = message3;
                            wpaVar8 = wpaVar10;
                            jv3Var.b(new Runnable() { // from class: apa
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
                                    ?? r12;
                                    boolean z10;
                                    final TLRPC.Message message11 = message10;
                                    boolean p5 = vh7.p5(message11);
                                    final boolean z11 = z8;
                                    if (p5) {
                                        r12 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z10 = z11;
                                            final wpa wpaVar11 = wpa.this;
                                            at7 messagesStorage = wpaVar11.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long F1 = vh7.F1(message11.peer_id);
                                            final int i15 = i4;
                                            boolean z12 = z10;
                                            messagesStorage.g2(j2, F1, Integer.valueOf(i15), message11.id, 0, z12 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            wpaVar11.getMessagesStorage().o1(arrayList, true, false, false, 0, false, z12 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (vh7.q3(message11)) {
                                                long F12 = vh7.F1(message11.peer_id);
                                                ArrayList arrayList15 = new ArrayList(1);
                                                arrayList15.add(Integer.valueOf(message11.id));
                                                wpaVar11.getMessagesStorage().T0(F12, arrayList15, false, false, z12 ? 1 : 0, (int) vh7.g2(wpaVar11.currentAccount, message11, 0));
                                                wpaVar11.getMessagesStorage().X1(F12, -F12, arrayList15, null);
                                                an.h3(new ina(wpaVar11, F12, arrayList15, (byte) 0));
                                            }
                                            final int[] iArr4 = iArr3;
                                            final int[] iArr5 = iArr;
                                            final boolean z13 = z9;
                                            final vh7 vh7Var4 = vh7Var;
                                            final SparseArray sparseArray5 = sparseArray4;
                                            final ArrayList arrayList16 = arrayList12;
                                            final long j3 = j;
                                            final int i16 = s1;
                                            an.h3(new Runnable() { // from class: jna
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z14;
                                                    int i17;
                                                    int[] iArr6 = iArr4;
                                                    int i18 = iArr6[0] + 1;
                                                    iArr6[0] = i18;
                                                    int i19 = iArr5[0];
                                                    wpa wpaVar12 = wpa.this;
                                                    boolean z15 = z13;
                                                    boolean z16 = z11;
                                                    if (i18 != i19 || z15 == z16) {
                                                        z14 = z16;
                                                    } else {
                                                        long E02 = vh7.E0(vh7Var4.k);
                                                        if (z16) {
                                                            SparseArray sparseArray6 = sparseArray5;
                                                            if (sparseArray6.size() > 1) {
                                                                i17 = sparseArray6.keyAt(0);
                                                                z14 = z16;
                                                                wpaVar12.getMessagesController().Z(arrayList16, null, null, E02, false, z15 ? 1 : 0, false, 0L, null, 0, (z14 || z15) ? false : true, i17);
                                                            }
                                                        }
                                                        i17 = 0;
                                                        z14 = z16;
                                                        wpaVar12.getMessagesController().Z(arrayList16, null, null, E02, false, z15 ? 1 : 0, false, 0L, null, 0, (z14 || z15) ? false : true, i17);
                                                    }
                                                    q57 mediaDataController = wpaVar12.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.y0(message12.dialog_id);
                                                    e38 notificationCenter3 = wpaVar12.getNotificationCenter();
                                                    int i20 = i15;
                                                    Integer valueOf13 = Integer.valueOf(i20);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i21 = i16;
                                                    notificationCenter3.k(e38.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z14));
                                                    wpaVar12.getNotificationCenter().k(e38.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z14));
                                                    wpaVar12.c0(i20);
                                                    wpaVar12.h0(i20, z15);
                                                }
                                            });
                                        }
                                        r12 = 5;
                                    }
                                    z10 = r12;
                                    final wpa wpaVar112 = wpa.this;
                                    at7 messagesStorage2 = wpaVar112.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long F13 = vh7.F1(message11.peer_id);
                                    final int i152 = i4;
                                    boolean z122 = z10;
                                    messagesStorage2.g2(j22, F13, Integer.valueOf(i152), message11.id, 0, z122 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    wpaVar112.getMessagesStorage().o1(arrayList, true, false, false, 0, false, z122 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (vh7.q3(message11)) {
                                    }
                                    final int[] iArr42 = iArr3;
                                    final int[] iArr52 = iArr;
                                    final boolean z132 = z9;
                                    final vh7 vh7Var42 = vh7Var;
                                    final SparseArray sparseArray52 = sparseArray4;
                                    final ArrayList arrayList162 = arrayList12;
                                    final long j32 = j;
                                    final int i162 = s1;
                                    an.h3(new Runnable() { // from class: jna
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z14;
                                            int i17;
                                            int[] iArr6 = iArr42;
                                            int i18 = iArr6[0] + 1;
                                            iArr6[0] = i18;
                                            int i19 = iArr52[0];
                                            wpa wpaVar12 = wpa.this;
                                            boolean z15 = z132;
                                            boolean z16 = z11;
                                            if (i18 != i19 || z15 == z16) {
                                                z14 = z16;
                                            } else {
                                                long E02 = vh7.E0(vh7Var42.k);
                                                if (z16) {
                                                    SparseArray sparseArray6 = sparseArray52;
                                                    if (sparseArray6.size() > 1) {
                                                        i17 = sparseArray6.keyAt(0);
                                                        z14 = z16;
                                                        wpaVar12.getMessagesController().Z(arrayList162, null, null, E02, false, z15 ? 1 : 0, false, 0L, null, 0, (z14 || z15) ? false : true, i17);
                                                    }
                                                }
                                                i17 = 0;
                                                z14 = z16;
                                                wpaVar12.getMessagesController().Z(arrayList162, null, null, E02, false, z15 ? 1 : 0, false, 0L, null, 0, (z14 || z15) ? false : true, i17);
                                            }
                                            q57 mediaDataController = wpaVar12.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.y0(message12.dialog_id);
                                            e38 notificationCenter3 = wpaVar12.getNotificationCenter();
                                            int i20 = i152;
                                            Integer valueOf13 = Integer.valueOf(i20);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i21 = i162;
                                            notificationCenter3.k(e38.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i21), Boolean.valueOf(z14));
                                            wpaVar12.getNotificationCenter().k(e38.K, Integer.valueOf(i20), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i21), Boolean.valueOf(z14));
                                            wpaVar12.c0(i20);
                                            wpaVar12.h0(i20, z15);
                                        }
                                    });
                                }
                            });
                            i11 = i3 + 1;
                            c = c3;
                            iArr2 = iArr;
                            c2 = c4;
                            arrayList8 = arrayList2;
                        }
                    }
                    z2 = z9;
                    z = false;
                    wpaVar2 = wpaVar8;
                    Utilities.d.b(new rna(wpaVar2, updates, (byte) 1));
                    r1 = z2;
                    wpaVar = wpaVar2;
                } else {
                    tL_error = tL_error3;
                    r1 = z7;
                    tLMethod = tLMethod3;
                    i = 2;
                    dl.c0(wpaVar5.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                    wpaVar = wpaVar5;
                }
                if (z) {
                    int i15 = 0;
                    while (i15 < arrayList7.size()) {
                        vh7 vh7Var4 = (vh7) arrayList7.get(i15);
                        TLRPC.Message message11 = vh7Var4.k;
                        wpaVar.getMessagesStorage().R0(r1, message11);
                        int i16 = i;
                        message11.send_state = i16;
                        if (r1 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            sgb.v(wpaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = sgb.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            sgb.v(wpaVar.currentAccount, false).e0(Arrays.asList(vh7Var4));
                            wpaVar.getMessagesStorage().d2(vh7.E0(message11), message11);
                        }
                        wpaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        wpaVar.c0(message11.id);
                        wpaVar.h0(message11.id, r1);
                        i15++;
                        i = i16;
                    }
                    break;
                }
                break;
            case 1:
                wpa wpaVar11 = (wpa) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                vh7 vh7Var5 = (vh7) this.n;
                boolean z10 = this.e;
                TLMethod tLMethod4 = (TLMethod) this.f;
                if (tL_error4 == null) {
                    String str3 = message12.attachPath;
                    TLRPC.Updates updates2 = (TLRPC.Updates) tLObject2;
                    ArrayList<x9c> arrayList15 = updates2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    wpaVar11.getMessagesStorage().o1(arrayList16, false, true, false, 0, false, 0, 0L);
                    u2e u2eVar = wpaVar11.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) u2eVar.e.f(u2e.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        u2eVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new fpa(wpaVar11, updates2, message12, z10, (byte) 0));
                    break;
                } else {
                    dl.c0(wpaVar11.currentAccount, tL_error4, null, tLMethod4, new Object[0]);
                    wpaVar11.h0(message12.id, z10);
                    wpaVar11.k0(vh7Var5);
                    break;
                }
            case 2:
                ((uk2) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (TLRPC.User) this.f);
                break;
            case 3:
                s35 s35Var = (s35) this.b;
                o35 o35Var = (o35) this.c;
                boolean z11 = this.e;
                int[] iArr4 = (int[]) this.d;
                o35 o35Var2 = (o35) this.h;
                r35[] r35VarArr = (r35[]) this.n;
                Object[] objArr3 = (Object[]) this.f;
                ArrayList arrayList17 = s35Var.c;
                s35Var.f = false;
                if (o35Var != null && (z11 || iArr4.length > 0)) {
                    if (o35Var2 != null) {
                        s35Var.d = o35Var;
                    }
                    for (int i17 = 0; i17 < r35VarArr.length; i17++) {
                        if (arrayList17.contains(r35VarArr[i17])) {
                            r35 r35Var = r35VarArr[i17];
                            Object obj = objArr3[i17];
                            r35Var.a(o35Var, iArr4);
                        }
                    }
                    for (r35 r35Var2 : (r35[]) arrayList17.toArray(new r35[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= r35VarArr.length) {
                                i18 = -1;
                            } else if (r35VarArr[i18] != r35Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList17.contains(r35Var2)) {
                            r35Var2.a(o35Var, iArr4);
                        }
                    }
                }
                s35Var.e();
                break;
            case 4:
                ie7 ie7Var = (ie7) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.h;
                boolean z12 = this.e;
                TLRPC.User user = (TLRPC.User) this.n;
                v8d v8dVar = (v8d) this.f;
                int i19 = ie7Var.k;
                ArrayList arrayList18 = ie7Var.e;
                e eVar = ie7Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error5 != null) {
                        dl.c0(i19, tL_error5, eVar, v8dVar, new Object[0]);
                        break;
                    } else {
                        TLRPC.TL_updates tL_updates = (TLRPC.TL_updates) tLObject3;
                        if (!tL_updates.chats.isEmpty()) {
                            kq7.w1(i19).j3(0, tL_updates.chats.get(0).id, true);
                        }
                        int i20 = 0;
                        while (true) {
                            if (i20 < arrayList18.size()) {
                                if (((TLRPC.TL_chatInviteImporter) arrayList18.get(i20)).user_id == tL_chatInviteImporter.user_id) {
                                    arrayList18.remove(i20);
                                } else {
                                    i20++;
                                }
                            }
                        }
                        be7 be7Var = ie7Var.f;
                        ie7 ie7Var2 = be7Var.c;
                        int i21 = 0;
                        while (true) {
                            arrayList6 = ie7Var2.c;
                            if (i21 < arrayList6.size()) {
                                z4 = z6;
                                ie7 ie7Var3 = ie7Var2;
                                int i22 = i21;
                                if (((TLRPC.TL_chatInviteImporter) arrayList6.get(i21)).user_id == tL_chatInviteImporter.user_id) {
                                    i7 = i22;
                                } else {
                                    i21 = i22 + 1;
                                    ie7Var2 = ie7Var3;
                                    z6 = z4;
                                }
                            } else {
                                z4 = z6;
                                i7 = -1;
                            }
                        }
                        if (i7 >= 0) {
                            arrayList6.remove(i7);
                            be7Var.s((!be7Var.c.B ? 1 : 0) + i7);
                            if (arrayList6.isEmpty()) {
                                z5 = z4;
                                be7Var.s(z5 ? 1 : 0);
                                ie7Var.f(ie7Var.t, false, z5);
                                if (z12) {
                                    c51 c51Var = new c51(eVar.getParentActivity(), eVar.getResourceProvider());
                                    vg0 vg0Var = c51Var.a;
                                    vg0Var.setRoundRadius(an.M(15.0f));
                                    vg0Var.g(user, new je0(0, user));
                                    String k = zfe.k(user, true);
                                    String a0 = ie7Var.a ? qo6.a0("HasBeenAddedToChannel", null, 2131749006, k) : qo6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                                    int indexOf = a0.indexOf(k);
                                    spannableStringBuilder.setSpan(new ice(an.o()), indexOf, k.length() + indexOf, 18);
                                    c51Var.b.setText(spannableStringBuilder);
                                    if (arrayList18.isEmpty()) {
                                        q51.g(eVar, c51Var, 2750).j();
                                    } else {
                                        q51.f(ie7Var.h, c51Var, 2750).j();
                                    }
                                }
                                s6 y = eVar.getActionBar().y();
                                if (!TextUtils.isEmpty(ie7Var.t) && ie7Var.l) {
                                    y.i(0).setVisibility(arrayList18.isEmpty() ? 8 : 0);
                                    break;
                                }
                            }
                        }
                        z5 = z4;
                        ie7Var.f(ie7Var.t, false, z5);
                        if (z12) {
                        }
                        s6 y2 = eVar.getActionBar().y();
                        if (!TextUtils.isEmpty(ie7Var.t)) {
                        }
                    }
                }
                break;
            case 5:
                c4b c4bVar = (c4b) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                TL_account.inputSimStatus inputsimstatus = (TL_account.inputSimStatus) this.h;
                rx9 rx9Var = (rx9) this.n;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                boolean z13 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof TLRPC.Updates) {
                    Utilities.d.b(new ixa((Object) c4bVar, inputsimstatus.matched_subscription_id, tLObject4, (Object) str5, (byte) 5));
                    rx9Var.a("ok");
                    break;
                } else {
                    String str6 = tL_error6 != null ? tL_error6.text : null;
                    c4bVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new kta(b2, c4bVar, tL_error6, str5));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z13) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            rx9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            rx9Var.a(str6);
                            break;
                        } else {
                            rx9Var.a("fallback");
                            break;
                        }
                    } else {
                        c4bVar.u(null);
                        Utilities.d.c(new l69(c4bVar, str4, inputsimstatus, rx9Var), 2000L);
                        break;
                    }
                }
            case 6:
                File file = (File) this.b;
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                rx1 rx1Var = (rx1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.n;
                boolean z14 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new t17(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList19, 0, 11, false, new rnb(), rx1Var);
                PhotoViewer.s0().V(document, z14 ? document : null, false, null);
                h13.e().T = z14 ? tL_messages_stickerSet : null;
                break;
            default:
                ((ybe) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (TL_account.passwordInputSettings) this.f);
                break;
        }
    }

    public /* synthetic */ hoa(s35 s35Var, o35 o35Var, boolean z, int[] iArr, o35 o35Var2, r35[] r35VarArr, o35 o35Var3, Object[] objArr) {
        this.b = s35Var;
        this.c = o35Var;
        this.e = z;
        this.d = iArr;
        this.h = o35Var2;
        this.n = r35VarArr;
        this.f = objArr;
    }

    public /* synthetic */ hoa(ie7 ie7Var, TLRPC.TL_error tL_error, TLObject tLObject, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, v8d v8dVar) {
        this.b = ie7Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = tL_chatInviteImporter;
        this.e = z;
        this.n = user;
        this.f = v8dVar;
    }

    public /* synthetic */ hoa(wpa wpaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = wpaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ hoa(wpa wpaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, vh7 vh7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = wpaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = vh7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ hoa(c4b c4bVar, TLObject tLObject, TL_account.inputSimStatus inputsimstatus, rx9 rx9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = c4bVar;
        this.d = tLObject;
        this.h = inputsimstatus;
        this.n = rx9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ hoa(ybe ybeVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, TL_account.passwordInputSettings passwordinputsettings) {
        this.b = ybeVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = passwordinputsettings;
    }

    public /* synthetic */ hoa(File file, ArrayList arrayList, e eVar, rx1 rx1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = rx1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
