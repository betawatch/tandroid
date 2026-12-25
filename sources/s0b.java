// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s0b implements r28 {
    public boolean H;
    public final qqa I;
    public boolean f;
    public boolean h;
    public final p0b[] n;
    public final long r;
    public final long s;
    public long w;
    public final e x;
    public int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public int[] b = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final int[] e = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public final ArrayList y = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public s0b(e eVar) {
        TLRPC.ChatFull P0;
        this.x = eVar;
        final byte b = 0;
        final byte b2 = 1;
        if (eVar instanceof o22) {
            o22 o22Var = (o22) eVar;
            long a = o22Var.a();
            this.r = a;
            this.w = o22Var.R();
            this.s = o22Var.c();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().J1().f(a, new cxc(this) { // from class: r0b
                    public final /* synthetic */ s0b b;

                    {
                        this.b = this;
                    }

                    @Override // cxc
                    public final void a(Object obj) {
                        byte b3 = b;
                        int i = 0;
                        s0b s0bVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = s0bVar.y;
                                boolean booleanValue = bool.booleanValue();
                                s0bVar.f = booleanValue;
                                s0bVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i < size) {
                                        ((t0b) arrayList.get(i)).W();
                                        i++;
                                    }
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList2 = s0bVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                s0bVar.f = booleanValue2;
                                s0bVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        ((t0b) arrayList2.get(i)).W();
                                        i++;
                                    }
                                    break;
                                }
                                break;
                        }
                    }
                });
            }
        } else if (eVar instanceof ProfileActivity) {
            ProfileActivity profileActivity = (ProfileActivity) eVar;
            if (profileActivity.k1) {
                this.r = profileActivity.getUserConfig().e();
                this.s = profileActivity.a();
            } else {
                long a2 = profileActivity.a();
                this.r = a2;
                this.s = profileActivity.j1;
                TLRPC.ChatFull chatFull = profileActivity.y2;
                if (chatFull != null) {
                    c(chatFull);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().J1().f(a2, new cxc(this) { // from class: r0b
                        public final /* synthetic */ s0b b;

                        {
                            this.b = this;
                        }

                        @Override // cxc
                        public final void a(Object obj) {
                            byte b3 = b2;
                            int i = 0;
                            s0b s0bVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList = s0bVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    s0bVar.f = booleanValue;
                                    s0bVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i < size) {
                                            ((t0b) arrayList.get(i)).W();
                                            i++;
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    ArrayList arrayList2 = s0bVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    s0bVar.f = booleanValue2;
                                    s0bVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i < size2) {
                                            ((t0b) arrayList2.get(i)).W();
                                            i++;
                                        }
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }
            }
        } else if (eVar instanceof qz6) {
            this.r = ((qz6) eVar).e;
        } else if (eVar instanceof eq3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && im3.y(this.r) && (P0 = eVar.getMessagesController().P0(-this.r)) != null) {
            long j = P0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new p0b[9];
        int i = 0;
        while (true) {
            p0b[] p0bVarArr = this.n;
            if (i >= p0bVarArr.length) {
                break;
            }
            p0bVarArr[i] = new p0b();
            this.n[i].j[0] = im3.B(this.r) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            this.n[i].j[1] = Integer.MAX_VALUE;
            i++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        v28 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar = new qqa(notificationCenter, this);
        qqaVar.b(v28.Z);
        qqaVar.b(v28.Y);
        qqaVar.b(1);
        qqaVar.b(v28.J);
        qqaVar.b(v28.X);
        qqaVar.b(v28.v);
        qqaVar.b(v28.o0);
        qqaVar.b(v28.V);
        qqaVar.b(v28.a2);
        qqaVar.b(v28.G5);
        qqaVar.b(v28.m3);
        this.I = qqaVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            i57 mediaDataController = eVar.getMediaDataController();
            long j = this.s;
            mediaDataController.h0(this.r, eVar.getClassGuid(), j);
            if (this.w != 0) {
                eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
            }
        }
    }

    public final void b(e eVar) {
        if (eVar == this.x) {
            this.y.clear();
            qqa qqaVar = this.I;
            if (qqaVar != null) {
                qqaVar.a();
            }
        }
    }

    public final void c(TLRPC.ChatFull chatFull) {
        e eVar = this.x;
        if (eVar == null || chatFull == null) {
            return;
        }
        long j = chatFull.migrated_from_chat_id;
        if (j == 0 || this.w != 0) {
            return;
        }
        this.w = -j;
        eVar.getMediaDataController().h0(this.w, eVar.getClassGuid(), this.s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    @Override // r28
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i0;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2 = true;
        boolean z3 = false;
        int i12 = 0;
        if (i == v28.Z) {
            long longValue = ((Long) objArr[0]).longValue();
            long longValue2 = ((Long) objArr[1]).longValue();
            if (this.s == longValue2) {
                long j = this.r;
                if (longValue == j || longValue == this.w) {
                    int[] iArr = (int[]) objArr[2];
                    if (longValue == j) {
                        this.a = iArr;
                    } else {
                        this.b = iArr;
                    }
                    for (int i13 = 0; i13 < iArr.length; i13++) {
                        int i14 = this.a[i13];
                        if (i14 < 0 || (i11 = this.b[i13]) < 0) {
                            int[] iArr2 = this.c;
                            if (i14 >= 0) {
                                iArr2[i13] = i14;
                            } else {
                                iArr2[i13] = Math.max(this.b[i13], 0);
                            }
                        } else {
                            this.c[i13] = i14 + i11;
                        }
                        if (longValue == this.r && this.c[i13] != 0 && this.d[i13] != this.a[i13]) {
                            if (i13 == 0) {
                                byte b = this.n[0].q;
                                if (b == 1) {
                                    i10 = 6;
                                } else if (b == 2) {
                                    i10 = 7;
                                }
                                this.x.getMediaDataController().R0(longValue, this.d[i13] == -1 ? 30 : 20, 0, 0, i10, longValue2, 1, this.x.getClassGuid(), this.n[i13].p, null, null);
                                this.d[i13] = this.a[i13];
                            }
                            i10 = i13;
                            this.x.getMediaDataController().R0(longValue, this.d[i13] == -1 ? 30 : 20, 0, 0, i10, longValue2, 1, this.x.getClassGuid(), this.n[i13].p, null, null);
                            this.d[i13] = this.a[i13];
                        } else if (longValue == this.w && this.c[i13] != 0 && this.e[i13] != this.b[i13]) {
                            p0b[] p0bVarArr = this.n;
                            if (p0bVarArr[i13].i[0]) {
                                if (i13 == 0) {
                                    byte b2 = p0bVarArr[0].q;
                                    if (b2 == 1) {
                                        i9 = 6;
                                    } else if (b2 == 2) {
                                        i9 = 7;
                                    }
                                    this.x.getMediaDataController().R0(longValue, this.e[i13] == -1 ? 30 : 20, 0, 0, i9, longValue2, 1, this.x.getClassGuid(), this.n[i13].p, null, null);
                                    this.e[i13] = this.b[i13];
                                }
                                i9 = i13;
                                this.x.getMediaDataController().R0(longValue, this.e[i13] == -1 ? 30 : 20, 0, 0, i9, longValue2, 1, this.x.getClassGuid(), this.n[i13].p, null, null);
                                this.e[i13] = this.b[i13];
                            }
                        }
                    }
                    this.H = true;
                    int size = this.y.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        ((t0b) this.y.get(i15)).W();
                    }
                    return;
                }
                return;
            }
            return;
        }
        byte b3 = 4;
        if (i == v28.Y) {
            long longValue3 = ((Long) objArr[0]).longValue();
            long longValue4 = ((Long) objArr[1]).longValue();
            if ((longValue3 == this.r || longValue3 == this.w) && this.s == longValue4) {
                int intValue = ((Integer) objArr[4]).intValue();
                int intValue2 = ((Integer) objArr[2]).intValue();
                if (longValue3 == this.r) {
                    this.a[intValue] = intValue2;
                } else {
                    this.b[intValue] = intValue2;
                }
                int i16 = this.a[intValue];
                if (i16 < 0 || (i8 = this.b[intValue]) < 0) {
                    int[] iArr3 = this.c;
                    if (i16 >= 0) {
                        iArr3[intValue] = i16;
                    } else {
                        iArr3[intValue] = Math.max(this.b[intValue], 0);
                    }
                } else {
                    this.c[intValue] = i16 + i8;
                }
                int size2 = this.y.size();
                for (int i17 = 0; i17 < size2; i17++) {
                    ((t0b) this.y.get(i17)).W();
                }
                return;
            }
            return;
        }
        if (i == 1) {
            if (((Boolean) objArr[2]).booleanValue()) {
                return;
            }
            long longValue5 = ((Long) objArr[0]).longValue();
            if (longValue5 == this.r) {
                i7 = 0;
            } else if (longValue5 != this.w) {
                return;
            } else {
                i7 = 1;
            }
            boolean B = im3.B(longValue5);
            ArrayList arrayList = (ArrayList) objArr[1];
            e eVar = this.x;
            int currentAccount = eVar != null ? eVar.getCurrentAccount() : -1;
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                qh7 qh7Var = (qh7) arrayList.get(i18);
                if (!qh7.o3(qh7Var.k)) {
                    long j2 = this.s;
                    if ((j2 == 0 || j2 == qh7.i2(currentAccount, qh7Var.k, true, false)) && qh7.r1(qh7Var.k) != null && !qh7Var.A5() && (i0 = i57.i0(qh7Var.k)) != -1 && ((i0 != 0 || this.n[0].q != 2 || qh7.X4(qh7Var.k)) && (i0 != 0 || this.n[0].q != 1 || !qh7.X4(qh7Var.k)))) {
                        p0b p0bVar = this.n[i0];
                        if (p0bVar.l) {
                            p0bVar.a(qh7Var, i7, true, B);
                        }
                        if (this.s == 0) {
                            int[] iArr4 = this.n[i0].f;
                            iArr4[i7] = iArr4[i7] + 1;
                        }
                        if (i7 == 0) {
                            for (int i19 = 0; i19 < this.n[i0].e.size(); i19++) {
                                ((a0b) this.n[i0].e.get(i19)).b++;
                            }
                        }
                    }
                }
            }
            a();
            return;
        }
        if (i != v28.J) {
            if (i == v28.X) {
                long longValue6 = ((Long) objArr[0]).longValue();
                if (((Integer) objArr[3]).intValue() == this.x.getClassGuid()) {
                    int intValue3 = ((Integer) objArr[4]).intValue();
                    ArrayList arrayList2 = (ArrayList) objArr[2];
                    boolean B2 = im3.B(longValue6);
                    int i20 = longValue6 == this.r ? 0 : 1;
                    if (intValue3 != 0 && intValue3 != 6 && intValue3 != 7) {
                        i5 = intValue3;
                    } else if (intValue3 != this.n[0].q) {
                        return;
                    } else {
                        i5 = 0;
                    }
                    if (i5 != 0 && i5 != 1 && i5 != 2 && i5 != 4) {
                        this.n[i5].f[i20] = ((Integer) objArr[1]).intValue();
                    }
                    this.n[i5].i[i20] = ((Boolean) objArr[5]).booleanValue();
                    for (int i21 = 0; i21 < arrayList2.size(); i21++) {
                        this.n[i5].a((qh7) arrayList2.get(i21), i20, false, B2);
                    }
                    if (i20 != 0 || !this.n[i5].i[0] || this.w == 0 || (i6 = this.b[i5]) <= 0 || this.e[i5] == i6) {
                        return;
                    }
                    this.x.getMediaDataController().R0(this.w, 30, 0, 0, intValue3, this.s, 1, this.x.getClassGuid(), this.n[i5].p, null, null);
                    this.e[i5] = this.b[i5];
                    return;
                }
                return;
            }
            if (i == v28.v) {
                if (((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                long longValue7 = ((Long) objArr[1]).longValue();
                TLRPC.Chat O0 = im3.y(this.r) ? this.x.getMessagesController().O0(Long.valueOf(-this.r)) : null;
                if (fh2.T(O0)) {
                    if ((longValue7 != 0 || this.w == 0) && longValue7 != O0.id) {
                        return;
                    }
                } else if (longValue7 != 0) {
                    return;
                }
                ArrayList arrayList3 = (ArrayList) objArr[0];
                e eVar2 = this.x;
                int currentAccount2 = eVar2 != null ? eVar2.getCurrentAccount() : -1;
                int size3 = arrayList3.size();
                int i22 = 0;
                boolean z4 = false;
                while (i22 < size3) {
                    int i23 = 0;
                    boolean z5 = z4;
                    while (true) {
                        p0b[] p0bVarArr2 = this.n;
                        if (i23 < p0bVarArr2.length) {
                            qh7 b4 = p0bVarArr2[i23].b(((Integer) arrayList3.get(i22)).intValue(), 0);
                            if (b4 != null) {
                                if (qh7.E0(b4.k) == this.r && (this.s == 0 || qh7.i2(currentAccount2, b4.k, true, false) == this.s)) {
                                    int[] iArr5 = this.a;
                                    int i24 = iArr5[i23];
                                    if (i24 > 0) {
                                        iArr5[i23] = i24 - 1;
                                    }
                                } else {
                                    int[] iArr6 = this.b;
                                    int i25 = iArr6[i23];
                                    if (i25 > 0) {
                                        iArr6[i23] = i25 - 1;
                                    }
                                }
                                z5 = true;
                            }
                            i23++;
                            z5 = z5;
                        }
                    }
                    i22++;
                    z4 = z5;
                }
                if (z4) {
                    int i26 = 0;
                    while (true) {
                        int[] iArr7 = this.a;
                        if (i26 >= iArr7.length) {
                            break;
                        }
                        int i27 = iArr7[i26];
                        if (i27 < 0 || (i4 = this.b[i26]) < 0) {
                            int[] iArr8 = this.c;
                            if (i27 >= 0) {
                                iArr8[i26] = i27;
                            } else {
                                iArr8[i26] = Math.max(this.b[i26], 0);
                            }
                        } else {
                            this.c[i26] = i27 + i4;
                        }
                        i26++;
                    }
                    int size4 = this.y.size();
                    for (int i28 = 0; i28 < size4; i28++) {
                        ((t0b) this.y.get(i28)).W();
                    }
                }
                a();
                return;
            }
            if (i != v28.o0) {
                if (i == v28.V) {
                    TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                    long j3 = this.r;
                    if (j3 >= 0 || chatFull.id != (-j3)) {
                        return;
                    }
                    c(chatFull);
                    return;
                }
                if (i == v28.a2) {
                    ArrayList arrayList4 = new ArrayList();
                    int i29 = 0;
                    while (true) {
                        p0b[] p0bVarArr3 = this.n;
                        if (i29 >= p0bVarArr3.length) {
                            break;
                        }
                        arrayList4.addAll(p0bVarArr3[i29].a);
                        i29++;
                    }
                    String str = (String) objArr[0];
                    if (str != null) {
                        Utilities.e.b(new ks(arrayList4, str, i2, b3));
                        return;
                    }
                    return;
                }
                if (i == v28.m3) {
                    e eVar3 = this.x;
                    if (eVar3 != null) {
                        qaa J1 = eVar3.getMessagesController().J1();
                        long j4 = this.r;
                        ArrayList arrayList5 = J1.j;
                        for (int i30 = 0; i30 < arrayList5.size(); i30++) {
                            if (((paa) arrayList5.get(i30)).a == j4) {
                                z = true;
                                break;
                            }
                        }
                    }
                    z = false;
                    if (!this.h || this.f == z) {
                        return;
                    }
                    this.f = z;
                    int size5 = this.y.size();
                    for (int i31 = 0; i31 < size5; i31++) {
                        ((t0b) this.y.get(i31)).W();
                    }
                    return;
                }
                return;
            }
            long longValue8 = ((Long) objArr[0]).longValue();
            if (longValue8 == this.r) {
                i3 = 0;
            } else if (longValue8 != this.w) {
                return;
            } else {
                i3 = 1;
            }
            ArrayList arrayList6 = (ArrayList) objArr[1];
            e eVar4 = this.x;
            int currentAccount3 = eVar4 != null ? eVar4.getCurrentAccount() : -1;
            int size6 = arrayList6.size();
            int i32 = 0;
            while (i32 < size6) {
                qh7 qh7Var2 = (qh7) arrayList6.get(i32);
                int i1 = qh7Var2.i1();
                long i210 = qh7.i2(currentAccount3, qh7Var2.k, z2, z3);
                int i02 = i57.i0(qh7Var2.k);
                boolean z6 = z3;
                long j5 = this.s;
                if (j5 == 0 || i210 == j5) {
                    ?? r7 = z6;
                    while (true) {
                        p0b[] p0bVarArr4 = this.n;
                        if (r7 >= p0bVarArr4.length) {
                            break;
                        }
                        qh7 qh7Var3 = (qh7) p0bVarArr4[r7].b[i3].get(i1);
                        if (qh7Var3 != null) {
                            int i03 = i57.i0(qh7Var2.k);
                            if (i02 == -1 || i03 != i02) {
                                this.n[r7].b(i1, i3);
                                if (i3 == 0) {
                                    int[] iArr9 = this.a;
                                    int i33 = iArr9[r7];
                                    if (i33 > 0) {
                                        iArr9[r7] = i33 - 1;
                                    }
                                } else {
                                    int[] iArr10 = this.b;
                                    int i34 = iArr10[r7];
                                    if (i34 > 0) {
                                        iArr10[r7] = i34 - 1;
                                    }
                                }
                            } else {
                                int indexOf = this.n[r7].a.indexOf(qh7Var3);
                                if (indexOf >= 0) {
                                    this.n[r7].b[i3].put(i1, qh7Var2);
                                    this.n[r7].a.set(indexOf, qh7Var2);
                                }
                            }
                        } else {
                            r7++;
                        }
                    }
                }
                i32++;
                z3 = z6;
                z2 = true;
            }
            return;
        }
        if (((Boolean) objArr[6]).booleanValue()) {
            return;
        }
        Integer num = (Integer) objArr[0];
        Integer num2 = (Integer) objArr[1];
        Long l = (Long) objArr[3];
        if (l.longValue() != this.r && l.longValue() != this.w) {
            return;
        }
        int i35 = l.longValue() == this.r ? 0 : 1;
        while (true) {
            p0b[] p0bVarArr5 = this.n;
            if (i12 >= p0bVarArr5.length) {
                return;
            }
            p0bVarArr5[i12].d(i35, num.intValue(), num2.intValue());
            i12++;
        }
    }
}
