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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class gea implements Runnable {
    public final /* synthetic */ byte a = 5;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ gea(hi2 hi2Var, TLRPC.TL_error tL_error, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, qzc qzcVar) {
        this.b = hi2Var;
        this.c = tL_error;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = qzcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v55 */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r8;
        int i;
        boolean z;
        vfa vfaVar;
        String str;
        int i2;
        boolean z2;
        vfa vfaVar2;
        TLRPC.Message message;
        char c;
        final int i3;
        int i4;
        final xa7 xa7Var;
        TLRPC.Message message2;
        ArrayList arrayList;
        final SparseArray sparseArray;
        ArrayList arrayList2;
        TLRPC.Message message3;
        boolean z3;
        vfa vfaVar3;
        xo6 xo6Var;
        ArrayList arrayList3;
        ArrayList<zsc> arrayList4;
        int i5;
        String O1;
        int i6;
        TLRPC.MessageReplyHeader messageReplyHeader;
        xo6 xo6Var2;
        byte b;
        vfa vfaVar4;
        ArrayList arrayList5;
        int i7;
        byte b2 = 7;
        int i8 = 1;
        switch (this.a) {
            case 0:
                vfa vfaVar5 = (vfa) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z4 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                if (tL_error == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    xo6 xo6Var3 = new xo6();
                    ezc ezcVar = (ezc) tLObject;
                    ArrayList<zsc> arrayList8 = ezcVar.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z5 = z4;
                    i = 2;
                    int i9 = 0;
                    xo6 xo6Var4 = null;
                    vfa vfaVar6 = vfaVar5;
                    while (i9 < arrayList8.size()) {
                        zsc zscVar = arrayList8.get(i9);
                        if (zscVar instanceof uvc) {
                            uvc uvcVar = (uvc) zscVar;
                            xo6Var3.k(uvcVar.random_id, Integer.valueOf(uvcVar.id));
                            arrayList8.remove(i9);
                            i9--;
                            z3 = z4;
                            xo6Var = xo6Var3;
                            arrayList4 = arrayList8;
                            vfaVar3 = vfaVar6;
                            i6 = 1;
                            arrayList3 = arrayList9;
                        } else {
                            vfa vfaVar7 = vfaVar6;
                            if (zscVar instanceof gwc) {
                                gwc gwcVar = (gwc) zscVar;
                                TLRPC.Message message4 = gwcVar.message;
                                sparseArray2.put(message4.id, message4);
                                z3 = z4;
                                Utilities.d.b(new nda(vfaVar7, gwcVar, (byte) 1));
                                arrayList8.remove(i9);
                                i9--;
                                vfaVar3 = vfaVar7;
                                xo6Var = xo6Var3;
                                arrayList4 = arrayList8;
                                arrayList3 = arrayList9;
                            } else {
                                z3 = z4;
                                if (zscVar instanceof fwc) {
                                    fwc fwcVar = (fwc) zscVar;
                                    TLRPC.TL_message b3 = u74.b(fwcVar.message);
                                    sparseArray2.put(b3.id, b3);
                                    arrayList9.add(fwcVar.message);
                                    arrayList8.remove(i9);
                                    i9--;
                                    vfaVar3 = vfaVar7;
                                    xo6Var = xo6Var3;
                                    arrayList4 = arrayList8;
                                    arrayList3 = arrayList9;
                                } else if (zscVar instanceof dwc) {
                                    dwc dwcVar = (dwc) zscVar;
                                    long W1 = gj7.W1(dwcVar);
                                    tub O0 = vfaVar7.getMessagesController().O0(Long.valueOf(W1));
                                    if (!(O0 == null || O0.megagroup) || (messageReplyHeader = dwcVar.message.reply_to) == null || (messageReplyHeader.reply_to_top_id == 0 && messageReplyHeader.reply_to_msg_id == 0)) {
                                        xo6Var2 = xo6Var3;
                                        b = 1;
                                    } else {
                                        if (xo6Var4 == null) {
                                            xo6Var4 = new xo6();
                                        }
                                        long E0 = xa7.E0(dwcVar.message);
                                        SparseArray sparseArray3 = (SparseArray) xo6Var4.f(E0);
                                        if (sparseArray3 == null) {
                                            sparseArray3 = new SparseArray();
                                            xo6Var4.k(E0, sparseArray3);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = dwcVar.message.reply_to;
                                        int i10 = messageReplyHeader2.reply_to_top_id;
                                        if (i10 == 0) {
                                            i10 = messageReplyHeader2.reply_to_msg_id;
                                        }
                                        vfc vfcVar = (vfc) sparseArray3.get(i10);
                                        if (vfcVar == null) {
                                            vfcVar = new wfc();
                                            sparseArray3.put(i10, vfcVar);
                                        }
                                        cic cicVar = dwcVar.message.from_id;
                                        if (cicVar != null) {
                                            xo6Var2 = xo6Var3;
                                            vfcVar.recent_repliers.add(0, cicVar);
                                        } else {
                                            xo6Var2 = xo6Var3;
                                        }
                                        b = 1;
                                        vfcVar.replies++;
                                    }
                                    xo6 xo6Var5 = xo6Var4;
                                    TLRPC.Message message5 = dwcVar.message;
                                    sparseArray2.put(message5.id, message5);
                                    Utilities.d.b(new oda(vfaVar7, dwcVar, b));
                                    arrayList8.remove(i9);
                                    int i11 = i9 - 1;
                                    if (dwcVar.message.pinned) {
                                        arrayList4 = arrayList8;
                                        xo6Var = xo6Var2;
                                        arrayList3 = arrayList9;
                                        vfaVar4 = vfaVar7;
                                        Utilities.d.b(new pda(vfaVar7, dwcVar, W1, (byte) 1));
                                    } else {
                                        vfaVar4 = vfaVar7;
                                        arrayList4 = arrayList8;
                                        xo6Var = xo6Var2;
                                        arrayList3 = arrayList9;
                                    }
                                    xo6Var4 = xo6Var5;
                                    i9 = i11;
                                    vfaVar3 = vfaVar4;
                                } else {
                                    vfaVar3 = vfaVar7;
                                    xo6Var = xo6Var3;
                                    ArrayList<zsc> arrayList10 = arrayList8;
                                    arrayList3 = arrayList9;
                                    if (zscVar instanceof iwc) {
                                        TLRPC.Message message6 = ((iwc) zscVar).message;
                                        sparseArray2.put(message6.id, message6);
                                        arrayList10.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList10;
                                        i6 = 1;
                                        z5 = true;
                                    } else if (zscVar instanceof dxc) {
                                        q99 f = q99.f(vfaVar3.currentAccount);
                                        if (arrayList6.isEmpty()) {
                                            O1 = null;
                                            i5 = 0;
                                        } else {
                                            i5 = 0;
                                            O1 = xa7.O1(((xa7) arrayList6.get(0)).k);
                                        }
                                        f.j(zscVar, O1, (arrayList6.isEmpty() ? null : Integer.valueOf(xa7.N1(((xa7) arrayList6.get(i5)).k))).intValue());
                                        TLRPC.Message message7 = ((dxc) zscVar).message;
                                        sparseArray2.put(message7.id, message7);
                                        arrayList10.remove(i9);
                                        i9--;
                                        arrayList4 = arrayList10;
                                        vfaVar3 = vfaVar3;
                                    } else {
                                        arrayList4 = arrayList10;
                                        vfaVar3 = vfaVar3;
                                    }
                                }
                                i6 = 1;
                            }
                            i6 = 1;
                            z5 = false;
                        }
                        i9 += i6;
                        i8 = i6;
                        xo6Var3 = xo6Var;
                        arrayList8 = arrayList4;
                        arrayList9 = arrayList3;
                        z4 = z3;
                        vfaVar6 = vfaVar3;
                    }
                    final boolean z6 = z4;
                    int i12 = i8;
                    xo6 xo6Var6 = xo6Var3;
                    ArrayList arrayList11 = arrayList9;
                    if (!arrayList11.isEmpty()) {
                        vfaVar6.getMessagesStorage().k1(arrayList11, i12);
                    }
                    char c2 = 3;
                    char c3 = 4;
                    if (xo6Var4 != null) {
                        vfaVar6.getMessagesStorage().f1(null, null, xo6Var4, i12);
                        yv7 notificationCenter = vfaVar6.getNotificationCenter();
                        Object[] objArr = new Object[4];
                        i2 = 0;
                        objArr[0] = null;
                        objArr[i12] = null;
                        objArr[2] = xo6Var4;
                        objArr[3] = Boolean.TRUE;
                        notificationCenter.k(80, objArr);
                    } else {
                        i2 = 0;
                    }
                    int[] iArr = new int[i12];
                    iArr[i2] = i2;
                    final int[] iArr2 = {i2};
                    final ArrayList arrayList12 = new ArrayList();
                    int i13 = 0;
                    vfa vfaVar8 = vfaVar6;
                    while (i13 < arrayList6.size()) {
                        xa7 xa7Var2 = (xa7) arrayList6.get(i13);
                        String str2 = (String) arrayList7.get(i13);
                        TLRPC.Message message8 = xa7Var2.k;
                        int i14 = message8.id;
                        char c4 = c2;
                        final ArrayList arrayList13 = new ArrayList();
                        final vfa vfaVar9 = vfaVar8;
                        final int[] iArr3 = iArr;
                        Integer num = (Integer) xo6Var6.f(message8.random_id);
                        if (num == null || (message = (TLRPC.Message) sparseArray2.get(num.intValue())) == null) {
                            vfaVar2 = vfaVar9;
                            z2 = z6;
                            z = true;
                            Utilities.d.b(new qda(vfaVar2, ezcVar, (byte) 1));
                            vfaVar = vfaVar2;
                            r8 = z2;
                        } else {
                            xa7.E0(message);
                            arrayList13.add(message);
                            if ((message.flags & 33554432) != 0) {
                                TLRPC.Message message9 = xa7Var2.k;
                                c = c3;
                                message9.ttl_period = message.ttl_period;
                                message9.flags |= 33554432;
                            } else {
                                c = c3;
                            }
                            if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                xa7Var = xa7Var2;
                                ArrayList arrayList14 = arrayList7;
                                sparseArray = sparseArray2;
                                i3 = i14;
                                i4 = i13;
                                message2 = message8;
                                arrayList2 = arrayList12;
                                message3 = message;
                                vfaVar9.y0((xa7) arrayList6.get(0), message3, message.id, arrayList14, false, -1, message.params);
                                arrayList = arrayList14;
                            } else {
                                i3 = i14;
                                i4 = i13;
                                xa7Var = xa7Var2;
                                message2 = message8;
                                arrayList = arrayList7;
                                sparseArray = sparseArray2;
                                arrayList2 = arrayList12;
                                message3 = message;
                                vfaVar9.y0(xa7Var, message3, message3.id, Collections.singletonList(str2), false, -1, message3.params);
                            }
                            final int t1 = xa7Var.t1();
                            message2.id = message3.id;
                            int i15 = message3.quick_reply_shortcut_id;
                            message2.quick_reply_shortcut_id = i15;
                            if (i15 != 0) {
                                message2.flags |= TLObject.FLAG_30;
                            }
                            final long j = message3.grouped_id;
                            if (!z6) {
                                Integer num2 = (Integer) vfaVar9.getMessagesController().V.get(Long.valueOf(message3.dialog_id));
                                if (num2 == null) {
                                    num2 = Integer.valueOf(vfaVar9.getMessagesStorage().V(message3.dialog_id, message3.out));
                                    vfaVar9.getMessagesController().V.put(Long.valueOf(message3.dialog_id), num2);
                                }
                                message3.unread = num2.intValue() < message3.id;
                            }
                            iArr3[0] = iArr3[0] + 1;
                            arrayList2.add(Integer.valueOf(i3));
                            vfaVar9.getStatsController().i(a.f(), 1, 1);
                            message2.send_state = 0;
                            message2.errorAllowedPriceStars = 0L;
                            message2.errorNewPriceStars = 0L;
                            yv7 notificationCenter2 = vfaVar9.getNotificationCenter();
                            Integer valueOf = Integer.valueOf(i3);
                            Integer valueOf2 = Integer.valueOf(message2.id);
                            Long valueOf3 = Long.valueOf(message2.dialog_id);
                            Long valueOf4 = Long.valueOf(j);
                            Integer valueOf5 = Integer.valueOf(t1);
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
                            yv7 notificationCenter3 = vfaVar9.getNotificationCenter();
                            Integer valueOf7 = Integer.valueOf(i3);
                            Integer valueOf8 = Integer.valueOf(message2.id);
                            Long valueOf9 = Long.valueOf(message2.dialog_id);
                            Long valueOf10 = Long.valueOf(j);
                            Integer valueOf11 = Integer.valueOf(t1);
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
                            is3 is3Var = vfaVar9.getMessagesStorage().a;
                            final TLRPC.Message message10 = message2;
                            arrayList12 = arrayList2;
                            Runnable runnable = new Runnable() { // from class: yea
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
                                    boolean z7;
                                    final TLRPC.Message message11 = message10;
                                    boolean q5 = xa7.q5(message11);
                                    final boolean z8 = z5;
                                    if (q5) {
                                        r1 = 9;
                                    } else {
                                        if (message11.quick_reply_shortcut_id == 0 && message11.quick_reply_shortcut == null) {
                                            z7 = z8;
                                            final vfa vfaVar10 = vfa.this;
                                            xl7 messagesStorage = vfaVar10.getMessagesStorage();
                                            long j2 = message11.random_id;
                                            long G1 = xa7.G1(message11.peer_id);
                                            final int i16 = i3;
                                            boolean z9 = z7;
                                            messagesStorage.g2(j2, G1, Integer.valueOf(i16), message11.id, 0, z9 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            vfaVar10.getMessagesStorage().o1(arrayList13, true, false, false, 0, false, z9 ? 1 : 0, message11.quick_reply_shortcut_id);
                                            if (xa7.r3(message11)) {
                                                long G12 = xa7.G1(message11.peer_id);
                                                ArrayList arrayList15 = new ArrayList(1);
                                                arrayList15.add(Integer.valueOf(message11.id));
                                                vfaVar10.getMessagesStorage().T0(G12, arrayList15, false, false, z9 ? 1 : 0, (int) xa7.h2(vfaVar10.currentAccount, message11, 0));
                                                vfaVar10.getMessagesStorage().X1(G12, -G12, arrayList15, null);
                                                nm.h3(new gda(vfaVar10, G12, arrayList15, (byte) 0));
                                            }
                                            final int[] iArr4 = iArr2;
                                            final int[] iArr5 = iArr3;
                                            final boolean z10 = z6;
                                            final xa7 xa7Var3 = xa7Var;
                                            final SparseArray sparseArray4 = sparseArray;
                                            final ArrayList arrayList16 = arrayList12;
                                            final long j3 = j;
                                            final int i17 = t1;
                                            nm.h3(new Runnable() { // from class: hda
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z11;
                                                    int i18;
                                                    int[] iArr6 = iArr4;
                                                    int i19 = iArr6[0] + 1;
                                                    iArr6[0] = i19;
                                                    int i20 = iArr5[0];
                                                    vfa vfaVar11 = vfa.this;
                                                    boolean z12 = z10;
                                                    boolean z13 = z8;
                                                    if (i19 != i20 || z12 == z13) {
                                                        z11 = z13;
                                                    } else {
                                                        long E02 = xa7.E0(xa7Var3.k);
                                                        if (z13) {
                                                            SparseArray sparseArray5 = sparseArray4;
                                                            if (sparseArray5.size() > 1) {
                                                                i18 = sparseArray5.keyAt(0);
                                                                z11 = z13;
                                                                vfaVar11.getMessagesController().Z(arrayList16, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                            }
                                                        }
                                                        i18 = 0;
                                                        z11 = z13;
                                                        vfaVar11.getMessagesController().Z(arrayList16, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                    }
                                                    sy6 mediaDataController = vfaVar11.getMediaDataController();
                                                    TLRPC.Message message12 = message11;
                                                    mediaDataController.y0(message12.dialog_id);
                                                    yv7 notificationCenter4 = vfaVar11.getNotificationCenter();
                                                    int i21 = i16;
                                                    Integer valueOf13 = Integer.valueOf(i21);
                                                    Integer valueOf14 = Integer.valueOf(message12.id);
                                                    Long valueOf15 = Long.valueOf(message12.dialog_id);
                                                    long j4 = j3;
                                                    Long valueOf16 = Long.valueOf(j4);
                                                    int i22 = i17;
                                                    notificationCenter4.k(yv7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z11));
                                                    vfaVar11.getNotificationCenter().k(yv7.K, Integer.valueOf(i21), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i22), Boolean.valueOf(z11));
                                                    vfaVar11.c0(i21);
                                                    vfaVar11.h0(i21, z12);
                                                }
                                            });
                                        }
                                        r1 = 5;
                                    }
                                    z7 = r1;
                                    final vfa vfaVar102 = vfa.this;
                                    xl7 messagesStorage2 = vfaVar102.getMessagesStorage();
                                    long j22 = message11.random_id;
                                    long G13 = xa7.G1(message11.peer_id);
                                    final int i162 = i3;
                                    boolean z92 = z7;
                                    messagesStorage2.g2(j22, G13, Integer.valueOf(i162), message11.id, 0, z92 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    vfaVar102.getMessagesStorage().o1(arrayList13, true, false, false, 0, false, z92 ? 1 : 0, message11.quick_reply_shortcut_id);
                                    if (xa7.r3(message11)) {
                                    }
                                    final int[] iArr42 = iArr2;
                                    final int[] iArr52 = iArr3;
                                    final boolean z102 = z6;
                                    final xa7 xa7Var32 = xa7Var;
                                    final SparseArray sparseArray42 = sparseArray;
                                    final ArrayList arrayList162 = arrayList12;
                                    final long j32 = j;
                                    final int i172 = t1;
                                    nm.h3(new Runnable() { // from class: hda
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            boolean z11;
                                            int i18;
                                            int[] iArr6 = iArr42;
                                            int i19 = iArr6[0] + 1;
                                            iArr6[0] = i19;
                                            int i20 = iArr52[0];
                                            vfa vfaVar11 = vfa.this;
                                            boolean z12 = z102;
                                            boolean z13 = z8;
                                            if (i19 != i20 || z12 == z13) {
                                                z11 = z13;
                                            } else {
                                                long E02 = xa7.E0(xa7Var32.k);
                                                if (z13) {
                                                    SparseArray sparseArray5 = sparseArray42;
                                                    if (sparseArray5.size() > 1) {
                                                        i18 = sparseArray5.keyAt(0);
                                                        z11 = z13;
                                                        vfaVar11.getMessagesController().Z(arrayList162, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                                    }
                                                }
                                                i18 = 0;
                                                z11 = z13;
                                                vfaVar11.getMessagesController().Z(arrayList162, null, null, E02, false, z12 ? 1 : 0, false, 0L, null, 0, (z11 || z12) ? false : true, i18);
                                            }
                                            sy6 mediaDataController = vfaVar11.getMediaDataController();
                                            TLRPC.Message message12 = message11;
                                            mediaDataController.y0(message12.dialog_id);
                                            yv7 notificationCenter4 = vfaVar11.getNotificationCenter();
                                            int i21 = i162;
                                            Integer valueOf13 = Integer.valueOf(i21);
                                            Integer valueOf14 = Integer.valueOf(message12.id);
                                            Long valueOf15 = Long.valueOf(message12.dialog_id);
                                            long j4 = j32;
                                            Long valueOf16 = Long.valueOf(j4);
                                            int i22 = i172;
                                            notificationCenter4.k(yv7.J, valueOf13, valueOf14, message12, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z11));
                                            vfaVar11.getNotificationCenter().k(yv7.K, Integer.valueOf(i21), Integer.valueOf(message12.id), message12, Long.valueOf(message12.dialog_id), Long.valueOf(j4), Integer.valueOf(i22), Boolean.valueOf(z11));
                                            vfaVar11.c0(i21);
                                            vfaVar11.h0(i21, z12);
                                        }
                                    });
                                }
                            };
                            vfaVar8 = vfaVar9;
                            is3Var.b(runnable);
                            i13 = i4 + 1;
                            c2 = c4;
                            iArr = iArr3;
                            sparseArray2 = sparseArray;
                            c3 = c;
                            arrayList7 = arrayList;
                            xo6Var6 = xo6Var6;
                        }
                    }
                    z2 = z6;
                    z = false;
                    vfaVar2 = vfaVar8;
                    Utilities.d.b(new qda(vfaVar2, ezcVar, (byte) 1));
                    vfaVar = vfaVar2;
                    r8 = z2;
                } else {
                    r8 = z4;
                    i = 2;
                    qk.c0(vfaVar5.currentAccount, tL_error, null, tLMethod, new Object[0]);
                    z = true;
                    vfaVar = vfaVar5;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        xa7 xa7Var3 = (xa7) arrayList6.get(i16);
                        TLRPC.Message message11 = xa7Var3.k;
                        vfaVar.getMessagesStorage().R0(r8, message11);
                        int i17 = i;
                        message11.send_state = i17;
                        if (r8 == 0 && tL_error != null && (str = tL_error.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            o5b.v(vfaVar.currentAccount, false);
                            message11.errorAllowedPriceStars = o5b.l(tLMethod);
                            message11.errorNewPriceStars = Long.parseLong(tL_error.text.substring(23));
                            o5b.v(vfaVar.currentAccount, false).e0(Arrays.asList(xa7Var3));
                            vfaVar.getMessagesStorage().d2(xa7.E0(message11), message11);
                        }
                        vfaVar.getNotificationCenter().k(23, Integer.valueOf(message11.id));
                        vfaVar.c0(message11.id);
                        vfaVar.h0(message11.id, r8);
                        i16++;
                        i = i17;
                    }
                    break;
                }
                break;
            case 1:
                vfa vfaVar10 = (vfa) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLRPC.Message message12 = (TLRPC.Message) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                xa7 xa7Var4 = (xa7) this.n;
                boolean z7 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (tL_error2 == null) {
                    String str3 = message12.attachPath;
                    ezc ezcVar2 = (ezc) tLObject2;
                    ArrayList<zsc> arrayList15 = ezcVar2.updates;
                    message12.send_state = 0;
                    ArrayList arrayList16 = new ArrayList();
                    arrayList16.add(message12);
                    vfaVar10.getMessagesStorage().o1(arrayList16, false, true, false, 0, false, 0, 0L);
                    tte tteVar = vfaVar10.getMessagesController().m4;
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) tteVar.e.f(tte.q(message12.id, -message12.dialog_id));
                    if (tL_forumTopic != null) {
                        tL_forumTopic.topMessage = message12;
                        tteVar.z(-message12.dialog_id, true);
                    }
                    Utilities.d.b(new ffa(vfaVar10, ezcVar2, message12, z7, (byte) 0));
                    break;
                } else {
                    qk.c0(vfaVar10.currentAccount, tL_error2, null, tLMethod2, new Object[0]);
                    vfaVar10.h0(message12.id, z7);
                    vfaVar10.k0(xa7Var4);
                    break;
                }
            case 2:
                ((hi2) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (qzc) this.f);
                break;
            case 3:
                rz4 rz4Var = (rz4) this.b;
                nz4 nz4Var = (nz4) this.c;
                boolean z8 = this.e;
                int[] iArr4 = (int[]) this.d;
                nz4 nz4Var2 = (nz4) this.h;
                qz4[] qz4VarArr = (qz4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList17 = rz4Var.c;
                rz4Var.f = false;
                if (nz4Var != null && (z8 || iArr4.length > 0)) {
                    if (nz4Var2 != null) {
                        rz4Var.d = nz4Var;
                    }
                    for (int i18 = 0; i18 < qz4VarArr.length; i18++) {
                        if (arrayList17.contains(qz4VarArr[i18])) {
                            qz4 qz4Var = qz4VarArr[i18];
                            Object obj = objArr4[i18];
                            qz4Var.a(nz4Var, iArr4);
                        }
                    }
                    for (qz4 qz4Var2 : (qz4[]) arrayList17.toArray(new qz4[0])) {
                        int i19 = 0;
                        while (true) {
                            if (i19 >= qz4VarArr.length) {
                                i19 = -1;
                            } else if (qz4VarArr[i19] != qz4Var2) {
                                i19++;
                            }
                        }
                        if (i19 < 0 && arrayList17.contains(qz4Var2)) {
                            qz4Var2.a(nz4Var, iArr4);
                        }
                    }
                }
                rz4Var.e();
                break;
            case 4:
                k77 k77Var = (k77) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                ewb ewbVar = (ewb) this.h;
                boolean z9 = this.e;
                qzc qzcVar = (qzc) this.n;
                t0e t0eVar = (t0e) this.f;
                int i20 = k77Var.k;
                ArrayList arrayList18 = k77Var.e;
                e eVar = k77Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        qk.c0(i20, tL_error3, eVar, t0eVar, new Object[0]);
                        break;
                    } else {
                        jzc jzcVar = (jzc) tLObject3;
                        if (!jzcVar.chats.isEmpty()) {
                            gj7.w1(i20).j3(0, jzcVar.chats.get(0).id, true);
                        }
                        int i21 = 0;
                        while (true) {
                            if (i21 < arrayList18.size()) {
                                if (((ewb) arrayList18.get(i21)).user_id == ewbVar.user_id) {
                                    arrayList18.remove(i21);
                                } else {
                                    i21++;
                                }
                            }
                        }
                        vc vcVar = k77Var.f;
                        k77 k77Var2 = (k77) vcVar.d;
                        int i22 = 0;
                        while (true) {
                            arrayList5 = k77Var2.c;
                            if (i22 >= arrayList5.size()) {
                                i7 = -1;
                            } else if (((ewb) arrayList5.get(i22)).user_id == ewbVar.user_id) {
                                i7 = i22;
                            } else {
                                i22++;
                            }
                        }
                        if (i7 >= 0) {
                            arrayList5.remove(i7);
                            vcVar.s((!((k77) vcVar.d).B ? 1 : 0) + i7);
                            if (arrayList5.isEmpty()) {
                                vcVar.s(1);
                            }
                        }
                        k77Var.f(k77Var.t, false, true);
                        if (z9) {
                            z31 z31Var = new z31(eVar.getParentActivity(), eVar.getResourceProvider());
                            cg0 cg0Var = z31Var.a;
                            cg0Var.setRoundRadius(nm.M(15.0f));
                            cg0Var.g(qzcVar, new sd0(0, qzcVar));
                            String k = n6f.k(qzcVar, true);
                            String a0 = k77Var.a ? ki6.a0("HasBeenAddedToChannel", null, 2131749006, k) : ki6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new a3f(nm.o()), indexOf, k.length() + indexOf, 18);
                            z31Var.b.setText(spannableStringBuilder);
                            if (arrayList18.isEmpty()) {
                                n41.g(eVar, z31Var, 2750).j();
                            } else {
                                n41.f(k77Var.h, z31Var, 2750).j();
                            }
                        }
                        r6 y = eVar.getActionBar().y();
                        if (TextUtils.isEmpty(k77Var.t) && k77Var.l) {
                            y.i(0).setVisibility(arrayList18.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                eta etaVar = (eta) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                s7c s7cVar = (s7c) this.h;
                mo9 mo9Var = (mo9) this.n;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean z10 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof ezc) {
                    Utilities.d.b(new yma((Object) etaVar, s7cVar.matched_subscription_id, tLObject4, (Object) str5, (byte) 5));
                    mo9Var.a("ok");
                    break;
                } else {
                    String str6 = tL_error4 != null ? tL_error4.text : null;
                    etaVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new xna(b2, etaVar, tL_error4, str5));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z10) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            mo9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            mo9Var.a(str6);
                            break;
                        } else {
                            mo9Var.a("fallback");
                            break;
                        }
                    } else {
                        etaVar.u(null);
                        Utilities.d.c(new xx8(etaVar, str4, s7cVar, mo9Var), 2000L);
                        break;
                    }
                }
            case 6:
                File file = (File) this.b;
                ArrayList arrayList19 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                yv1 yv1Var = (yv1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.n;
                boolean z11 = this.e;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.f;
                arrayList19.add(new uu6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList19, 0, 11, false, new jcb(), yv1Var);
                PhotoViewer.s0().U(document, z11 ? document : null, false, null);
                my2.e().T = z11 ? tL_messages_stickerSet : null;
                break;
            default:
                ((q2f) this.b).B0((TLRPC.TL_error) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (q3d) this.f);
                break;
        }
    }

    public /* synthetic */ gea(rz4 rz4Var, nz4 nz4Var, boolean z, int[] iArr, nz4 nz4Var2, qz4[] qz4VarArr, nz4 nz4Var3, Object[] objArr) {
        this.b = rz4Var;
        this.c = nz4Var;
        this.e = z;
        this.d = iArr;
        this.h = nz4Var2;
        this.n = qz4VarArr;
        this.f = objArr;
    }

    public /* synthetic */ gea(k77 k77Var, TLRPC.TL_error tL_error, TLObject tLObject, ewb ewbVar, boolean z, qzc qzcVar, t0e t0eVar) {
        this.b = k77Var;
        this.c = tL_error;
        this.d = tLObject;
        this.h = ewbVar;
        this.e = z;
        this.n = qzcVar;
        this.f = t0eVar;
    }

    public /* synthetic */ gea(vfa vfaVar, TLRPC.TL_error tL_error, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = vfaVar;
        this.c = tL_error;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ gea(vfa vfaVar, TLRPC.TL_error tL_error, TLRPC.Message message, TLObject tLObject, xa7 xa7Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = vfaVar;
        this.c = tL_error;
        this.h = message;
        this.d = tLObject;
        this.n = xa7Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ gea(eta etaVar, TLObject tLObject, s7c s7cVar, mo9 mo9Var, TLRPC.TL_error tL_error, boolean z, String str) {
        this.b = etaVar;
        this.d = tLObject;
        this.h = s7cVar;
        this.n = mo9Var;
        this.c = tL_error;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ gea(q2f q2fVar, TLRPC.TL_error tL_error, boolean z, TLObject tLObject, byte[] bArr, String str, q3d q3dVar) {
        this.b = q2fVar;
        this.c = tL_error;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = q3dVar;
    }

    public /* synthetic */ gea(File file, ArrayList arrayList, e eVar, yv1 yv1Var, TLRPC.Document document, boolean z, TLRPC.TL_messages_stickerSet tL_messages_stickerSet) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = yv1Var;
        this.n = document;
        this.e = z;
        this.f = tL_messages_stickerSet;
    }
}
