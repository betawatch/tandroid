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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class s5a implements Runnable {
    public final /* synthetic */ byte a = 4;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;

    public /* synthetic */ s5a(ag2 ag2Var, bvb bvbVar, TLObject tLObject, int[] iArr, ArrayList arrayList, boolean z, w8d w8dVar) {
        this.b = ag2Var;
        this.c = bvbVar;
        this.d = tLObject;
        this.n = iArr;
        this.h = arrayList;
        this.e = z;
        this.f = w8dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        boolean z;
        u6a u6aVar;
        ?? r3;
        String str;
        int i;
        boolean z2;
        a9c a9cVar;
        int i2;
        final n57 n57Var;
        a9c a9cVar2;
        final SparseArray sparseArray;
        ArrayList arrayList;
        int i3;
        final int i4;
        char c;
        final ArrayList arrayList2;
        boolean z3;
        ArrayList<e2d> arrayList3;
        ArrayList arrayList4;
        byte b2;
        xj6 xj6Var;
        int i5;
        String O1;
        agc agcVar;
        xj6 xj6Var2;
        long j;
        xj6 xj6Var3;
        xj6 xj6Var4;
        u6a u6aVar2;
        boolean z4;
        ArrayList arrayList5;
        int i6;
        int i7 = 1;
        switch (this.a) {
            case 0:
                u6a u6aVar3 = (u6a) this.b;
                bvb bvbVar = (bvb) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.e;
                ArrayList arrayList6 = (ArrayList) this.h;
                ArrayList arrayList7 = (ArrayList) this.n;
                TLMethod tLMethod = (TLMethod) this.f;
                byte b3 = 2;
                if (bvbVar == null) {
                    SparseArray sparseArray2 = new SparseArray();
                    xj6 xj6Var5 = new xj6();
                    k8d k8dVar = (k8d) tLObject;
                    ArrayList<e2d> arrayList8 = k8dVar.updates;
                    ArrayList arrayList9 = new ArrayList();
                    final boolean z6 = z5 ? 1 : 0;
                    int i8 = 0;
                    xj6 xj6Var6 = null;
                    boolean z7 = z5;
                    u6a u6aVar4 = u6aVar3;
                    while (true) {
                        int i9 = i7;
                        if (i8 < arrayList8.size()) {
                            e2d e2dVar = arrayList8.get(i8);
                            if (e2dVar instanceof z4d) {
                                z4d z4dVar = (z4d) e2dVar;
                                z4 = z7;
                                xj6Var5.k(z4dVar.random_id, Integer.valueOf(z4dVar.id));
                                arrayList8.remove(i8);
                            } else {
                                z3 = z7;
                                if (e2dVar instanceof l5d) {
                                    l5d l5dVar = (l5d) e2dVar;
                                    a9c a9cVar3 = l5dVar.message;
                                    sparseArray2.put(a9cVar3.id, a9cVar3);
                                    Utilities.d.b(new p4a(u6aVar4, l5dVar, b3));
                                    arrayList8.remove(i8);
                                    i8--;
                                    arrayList3 = arrayList8;
                                    arrayList4 = arrayList9;
                                    b2 = b3;
                                    i7 = i9;
                                    z6 = false;
                                    z3 = z3;
                                    xj6Var = xj6Var5;
                                    i8 += i7;
                                    arrayList8 = arrayList3;
                                    xj6Var5 = xj6Var;
                                    arrayList9 = arrayList4;
                                    z7 = z3;
                                    b3 = b2;
                                    u6aVar4 = u6aVar4;
                                } else if (e2dVar instanceof k5d) {
                                    k5d k5dVar = (k5d) e2dVar;
                                    lgc b4 = d44.b(k5dVar.message);
                                    sparseArray2.put(b4.id, b4);
                                    arrayList9.add(k5dVar.message);
                                    arrayList8.remove(i8);
                                    z4 = z3;
                                } else {
                                    if (e2dVar instanceof i5d) {
                                        i5d i5dVar = (i5d) e2dVar;
                                        ArrayList arrayList10 = arrayList9;
                                        xj6 xj6Var7 = xj6Var6;
                                        long W1 = rd7.W1(i5dVar);
                                        b2 = b3;
                                        jlb O0 = u6aVar4.getMessagesController().O0(Long.valueOf(W1));
                                        if (!(O0 == null || O0.megagroup) || (agcVar = i5dVar.message.reply_to) == null || (agcVar.reply_to_top_id == 0 && agcVar.reply_to_msg_id == 0)) {
                                            j = W1;
                                            xj6Var2 = xj6Var7;
                                        } else {
                                            xj6Var2 = xj6Var7 == null ? new xj6() : xj6Var7;
                                            j = W1;
                                            long E0 = n57.E0(i5dVar.message);
                                            SparseArray sparseArray3 = (SparseArray) xj6Var2.f(E0);
                                            if (sparseArray3 == null) {
                                                sparseArray3 = new SparseArray();
                                                xj6Var2.k(E0, sparseArray3);
                                            }
                                            agc agcVar2 = i5dVar.message.reply_to;
                                            int i10 = agcVar2.reply_to_top_id;
                                            if (i10 == 0) {
                                                i10 = agcVar2.reply_to_msg_id;
                                            }
                                            xfc xfcVar = (xfc) sparseArray3.get(i10);
                                            if (xfcVar == null) {
                                                xfcVar = new yfc();
                                                sparseArray3.put(i10, xfcVar);
                                            }
                                            ylc ylcVar = i5dVar.message.from_id;
                                            if (ylcVar != null) {
                                                xfcVar.recent_repliers.add(0, ylcVar);
                                            }
                                            xfcVar.replies++;
                                        }
                                        a9c a9cVar4 = i5dVar.message;
                                        sparseArray2.put(a9cVar4.id, a9cVar4);
                                        Utilities.d.b(new q4a(u6aVar4, i5dVar, i9));
                                        arrayList8.remove(i8);
                                        int i11 = i8 - 1;
                                        if (i5dVar.message.pinned) {
                                            u6a u6aVar5 = u6aVar4;
                                            xj6Var4 = xj6Var2;
                                            arrayList3 = arrayList8;
                                            xj6Var3 = xj6Var5;
                                            arrayList4 = arrayList10;
                                            u6aVar2 = u6aVar5;
                                            Utilities.d.b(new r4a(u6aVar5, i5dVar, j, (byte) 1));
                                        } else {
                                            xj6Var3 = xj6Var5;
                                            arrayList4 = arrayList10;
                                            xj6Var4 = xj6Var2;
                                            arrayList3 = arrayList8;
                                            u6aVar2 = u6aVar4;
                                        }
                                        i8 = i11;
                                        xj6Var = xj6Var3;
                                        xj6Var6 = xj6Var4;
                                        u6aVar4 = u6aVar2;
                                    } else {
                                        arrayList3 = arrayList8;
                                        arrayList4 = arrayList9;
                                        xj6 xj6Var8 = xj6Var6;
                                        b2 = b3;
                                        xj6Var = xj6Var5;
                                        if (e2dVar instanceof n5d) {
                                            a9c a9cVar5 = ((n5d) e2dVar).message;
                                            sparseArray2.put(a9cVar5.id, a9cVar5);
                                            arrayList3.remove(i8);
                                            i8--;
                                            xj6Var6 = xj6Var8;
                                            i7 = 1;
                                            z6 = true;
                                        } else if (e2dVar instanceof i6d) {
                                            p29 f = p29.f(u6aVar4.currentAccount);
                                            if (arrayList6.isEmpty()) {
                                                i5 = 0;
                                                O1 = null;
                                            } else {
                                                i5 = 0;
                                                O1 = n57.O1(((n57) arrayList6.get(0)).k);
                                            }
                                            f.j(e2dVar, O1, (arrayList6.isEmpty() ? null : Integer.valueOf(n57.N1(((n57) arrayList6.get(i5)).k))).intValue());
                                            a9c a9cVar6 = ((i6d) e2dVar).message;
                                            sparseArray2.put(a9cVar6.id, a9cVar6);
                                            arrayList3.remove(i8);
                                            i8--;
                                            xj6Var6 = xj6Var8;
                                            i7 = 1;
                                            z6 = false;
                                        } else {
                                            xj6Var6 = xj6Var8;
                                            u6aVar4 = u6aVar4;
                                        }
                                        i8 += i7;
                                        arrayList8 = arrayList3;
                                        xj6Var5 = xj6Var;
                                        arrayList9 = arrayList4;
                                        z7 = z3;
                                        b3 = b2;
                                        u6aVar4 = u6aVar4;
                                    }
                                    i7 = 1;
                                    i8 += i7;
                                    arrayList8 = arrayList3;
                                    xj6Var5 = xj6Var;
                                    arrayList9 = arrayList4;
                                    z7 = z3;
                                    b3 = b2;
                                    u6aVar4 = u6aVar4;
                                }
                            }
                            i8--;
                            arrayList3 = arrayList8;
                            arrayList4 = arrayList9;
                            b2 = b3;
                            i7 = i9;
                            z3 = z4;
                            xj6Var = xj6Var5;
                            i8 += i7;
                            arrayList8 = arrayList3;
                            xj6Var5 = xj6Var;
                            arrayList9 = arrayList4;
                            z7 = z3;
                            b3 = b2;
                            u6aVar4 = u6aVar4;
                        } else {
                            final boolean z8 = z7;
                            ArrayList arrayList11 = arrayList9;
                            xj6 xj6Var9 = xj6Var6;
                            b = b3;
                            xj6 xj6Var10 = xj6Var5;
                            if (!arrayList11.isEmpty()) {
                                u6aVar4.getMessagesStorage().l1(arrayList11, i9);
                            }
                            char c2 = 3;
                            if (xj6Var9 != null) {
                                u6aVar4.getMessagesStorage().g1(null, null, xj6Var9, i9);
                                jq7 notificationCenter = u6aVar4.getNotificationCenter();
                                Object[] objArr = new Object[4];
                                i = 0;
                                objArr[0] = null;
                                objArr[i9] = null;
                                objArr[b] = xj6Var9;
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
                                n57 n57Var2 = (n57) arrayList6.get(i12);
                                String str2 = (String) arrayList7.get(i12);
                                a9c a9cVar7 = n57Var2.k;
                                char c3 = c2;
                                int i13 = a9cVar7.id;
                                ArrayList arrayList13 = arrayList7;
                                ArrayList arrayList14 = new ArrayList();
                                int i14 = i12;
                                Integer num = (Integer) xj6Var10.f(a9cVar7.random_id);
                                if (num == null || (a9cVar = (a9c) sparseArray2.get(num.intValue())) == null) {
                                    z2 = z8;
                                    z = true;
                                    Utilities.d.b(new s4a(u6aVar4, k8dVar, (byte) 1));
                                    r3 = z2;
                                    u6aVar = u6aVar4;
                                } else {
                                    n57.E0(a9cVar);
                                    arrayList14.add(a9cVar);
                                    if ((a9cVar.flags & 33554432) != 0) {
                                        a9c a9cVar8 = n57Var2.k;
                                        i2 = i13;
                                        a9cVar8.ttl_period = a9cVar.ttl_period;
                                        a9cVar8.flags |= 33554432;
                                    } else {
                                        i2 = i13;
                                    }
                                    if (tLMethod instanceof cfe) {
                                        n57Var = n57Var2;
                                        sparseArray = sparseArray2;
                                        i3 = i14;
                                        i4 = i2;
                                        c = 4;
                                        arrayList2 = arrayList14;
                                        a9cVar2 = a9cVar7;
                                        u6aVar4.y0((n57) arrayList6.get(0), a9cVar, a9cVar.id, arrayList13, false, -1, a9cVar.params);
                                        arrayList = arrayList13;
                                    } else {
                                        n57Var = n57Var2;
                                        a9cVar2 = a9cVar7;
                                        sparseArray = sparseArray2;
                                        arrayList = arrayList13;
                                        i3 = i14;
                                        i4 = i2;
                                        c = 4;
                                        arrayList2 = arrayList14;
                                        u6aVar4.y0(n57Var, a9cVar, a9cVar.id, Collections.singletonList(str2), false, -1, a9cVar.params);
                                    }
                                    final int t1 = n57Var.t1();
                                    a9cVar2.id = a9cVar.id;
                                    int i15 = a9cVar.quick_reply_shortcut_id;
                                    a9cVar2.quick_reply_shortcut_id = i15;
                                    if (i15 != 0) {
                                        a9cVar2.flags |= TLObject.FLAG_30;
                                    }
                                    final long j2 = a9cVar.grouped_id;
                                    if (!z8) {
                                        Integer num2 = (Integer) u6aVar4.getMessagesController().V.get(Long.valueOf(a9cVar.dialog_id));
                                        if (num2 == null) {
                                            num2 = Integer.valueOf(u6aVar4.getMessagesStorage().W(a9cVar.dialog_id, a9cVar.out));
                                            u6aVar4.getMessagesController().V.put(Long.valueOf(a9cVar.dialog_id), num2);
                                        }
                                        a9cVar.unread = num2.intValue() < a9cVar.id;
                                    }
                                    iArr[0] = iArr[0] + 1;
                                    arrayList12.add(Integer.valueOf(i4));
                                    u6aVar4.getStatsController().i(a.f(), 1, 1);
                                    a9cVar2.send_state = 0;
                                    a9cVar2.errorAllowedPriceStars = 0L;
                                    a9cVar2.errorNewPriceStars = 0L;
                                    jq7 notificationCenter2 = u6aVar4.getNotificationCenter();
                                    Integer valueOf = Integer.valueOf(i4);
                                    Integer valueOf2 = Integer.valueOf(a9cVar2.id);
                                    Long valueOf3 = Long.valueOf(a9cVar2.dialog_id);
                                    Long valueOf4 = Long.valueOf(j2);
                                    Integer valueOf5 = Integer.valueOf(t1);
                                    Boolean valueOf6 = Boolean.valueOf(z6);
                                    final int[] iArr3 = iArr;
                                    final ArrayList arrayList15 = arrayList12;
                                    Object[] objArr2 = new Object[7];
                                    objArr2[0] = valueOf;
                                    objArr2[1] = valueOf2;
                                    objArr2[b] = a9cVar2;
                                    objArr2[c3] = valueOf3;
                                    objArr2[c] = valueOf4;
                                    objArr2[5] = valueOf5;
                                    objArr2[6] = valueOf6;
                                    notificationCenter2.k(21, objArr2);
                                    jq7 notificationCenter3 = u6aVar4.getNotificationCenter();
                                    Integer valueOf7 = Integer.valueOf(i4);
                                    Integer valueOf8 = Integer.valueOf(a9cVar2.id);
                                    Long valueOf9 = Long.valueOf(a9cVar2.dialog_id);
                                    Long valueOf10 = Long.valueOf(j2);
                                    Integer valueOf11 = Integer.valueOf(t1);
                                    Boolean valueOf12 = Boolean.valueOf(z6);
                                    Object[] objArr3 = new Object[7];
                                    objArr3[0] = valueOf7;
                                    objArr3[1] = valueOf8;
                                    objArr3[b] = a9cVar2;
                                    objArr3[c3] = valueOf9;
                                    objArr3[c] = valueOf10;
                                    objArr3[5] = valueOf11;
                                    objArr3[6] = valueOf12;
                                    notificationCenter3.k(22, objArr3);
                                    final a9c a9cVar9 = a9cVar2;
                                    final u6a u6aVar6 = u6aVar4;
                                    u6aVar4.getMessagesStorage().a.b(new Runnable() { // from class: f6a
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
                                            final a9c a9cVar10 = a9cVar9;
                                            boolean r5 = n57.r5(a9cVar10);
                                            final boolean z10 = z6;
                                            if (r5) {
                                                r1 = 9;
                                            } else {
                                                if (a9cVar10.quick_reply_shortcut_id == 0 && a9cVar10.quick_reply_shortcut == null) {
                                                    z9 = z10;
                                                    final u6a u6aVar7 = u6a.this;
                                                    hg7 messagesStorage = u6aVar7.getMessagesStorage();
                                                    long j3 = a9cVar10.random_id;
                                                    long G1 = n57.G1(a9cVar10.peer_id);
                                                    final int i16 = i4;
                                                    boolean z11 = z9;
                                                    messagesStorage.h2(j3, G1, Integer.valueOf(i16), a9cVar10.id, 0, z11 ? 1 : 0, a9cVar10.quick_reply_shortcut_id);
                                                    u6aVar7.getMessagesStorage().p1(arrayList2, true, false, false, 0, false, z11 ? 1 : 0, a9cVar10.quick_reply_shortcut_id);
                                                    if (n57.s3(a9cVar10)) {
                                                        long G12 = n57.G1(a9cVar10.peer_id);
                                                        ArrayList arrayList16 = new ArrayList(1);
                                                        arrayList16.add(Integer.valueOf(a9cVar10.id));
                                                        u6aVar7.getMessagesStorage().U0(G12, arrayList16, false, false, z11 ? 1 : 0, (int) n57.h2(u6aVar7.currentAccount, a9cVar10, 0));
                                                        u6aVar7.getMessagesStorage().Y1(G12, -G12, arrayList16, null);
                                                        pm.h3(new m4a(u6aVar7, G12, arrayList16, (byte) 0));
                                                    }
                                                    final int[] iArr4 = iArr2;
                                                    final int[] iArr5 = iArr3;
                                                    final boolean z12 = z8;
                                                    final n57 n57Var3 = n57Var;
                                                    final SparseArray sparseArray4 = sparseArray;
                                                    final ArrayList arrayList17 = arrayList15;
                                                    final long j4 = j2;
                                                    final int i17 = t1;
                                                    pm.h3(new Runnable() { // from class: n4a
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            boolean z13;
                                                            int i18;
                                                            int[] iArr6 = iArr4;
                                                            int i19 = iArr6[0] + 1;
                                                            iArr6[0] = i19;
                                                            int i20 = iArr5[0];
                                                            u6a u6aVar8 = u6a.this;
                                                            boolean z14 = z12;
                                                            boolean z15 = z10;
                                                            if (i19 != i20 || z14 == z15) {
                                                                z13 = z15;
                                                            } else {
                                                                long E02 = n57.E0(n57Var3.k);
                                                                if (z15) {
                                                                    SparseArray sparseArray5 = sparseArray4;
                                                                    if (sparseArray5.size() > 1) {
                                                                        i18 = sparseArray5.keyAt(0);
                                                                        z13 = z15;
                                                                        u6aVar8.getMessagesController().Z(arrayList17, null, null, E02, false, z14 ? 1 : 0, false, 0L, null, 0, (z13 || z14) ? false : true, i18);
                                                                    }
                                                                }
                                                                i18 = 0;
                                                                z13 = z15;
                                                                u6aVar8.getMessagesController().Z(arrayList17, null, null, E02, false, z14 ? 1 : 0, false, 0L, null, 0, (z13 || z14) ? false : true, i18);
                                                            }
                                                            ut6 mediaDataController = u6aVar8.getMediaDataController();
                                                            a9c a9cVar11 = a9cVar10;
                                                            mediaDataController.y0(a9cVar11.dialog_id);
                                                            jq7 notificationCenter4 = u6aVar8.getNotificationCenter();
                                                            int i21 = i16;
                                                            Integer valueOf13 = Integer.valueOf(i21);
                                                            Integer valueOf14 = Integer.valueOf(a9cVar11.id);
                                                            Long valueOf15 = Long.valueOf(a9cVar11.dialog_id);
                                                            long j5 = j4;
                                                            Long valueOf16 = Long.valueOf(j5);
                                                            int i22 = i17;
                                                            notificationCenter4.k(jq7.J, valueOf13, valueOf14, a9cVar11, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z13));
                                                            u6aVar8.getNotificationCenter().k(jq7.K, Integer.valueOf(i21), Integer.valueOf(a9cVar11.id), a9cVar11, Long.valueOf(a9cVar11.dialog_id), Long.valueOf(j5), Integer.valueOf(i22), Boolean.valueOf(z13));
                                                            u6aVar8.c0(i21);
                                                            u6aVar8.h0(i21, z14);
                                                        }
                                                    });
                                                }
                                                r1 = 5;
                                            }
                                            z9 = r1;
                                            final u6a u6aVar72 = u6a.this;
                                            hg7 messagesStorage2 = u6aVar72.getMessagesStorage();
                                            long j32 = a9cVar10.random_id;
                                            long G13 = n57.G1(a9cVar10.peer_id);
                                            final int i162 = i4;
                                            boolean z112 = z9;
                                            messagesStorage2.h2(j32, G13, Integer.valueOf(i162), a9cVar10.id, 0, z112 ? 1 : 0, a9cVar10.quick_reply_shortcut_id);
                                            u6aVar72.getMessagesStorage().p1(arrayList2, true, false, false, 0, false, z112 ? 1 : 0, a9cVar10.quick_reply_shortcut_id);
                                            if (n57.s3(a9cVar10)) {
                                            }
                                            final int[] iArr42 = iArr2;
                                            final int[] iArr52 = iArr3;
                                            final boolean z122 = z8;
                                            final n57 n57Var32 = n57Var;
                                            final SparseArray sparseArray42 = sparseArray;
                                            final ArrayList arrayList172 = arrayList15;
                                            final long j42 = j2;
                                            final int i172 = t1;
                                            pm.h3(new Runnable() { // from class: n4a
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    boolean z13;
                                                    int i18;
                                                    int[] iArr6 = iArr42;
                                                    int i19 = iArr6[0] + 1;
                                                    iArr6[0] = i19;
                                                    int i20 = iArr52[0];
                                                    u6a u6aVar8 = u6a.this;
                                                    boolean z14 = z122;
                                                    boolean z15 = z10;
                                                    if (i19 != i20 || z14 == z15) {
                                                        z13 = z15;
                                                    } else {
                                                        long E02 = n57.E0(n57Var32.k);
                                                        if (z15) {
                                                            SparseArray sparseArray5 = sparseArray42;
                                                            if (sparseArray5.size() > 1) {
                                                                i18 = sparseArray5.keyAt(0);
                                                                z13 = z15;
                                                                u6aVar8.getMessagesController().Z(arrayList172, null, null, E02, false, z14 ? 1 : 0, false, 0L, null, 0, (z13 || z14) ? false : true, i18);
                                                            }
                                                        }
                                                        i18 = 0;
                                                        z13 = z15;
                                                        u6aVar8.getMessagesController().Z(arrayList172, null, null, E02, false, z14 ? 1 : 0, false, 0L, null, 0, (z13 || z14) ? false : true, i18);
                                                    }
                                                    ut6 mediaDataController = u6aVar8.getMediaDataController();
                                                    a9c a9cVar11 = a9cVar10;
                                                    mediaDataController.y0(a9cVar11.dialog_id);
                                                    jq7 notificationCenter4 = u6aVar8.getNotificationCenter();
                                                    int i21 = i162;
                                                    Integer valueOf13 = Integer.valueOf(i21);
                                                    Integer valueOf14 = Integer.valueOf(a9cVar11.id);
                                                    Long valueOf15 = Long.valueOf(a9cVar11.dialog_id);
                                                    long j5 = j42;
                                                    Long valueOf16 = Long.valueOf(j5);
                                                    int i22 = i172;
                                                    notificationCenter4.k(jq7.J, valueOf13, valueOf14, a9cVar11, valueOf15, valueOf16, Integer.valueOf(i22), Boolean.valueOf(z13));
                                                    u6aVar8.getNotificationCenter().k(jq7.K, Integer.valueOf(i21), Integer.valueOf(a9cVar11.id), a9cVar11, Long.valueOf(a9cVar11.dialog_id), Long.valueOf(j5), Integer.valueOf(i22), Boolean.valueOf(z13));
                                                    u6aVar8.c0(i21);
                                                    u6aVar8.h0(i21, z14);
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
                            Utilities.d.b(new s4a(u6aVar4, k8dVar, (byte) 1));
                            r3 = z2;
                            u6aVar = u6aVar4;
                        }
                    }
                } else {
                    b = 2;
                    sk.c0(u6aVar3.currentAccount, bvbVar, null, tLMethod, new Object[0]);
                    z = true;
                    r3 = z5;
                    u6aVar = u6aVar3;
                }
                if (z) {
                    int i16 = 0;
                    while (i16 < arrayList6.size()) {
                        n57 n57Var3 = (n57) arrayList6.get(i16);
                        a9c a9cVar10 = n57Var3.k;
                        u6aVar.getMessagesStorage().S0(r3, a9cVar10);
                        byte b5 = b;
                        a9cVar10.send_state = b5;
                        if (r3 == 0 && bvbVar != null && (str = bvbVar.text) != null && str.startsWith("ALLOW_PAYMENT_REQUIRED_")) {
                            nva.v(u6aVar.currentAccount, false);
                            a9cVar10.errorAllowedPriceStars = nva.l(tLMethod);
                            a9cVar10.errorNewPriceStars = Long.parseLong(bvbVar.text.substring(23));
                            nva.v(u6aVar.currentAccount, false).e0(Arrays.asList(n57Var3));
                            u6aVar.getMessagesStorage().e2(n57.E0(a9cVar10), a9cVar10);
                        }
                        u6aVar.getNotificationCenter().k(23, Integer.valueOf(a9cVar10.id));
                        u6aVar.c0(a9cVar10.id);
                        u6aVar.h0(a9cVar10.id, r3);
                        i16++;
                        b = b5;
                    }
                    break;
                }
                break;
            case 1:
                u6a u6aVar7 = (u6a) this.b;
                bvb bvbVar2 = (bvb) this.c;
                a9c a9cVar11 = (a9c) this.h;
                TLObject tLObject2 = (TLObject) this.d;
                n57 n57Var4 = (n57) this.n;
                boolean z9 = this.e;
                TLMethod tLMethod2 = (TLMethod) this.f;
                if (bvbVar2 == null) {
                    String str3 = a9cVar11.attachPath;
                    k8d k8dVar2 = (k8d) tLObject2;
                    ArrayList<e2d> arrayList16 = k8dVar2.updates;
                    a9cVar11.send_state = 0;
                    ArrayList arrayList17 = new ArrayList();
                    arrayList17.add(a9cVar11);
                    u6aVar7.getMessagesStorage().p1(arrayList17, false, true, false, 0, false, 0, 0L);
                    t5f t5fVar = u6aVar7.getMessagesController().m4;
                    xvb xvbVar = (xvb) t5fVar.e.f(t5f.q(a9cVar11.id, -a9cVar11.dialog_id));
                    if (xvbVar != null) {
                        xvbVar.topMessage = a9cVar11;
                        t5fVar.z(-a9cVar11.dialog_id, true);
                    }
                    Utilities.d.b(new u4a(u6aVar7, k8dVar2, a9cVar11, z9, (byte) 1));
                    break;
                } else {
                    sk.c0(u6aVar7.currentAccount, bvbVar2, null, tLMethod2, new Object[0]);
                    u6aVar7.h0(a9cVar11.id, z9);
                    u6aVar7.k0(n57Var4);
                    break;
                }
            case 2:
                ((ag2) this.b).j0((bvb) this.c, (TLObject) this.d, (int[]) this.n, (ArrayList) this.h, this.e, (w8d) this.f);
                break;
            case 3:
                iv4 iv4Var = (iv4) this.b;
                ev4 ev4Var = (ev4) this.c;
                boolean z10 = this.e;
                int[] iArr4 = (int[]) this.d;
                ev4 ev4Var2 = (ev4) this.h;
                hv4[] hv4VarArr = (hv4[]) this.n;
                Object[] objArr4 = (Object[]) this.f;
                ArrayList arrayList18 = iv4Var.c;
                iv4Var.f = false;
                if (ev4Var != null && (z10 || iArr4.length > 0)) {
                    if (ev4Var2 != null) {
                        iv4Var.d = ev4Var;
                    }
                    for (int i17 = 0; i17 < hv4VarArr.length; i17++) {
                        if (arrayList18.contains(hv4VarArr[i17])) {
                            hv4 hv4Var = hv4VarArr[i17];
                            Object obj = objArr4[i17];
                            hv4Var.a(ev4Var, iArr4);
                        }
                    }
                    for (hv4 hv4Var2 : (hv4[]) arrayList18.toArray(new hv4[0])) {
                        int i18 = 0;
                        while (true) {
                            if (i18 >= hv4VarArr.length) {
                                i18 = -1;
                            } else if (hv4VarArr[i18] != hv4Var2) {
                                i18++;
                            }
                        }
                        if (i18 < 0 && arrayList18.contains(hv4Var2)) {
                            hv4Var2.a(ev4Var, iArr4);
                        }
                    }
                }
                iv4Var.e();
                break;
            case 4:
                a27 a27Var = (a27) this.b;
                bvb bvbVar3 = (bvb) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                inb inbVar = (inb) this.h;
                boolean z11 = this.e;
                w8d w8dVar = (w8d) this.n;
                xce xceVar = (xce) this.f;
                int i19 = a27Var.k;
                ArrayList arrayList19 = a27Var.e;
                e eVar = a27Var.g;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (bvbVar3 != null) {
                        sk.c0(i19, bvbVar3, eVar, xceVar, new Object[0]);
                        break;
                    } else {
                        p8d p8dVar = (p8d) tLObject3;
                        if (!p8dVar.chats.isEmpty()) {
                            rd7.w1(i19).h3(0, p8dVar.chats.get(0).id, true);
                        }
                        int i20 = 0;
                        while (true) {
                            if (i20 < arrayList19.size()) {
                                if (((inb) arrayList19.get(i20)).user_id == inbVar.user_id) {
                                    arrayList19.remove(i20);
                                } else {
                                    i20++;
                                }
                            }
                        }
                        xc xcVar = a27Var.f;
                        a27 a27Var2 = (a27) xcVar.d;
                        int i21 = 0;
                        while (true) {
                            arrayList5 = a27Var2.c;
                            if (i21 >= arrayList5.size()) {
                                i6 = -1;
                            } else if (((inb) arrayList5.get(i21)).user_id == inbVar.user_id) {
                                i6 = i21;
                            } else {
                                i21++;
                            }
                        }
                        if (i6 >= 0) {
                            arrayList5.remove(i6);
                            xcVar.s((!((a27) xcVar.d).B ? 1 : 0) + i6);
                            if (arrayList5.isEmpty()) {
                                xcVar.s(1);
                            }
                        }
                        a27Var.f(a27Var.t, false, true);
                        if (z11) {
                            i31 i31Var = new i31(eVar.getParentActivity(), eVar.getResourceProvider());
                            vf0 vf0Var = i31Var.a;
                            vf0Var.setRoundRadius(pm.M(15.0f));
                            vf0Var.h(w8dVar, new md0(0, w8dVar));
                            String k = hif.k(w8dVar, true);
                            String a0 = a27Var.a ? md6.a0("HasBeenAddedToChannel", null, 2131749006, k) : md6.a0("HasBeenAddedToGroup", null, 2131749005, k);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a0);
                            int indexOf = a0.indexOf(k);
                            spannableStringBuilder.setSpan(new wef(pm.o()), indexOf, k.length() + indexOf, 18);
                            i31Var.b.setText(spannableStringBuilder);
                            if (arrayList19.isEmpty()) {
                                w31.g(eVar, i31Var, 2750).j();
                            } else {
                                w31.f(a27Var.h, i31Var, 2750).j();
                            }
                        }
                        t6 y = eVar.getActionBar().y();
                        if (TextUtils.isEmpty(a27Var.t) && a27Var.l) {
                            y.i(0).setVisibility(arrayList19.isEmpty() ? 8 : 0);
                            break;
                        }
                    }
                }
                break;
            case 5:
                lja ljaVar = (lja) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                v4c v4cVar = (v4c) this.h;
                tg9 tg9Var = (tg9) this.n;
                bvb bvbVar4 = (bvb) this.c;
                boolean z12 = this.e;
                String str4 = (String) this.f;
                String str5 = "none";
                if (tLObject4 instanceof k8d) {
                    Utilities.d.b(new yba((Object) ljaVar, v4cVar.matched_subscription_id, tLObject4, (Object) str5, (byte) 6));
                    tg9Var.a("ok");
                    break;
                } else {
                    String str6 = bvbVar4 != null ? bvbVar4.text : null;
                    ljaVar.v("confirmSimBindNative error " + str6);
                    Utilities.d.b(new y9a((Object) ljaVar, (Object) bvbVar4, (Object) str5, (byte) 9));
                    if (!"SIM_BIND_STORE_FAILED".equals(str6) || !z12) {
                        if ("SIM_BIND_STRONG_PRIMARY_EXISTS".equals(str6)) {
                            tg9Var.a("strong_primary");
                            break;
                        } else if (!"SIM_BIND_NATIVE_REJECTED".equals(str6) && !"SIM_BIND_UNAVAILABLE".equals(str6)) {
                            if (str6 == null) {
                                str6 = "error";
                            }
                            tg9Var.a(str6);
                            break;
                        } else {
                            tg9Var.a("fallback");
                            break;
                        }
                    } else {
                        ljaVar.u(null);
                        Utilities.d.c(new mr8((Object) ljaVar, (Object) str4, (Object) v4cVar, (Object) tg9Var, (byte) 28), 2000L);
                        break;
                    }
                }
                break;
            case 6:
                File file = (File) this.b;
                ArrayList arrayList20 = (ArrayList) this.h;
                e eVar2 = (e) this.c;
                ku1 ku1Var = (ku1) this.d;
                dsb dsbVar = (dsb) this.n;
                boolean z13 = this.e;
                jpd jpdVar = (jpd) this.f;
                arrayList20.add(new vp6(0, file.getAbsolutePath(), 0, false, 0, 0));
                PhotoViewer.s0().U1(eVar2.getParentActivity(), null, eVar2.getResourceProvider());
                PhotoViewer.s0().p1(arrayList20, 0, 11, false, new z1b(), ku1Var);
                PhotoViewer.s0().V(dsbVar, z13 ? dsbVar : null, false, null);
                aw2.e().T = z13 ? jpdVar : null;
                break;
            default:
                ((mef) this.b).B0((bvb) this.c, this.e, (TLObject) this.d, (byte[]) this.h, (String) this.n, (ped) this.f);
                break;
        }
    }

    public /* synthetic */ s5a(iv4 iv4Var, ev4 ev4Var, boolean z, int[] iArr, ev4 ev4Var2, hv4[] hv4VarArr, ev4 ev4Var3, Object[] objArr) {
        this.b = iv4Var;
        this.c = ev4Var;
        this.e = z;
        this.d = iArr;
        this.h = ev4Var2;
        this.n = hv4VarArr;
        this.f = objArr;
    }

    public /* synthetic */ s5a(a27 a27Var, bvb bvbVar, TLObject tLObject, inb inbVar, boolean z, w8d w8dVar, xce xceVar) {
        this.b = a27Var;
        this.c = bvbVar;
        this.d = tLObject;
        this.h = inbVar;
        this.e = z;
        this.n = w8dVar;
        this.f = xceVar;
    }

    public /* synthetic */ s5a(u6a u6aVar, bvb bvbVar, a9c a9cVar, TLObject tLObject, n57 n57Var, String str, HashMap hashMap, boolean z, TLMethod tLMethod) {
        this.b = u6aVar;
        this.c = bvbVar;
        this.h = a9cVar;
        this.d = tLObject;
        this.n = n57Var;
        this.e = z;
        this.f = tLMethod;
    }

    public /* synthetic */ s5a(u6a u6aVar, bvb bvbVar, TLObject tLObject, boolean z, ArrayList arrayList, ArrayList arrayList2, TLMethod tLMethod) {
        this.b = u6aVar;
        this.c = bvbVar;
        this.d = tLObject;
        this.e = z;
        this.h = arrayList;
        this.n = arrayList2;
        this.f = tLMethod;
    }

    public /* synthetic */ s5a(lja ljaVar, TLObject tLObject, v4c v4cVar, tg9 tg9Var, bvb bvbVar, boolean z, String str) {
        this.b = ljaVar;
        this.d = tLObject;
        this.h = v4cVar;
        this.n = tg9Var;
        this.c = bvbVar;
        this.e = z;
        this.f = str;
    }

    public /* synthetic */ s5a(mef mefVar, bvb bvbVar, boolean z, TLObject tLObject, byte[] bArr, String str, ped pedVar) {
        this.b = mefVar;
        this.c = bvbVar;
        this.e = z;
        this.d = tLObject;
        this.h = bArr;
        this.n = str;
        this.f = pedVar;
    }

    public /* synthetic */ s5a(File file, ArrayList arrayList, e eVar, ku1 ku1Var, dsb dsbVar, boolean z, jpd jpdVar) {
        this.b = file;
        this.h = arrayList;
        this.c = eVar;
        this.d = ku1Var;
        this.n = dsbVar;
        this.e = z;
        this.f = jpdVar;
    }
}
