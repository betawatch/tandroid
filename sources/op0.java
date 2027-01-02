// default package

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class op0 extends nz0 implements fq7 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final jlb V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public bo0 a2;
    public int b2;
    public int c2;
    public int d2;
    public boolean e2;
    public int f2;
    public long g2;
    public int h2;
    public int i2;
    public long j2;
    public final p8 k2;
    public yg2 l2;
    public int m2;
    public oo0 n2;
    public final dpc o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final fp0 s2;

    public op0(e eVar, long j, dpc dpcVar) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = cp0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.T1 = cp0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.U1 = Arrays.asList(750, 10000, 50000);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        int i = dp0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = x18.w;
        this.d2 = 0;
        this.f2 = 12;
        long time = new Date().getTime() + 259200000;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        calendar.set(14, 0);
        calendar.set(13, 0);
        int i3 = calendar.get(12);
        while (i3 % 5 != 0) {
            i3++;
        }
        calendar.set(12, i3);
        this.g2 = calendar.getTimeInMillis();
        this.h2 = 2;
        this.i2 = 2;
        this.p2 = "";
        this.r2 = true;
        this.s2 = new fp0(this, (byte) 0);
        this.o2 = dpcVar;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        S0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (dpcVar instanceof fpc) {
            int i4 = dp0.w;
            this.b2 = 3;
        }
        wb3 wb3Var = new wb3();
        wb3Var.n(350L);
        wb3Var.o(q33.h);
        wb3Var.C = false;
        wb3Var.m = false;
        this.m1.setItemAnimator(wb3Var);
        a89 a89Var = this.m1;
        int i5 = this.v0;
        a89Var.setPadding(i5, 0, i5, pm.M(68.0f));
        this.m1.setOnScrollListener(new np0());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        jlb O0 = rd7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = O0;
        bo0 bo0Var = this.a2;
        ArrayList arrayList = this.R1;
        a89 a89Var2 = this.m1;
        gp0 gp0Var = new gp0(this);
        gp0 gp0Var2 = new gp0(this);
        gp0 gp0Var3 = new gp0(this);
        bo0Var.e = arrayList;
        bo0Var.w = O0;
        bo0Var.f = a89Var2;
        bo0Var.h = gp0Var;
        bo0Var.n = gp0Var2;
        bo0Var.s = gp0Var3;
        b1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new mp0(this, dpcVar, j, eVar));
        a1(false);
        this.b.addView(p8Var, f2i.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        cp0.l(this.a, O0, new hp0(this, (byte) 0));
        jq7.f(this.a).b(this, jq7.D3);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        bo0 bo0Var = new bo0(this.K0);
        this.a2 = bo0Var;
        return bo0Var;
    }

    @Override // nz0
    public final CharSequence F0() {
        int i = this.c2;
        int i2 = dp0.w;
        return i == 1 ? md6.M0(2131749369, null) : md6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override // nz0
    public final void I0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        eyc X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                fyc fycVar = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(fycVar.users))) {
                    arrayList.add(Integer.valueOf(fycVar.users));
                    arrayList2.add(Long.valueOf(fycVar.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.b2;
        int i2 = dp0.w;
        if (i == 2) {
            return ((Integer) this.S1.get(this.h2)).intValue();
        }
        List Y0 = Y0();
        int i3 = this.i2;
        if (i3 < 0 || i3 >= Y0.size()) {
            this.i2 = 0;
        }
        if (this.i2 >= Y0.size()) {
            return 0;
        }
        return ((Integer) Y0.get(this.i2)).intValue();
    }

    public final int W0() {
        int V0;
        int h;
        int i = this.b2;
        int i2 = dp0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = cp0.h();
        } else {
            eyc X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = cp0.h();
        }
        return h * V0;
    }

    public final eyc X0(long j) {
        ArrayList s = nva.v(this.a, false).s();
        if (s == null) {
            return null;
        }
        for (int i = 0; i < s.size(); i++) {
            eyc eycVar = (eyc) s.get(i);
            if (eycVar != null && eycVar.stars == j) {
                return eycVar;
            }
        }
        return null;
    }

    public final List Y0() {
        int i = this.b2;
        int i2 = dp0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        eyc X0 = X0(this.j2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                fyc fycVar = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(fycVar.users))) {
                    arrayList.add(Integer.valueOf(fycVar.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Z0() {
        return this.o2 != null;
    }

    public final void a1(boolean z) {
        boolean Z0 = Z0();
        p8 p8Var = this.k2;
        if (Z0) {
            dpc dpcVar = this.o2;
            if (dpcVar instanceof fpc) {
                p8Var.a(dpcVar.quantity, z);
                return;
            } else {
                p8Var.a(cp0.h() * dpcVar.quantity, z);
                return;
            }
        }
        int i = this.c2;
        int i2 = dp0.w;
        if (i == 0) {
            p8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = cp0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        p8Var.e = true;
        e61 e61Var = p8Var.a;
        e61Var.k();
        e61Var.setShowZero(true);
        e61Var.setEnabled(z2);
        e61Var.c(h, z);
        e61Var.i(md6.M0(2131749369, null), z, true);
        fwe.h(eve.b5, p8Var.c, p8Var.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05c6  */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(boolean z, boolean z2) {
        byte b;
        ?? r10;
        int i;
        boolean z3;
        String str;
        ?? r102;
        bo0 bo0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.R1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.b2;
        int i5 = dp0.w;
        boolean z4 = i4 == 3;
        ao0 ao0Var = new ao0(0, false);
        ao0Var.g = z4;
        arrayList.add(ao0Var);
        boolean Z0 = Z0();
        ArrayList arrayList3 = this.X1;
        dpc dpcVar = this.o2;
        if (Z0) {
            ao0 ao0Var2 = new ao0(14, false);
            ao0Var2.f = dpcVar;
            arrayList.add(ao0Var2);
        } else {
            int size = arrayList3.size();
            ao0 ao0Var3 = new ao0(2, this.b2 == 2);
            ao0Var3.l = (byte) 2;
            ao0Var3.i = size;
            ao0Var3.f = null;
            arrayList.add(ao0Var3);
            int size2 = arrayList3.size();
            ao0 ao0Var4 = new ao0(2, this.b2 == 3);
            ao0Var4.l = (byte) 3;
            ao0Var4.i = size2;
            ao0Var4.f = null;
            arrayList.add(ao0Var4);
        }
        arrayList.add(new ao0(4, false));
        jlb jlbVar = this.V1;
        boolean V = lc2.V(jlbVar);
        int i6 = this.b2;
        ArrayList arrayList4 = this.Y1;
        ArrayList arrayList5 = this.W1;
        if (i6 == 3) {
            if (!Z0()) {
                String M0 = md6.M0(2131753155, null);
                int W0 = W0();
                ao0 ao0Var5 = new ao0(13, false);
                ao0Var5.c = M0;
                ao0Var5.i = W0;
                arrayList.add(ao0Var5);
                ArrayList s = nva.v(this.a, false).s();
                ArrayList arrayList6 = new ArrayList();
                if (s != null) {
                    for (int i7 = 0; i7 < s.size(); i7++) {
                        eyc eycVar = (eyc) s.get(i7);
                        if (eycVar != null && !arrayList6.contains(Long.valueOf(eycVar.stars))) {
                            arrayList6.add(Long.valueOf(eycVar.stars));
                        }
                    }
                }
                int i8 = 0;
                for (int i9 = 0; i9 < arrayList6.size(); i9 = i2 + 1) {
                    eyc X0 = X0(((Long) arrayList6.get(i9)).longValue());
                    if (!X0.missingStorePrice) {
                        if (this.j2 == 0 && X0.isDefault) {
                            this.j2 = X0.stars;
                        }
                        if (!X0.extended || this.e2) {
                            int i10 = i8 + 1;
                            int i11 = this.e2 ? i9 : i9 + 2;
                            long j = X0.stars;
                            ArrayList U0 = U0(j);
                            if (U0.isEmpty()) {
                                float f = j;
                                i2 = i9;
                                i3 = i10;
                                ArrayList U02 = U0(this.j2);
                                int i12 = this.i2;
                                if (i12 < 0 || i12 >= U02.size()) {
                                    this.i2 = 0;
                                }
                                longValue = Math.round(f / (this.i2 >= U02.size() ? 1L : ((Long) U02.get(this.i2)).longValue()));
                            } else {
                                i2 = i9;
                                i3 = i10;
                                longValue = ((Long) U0.get(Utilities.j(this.i2, U0.size() - 1, 0))).longValue();
                            }
                            arrayList.add(ao0.d(X0, i11, longValue, this.j2 == X0.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.e2 && i8 < arrayList6.size()) {
                    arrayList.add(new ao0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(ao0.d(null, 0, 1L, false, true));
                    arrayList.add(ao0.d(null, 1, 1L, false, true));
                    arrayList.add(ao0.d(null, 2, 1L, false, false));
                }
                ao0Var5.i = W0();
                arrayList.add(ao0.c(md6.M0(2131753154, null), false));
                List Y0 = Y0();
                int i13 = this.i2;
                if (i13 < 0 || i13 >= Y0.size()) {
                    this.i2 = 0;
                }
                if (Y0.size() > 1) {
                    arrayList.add(ao0.f(md6.M0(2131753150, null)));
                    List Y02 = Y0();
                    int i14 = this.i2;
                    ao0 ao0Var6 = new ao0(5, false);
                    ao0Var6.k = Y02;
                    ao0Var6.i = i14;
                    arrayList.add(ao0Var6);
                    arrayList.add(ao0.c(md6.M0(2131753149, null), false));
                }
            } else if (dpcVar instanceof fpc) {
                this.j2 = ((fpc) dpcVar).stars;
            }
            arrayList.add(ao0.f(md6.M0(2131753513, null)));
            if (!Z0()) {
                arrayList.add(ao0.b(W0(), jlbVar, false));
            } else if (dpcVar instanceof fpc) {
                arrayList.add(ao0.b(dpcVar.quantity, jlbVar, false));
            } else {
                arrayList.add(ao0.b(cp0.h() * dpcVar.quantity, jlbVar, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof jlb) {
                    arrayList.add(ao0.b(W0(), (jlb) tLObject, true));
                }
                if (tLObject instanceof r2c) {
                    int W02 = W0();
                    ao0 ao0Var7 = new ao0(9, false);
                    ao0Var7.d = (r2c) tLObject;
                    ao0Var7.e = null;
                    ao0Var7.g = true;
                    ao0Var7.i = W02;
                    arrayList.add(ao0Var7);
                }
            }
            if (arrayList5.size() < cp0.g()) {
                r103 = 0;
                arrayList.add(new ao0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(ao0.c(md6.M0(2131753508, null), r103));
            arrayList.add(ao0.f(md6.M0(2131753491, null)));
            int i16 = x18.w;
            arrayList.add(ao0.e(r103, this.d2, arrayList4, true));
            arrayList.add(ao0.e(1, this.d2, arrayList4, r103));
            arrayList.add(ao0.c(md6.M0(V ? 2131753506 : 2131753505, null), r103));
        } else {
            String str2 = null;
            if (this.c2 == 0) {
                if (!Z0()) {
                    String M02 = md6.M0(2131753278, null);
                    int W03 = W0();
                    ao0 ao0Var8 = new ao0(13, false);
                    ao0Var8.c = M02;
                    ao0Var8.i = W03;
                    arrayList.add(ao0Var8);
                    int i17 = this.h2;
                    ao0 ao0Var9 = new ao0(5, false);
                    ao0Var9.k = this.S1;
                    ao0Var9.i = i17;
                    arrayList.add(ao0Var9);
                    str2 = null;
                    arrayList.add(ao0.c(md6.M0(2131753507, null), false));
                }
                arrayList.add(ao0.f(md6.M0(2131753513, str2)));
                if (!Z0()) {
                    arrayList.add(ao0.b(W0(), jlbVar, false));
                } else if (dpcVar instanceof fpc) {
                    arrayList.add(ao0.b(dpcVar.quantity, jlbVar, false));
                } else {
                    arrayList.add(ao0.b(cp0.h() * dpcVar.quantity, jlbVar, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof jlb) {
                        arrayList.add(ao0.b(W0(), (jlb) tLObject2, true));
                    }
                    if (tLObject2 instanceof r2c) {
                        int W04 = W0();
                        ao0 ao0Var10 = new ao0(9, false);
                        ao0Var10.d = (r2c) tLObject2;
                        ao0Var10.e = null;
                        ao0Var10.g = true;
                        ao0Var10.i = W04;
                        arrayList.add(ao0Var10);
                    }
                }
                if (arrayList5.size() < cp0.g()) {
                    r10 = 0;
                    arrayList.add(new ao0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(ao0.c(md6.M0(2131753508, null), r10));
                arrayList.add(ao0.f(md6.M0(2131753491, null)));
                int i19 = x18.w;
                arrayList.add(ao0.e(r10, this.d2, arrayList4, true));
                arrayList.add(ao0.e(1, this.d2, arrayList4, r10));
                str2 = null;
                arrayList.add(ao0.c(md6.M0(V ? 2131753506 : 2131753505, null), r10));
            }
            if (!Z0()) {
                arrayList.add(ao0.f(md6.M0(2131753492, str2)));
                int i20 = this.c2;
                int i21 = dp0.w;
                ArrayList c = cp0.c(i20 == 0 ? V0() : arrayList3.size(), this.Z1);
                int i22 = 0;
                while (i22 < c.size()) {
                    zoc zocVar = (zoc) c.get(i22);
                    int i23 = zocVar.months;
                    int i24 = this.c2;
                    int i25 = dp0.w;
                    int V0 = i24 == 0 ? V0() : arrayList3.size();
                    long j2 = zocVar.amount;
                    int i26 = this.f2;
                    String str3 = zocVar.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    ao0 ao0Var11 = new ao0(12, i23 == i26);
                    ao0Var11.i = i23;
                    ao0Var11.j = V0;
                    ao0Var11.h = j2;
                    ao0Var11.g = z5;
                    ao0Var11.c = str3;
                    ao0Var11.m = zocVar;
                    arrayList.add(ao0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Z0()) {
                b = 3;
                arrayList.add(ao0.c(pm.S2(md6.M0(2131753142, null), eve.Rc, 0, new fp0(this, b), this.K0), true));
                i = this.b2;
                int i28 = dp0.w;
                if (i != b || this.c2 == 0) {
                    String M03 = md6.M0(2131753439, null);
                    boolean z6 = this.q2;
                    int i29 = ieb.P;
                    ao0 ao0Var12 = new ao0(15, z6);
                    ao0Var12.c = M03;
                    ao0Var12.g = z6;
                    ao0Var12.l = (byte) 1;
                    arrayList.add(ao0Var12);
                    if (this.q2) {
                        z3 = false;
                        str = null;
                        arrayList.add(ao0.c(md6.M0(this.b2 == 3 ? 2131753192 : 2131753440, null), false));
                    } else {
                        int V02 = Z0() ? dpcVar.quantity : V0();
                        z3 = false;
                        ao0 ao0Var13 = new ao0(16, false);
                        ao0Var13.i = V02;
                        arrayList.add(ao0Var13);
                        String G = md6.G(this.f2, "BoldMonths", new Object[0]);
                        int i30 = this.b2;
                        String str4 = this.p2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.j2;
                            if (isEmpty) {
                                arrayList.add(ao0.c(pm.X2(md6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(ao0.c(pm.X2(md6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(V02), this.p2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(ao0.c(pm.X2(md6.G(V02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(ao0.c(pm.X2(md6.G(V02, "BoostingGiveawayAdditionPrizeCountNameHint", this.p2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(ao0.f(md6.M0(2131753493, str)));
                    long j4 = this.g2;
                    ao0 ao0Var14 = new ao0(10, z3);
                    ao0Var14.h = j4;
                    arrayList.add(ao0Var14);
                    if (this.b2 != 3) {
                        if (Z0()) {
                            r102 = 0;
                            arrayList.add(ao0.c(md6.G(dpcVar.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", md6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(ao0.c(md6.G(V0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", md6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Z0()) {
                            arrayList.add(ao0.c(md6.G(dpcVar.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(ao0.c(md6.G(V0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = md6.M0(2131753323, null);
                    ao0 ao0Var15 = new ao0(15, this.r2);
                    ao0Var15.c = M04;
                    ao0Var15.g = r102;
                    ao0Var15.l = r102;
                    arrayList.add(ao0Var15);
                    if (Z0()) {
                        arrayList.add(ao0.c(md6.M0(2131753322, null), r102));
                    } else {
                        arrayList.add(ao0.c(pm.S2(md6.M0(2131753322, null).concat(this.b2 != 3 ? "\n\n".concat(md6.M0(2131753142, null)) : ""), eve.Rc, 0, new fp0(this, (byte) 4), this.K0), true));
                    }
                }
                bo0Var = this.a2;
                if (bo0Var == null && z2) {
                    if (z) {
                        bo0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        bo0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.b2;
        int i282 = dp0.w;
        if (i != b) {
        }
        String M032 = md6.M0(2131753439, null);
        boolean z62 = this.q2;
        int i292 = ieb.P;
        ao0 ao0Var122 = new ao0(15, z62);
        ao0Var122.c = M032;
        ao0Var122.g = z62;
        ao0Var122.l = (byte) 1;
        arrayList.add(ao0Var122);
        if (this.q2) {
        }
        arrayList.add(ao0.f(md6.M0(2131753493, str)));
        long j42 = this.g2;
        ao0 ao0Var142 = new ao0(10, z3);
        ao0Var142.h = j42;
        arrayList.add(ao0Var142);
        if (this.b2 != 3) {
        }
        String M042 = md6.M0(2131753323, null);
        ao0 ao0Var152 = new ao0(15, this.r2);
        ao0Var152.c = M042;
        ao0Var152.g = r102;
        ao0Var152.l = r102;
        arrayList.add(ao0Var152);
        if (Z0()) {
        }
        bo0Var = this.a2;
        if (bo0Var == null) {
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        a89 a89Var;
        if (i == jq7.D3 && (a89Var = this.m1) != null && a89Var.K) {
            b1(true, true);
        }
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        oo0 oo0Var = this.n2;
        if (oo0Var != null) {
            oo0Var.run();
        }
        jq7.f(this.a).n(this, jq7.D3);
    }
}
