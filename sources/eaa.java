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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class eaa implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ eaa(vg2 vg2Var, jxb jxbVar, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, s8d s8dVar) {
        this.b = vg2Var;
        this.c = jxbVar;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = s8dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        hba hbaVar;
        ?? r3;
        String str;
        int i;
        boolean z2;
        fac facVar;
        int i2;
        final z77 z77Var;
        fac facVar2;
        final SparseArray sparseArray;
        ArrayList arrayList;
        int i3;
        final int i4;
        char c;
        final ArrayList arrayList2;
        boolean z3;
        ArrayList<a2d> arrayList3;
        ArrayList arrayList4;
        byte b2;
        bm6 bm6Var;
        int i5;
        String O1;
        ihc ihcVar;
        bm6 bm6Var2;
        long j;
        bm6 bm6Var3;
        bm6 bm6Var4;
        hba hbaVar2;
        boolean z4;
        ArrayList arrayList5;
        int i6;
        int i7 = 1;
        switch (this.a) {
            case 0:
                hba hbaVar3 = (hba) this.b;
                jxb jxbVar = (jxb) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                byte b3 = 2;
                if (jxbVar == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    bm6 bm6Var5 = new bm6();
                    g8d g8dVar = (g8d) tLObject;
                    ArrayList<a2d> arrayList8 = g8dVar.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i8 = 0;
                    bm6 bm6Var6 = null;
                    boolean z7 = z5;
                    hba hbaVar4 = hbaVar3;
                    while (true) {
                        int i9 = i7;
                        if (i8 < arrayList8.size()) {
                            a2d a2dVar = arrayList8.get(i8);
                            if (a2dVar instanceof v4d) {
                                v4d v4dVar = (v4d) a2dVar;
                                z4 = z7;
                                bm6Var5.k(v4dVar.random_id, Integer.valueOf(v4dVar.id));
                                arrayList8.remove(i8);
                            } else {
                                z3 = z7;
                                if (a2dVar instanceof h5d) {
                                    h5d h5dVar = (h5d) a2dVar;
                                    fac facVar3 = h5dVar.message;
                                    sparseArray2.put(facVar3.id, facVar3);
                                    Utilities.d.b(new b9a(hbaVar4, h5dVar, b3));
                                    arrayList8.remove(i8);
                                    i8--;
                                    arrayList3 = arrayList8;
                                    arrayList4 = arrayList9;
                                    b2 = b3;
                                    i7 = i9;
                                    z6 = false;
                                    z3 = z3;
                                    bm6Var = bm6Var5;
                                    i8 += i7;
                                    arrayList8 = arrayList3;
                                    bm6Var5 = bm6Var;
                                    arrayList9 = arrayList4;
                                    z7 = z3;
                                    b3 = b2;
                                    hbaVar4 = hbaVar4;
                                } else if (a2dVar instanceof g5d) {
                                    g5d g5dVar = (g5d) a2dVar;
                                    thc b4 = u54.b(g5dVar.message);
                                    sparseArray2.put(b4.id, b4);
                                    arrayList9.add(g5dVar.message);
                                    arrayList8.remove(i8);
                                    z4 = z3;
                                } else {
                                    if (a2dVar instanceof e5d) {
                                        e5d e5dVar = (e5d) a2dVar;
                                        ArrayList arrayList10 = arrayList9;
                                        bm6 bm6Var7 = bm6Var6;
                                        long W1 = gg7.W1(e5dVar);
                                        b2 = b3;
                                        iqb O0 = hbaVar4.getMessagesController().O0(Long.valueOf(W1));
                                        if (!(O0 == null || O0.megagroup) || (ihcVar = e5dVar.message.reply_to) == null || (ihcVar.reply_to_top_id == 0 && ihcVar.reply_to_msg_id == 0)) {
                                            j = W1;
                                            bm6Var2 = bm6Var7;
                                        } else {
                                            bm6Var2 = bm6Var7 == null ? new bm6() : bm6Var7;
                                            j = W1;
                                            long E0 = z77.E0(e5dVar.message);
                                            SparseArray sparseArray3 = (SparseArray) bm6Var2.f(E0);
                                            if (sparseArray3 == null) {
                                                sparseArray3 = new SparseArray();
                                                bm6Var2.k(E0, sparseArray3);
                                            }
                                            ihc ihcVar2 = e5dVar.message.reply_to;
                                            int i10 = ihcVar2.reply_to_top_id;
                                            if (i10 == 0) {
                                                i10 = ihcVar2.reply_to_msg_id;
                                            }
                                            fhc fhcVar = (fhc) sparseArray3.get(i10);
                                            if (fhcVar == null) {
                                                fhcVar = new ghc();
                                                sparseArray3.put(i10, fhcVar);
                                            }
                                            bnc bncVar = e5dVar.message.from_id;
                                            if (bncVar != null) {
                                                fhcVar.recent_repliers.add(0, bncVar);
                                            }
                                            fhcVar.replies++;
                                        }
                                        fac facVar4 = e5dVar.message;
                                        sparseArray2.put(facVar4.id, facVar4);
                                        Utilities.d.b(new c9a(hbaVar4, e5dVar, i9));
                                        arrayList8.remove(i8);
                                        int i11 = i8 - 1;
                                        if (e5dVar.message.pinned) {
                                            hba hbaVar5 = hbaVar4;
                                            bm6Var4 = bm6Var2;
                                            arrayList3 = arrayList8;
                                            bm6Var3 = bm6Var5;
                                            arrayList4 = arrayList10;
                                            hbaVar2 = hbaVar5;
                                            Utilities.d.b(new d9a(hbaVar5, e5dVar, j, (byte) 1));
                                        } else {
                                            bm6Var3 = bm6Var5;
                                            arrayList4 = arrayList10;
                                            bm6Var4 = bm6Var2;
                                            arrayList3 = arrayList8;
                                            hbaVar2 = hbaVar4;
                                        }
                                        i8 = i11;
                                        bm6Var = bm6Var3;
                                        bm6Var6 = bm6Var4;
                                        hbaVar4 = hbaVar2;
                                    } else {
                                        arrayList3 = arrayList8;
                                        arrayList4 = arrayList9;
                                        bm6 bm6Var8 = bm6Var6;
                                        b2 = b3;
                                        bm6Var = bm6Var5;
                                        if (a2dVar instanceof j5d) {
                                            fac facVar5 = ((j5d) a2dVar).message;
                                            sparseArray2.put(facVar5.id, facVar5);
                                            arrayList3.remove(i8);
                                            i8--;
                                            bm6Var6 = bm6Var8;
                                            i7 = 1;
                                            z6 = true;
                                        } else if (a2dVar instanceof e6d) {
                                            c69 f = c69.f(hbaVar4.currentAccount);
                                            if (arrayList6.isEmpty()) {
                                                i5 = 0;
                                                O1 = null;
                                            } else {
                                                i5 = 0;
                                                O1 = z77.O1(((z77) arrayList6.get(0)).k);
                                            }
                                            f.j(a2dVar, O1, (arrayList6.isEmpty() ? null : Integer.valueOf(z77.N1(((z77) arrayList6.get(i5)).k))).intValue());
                                            fac facVar6 = ((e6d) a2dVar).message;
                                            sparseArray2.put(facVar6.id, facVar6);
                                            arrayList3.remove(i8);
                                            i8--;
                                            bm6Var6 = bm6Var8;
                                            i7 = 1;
                                            z6 = false;
                                        } else {
                                            bm6Var6 = bm6Var8;
                                            hbaVar4 = hbaVar4;
                                        }
                                        i8 += i7;
                                        arrayList8 = arrayList3;
                                        bm6Var5 = bm6Var;
                                        arrayList9 = arrayList4;
                                        z7 = z3;
                                        b3 = b2;
                                        hbaVar4 = hbaVar4;
                                    }
                                    i7 = 1;
                                    i8 += i7;
                                    arrayList8 = arrayList3;
                                    bm6Var5 = bm6Var;
                                    arrayList9 = arrayList4;
                                    z7 = z3;
                                    b3 = b2;
                                    hbaVar4 = hbaVar4;
                                }
                            }
                            i8--;
                            arrayList3 = arrayList8;
                            arrayList4 = arrayList9;
                            b2 = b3;
                            i7 = i9;
                            z3 = z4;
                            bm6Var = bm6Var5;
                            i8 += i7;
                            arrayList8 = arrayList3;
                            bm6Var5 = bm6Var;
                            arrayList9 = arrayList4;
                            z7 = z3;
                            b3 = b2;
                            hbaVar4 = hbaVar4;
                        } else {
                            final boolean z8 = z7;
                            ArrayList arrayList11 = arrayList9;
                            bm6 bm6Var9 = bm6Var6;
                            b = b3;
                            bm6 bm6Var10 = bm6Var5;
                            if (!arrayList11.isEmpty()) {
                                hbaVar4.getMessagesStorage().l1(arrayList11, i9);
                            }
                            char c2 = 3;
                            if (bm6Var9 != null) {
                                hbaVar4.getMessagesStorage().g1(null, null, bm6Var9, i9);
                                ws7 notificationCenter = hbaVar4.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                i = 0;
                                objArr[0] = null;
                                objArr[i9] = null;
                                objArr[b] = bm6Var9;
                                objArr[3] = Boolean.TRUE;
                                notificationCenter.k(80, objArr);
                            } else {
                                i = 0;
                            }
                            int[] iArr = new int[i9];
                            iArr[i] = i;
                            final int[] iArr2 = {i};
                            ArrayList arrayList12 = new ArrayList();
                            int i12 = 0;
                            while (i12 < arrayList6.size()) {
                                z77 z77Var2 = (z77) arrayList6.get(i12);
                                String str2 = (String) arrayList7.get(i12);
                                fac facVar7 = z77Var2.k;
                                char c3 = c2;
                                int i13 = facVar7.id;
                                ArrayList arrayList13 = arrayList7;
                                ArrayList arrayList14 = new ArrayList();
                                int i14 = i12;
                                Integer num = (Integer) bm6Var10.f(facVar7.random_id);
                                if (num == null || (facVar = (fac) sparseArray2.get(num.intValue())) == null) {
                                    z2 = z8;
                                    z = true;
                                    Utilities.d.b(new e9a(hbaVar4, g8dVar, (byte) 1));
                                    r3 = z2;
                                    hbaVar = hbaVar4;
                                } else {
                                    z77.E0(facVar);
                                    arrayList14.add(facVar);
                                    if ((facVar.flags & 33554432) != 0) {
                                        fac facVar8 = z77Var2.k;
                                        i2 = i13;
                                        facVar8.ttl_period = facVar.ttl_period;
                                        facVar8.flags |= 33554432;
                                    } else {
                                        i2 = i13;
                                    }
                                    if (tLMethod instanceof TLRPC.TL_messages_sendMedia) {
                                        z77Var = z77Var2;
                                        sparseArray = sparseArray2;
                                        i3 = i14;
                                        i4 = i2;
                                        c = 4;
                                        arrayList2 = arrayList14;
                                        facVar2 = facVar7;
                                        hbaVar4.y0((z77) arrayList6.get(0), facVar, facVar.id, arrayList13, false, -1, facVar.params);
                                        arrayList = arrayList13;
                                    } else {
                                        z77Var = z77Var2;
                                        facVar2 = facVar7;
                                        sparseArray = sparseArray2;
                                        arrayList = arrayList13;
                                        i3 = i14;
                                        i4 = i2;
                                        c = 4;
                                        arrayList2 = arrayList14;
                                        hbaVar4.y0(z77Var, facVar, facVar.id, Collections.singletonList(str2), false, -1, facVar.params);
                                    }
                                    final int t1 = z77Var.t1();
                                    facVar2.id = facVar.id;
                                    int i15 = facVar.quick_reply_shortcut_id;
                                    facVar2.quick_reply_shortcut_id = i15;
                                    if (i15 != 0) {
                                        facVar2.flags |= TLObject.FLAG_30;
                                    }
                                    final long j2 = facVar.grouped_id;
                                    if (!z8) {
                                        Integer num2 = (Integer) hbaVar4.getMessagesController().V.get(Long.valueOf(facVar.dialog_id));
                                        if (num2 == null) {
                                            num2 = Integer.valueOf(hbaVar4.getMessagesStorage().W(facVar.dialog_id, facVar.out));
                                            hbaVar4.getMessagesController().V.put(Long.valueOf(facVar.dialog_id), num2);
                                        }
                                        facVar.unread = num2.intValue() < facVar.id;
                                    }
                                    iArr[0] = iArr[0] + 1;
                                    arrayList12.add(Integer.valueOf(i4));
                                    hbaVar4.getStatsController().i(a.f(), 1, 1);
                                    facVar2.send_state = 0;
                                    facVar2.errorAllowedPriceStars = 0L;
                                    facVar2.errorNewPriceStars = 0L;
                                    ws7 notificationCenter2 = hbaVar4.getNotificationCenter();
                                    Integer valueOf = Integer.valueOf(i4);
                                    Integer valueOf2 = Integer.valueOf(facVar2.id);
                                    Long valueOf3 = Long.valueOf(facVar2.dialog_id);
                                    Long valueOf4 = Long.valueOf(j2);
                                    Integer valueOf5 = Integer.valueOf(t1);
                                    Boolean valueOf6 = Boolean.valueOf(z6);
                                    final int[] iArr3 = iArr;
                                    final ArrayList arrayList15 = arrayList12;
                                    Object[] objArr2 = new Object[7];
                                    objArr2[0] = valueOf;
                                    objArr2[1] = valueOf2;
                                    objArr2[b] = facVar2;
                                    objArr2[c3] = valueOf3;
                                    objArr2[c] = valueOf4;
                                    objArr2[5] = valueOf5;
                                    objArr2[6] = valueOf6;
                                    notificationCenter2.k(21, objArr2);
                                    ws7 notificationCenter3 = hbaVar4.getNotificationCenter();
                                    Integer valueOf7 = Integer.valueOf(i4);
                                    Integer valueOf8 = Integer.valueOf(facVar2.id);
                                    Long valueOf9 = Long.valueOf(facVar2.dialog_id);
                                    Long valueOf10 = Long.valueOf(j2);
                                    Integer valueOf11 = Integer.valueOf(t1);
                                    Boolean valueOf12 = Boolean.valueOf(z6);
                                    Object[] objArr3 = new Object[7];
                                    objArr3[0] = valueOf7;
                                    objArr3[1] = valueOf8;
                                    objArr3[b] = facVar2;
                                    objArr3[c3] = valueOf9;
                                    objArr3[c] = valueOf10;
                                    objArr3[5] = valueOf11;
                                    objArr3[6] = valueOf12;
                                    notificationCenter3.k(22, objArr3);
                                    final fac facVar9 = facVar2;
                                    final hba hbaVar6 = hbaVar4;
                                    hbaVar4.getMessagesStorage().a.b(new Runnable() { // from class: raa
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
                                            boolean z9;
                                            final fac facVar10 = facVar9;
                                            boolean r5 = z77.r5(facVar10);
                                            final boolean z10 = z6;
                                            if (r5) {
                                                r1 = 9;
                                            } else {
                                                if (facVar10.quick_reply_shortcut_id == 0 && facVar10.quick_reply_shortcut == null) {
                                                    z9 = z10;
                                                    final hba hbaVar7 = hba.this;
                                                    wi7 messagesStorage = hbaVar7.getMessagesStorage();
                                                    long j3 = facVar10.random_id;
                                                    long G1 = z77.G1(facVar10.peer_id);
                                                    final int i16 = i4;
                                                    boolean z11 = z9;
                                                    messagesStorage.h2(j3, G1, Integer.valueOf(i16), facVar10.id, 0, z11 ? 1 : 0, facVar10.quick_reply_shortcut_id);
                                                    hbaVar7.getMessagesStorage().p1(arrayList2, true, false, false, 0, false, z11 ? 1 : 0, facVar10.quick_reply_shortcut_id);
                                                    if (z77.s3(facVar10)) {
                                                        long G12 = z77.G1(facVar10.peer_id);
                                                        ArrayList arrayList16 = new ArrayList(1);
                                                        arrayList16.add(Integer.valueOf(facVar10.id));
                                                        hbaVar7.getMessagesStorage().U0(G12, arrayList16, false, false, z11 ? 1 : 0, (int) z77.h2(hbaVar7.currentAccount, facVar10, 0));
                                                        hbaVar7.getMessagesStorage().Y1(G12, -G12, arrayList16, null);
                                                        pm.h3(new y8a(hbaVar7, G12, arrayList16, (byte) 0));
                                                    }
                                                    final int[] iArr4 = iArr2;
                                                    final int[] iArr5 = iArr3;
                                                    final boolean z12 = z8;
                                                    final z77 z77Var3 = z77Var;
                                                    final SparseArray sparseArray4 = sparseArray;
                                                    final ArrayList arrayList17 = arrayList15;
                                                    final long j4 = j2;
                                                    final int i17 = t1;
                                                    pm.h3(new Runnable() { // from class: z8a
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            boolean z13;
                                                            int i18;
                                                            int[] iArr6 = iArr4;
                                                            int i19 = iArr6[0] + 1;
                                                            iArr6[0] = i19;
                                                            int i20 = iArr5[0];
                                                            hba hbaVar8 = hba.this;
                                                            boolean z14 = z12;
                                                            boolean z15 = z10;
                                                            if (i19 != i20 || z14 == z15) {
                                                                z13 = z15;
                                                            } else {
                                                                long E02 = z77.E0(z77Var3.k);
                                                                if (z15) {
                                                                    SparseArray sparseArray5 = sparseArray4;
                                                                    if (sparseArray5.size() > 1) {
                                                                        i18 = sparseArray5.keyAt(0);
                                                                        z13 = z15;
                                                                        hbaVar8.getMessagesController().Z(arrayList17, null, null, E02, false, z14 ? 1 : 0, false, 0L, null, 0, (z13 || z14) ? false : true, i18);
                                                                    }
                                                                }
                                                                i18 = 0;
                                                                z13 = z15;
                                                                hbaVar8.getMessagesController().Z(arrayList17, null, null, E02, false, z14 ? 1 : 0, false, 0L, null, 0, (z13 || z14) ? false : true, i18);
                                                            }
                                                            cw6 mediaDataController = hbaVar8.getMediaDataController();
                                                            fac facVar11 = facVar10;
                                                            mediaDataController.y0(facVar11.dialog_id);
                                                            ws7 notificationCenter4 = hbaVar8.getNotificationCenter();
                                                            int i21 = i16;
                                                            Integer valueOf13 = Integer.valueOf(i21);
                                                            Integer valueOf14 = Integer.valueOf(facVar11.id);
                                                            Long valueOf15 = Long.valueOf(facVar11.dialog_id);
                                                            long j5 = j4;
                                                            Long valueOf16 = Long.valueOf(j5);
                                                            int i22 = i17;
                                                            notificationCenter4.k(ws7.J, valueOf13, valueOf14, facVar11, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z13));
                                                            hbaVar8.getNotificationCenter().k(ws7.K, Integer.valueOf(i21), Integer.valueOf(facVar11.id), facVar11, Long.valueOf(facVar11.dialog_id), Long.valueOf(j5), Integer.valueOf(i22), Boolean.valueOf(z13));
                                                            hbaVar8.c0(i21);
                                                            hbaVar8.h0(i21, z14);
                                                        }
                                                    });
                                                }
                                                r1 = 5;
                                            }
                                            z9 = r1;
                                            final hba hbaVar72 = hba.this;
                                            wi7 messagesStorage2 = hbaVar72.getMessagesStorage();
                                            long j32 = facVar10.random_id;
                                            long G13 = z77.G1(facVar10.peer_id);
                                            final int i162 = i4;
                                            boolean z112 = z9;
                                            messagesStorage2.h2(j32, G13, Integer.valueOf(i162), facVar10.id, 0, z112 ? 1 : 0, facVar10.quick_reply_shortcut_id);
                                            hbaVar72.getMessagesStorage().p1(arrayList2, true, false, false, 0, false, z112 ? 1 : 0, facVar10.quick_reply_shortcut_id);
                                            if (z77.s3(facVar10)) {
                                            }
                                            final int[] iArr42 = iArr2;
                                            final int[] iArr52 = iArr3;
                                            final boolean z122 = z8;
                                            final z77 z77Var32 = z77Var;
                                            final SparseArray sparseArray42 = sparseArray;
                                            final ArrayList arrayList172 = arrayList15;
                                            final long j42 = j2;
                                            final int i172 = t1;
                                            pm.h3(new Runnable() { // from class: z8a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z13;
                                                    int i18;
                                                    int[] iArr6 = iArr42;
                                                    int i19 = iArr6[0] + 1;
                                                    iArr6[0] = i19;
                                                    int i20 = iArr52[0];
                                                    hba hbaVar8 = hba.this;
                                                    boolean z14 = z122;
                                                    boolean z15 = z10;
                                                    if (i19 != i20 || z14 == z15) {
                                                        z13 = z15;
                                                    } else {
                                                        long E02 = z77.E0(z77Var32.k);
                                                        if (z15) {
                                                            SparseArray sparseArray5 = sparseArray42;
                                                            if (sparseArray5.size() > 1) {
                                                                i18 = sparseArray5.keyAt(0);
                                                                z13 = z15;
                                                                hbaVar8.getMessagesController().Z(arrayList172, null, null, E02, false, z14 ? 1 : 0, false, 0L, null, 0, (z13 || z14) ? false : true, i18);
                                                            }
                                                        }
                                                        i18 = 0;
                                                        z13 = z15;
                                                        hbaVar8.getMessagesController().Z(arrayList172, null, null, E02, false, z14 ? 1 : 0, false, 0L, null, 0, (z13 || z14) ? false : true, i18);
                                                    }
                                                    cw6 mediaDataController = hbaVar8.getMediaDataController();
                                                    fac facVar11 = facVar10;
                                                    mediaDataController.y0(facVar11.dialog_id);
                                                    ws7 notificationCenter4 = hbaVar8.getNotificationCenter();
                                                    int i21 = i162;
                                                    Integer valueOf13 = Integer.valueOf(i21);
                                                    Integer valueOf14 = Integer.valueOf(facVar11.id);
                                                    Long valueOf15 = Long.valueOf(facVar11.dialog_id);
                                                    long j5 = j42;
                                                    Long valueOf16 = Long.valueOf(j5);
                                                    int i22 = i172;
                                                    notificationCenter4.k(ws7.J, valueOf13, valueOf14, facVar11, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z13));
                                                    hbaVar8.getNotificationCenter().k(ws7.K, Integer.valueOf(i21), Integer.valueOf(facVar11.id), facVar11, Long.valueOf(facVar11.dialog_id), Long.valueOf(j5), Integer.valueOf(i22), Boolean.valueOf(z13));
                                                    hbaVar8.c0(i21);
                                                    hbaVar8.h0(i21, z14);
                                                }
                                            });
                                        }
                                    });
                                    i12 = i3 + 1;
                                    c2 = c3;
                                    iArr = iArr3;
                                    sparseArray2 = sparseArray;
                                    arrayList12 = arrayList15;
                                    arrayList7 = arrayList;
                                }
                            }
                            z2 = z8;
                            z = false;
                            Utilities.d.b(new e9a(hbaVar4, g8dVar, (byte) 1));
                            r3 = z2;
                            hbaVar = hbaVar4;
                        }
                    }
                } else {
                    b = 2;
                    sk.c0(hbaVar3.currentAccount, jxbVar, null, tLMethod, new Object[0]);
                    z = true;
                    r3 = z5;
                    hbaVar = hbaVar3;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        z77 z77Var3 = (z77) arrayList6.get(i16);
                        fac facVar10 = z77Var3.k;
                        hbaVar.getMessagesStorage().S0(r3, facVar10);
                        byte b5 = b;
                        facVar10.send_state = b5;
                        if (r3 == 0 && jxbVar != null && (str = jxbVar.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            l0b.v(hbaVar.currentAccount, false);
                            facVar10.errorAllowedPriceStars = l0b.l(tLMethod);
                            facVar10.errorNewPriceStars = Long.parseLong(jxbVar.text.substring(23));
                            l0b.v(hbaVar.currentAccount, false).e0(Arrays.asList(z77Var3));
                            hbaVar.getMessagesStorage().e2(z77.E0(facVar10), facVar10);
                        }
                        hbaVar.getNotificationCenter().k(23, Integer.valueOf(facVar10.id));
                        hbaVar.c0(facVar10.id);
                        hbaVar.h0(facVar10.id, r3);
                        i16++;
                        b = b5;
                    }
                    break;
                }
                break;
            case 1:
                hba hbaVar7 = (hba) this.b;
                jxb jxbVar2 = (jxb) this.c;
                fac facVar11 = (fac) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                z77 z77Var4 = (z77) this.n;
                boolean z9 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (jxbVar2 == null) {
                    String str3 = facVar11.attachPath;
                    g8d g8dVar2 = (g8d) tLObject2;
                    ArrayList<a2d> arrayList16 = g8dVar2.updates;
                    facVar11.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(facVar11);
                    hbaVar7.getMessagesStorage().p1(arrayList17, false, true, false, 0, false, 0, 0L);
                    r5f r5fVar = hbaVar7.getMessagesController().m4;
                    fyb fybVar = (fyb) r5fVar.e.f(r5f.q(facVar11.id, -facVar11.dialog_id));
                    if (fybVar != null) {
                        fybVar.topMessage = facVar11;
                        r5fVar.z(-facVar11.dialog_id, true);
                    }
                    Utilities.d.b(new g9a(hbaVar7, g8dVar2, facVar11, z9, (byte) 1));
                    break;
                } else {
                    sk.c0(hbaVar7.currentAccount, jxbVar2, null, tLMethod2, new Object[0]);
                    hbaVar7.h0(facVar11.id, z9);
                    hbaVar7.k0(z77Var4);
                    break;
                }
            case 2:
                ((vg2) this.b).k0((jxb) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (s8d) this.f);
                break;
            case 3:
                cx4 cx4Var = (cx4) this.b;
                yw4 yw4Var = (yw4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                yw4 yw4Var2 = (yw4) this.h;
                bx4[] bx4VarArr = (bx4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList18 = cx4Var.c;
                cx4Var.f = false;
                if (yw4Var != null && (z10 || iArr4.length > 0)) {
                    if (yw4Var2 != null) {
                        cx4Var.d = yw4Var;
                    }
                    for (int i17 = 0; i17 < bx4VarArr.length; i17++) {
                        if (arrayList18.contains(bx4VarArr[i17])) {
                            bx4 bx4Var = bx4VarArr[i17];
                            Object obj = objArr4[i17];
                            bx4Var.a(yw4Var, iArr4);
                        }
                    }
                    for (bx4 bx4Var2 : (bx4[]) arrayList18.toArray(new bx4[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= bx4VarArr.length) {
                                i18 = -1;
                            } else if (bx4VarArr[i18] != bx4Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList18.contains(bx4Var2)) {
                            bx4Var2.a(yw4Var, iArr4);
                        }
                    }
                }
                cx4Var.e();
                break;
            case 4:
                i47 i47Var = (i47) this.b;
                jxb jxbVar3 = (jxb) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                csb csbVar = (csb) this.h;
                boolean z11 = this.e;
                s8d s8dVar = (s8d) this.n;
                rce rceVar = (rce) this.f;
                int i19 = i47Var.k;
                ArrayList arrayList19 = i47Var.e;
                e eVar = i47Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (jxbVar3 != null) {
                        sk.c0(i19, jxbVar3, eVar, rceVar, new Object[0]);
                        break;
                    } else {
                        l8d l8dVar = (l8d) tLObject3;
                        if (!l8dVar.chats.isEmpty()) {
                            gg7.w1(i19).h3(0, l8dVar.chats.get(0).id, true);
                        }
                        int i20 = 0;
                        while (true) {
                            if (i20 < arrayList19.size()) {
                                if (((csb) arrayList19.get(i20)).user_id == csbVar.user_id) {
                                    arrayList19.remove(i20);
                                } else {
                                    i20++;
                                }
                            }
                        }
                        xc xcVar = i47Var.f;
                        i47 i47Var2 = (i47) xcVar.d;
                        int i21 = 0;
                        while (true) {
                            arrayList5 = i47Var2.c;
                            if (i21 >= arrayList5.size()) {
                                i6 = -1;
                            } else if (((csb) arrayList5.get(i21)).user_id == csbVar.user_id) {
                                i6 = i21;
                            } else {
                                i21++;
                            }
                        }
                        if (i6 >= 0) {
                            arrayList5.remove(i6);
                            xcVar.s((!((i47) xcVar.d).B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                xcVar.s(1);
                            }
                        }
                        i47Var.f(i47Var.t, false, true);
                        if (z11) {
                            o31 o31Var = new o31(eVar.getParentActivity(), eVar.getResourceProvider());
                            wf0 wf0Var = o31Var.a;
                            wf0Var.setRoundRadius(pm.M(15.0f));
                            wf0Var.g(s8dVar, new nd0(0, s8dVar));
                            String k = iif.k(s8dVar, true);
                            String a0 = i47Var.a ? rf6.a0("HasBeenAddedToChannel", null, 2131749006, k) : rf6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new xef(pm.o()), indexOf, k.length() + indexOf, 18);
                            o31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                c41.g(eVar, o31Var, 2750).j();
                            } else {
                                c41.f(i47Var.h, o31Var, 2750).j();
                            }
                        }
                        t6 y = eVar.getActionBar().y();
                        if (TextUtils.isEmpty(i47Var.t) && i47Var.l) {
                            y.i(0).setVisibility(arrayList19.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                hoa hoaVar = (hoa) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                l6c l6cVar = (l6c) this.h;
                pk9 pk9Var = (pk9) this.n;
                jxb jxbVar4 = (jxb) this.c;
                boolean z12 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof g8d) {
                    Utilities.d.b(new mga((Object) hoaVar, l6cVar.matched_subscription_id, tLObject4, (Object) str5, (byte) 6));
                    pk9Var.a("ok");
                    break;
                } else {
                    String str6 = jxbVar4 != null ? jxbVar4.text : null;
                    hoaVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new lea((Object) hoaVar, (Object) jxbVar4, (Object) str5, (byte) 9));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z12) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            pk9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            pk9Var.a(str6);
                            break;
                        } else {
                            pk9Var.a("fallback");
                            break;
                        }
                    } else {
                        hoaVar.u(null);
                        Utilities.d.c(new pu8((Object) hoaVar, (Object) str4, (Object) l6cVar, (Object) pk9Var, (byte) 28), 2000L);
                        break;
                    }
                }
                break;
            case 6:
                File file = (File) this.b;
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                wu1 wu1Var = (wu1) this.d;
                TLRPC.Document document = (TLRPC.Document) this.n;
                boolean z13 = this.e;
                dpd dpdVar = (dpd) this.f;
                arrayList20.add(new ds6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.q0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.q0().p1(arrayList20, 0, 11, false, new b7b(), wu1Var);
                PhotoViewer.q0().U(document, z13 ? document : null, false, null);
                zw2.e().T = z13 ? dpdVar : null;
                break;
            default:
                ((nef) this.b).A0((jxb) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (med) this.f);
                break;
        }
    }

    public /* synthetic */ eaa(cx4 cx4Var, yw4 yw4Var, boolean z, int[] iArr, yw4 yw4Var2, bx4[] bx4VarArr, yw4 yw4Var3, Object[] objArr) {
        this.b = cx4Var;
        this.c = yw4Var;
        this.e = z;
        this.d = iArr;
        this.h = yw4Var2;
        this.n = bx4VarArr;
        this.f = objArr;
    }

    public /* synthetic */ eaa(i47 i47Var, jxb jxbVar, TLObject tLObject, csb csbVar, boolean z, s8d s8dVar, rce rceVar) {
        this.b = i47Var;
        this.c = jxbVar;
        this.d = tLObject;
        this.h = csbVar;
        this.e = z;
        this.n = s8dVar;
        this.f = rceVar;
    }

    public /* synthetic */ eaa(hba hbaVar, jxb jxbVar, fac facVar, TLObject tLObject, z77 z77Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = hbaVar;
        this.c = jxbVar;
        this.h = facVar;
        this.d = tLObject;
        this.n = z77Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ eaa(hba hbaVar, jxb jxbVar, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = hbaVar;
        this.c = jxbVar;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ eaa(hoa hoaVar, TLObject tLObject, l6c l6cVar, pk9 pk9Var, jxb jxbVar, boolean z, String str) {
        this.b = hoaVar;
        this.d = tLObject;
        this.h = l6cVar;
        this.n = pk9Var;
        this.c = jxbVar;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ eaa(nef nefVar, jxb jxbVar, boolean z, TLObject tLObject, byte[] bArr, String str, med medVar) {
        this.b = nefVar;
        this.c = jxbVar;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = medVar;
    }

    public /* synthetic */ eaa(File file, ArrayList arrayList, e eVar, wu1 wu1Var, TLRPC.Document document, boolean z, dpd dpdVar) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = wu1Var;
        this.n = document;
        this.e = z;
        this.f = dpdVar;
    }
}
