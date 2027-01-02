// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sga implements fq7 {
    public boolean H;
    public final f8a I;
    public boolean f;
    public boolean h;
    public final pga[] n;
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
    public sga(e eVar) {
        nlb P0;
        this.x = eVar;
        final byte b = 0;
        final byte b2 = 1;
        if (eVar instanceof yy1) {
            yy1 yy1Var = (yy1) eVar;
            long a = yy1Var.a();
            this.r = a;
            this.w = yy1Var.S();
            this.s = yy1Var.b();
            if (a != eVar.getUserConfig().e()) {
                eVar.getMessagesController().J1().f(a, new xjf(this) { // from class: rga
                    public final /* synthetic */ sga b;

                    {
                        this.b = this;
                    }

                    @Override // xjf
                    public final void a(Object obj) {
                        byte b3 = b;
                        int i = 0;
                        sga sgaVar = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b3) {
                            case 0:
                                ArrayList arrayList = sgaVar.y;
                                boolean booleanValue = bool.booleanValue();
                                sgaVar.f = booleanValue;
                                sgaVar.h = true;
                                if (booleanValue) {
                                    int size = arrayList.size();
                                    while (i < size) {
                                        ((tga) arrayList.get(i)).X();
                                        i++;
                                    }
                                    break;
                                }
                                break;
                            default:
                                ArrayList arrayList2 = sgaVar.y;
                                boolean booleanValue2 = bool.booleanValue();
                                sgaVar.f = booleanValue2;
                                sgaVar.h = true;
                                if (booleanValue2) {
                                    int size2 = arrayList2.size();
                                    while (i < size2) {
                                        ((tga) arrayList2.get(i)).X();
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
                nlb nlbVar = profileActivity.y2;
                if (nlbVar != null) {
                    c(nlbVar);
                }
                if (a2 != eVar.getUserConfig().e()) {
                    eVar.getMessagesController().J1().f(a2, new xjf(this) { // from class: rga
                        public final /* synthetic */ sga b;

                        {
                            this.b = this;
                        }

                        @Override // xjf
                        public final void a(Object obj) {
                            byte b3 = b2;
                            int i = 0;
                            sga sgaVar = this.b;
                            Boolean bool = (Boolean) obj;
                            switch (b3) {
                                case 0:
                                    ArrayList arrayList = sgaVar.y;
                                    boolean booleanValue = bool.booleanValue();
                                    sgaVar.f = booleanValue;
                                    sgaVar.h = true;
                                    if (booleanValue) {
                                        int size = arrayList.size();
                                        while (i < size) {
                                            ((tga) arrayList.get(i)).X();
                                            i++;
                                        }
                                        break;
                                    }
                                    break;
                                default:
                                    ArrayList arrayList2 = sgaVar.y;
                                    boolean booleanValue2 = bool.booleanValue();
                                    sgaVar.f = booleanValue2;
                                    sgaVar.h = true;
                                    if (booleanValue2) {
                                        int size2 = arrayList2.size();
                                        while (i < size2) {
                                            ((tga) arrayList2.get(i)).X();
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
        } else if (eVar instanceof do6) {
            this.r = ((do6) eVar).e;
        } else if (eVar instanceof dk3) {
            this.r = eVar.getUserConfig().e();
        }
        if (this.w == 0 && pth.y(this.r) && (P0 = eVar.getMessagesController().P0(-this.r)) != null) {
            long j = P0.migrated_from_chat_id;
            if (j != 0) {
                this.w = -j;
            }
        }
        this.n = new pga[9];
        int i = 0;
        while (true) {
            pga[] pgaVarArr = this.n;
            if (i >= pgaVarArr.length) {
                break;
            }
            pgaVarArr[i] = new pga();
            this.n[i].j[0] = pth.B(this.r) ? TLObject.FLAG_31 : Integer.MAX_VALUE;
            this.n[i].j[1] = Integer.MAX_VALUE;
            i++;
        }
        a();
        e eVar2 = this.x;
        if (eVar2 == null) {
            this.I = null;
            return;
        }
        jq7 notificationCenter = eVar2.getNotificationCenter();
        notificationCenter.getClass();
        f8a f8aVar = new f8a(notificationCenter, this);
        f8aVar.d(jq7.Z);
        f8aVar.d(jq7.Y);
        f8aVar.d(1);
        f8aVar.d(jq7.J);
        f8aVar.d(jq7.X);
        f8aVar.d(jq7.v);
        f8aVar.d(jq7.o0);
        f8aVar.d(jq7.V);
        f8aVar.d(jq7.a2);
        f8aVar.d(jq7.G5);
        f8aVar.d(jq7.m3);
        this.I = f8aVar;
    }

    public final void a() {
        e eVar = this.x;
        if (eVar != null) {
            ut6 mediaDataController = eVar.getMediaDataController();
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
            f8a f8aVar = this.I;
            if (f8aVar != null) {
                f8aVar.c();
            }
        }
    }

    public final void c(nlb nlbVar) {
        e eVar = this.x;
        if (eVar == null || nlbVar == null) {
            return;
        }
        long j = nlbVar.migrated_from_chat_id;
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
    @Override // fq7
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
        if (i == jq7.Z) {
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
                            pga[] pgaVarArr = this.n;
                            if (pgaVarArr[i13].i[0]) {
                                if (i13 == 0) {
                                    byte b2 = pgaVarArr[0].q;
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
                        ((tga) this.y.get(i15)).X();
                    }
                    return;
                }
                return;
            }
            return;
        }
        byte b3 = 4;
        if (i == jq7.Y) {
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
                    ((tga) this.y.get(i17)).X();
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
            boolean B = pth.B(longValue5);
            ArrayList arrayList = (ArrayList) objArr[1];
            e eVar = this.x;
            int currentAccount = eVar != null ? eVar.getCurrentAccount() : -1;
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                n57 n57Var = (n57) arrayList.get(i18);
                if (!n57.q3(n57Var.k)) {
                    long j2 = this.s;
                    if ((j2 == 0 || j2 == n57.j2(currentAccount, n57Var.k, true, false)) && n57.s1(n57Var.k) != null && !n57Var.C5() && (i0 = ut6.i0(n57Var.k)) != -1 && ((i0 != 0 || this.n[0].q != 2 || n57.Z4(n57Var.k)) && (i0 != 0 || this.n[0].q != 1 || !n57.Z4(n57Var.k)))) {
                        pga pgaVar = this.n[i0];
                        if (pgaVar.l) {
                            pgaVar.a(n57Var, i7, true, B);
                        }
                        if (this.s == 0) {
                            int[] iArr4 = this.n[i0].f;
                            iArr4[i7] = iArr4[i7] + 1;
                        }
                        if (i7 == 0) {
                            for (int i19 = 0; i19 < this.n[i0].e.size(); i19++) {
                                ((iga) this.n[i0].e.get(i19)).b++;
                            }
                        }
                    }
                }
            }
            a();
            return;
        }
        if (i != jq7.J) {
            if (i == jq7.X) {
                long longValue6 = ((Long) objArr[0]).longValue();
                if (((Integer) objArr[3]).intValue() == this.x.getClassGuid()) {
                    int intValue3 = ((Integer) objArr[4]).intValue();
                    ArrayList arrayList2 = (ArrayList) objArr[2];
                    boolean B2 = pth.B(longValue6);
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
                        this.n[i5].a((n57) arrayList2.get(i21), i20, false, B2);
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
            if (i == jq7.v) {
                if (((Boolean) objArr[2]).booleanValue()) {
                    return;
                }
                long longValue7 = ((Long) objArr[1]).longValue();
                jlb O0 = pth.y(this.r) ? this.x.getMessagesController().O0(Long.valueOf(-this.r)) : null;
                if (lc2.T(O0)) {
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
                        pga[] pgaVarArr2 = this.n;
                        if (i23 < pgaVarArr2.length) {
                            n57 b4 = pgaVarArr2[i23].b(((Integer) arrayList3.get(i22)).intValue(), 0);
                            if (b4 != null) {
                                if (n57.E0(b4.k) == this.r && (this.s == 0 || n57.j2(currentAccount2, b4.k, true, false) == this.s)) {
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
                        ((tga) this.y.get(i28)).X();
                    }
                }
                a();
                return;
            }
            if (i != jq7.o0) {
                if (i == jq7.V) {
                    nlb nlbVar = (nlb) objArr[0];
                    long j3 = this.r;
                    if (j3 >= 0 || nlbVar.id != (-j3)) {
                        return;
                    }
                    c(nlbVar);
                    return;
                }
                if (i == jq7.a2) {
                    ArrayList arrayList4 = new ArrayList();
                    int i29 = 0;
                    while (true) {
                        pga[] pgaVarArr3 = this.n;
                        if (i29 >= pgaVarArr3.length) {
                            break;
                        }
                        arrayList4.addAll(pgaVarArr3[i29].a);
                        i29++;
                    }
                    String str = (String) objArr[0];
                    if (str != null) {
                        Utilities.e.b(new xr(arrayList4, str, i2, b3));
                        return;
                    }
                    return;
                }
                if (i == jq7.m3) {
                    e eVar3 = this.x;
                    if (eVar3 != null) {
                        ht9 J1 = eVar3.getMessagesController().J1();
                        long j4 = this.r;
                        ArrayList arrayList5 = J1.j;
                        for (int i30 = 0; i30 < arrayList5.size(); i30++) {
                            if (((gt9) arrayList5.get(i30)).a == j4) {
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
                        ((tga) this.y.get(i31)).X();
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
                n57 n57Var2 = (n57) arrayList6.get(i32);
                int j1 = n57Var2.j1();
                long j22 = n57.j2(currentAccount3, n57Var2.k, z2, z3);
                int i02 = ut6.i0(n57Var2.k);
                boolean z6 = z3;
                long j5 = this.s;
                if (j5 == 0 || j22 == j5) {
                    ?? r7 = z6;
                    while (true) {
                        pga[] pgaVarArr4 = this.n;
                        if (r7 >= pgaVarArr4.length) {
                            break;
                        }
                        n57 n57Var3 = (n57) pgaVarArr4[r7].b[i3].get(j1);
                        if (n57Var3 != null) {
                            int i03 = ut6.i0(n57Var2.k);
                            if (i02 == -1 || i03 != i02) {
                                this.n[r7].b(j1, i3);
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
                                int indexOf = this.n[r7].a.indexOf(n57Var3);
                                if (indexOf >= 0) {
                                    this.n[r7].b[i3].put(j1, n57Var2);
                                    this.n[r7].a.set(indexOf, n57Var2);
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
            pga[] pgaVarArr5 = this.n;
            if (i12 >= pgaVarArr5.length) {
                return;
            }
            pgaVarArr5[i12].d(i35, num.intValue(), num2.intValue());
            i12++;
        }
    }
}
