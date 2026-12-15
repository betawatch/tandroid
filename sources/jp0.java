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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jp0 extends wz0 implements ov7 {
    public final ArrayList O1;
    public final List P1;
    public final List Q1;
    public final List R1;
    public final TLRPC.Chat S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public tn0 X1;
    public int Y1;
    public int Z1;
    public int a2;
    public boolean b2;
    public int c2;
    public long d2;
    public int e2;
    public int f2;
    public long g2;
    public final p8 h2;
    public v37 i2;
    public int j2;
    public io0 k2;
    public final TL_stories.PrepaidGiveaway l2;
    public String m2;
    public boolean n2;
    public boolean o2;
    public final ap0 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jp0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        byte b = 5;
        this.O1 = new ArrayList();
        this.P1 = xo0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.Q1 = xo0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.R1 = Arrays.asList(750, 10000, 50000);
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        int i = yo0.w;
        this.Y1 = 2;
        this.Z1 = 0;
        int i2 = z68.w;
        this.a2 = 0;
        this.c2 = 12;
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
        this.d2 = calendar.getTimeInMillis();
        this.e2 = 2;
        this.f2 = 2;
        this.m2 = "";
        this.o2 = true;
        this.p2 = new ap0(this, (byte) 0);
        this.l2 = prepaidGiveaway;
        this.q1 = 0.15f;
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        this.s0 = 0;
        R0();
        ((ViewGroup.MarginLayoutParams) this.k1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.k1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = yo0.w;
            this.Y1 = 3;
        }
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        eg9 eg9Var = this.j1;
        int i5 = this.s0;
        eg9Var.setPadding(i5, 0, i5, bm.M(68.0f));
        this.j1.setOnScrollListener(new ip0());
        this.j1.setOnItemClickListener(new l0(this, eVar, (byte) 1));
        TLRPC.Chat M0 = mj7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = M0;
        tn0 tn0Var = this.X1;
        ArrayList arrayList = this.O1;
        eg9 eg9Var2 = this.j1;
        bp0 bp0Var = new bp0(this);
        bp0 bp0Var2 = new bp0(this);
        bp0 bp0Var3 = new bp0(this);
        tn0Var.e = arrayList;
        tn0Var.w = M0;
        tn0Var.f = eg9Var2;
        tn0Var.h = bp0Var;
        tn0Var.n = bp0Var2;
        tn0Var.s = bp0Var3;
        a1(false, false);
        p8 p8Var = new p8(getContext(), this.H0);
        this.h2 = p8Var;
        p8Var.setOnClickListener(new hp0(this, prepaidGiveaway, j, eVar));
        Z0(false);
        this.b.addView(p8Var, j3f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        xo0.l(this.a, M0, new cp0(this, b));
        sv7.f(this.a).b(this, sv7.A3);
    }

    @Override // wz0
    public final dg9 B0(eg9 eg9Var) {
        tn0 tn0Var = new tn0(this.H0);
        this.X1 = tn0Var;
        return tn0Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        int i = this.Z1;
        int i2 = yo0.w;
        return i == 1 ? ii6.M0(2131749436, null) : ii6.a0("BoostingStartGiveaway", null, 2131753180, new Object[0]);
    }

    @Override // wz0
    public final void H0(Canvas canvas, int i) {
        this.j2 = i;
    }

    public final ArrayList T0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(j);
        if (W0 != null) {
            for (int i = 0; i < W0.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int U0() {
        int i = this.Y1;
        int i2 = yo0.w;
        if (i == 2) {
            return ((Integer) this.P1.get(this.e2)).intValue();
        }
        List X0 = X0();
        int i3 = this.f2;
        if (i3 < 0 || i3 >= X0.size()) {
            this.f2 = 0;
        }
        if (this.f2 >= X0.size()) {
            return 0;
        }
        return ((Integer) X0.get(this.f2)).intValue();
    }

    public final int V0() {
        int U0;
        int h;
        int i = this.Y1;
        int i2 = yo0.w;
        if (i == 2) {
            U0 = ((Integer) this.P1.get(this.e2)).intValue();
            h = xo0.h();
        } else {
            TL_stars.TL_starsGiveawayOption W0 = W0(this.g2);
            if (W0 != null) {
                return W0.yearly_boosts;
            }
            U0 = U0();
            h = xo0.h();
        }
        return h * U0;
    }

    public final TL_stars.TL_starsGiveawayOption W0(long j) {
        ArrayList s = e7b.v(this.a, false).s();
        if (s == null) {
            return null;
        }
        for (int i = 0; i < s.size(); i++) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) s.get(i);
            if (tL_starsGiveawayOption != null && tL_starsGiveawayOption.stars == j) {
                return tL_starsGiveawayOption;
            }
        }
        return null;
    }

    public final List X0() {
        int i = this.Y1;
        int i2 = yo0.w;
        if (i == 2) {
            return this.P1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(this.g2);
        if (W0 != null) {
            for (int i3 = 0; i3 < W0.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Y0() {
        return this.l2 != null;
    }

    public final void Z0(boolean z) {
        boolean Y0 = Y0();
        p8 p8Var = this.h2;
        if (Y0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.l2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            } else {
                p8Var.a(xo0.h() * prepaidGiveaway.quantity, z);
                return;
            }
        }
        int i = this.Z1;
        int i2 = yo0.w;
        if (i == 0) {
            p8Var.a(V0(), z);
            return;
        }
        ArrayList arrayList = this.U1;
        int h = xo0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        p8Var.e = true;
        o61 o61Var = p8Var.a;
        o61Var.k();
        o61Var.setShowZero(true);
        o61Var.setEnabled(z2);
        o61Var.c(h, z);
        o61Var.i(ii6.M0(2131749436, null), z, true);
        gzb.h(eyb.b5, p8Var.c, p8Var.b);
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
    public final void a1(boolean z, boolean z2) {
        byte b;
        ?? r10;
        int i;
        boolean z3;
        String str;
        ?? r102;
        tn0 tn0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.O1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.Y1;
        int i5 = yo0.w;
        boolean z4 = i4 == 3;
        sn0 sn0Var = new sn0(0, false);
        sn0Var.g = z4;
        arrayList.add(sn0Var);
        boolean Y0 = Y0();
        ArrayList arrayList3 = this.U1;
        TL_stories.PrepaidGiveaway prepaidGiveaway = this.l2;
        if (Y0) {
            sn0 sn0Var2 = new sn0(14, false);
            sn0Var2.f = prepaidGiveaway;
            arrayList.add(sn0Var2);
        } else {
            int size = arrayList3.size();
            sn0 sn0Var3 = new sn0(2, this.Y1 == 2);
            sn0Var3.l = (byte) 2;
            sn0Var3.i = size;
            sn0Var3.f = null;
            arrayList.add(sn0Var3);
            int size2 = arrayList3.size();
            sn0 sn0Var4 = new sn0(2, this.Y1 == 3);
            sn0Var4.l = (byte) 3;
            sn0Var4.i = size2;
            sn0Var4.f = null;
            arrayList.add(sn0Var4);
        }
        arrayList.add(new sn0(4, false));
        TLRPC.Chat chat = this.S1;
        boolean V = bf2.V(chat);
        int i6 = this.Y1;
        ArrayList arrayList4 = this.V1;
        ArrayList arrayList5 = this.T1;
        if (i6 == 3) {
            if (!Y0()) {
                String M0 = ii6.M0(2131753187, null);
                int V0 = V0();
                sn0 sn0Var5 = new sn0(13, false);
                sn0Var5.c = M0;
                sn0Var5.i = V0;
                arrayList.add(sn0Var5);
                ArrayList s = e7b.v(this.a, false).s();
                ArrayList arrayList6 = new ArrayList();
                if (s != null) {
                    for (int i7 = 0; i7 < s.size(); i7++) {
                        TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) s.get(i7);
                        if (tL_starsGiveawayOption != null && !arrayList6.contains(Long.valueOf(tL_starsGiveawayOption.stars))) {
                            arrayList6.add(Long.valueOf(tL_starsGiveawayOption.stars));
                        }
                    }
                }
                int i8 = 0;
                for (int i9 = 0; i9 < arrayList6.size(); i9 = i2 + 1) {
                    TL_stars.TL_starsGiveawayOption W0 = W0(((Long) arrayList6.get(i9)).longValue());
                    if (!W0.missingStorePrice) {
                        if (this.g2 == 0 && W0.isDefault) {
                            this.g2 = W0.stars;
                        }
                        if (!W0.extended || this.b2) {
                            int i10 = i8 + 1;
                            int i11 = this.b2 ? i9 : i9 + 2;
                            long j = W0.stars;
                            ArrayList T0 = T0(j);
                            if (T0.isEmpty()) {
                                float f = j;
                                i2 = i9;
                                i3 = i10;
                                ArrayList T02 = T0(this.g2);
                                int i12 = this.f2;
                                if (i12 < 0 || i12 >= T02.size()) {
                                    this.f2 = 0;
                                }
                                longValue = Math.round(f / (this.f2 >= T02.size() ? 1L : ((Long) T02.get(this.f2)).longValue()));
                            } else {
                                i2 = i9;
                                i3 = i10;
                                longValue = ((Long) T0.get(Utilities.j(this.f2, T0.size() - 1, 0))).longValue();
                            }
                            arrayList.add(sn0.d(W0, i11, longValue, this.g2 == W0.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.b2 && i8 < arrayList6.size()) {
                    arrayList.add(new sn0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(sn0.d(null, 0, 1L, false, true));
                    arrayList.add(sn0.d(null, 1, 1L, false, true));
                    arrayList.add(sn0.d(null, 2, 1L, false, false));
                }
                sn0Var5.i = V0();
                arrayList.add(sn0.c(ii6.M0(2131753186, null), false));
                List X0 = X0();
                int i13 = this.f2;
                if (i13 < 0 || i13 >= X0.size()) {
                    this.f2 = 0;
                }
                if (X0.size() > 1) {
                    arrayList.add(sn0.f(ii6.M0(2131753182, null)));
                    List X02 = X0();
                    int i14 = this.f2;
                    sn0 sn0Var6 = new sn0(5, false);
                    sn0Var6.k = X02;
                    sn0Var6.i = i14;
                    arrayList.add(sn0Var6);
                    arrayList.add(sn0.c(ii6.M0(2131753181, null), false));
                }
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                this.g2 = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
            }
            arrayList.add(sn0.f(ii6.M0(2131753545, null)));
            if (!Y0()) {
                arrayList.add(sn0.b(V0(), chat, false));
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                arrayList.add(sn0.b(prepaidGiveaway.quantity, chat, false));
            } else {
                arrayList.add(sn0.b(xo0.h() * prepaidGiveaway.quantity, chat, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.Chat) {
                    arrayList.add(sn0.b(V0(), (TLRPC.Chat) tLObject, true));
                }
                if (tLObject instanceof TLRPC.InputPeer) {
                    int V02 = V0();
                    sn0 sn0Var7 = new sn0(9, false);
                    sn0Var7.d = (TLRPC.InputPeer) tLObject;
                    sn0Var7.e = null;
                    sn0Var7.g = true;
                    sn0Var7.i = V02;
                    arrayList.add(sn0Var7);
                }
            }
            if (arrayList5.size() < xo0.g()) {
                r103 = 0;
                arrayList.add(new sn0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(sn0.c(ii6.M0(2131753540, null), r103));
            arrayList.add(sn0.f(ii6.M0(2131753523, null)));
            int i16 = z68.w;
            arrayList.add(sn0.e(r103, this.a2, arrayList4, true));
            arrayList.add(sn0.e(1, this.a2, arrayList4, r103));
            arrayList.add(sn0.c(ii6.M0(V ? 2131753538 : 2131753537, null), r103));
        } else {
            String str2 = null;
            if (this.Z1 == 0) {
                if (!Y0()) {
                    String M02 = ii6.M0(2131753310, null);
                    int V03 = V0();
                    sn0 sn0Var8 = new sn0(13, false);
                    sn0Var8.c = M02;
                    sn0Var8.i = V03;
                    arrayList.add(sn0Var8);
                    int i17 = this.e2;
                    sn0 sn0Var9 = new sn0(5, false);
                    sn0Var9.k = this.P1;
                    sn0Var9.i = i17;
                    arrayList.add(sn0Var9);
                    str2 = null;
                    arrayList.add(sn0.c(ii6.M0(2131753539, null), false));
                }
                arrayList.add(sn0.f(ii6.M0(2131753545, str2)));
                if (!Y0()) {
                    arrayList.add(sn0.b(V0(), chat, false));
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    arrayList.add(sn0.b(prepaidGiveaway.quantity, chat, false));
                } else {
                    arrayList.add(sn0.b(xo0.h() * prepaidGiveaway.quantity, chat, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof TLRPC.Chat) {
                        arrayList.add(sn0.b(V0(), (TLRPC.Chat) tLObject2, true));
                    }
                    if (tLObject2 instanceof TLRPC.InputPeer) {
                        int V04 = V0();
                        sn0 sn0Var10 = new sn0(9, false);
                        sn0Var10.d = (TLRPC.InputPeer) tLObject2;
                        sn0Var10.e = null;
                        sn0Var10.g = true;
                        sn0Var10.i = V04;
                        arrayList.add(sn0Var10);
                    }
                }
                if (arrayList5.size() < xo0.g()) {
                    r10 = 0;
                    arrayList.add(new sn0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(sn0.c(ii6.M0(2131753540, null), r10));
                arrayList.add(sn0.f(ii6.M0(2131753523, null)));
                int i19 = z68.w;
                arrayList.add(sn0.e(r10, this.a2, arrayList4, true));
                arrayList.add(sn0.e(1, this.a2, arrayList4, r10));
                str2 = null;
                arrayList.add(sn0.c(ii6.M0(V ? 2131753538 : 2131753537, null), r10));
            }
            if (!Y0()) {
                arrayList.add(sn0.f(ii6.M0(2131753524, str2)));
                int i20 = this.Z1;
                int i21 = yo0.w;
                ArrayList c = xo0.c(i20 == 0 ? U0() : arrayList3.size(), this.W1);
                int i22 = 0;
                while (i22 < c.size()) {
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i22);
                    int i23 = tL_premiumGiftCodeOption.months;
                    int i24 = this.Z1;
                    int i25 = yo0.w;
                    int U0 = i24 == 0 ? U0() : arrayList3.size();
                    long j2 = tL_premiumGiftCodeOption.amount;
                    int i26 = this.c2;
                    String str3 = tL_premiumGiftCodeOption.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    sn0 sn0Var11 = new sn0(12, i23 == i26);
                    sn0Var11.i = i23;
                    sn0Var11.j = U0;
                    sn0Var11.h = j2;
                    sn0Var11.g = z5;
                    sn0Var11.c = str3;
                    sn0Var11.m = tL_premiumGiftCodeOption;
                    arrayList.add(sn0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Y0()) {
                b = 3;
                arrayList.add(sn0.c(bm.Q2(ii6.M0(2131753174, null), eyb.Rc, 0, new ap0(this, b), this.H0), true));
                i = this.Y1;
                int i28 = yo0.w;
                if (i != b || this.Z1 == 0) {
                    String M03 = ii6.M0(2131753471, null);
                    boolean z6 = this.n2;
                    int i29 = tqb.M;
                    sn0 sn0Var12 = new sn0(15, z6);
                    sn0Var12.c = M03;
                    sn0Var12.g = z6;
                    sn0Var12.l = (byte) 1;
                    arrayList.add(sn0Var12);
                    if (this.n2) {
                        z3 = false;
                        str = null;
                        arrayList.add(sn0.c(ii6.M0(this.Y1 == 3 ? 2131753224 : 2131753472, null), false));
                    } else {
                        int U02 = Y0() ? prepaidGiveaway.quantity : U0();
                        z3 = false;
                        sn0 sn0Var13 = new sn0(16, false);
                        sn0Var13.i = U02;
                        arrayList.add(sn0Var13);
                        String G = ii6.G(this.c2, "BoldMonths", new Object[0]);
                        int i30 = this.Y1;
                        String str4 = this.m2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.g2;
                            if (isEmpty) {
                                arrayList.add(sn0.c(bm.V2(ii6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(sn0.c(bm.V2(ii6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(U02), this.m2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(sn0.c(bm.V2(ii6.G(U02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(sn0.c(bm.V2(ii6.G(U02, "BoostingGiveawayAdditionPrizeCountNameHint", this.m2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(sn0.f(ii6.M0(2131753525, str)));
                    long j4 = this.d2;
                    sn0 sn0Var14 = new sn0(10, z3);
                    sn0Var14.h = j4;
                    arrayList.add(sn0Var14);
                    if (this.Y1 != 3) {
                        if (Y0()) {
                            r102 = 0;
                            arrayList.add(sn0.c(ii6.G(prepaidGiveaway.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", ii6.G((int) this.g2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(sn0.c(ii6.G(U0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", ii6.G((int) this.g2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Y0()) {
                            arrayList.add(sn0.c(ii6.G(prepaidGiveaway.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(sn0.c(ii6.G(U0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = ii6.M0(2131753355, null);
                    sn0 sn0Var15 = new sn0(15, this.o2);
                    sn0Var15.c = M04;
                    sn0Var15.g = r102;
                    sn0Var15.l = r102;
                    arrayList.add(sn0Var15);
                    if (Y0()) {
                        arrayList.add(sn0.c(ii6.M0(2131753354, null), r102));
                    } else {
                        arrayList.add(sn0.c(bm.Q2(ii6.M0(2131753354, null).concat(this.Y1 != 3 ? "\n\n".concat(ii6.M0(2131753174, null)) : ""), eyb.Rc, 0, new ap0(this, (byte) 4), this.H0), true));
                    }
                }
                tn0Var = this.X1;
                if (tn0Var == null && z2) {
                    if (z) {
                        tn0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        tn0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.Y1;
        int i282 = yo0.w;
        if (i != b) {
        }
        String M032 = ii6.M0(2131753471, null);
        boolean z62 = this.n2;
        int i292 = tqb.M;
        sn0 sn0Var122 = new sn0(15, z62);
        sn0Var122.c = M032;
        sn0Var122.g = z62;
        sn0Var122.l = (byte) 1;
        arrayList.add(sn0Var122);
        if (this.n2) {
        }
        arrayList.add(sn0.f(ii6.M0(2131753525, str)));
        long j42 = this.d2;
        sn0 sn0Var142 = new sn0(10, z3);
        sn0Var142.h = j42;
        arrayList.add(sn0Var142);
        if (this.Y1 != 3) {
        }
        String M042 = ii6.M0(2131753355, null);
        sn0 sn0Var152 = new sn0(15, this.o2);
        sn0Var152.c = M042;
        sn0Var152.g = r102;
        sn0Var152.l = r102;
        arrayList.add(sn0Var152);
        if (Y0()) {
        }
        tn0Var = this.X1;
        if (tn0Var == null) {
        }
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        eg9 eg9Var;
        if (i == sv7.A3 && (eg9Var = this.j1) != null && eg9Var.H) {
            a1(true, true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        io0 io0Var = this.k2;
        if (io0Var != null) {
            io0Var.run();
        }
        sv7.f(this.a).n(this, sv7.A3);
    }
}
