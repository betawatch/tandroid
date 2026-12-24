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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hp0 extends sz0 implements tw7 {
    public final ArrayList O1;
    public final List P1;
    public final List Q1;
    public final List R1;
    public final TLRPC.Chat S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public rn0 X1;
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
    public a57 i2;
    public int j2;
    public go0 k2;
    public final TL_stories.PrepaidGiveaway l2;
    public String m2;
    public boolean n2;
    public boolean o2;
    public final yo0 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        byte b = 5;
        this.O1 = new ArrayList();
        this.P1 = vo0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.Q1 = vo0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.R1 = Arrays.asList(750, 10000, 50000);
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        int i = wo0.w;
        this.Y1 = 2;
        this.Z1 = 0;
        int i2 = s88.w;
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
        this.p2 = new yo0(this, (byte) 0);
        this.l2 = prepaidGiveaway;
        this.q1 = 0.15f;
        this.t0 = false;
        this.u0 = false;
        this.R0 = false;
        this.s0 = 0;
        S0();
        ((ViewGroup.MarginLayoutParams) this.k1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.k1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = wo0.w;
            this.Y1 = 3;
        }
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.j1.setItemAnimator(qe3Var);
        bi9 bi9Var = this.j1;
        int i5 = this.s0;
        bi9Var.setPadding(i5, 0, i5, bm.M(68.0f));
        this.j1.setOnScrollListener(new gp0());
        this.j1.setOnItemClickListener(new l0(this, eVar, (byte) 1));
        TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-j));
        this.S1 = M0;
        rn0 rn0Var = this.X1;
        ArrayList arrayList = this.O1;
        bi9 bi9Var2 = this.j1;
        zo0 zo0Var = new zo0(this);
        zo0 zo0Var2 = new zo0(this);
        zo0 zo0Var3 = new zo0(this);
        rn0Var.e = arrayList;
        rn0Var.w = M0;
        rn0Var.f = bi9Var2;
        rn0Var.h = zo0Var;
        rn0Var.n = zo0Var2;
        rn0Var.s = zo0Var3;
        b1(false, false);
        p8 p8Var = new p8(getContext(), this.H0);
        this.h2 = p8Var;
        p8Var.setOnClickListener(new fp0(this, prepaidGiveaway, j, eVar));
        a1(false);
        this.b.addView(p8Var, n6f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        vo0.l(this.a, M0, new ap0(this, b));
        xw7.f(this.a).b(this, xw7.D3);
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        rn0 rn0Var = new rn0(this.H0);
        this.X1 = rn0Var;
        return rn0Var;
    }

    @Override // sz0
    public final CharSequence F0() {
        int i = this.Z1;
        int i2 = wo0.w;
        return i == 1 ? wi6.M0(2131749399, null) : wi6.a0("BoostingStartGiveaway", null, 2131753180, new Object[0]);
    }

    @Override // sz0
    public final void I0(Canvas canvas, int i) {
        this.j2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.Y1;
        int i2 = wo0.w;
        if (i == 2) {
            return ((Integer) this.P1.get(this.e2)).intValue();
        }
        List Y0 = Y0();
        int i3 = this.f2;
        if (i3 < 0 || i3 >= Y0.size()) {
            this.f2 = 0;
        }
        if (this.f2 >= Y0.size()) {
            return 0;
        }
        return ((Integer) Y0.get(this.f2)).intValue();
    }

    public final int W0() {
        int V0;
        int h;
        int i = this.Y1;
        int i2 = wo0.w;
        if (i == 2) {
            V0 = ((Integer) this.P1.get(this.e2)).intValue();
            h = vo0.h();
        } else {
            TL_stars.TL_starsGiveawayOption X0 = X0(this.g2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = vo0.h();
        }
        return h * V0;
    }

    public final TL_stars.TL_starsGiveawayOption X0(long j) {
        ArrayList s = a9b.v(this.a, false).s();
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

    public final List Y0() {
        int i = this.Y1;
        int i2 = wo0.w;
        if (i == 2) {
            return this.P1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(this.g2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Z0() {
        return this.l2 != null;
    }

    public final void a1(boolean z) {
        boolean Z0 = Z0();
        p8 p8Var = this.h2;
        if (Z0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.l2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            } else {
                p8Var.a(vo0.h() * prepaidGiveaway.quantity, z);
                return;
            }
        }
        int i = this.Z1;
        int i2 = wo0.w;
        if (i == 0) {
            p8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.U1;
        int h = vo0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        p8Var.e = true;
        l61 l61Var = p8Var.a;
        l61Var.k();
        l61Var.setShowZero(true);
        l61Var.setEnabled(z2);
        l61Var.c(h, z);
        l61Var.i(wi6.M0(2131749399, null), z, true);
        r1c.h(p0c.b5, p8Var.c, p8Var.b);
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
        rn0 rn0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.O1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.Y1;
        int i5 = wo0.w;
        boolean z4 = i4 == 3;
        qn0 qn0Var = new qn0(0, false);
        qn0Var.g = z4;
        arrayList.add(qn0Var);
        boolean Z0 = Z0();
        ArrayList arrayList3 = this.U1;
        TL_stories.PrepaidGiveaway prepaidGiveaway = this.l2;
        if (Z0) {
            qn0 qn0Var2 = new qn0(14, false);
            qn0Var2.f = prepaidGiveaway;
            arrayList.add(qn0Var2);
        } else {
            int size = arrayList3.size();
            qn0 qn0Var3 = new qn0(2, this.Y1 == 2);
            qn0Var3.l = (byte) 2;
            qn0Var3.i = size;
            qn0Var3.f = null;
            arrayList.add(qn0Var3);
            int size2 = arrayList3.size();
            qn0 qn0Var4 = new qn0(2, this.Y1 == 3);
            qn0Var4.l = (byte) 3;
            qn0Var4.i = size2;
            qn0Var4.f = null;
            arrayList.add(qn0Var4);
        }
        arrayList.add(new qn0(4, false));
        TLRPC.Chat chat = this.S1;
        boolean V = bf2.V(chat);
        int i6 = this.Y1;
        ArrayList arrayList4 = this.V1;
        ArrayList arrayList5 = this.T1;
        if (i6 == 3) {
            if (!Z0()) {
                String M0 = wi6.M0(2131753187, null);
                int W0 = W0();
                qn0 qn0Var5 = new qn0(13, false);
                qn0Var5.c = M0;
                qn0Var5.i = W0;
                arrayList.add(qn0Var5);
                ArrayList s = a9b.v(this.a, false).s();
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
                    TL_stars.TL_starsGiveawayOption X0 = X0(((Long) arrayList6.get(i9)).longValue());
                    if (!X0.missingStorePrice) {
                        if (this.g2 == 0 && X0.isDefault) {
                            this.g2 = X0.stars;
                        }
                        if (!X0.extended || this.b2) {
                            int i10 = i8 + 1;
                            int i11 = this.b2 ? i9 : i9 + 2;
                            long j = X0.stars;
                            ArrayList U0 = U0(j);
                            if (U0.isEmpty()) {
                                float f = j;
                                i2 = i9;
                                i3 = i10;
                                ArrayList U02 = U0(this.g2);
                                int i12 = this.f2;
                                if (i12 < 0 || i12 >= U02.size()) {
                                    this.f2 = 0;
                                }
                                longValue = Math.round(f / (this.f2 >= U02.size() ? 1L : ((Long) U02.get(this.f2)).longValue()));
                            } else {
                                i2 = i9;
                                i3 = i10;
                                longValue = ((Long) U0.get(Utilities.j(this.f2, U0.size() - 1, 0))).longValue();
                            }
                            arrayList.add(qn0.d(X0, i11, longValue, this.g2 == X0.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.b2 && i8 < arrayList6.size()) {
                    arrayList.add(new qn0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(qn0.d(null, 0, 1L, false, true));
                    arrayList.add(qn0.d(null, 1, 1L, false, true));
                    arrayList.add(qn0.d(null, 2, 1L, false, false));
                }
                qn0Var5.i = W0();
                arrayList.add(qn0.c(wi6.M0(2131753186, null), false));
                List Y0 = Y0();
                int i13 = this.f2;
                if (i13 < 0 || i13 >= Y0.size()) {
                    this.f2 = 0;
                }
                if (Y0.size() > 1) {
                    arrayList.add(qn0.f(wi6.M0(2131753182, null)));
                    List Y02 = Y0();
                    int i14 = this.f2;
                    qn0 qn0Var6 = new qn0(5, false);
                    qn0Var6.k = Y02;
                    qn0Var6.i = i14;
                    arrayList.add(qn0Var6);
                    arrayList.add(qn0.c(wi6.M0(2131753181, null), false));
                }
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                this.g2 = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
            }
            arrayList.add(qn0.f(wi6.M0(2131753545, null)));
            if (!Z0()) {
                arrayList.add(qn0.b(W0(), chat, false));
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                arrayList.add(qn0.b(prepaidGiveaway.quantity, chat, false));
            } else {
                arrayList.add(qn0.b(vo0.h() * prepaidGiveaway.quantity, chat, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.Chat) {
                    arrayList.add(qn0.b(W0(), (TLRPC.Chat) tLObject, true));
                }
                if (tLObject instanceof TLRPC.InputPeer) {
                    int W02 = W0();
                    qn0 qn0Var7 = new qn0(9, false);
                    qn0Var7.d = (TLRPC.InputPeer) tLObject;
                    qn0Var7.e = null;
                    qn0Var7.g = true;
                    qn0Var7.i = W02;
                    arrayList.add(qn0Var7);
                }
            }
            if (arrayList5.size() < vo0.g()) {
                r103 = 0;
                arrayList.add(new qn0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(qn0.c(wi6.M0(2131753540, null), r103));
            arrayList.add(qn0.f(wi6.M0(2131753523, null)));
            int i16 = s88.w;
            arrayList.add(qn0.e(r103, this.a2, arrayList4, true));
            arrayList.add(qn0.e(1, this.a2, arrayList4, r103));
            arrayList.add(qn0.c(wi6.M0(V ? 2131753538 : 2131753537, null), r103));
        } else {
            String str2 = null;
            if (this.Z1 == 0) {
                if (!Z0()) {
                    String M02 = wi6.M0(2131753310, null);
                    int W03 = W0();
                    qn0 qn0Var8 = new qn0(13, false);
                    qn0Var8.c = M02;
                    qn0Var8.i = W03;
                    arrayList.add(qn0Var8);
                    int i17 = this.e2;
                    qn0 qn0Var9 = new qn0(5, false);
                    qn0Var9.k = this.P1;
                    qn0Var9.i = i17;
                    arrayList.add(qn0Var9);
                    str2 = null;
                    arrayList.add(qn0.c(wi6.M0(2131753539, null), false));
                }
                arrayList.add(qn0.f(wi6.M0(2131753545, str2)));
                if (!Z0()) {
                    arrayList.add(qn0.b(W0(), chat, false));
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    arrayList.add(qn0.b(prepaidGiveaway.quantity, chat, false));
                } else {
                    arrayList.add(qn0.b(vo0.h() * prepaidGiveaway.quantity, chat, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof TLRPC.Chat) {
                        arrayList.add(qn0.b(W0(), (TLRPC.Chat) tLObject2, true));
                    }
                    if (tLObject2 instanceof TLRPC.InputPeer) {
                        int W04 = W0();
                        qn0 qn0Var10 = new qn0(9, false);
                        qn0Var10.d = (TLRPC.InputPeer) tLObject2;
                        qn0Var10.e = null;
                        qn0Var10.g = true;
                        qn0Var10.i = W04;
                        arrayList.add(qn0Var10);
                    }
                }
                if (arrayList5.size() < vo0.g()) {
                    r10 = 0;
                    arrayList.add(new qn0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(qn0.c(wi6.M0(2131753540, null), r10));
                arrayList.add(qn0.f(wi6.M0(2131753523, null)));
                int i19 = s88.w;
                arrayList.add(qn0.e(r10, this.a2, arrayList4, true));
                arrayList.add(qn0.e(1, this.a2, arrayList4, r10));
                str2 = null;
                arrayList.add(qn0.c(wi6.M0(V ? 2131753538 : 2131753537, null), r10));
            }
            if (!Z0()) {
                arrayList.add(qn0.f(wi6.M0(2131753524, str2)));
                int i20 = this.Z1;
                int i21 = wo0.w;
                ArrayList c = vo0.c(i20 == 0 ? V0() : arrayList3.size(), this.W1);
                int i22 = 0;
                while (i22 < c.size()) {
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i22);
                    int i23 = tL_premiumGiftCodeOption.months;
                    int i24 = this.Z1;
                    int i25 = wo0.w;
                    int V0 = i24 == 0 ? V0() : arrayList3.size();
                    long j2 = tL_premiumGiftCodeOption.amount;
                    int i26 = this.c2;
                    String str3 = tL_premiumGiftCodeOption.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    qn0 qn0Var11 = new qn0(12, i23 == i26);
                    qn0Var11.i = i23;
                    qn0Var11.j = V0;
                    qn0Var11.h = j2;
                    qn0Var11.g = z5;
                    qn0Var11.c = str3;
                    qn0Var11.m = tL_premiumGiftCodeOption;
                    arrayList.add(qn0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Z0()) {
                b = 3;
                arrayList.add(qn0.c(bm.R2(wi6.M0(2131753174, null), p0c.Rc, 0, new yo0(this, b), this.H0), true));
                i = this.Y1;
                int i28 = wo0.w;
                if (i != b || this.Z1 == 0) {
                    String M03 = wi6.M0(2131753471, null);
                    boolean z6 = this.n2;
                    int i29 = btb.M;
                    qn0 qn0Var12 = new qn0(15, z6);
                    qn0Var12.c = M03;
                    qn0Var12.g = z6;
                    qn0Var12.l = (byte) 1;
                    arrayList.add(qn0Var12);
                    if (this.n2) {
                        z3 = false;
                        str = null;
                        arrayList.add(qn0.c(wi6.M0(this.Y1 == 3 ? 2131753224 : 2131753472, null), false));
                    } else {
                        int V02 = Z0() ? prepaidGiveaway.quantity : V0();
                        z3 = false;
                        qn0 qn0Var13 = new qn0(16, false);
                        qn0Var13.i = V02;
                        arrayList.add(qn0Var13);
                        String G = wi6.G(this.c2, "BoldMonths", new Object[0]);
                        int i30 = this.Y1;
                        String str4 = this.m2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.g2;
                            if (isEmpty) {
                                arrayList.add(qn0.c(bm.W2(wi6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(qn0.c(bm.W2(wi6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(V02), this.m2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(qn0.c(bm.W2(wi6.G(V02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(qn0.c(bm.W2(wi6.G(V02, "BoostingGiveawayAdditionPrizeCountNameHint", this.m2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(qn0.f(wi6.M0(2131753525, str)));
                    long j4 = this.d2;
                    qn0 qn0Var14 = new qn0(10, z3);
                    qn0Var14.h = j4;
                    arrayList.add(qn0Var14);
                    if (this.Y1 != 3) {
                        if (Z0()) {
                            r102 = 0;
                            arrayList.add(qn0.c(wi6.G(prepaidGiveaway.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", wi6.G((int) this.g2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(qn0.c(wi6.G(V0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", wi6.G((int) this.g2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Z0()) {
                            arrayList.add(qn0.c(wi6.G(prepaidGiveaway.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(qn0.c(wi6.G(V0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = wi6.M0(2131753355, null);
                    qn0 qn0Var15 = new qn0(15, this.o2);
                    qn0Var15.c = M04;
                    qn0Var15.g = r102;
                    qn0Var15.l = r102;
                    arrayList.add(qn0Var15);
                    if (Z0()) {
                        arrayList.add(qn0.c(wi6.M0(2131753354, null), r102));
                    } else {
                        arrayList.add(qn0.c(bm.R2(wi6.M0(2131753354, null).concat(this.Y1 != 3 ? "\n\n".concat(wi6.M0(2131753174, null)) : ""), p0c.Rc, 0, new yo0(this, (byte) 4), this.H0), true));
                    }
                }
                rn0Var = this.X1;
                if (rn0Var == null && z2) {
                    if (z) {
                        rn0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        rn0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.Y1;
        int i282 = wo0.w;
        if (i != b) {
        }
        String M032 = wi6.M0(2131753471, null);
        boolean z62 = this.n2;
        int i292 = btb.M;
        qn0 qn0Var122 = new qn0(15, z62);
        qn0Var122.c = M032;
        qn0Var122.g = z62;
        qn0Var122.l = (byte) 1;
        arrayList.add(qn0Var122);
        if (this.n2) {
        }
        arrayList.add(qn0.f(wi6.M0(2131753525, str)));
        long j42 = this.d2;
        qn0 qn0Var142 = new qn0(10, z3);
        qn0Var142.h = j42;
        arrayList.add(qn0Var142);
        if (this.Y1 != 3) {
        }
        String M042 = wi6.M0(2131753355, null);
        qn0 qn0Var152 = new qn0(15, this.o2);
        qn0Var152.c = M042;
        qn0Var152.g = r102;
        qn0Var152.l = r102;
        arrayList.add(qn0Var152);
        if (Z0()) {
        }
        rn0Var = this.X1;
        if (rn0Var == null) {
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bi9 bi9Var;
        if (i == xw7.D3 && (bi9Var = this.j1) != null && bi9Var.H) {
            b1(true, true);
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        go0 go0Var = this.k2;
        if (go0Var != null) {
            go0Var.run();
        }
        xw7.f(this.a).n(this, xw7.D3);
    }
}
