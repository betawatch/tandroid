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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ip0 extends wz0 implements zu7 {
    public final ArrayList O1;
    public final List P1;
    public final List Q1;
    public final List R1;
    public final TLRPC.Chat S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public sn0 X1;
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
    public i37 i2;
    public int j2;
    public ho0 k2;
    public final TL_stories.PrepaidGiveaway l2;
    public String m2;
    public boolean n2;
    public boolean o2;
    public final zo0 p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        byte b = 5;
        this.O1 = new ArrayList();
        this.P1 = wo0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.Q1 = wo0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.R1 = Arrays.asList(750, 10000, 50000);
        this.T1 = new ArrayList();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        int i = xo0.w;
        this.Y1 = 2;
        this.Z1 = 0;
        int i2 = f68.w;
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
        this.p2 = new zo0(this, (byte) 0);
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
            int i4 = xo0.w;
            this.Y1 = 3;
        }
        je3 je3Var = new je3();
        je3Var.n(350L);
        je3Var.o(t63.h);
        je3Var.C = false;
        je3Var.m = false;
        this.j1.setItemAnimator(je3Var);
        hf9 hf9Var = this.j1;
        int i5 = this.s0;
        hf9Var.setPadding(i5, 0, i5, bm.M(68.0f));
        this.j1.setOnScrollListener(new hp0());
        this.j1.setOnItemClickListener(new l0(this, eVar, (byte) 1));
        TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-j));
        this.S1 = M0;
        sn0 sn0Var = this.X1;
        ArrayList arrayList = this.O1;
        hf9 hf9Var2 = this.j1;
        ap0 ap0Var = new ap0(this);
        ap0 ap0Var2 = new ap0(this);
        ap0 ap0Var3 = new ap0(this);
        sn0Var.e = arrayList;
        sn0Var.w = M0;
        sn0Var.f = hf9Var2;
        sn0Var.h = ap0Var;
        sn0Var.n = ap0Var2;
        sn0Var.s = ap0Var3;
        a1(false, false);
        p8 p8Var = new p8(getContext(), this.H0);
        this.h2 = p8Var;
        p8Var.setOnClickListener(new gp0(this, prepaidGiveaway, j, eVar));
        Z0(false);
        this.b.addView(p8Var, k1f.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        wo0.l(this.a, M0, new bp0(this, b));
        dv7.f(this.a).b(this, dv7.A3);
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        sn0 sn0Var = new sn0(this.H0);
        this.X1 = sn0Var;
        return sn0Var;
    }

    @Override // wz0
    public final CharSequence E0() {
        int i = this.Z1;
        int i2 = xo0.w;
        return i == 1 ? kh6.M0(2131749453, null) : kh6.a0("BoostingStartGiveaway", null, 2131753179, new Object[0]);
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
        int i2 = xo0.w;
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
        int i2 = xo0.w;
        if (i == 2) {
            U0 = ((Integer) this.P1.get(this.e2)).intValue();
            h = wo0.h();
        } else {
            TL_stars.TL_starsGiveawayOption W0 = W0(this.g2);
            if (W0 != null) {
                return W0.yearly_boosts;
            }
            U0 = U0();
            h = wo0.h();
        }
        return h * U0;
    }

    public final TL_stars.TL_starsGiveawayOption W0(long j) {
        ArrayList s = s5b.v(this.a, false).s();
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
        int i2 = xo0.w;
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
                p8Var.a(wo0.h() * prepaidGiveaway.quantity, z);
                return;
            }
        }
        int i = this.Z1;
        int i2 = xo0.w;
        if (i == 0) {
            p8Var.a(V0(), z);
            return;
        }
        ArrayList arrayList = this.U1;
        int h = wo0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        p8Var.e = true;
        l61 l61Var = p8Var.a;
        l61Var.k();
        l61Var.setShowZero(true);
        l61Var.setEnabled(z2);
        l61Var.c(h, z);
        l61Var.i(kh6.M0(2131749453, null), z, true);
        lxb.h(nwb.h5, p8Var.c, p8Var.b);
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
        sn0 sn0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.O1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.Y1;
        int i5 = xo0.w;
        boolean z4 = i4 == 3;
        rn0 rn0Var = new rn0(0, false);
        rn0Var.g = z4;
        arrayList.add(rn0Var);
        boolean Y0 = Y0();
        ArrayList arrayList3 = this.U1;
        TL_stories.PrepaidGiveaway prepaidGiveaway = this.l2;
        if (Y0) {
            rn0 rn0Var2 = new rn0(14, false);
            rn0Var2.f = prepaidGiveaway;
            arrayList.add(rn0Var2);
        } else {
            int size = arrayList3.size();
            rn0 rn0Var3 = new rn0(2, this.Y1 == 2);
            rn0Var3.l = (byte) 2;
            rn0Var3.i = size;
            rn0Var3.f = null;
            arrayList.add(rn0Var3);
            int size2 = arrayList3.size();
            rn0 rn0Var4 = new rn0(2, this.Y1 == 3);
            rn0Var4.l = (byte) 3;
            rn0Var4.i = size2;
            rn0Var4.f = null;
            arrayList.add(rn0Var4);
        }
        arrayList.add(new rn0(4, false));
        TLRPC.Chat chat = this.S1;
        boolean V = we2.V(chat);
        int i6 = this.Y1;
        ArrayList arrayList4 = this.V1;
        ArrayList arrayList5 = this.T1;
        if (i6 == 3) {
            if (!Y0()) {
                String M0 = kh6.M0(2131753186, null);
                int V0 = V0();
                rn0 rn0Var5 = new rn0(13, false);
                rn0Var5.c = M0;
                rn0Var5.i = V0;
                arrayList.add(rn0Var5);
                ArrayList s = s5b.v(this.a, false).s();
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
                            arrayList.add(rn0.d(W0, i11, longValue, this.g2 == W0.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.b2 && i8 < arrayList6.size()) {
                    arrayList.add(new rn0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(rn0.d(null, 0, 1L, false, true));
                    arrayList.add(rn0.d(null, 1, 1L, false, true));
                    arrayList.add(rn0.d(null, 2, 1L, false, false));
                }
                rn0Var5.i = V0();
                arrayList.add(rn0.c(kh6.M0(2131753185, null), false));
                List X0 = X0();
                int i13 = this.f2;
                if (i13 < 0 || i13 >= X0.size()) {
                    this.f2 = 0;
                }
                if (X0.size() > 1) {
                    arrayList.add(rn0.f(kh6.M0(2131753181, null)));
                    List X02 = X0();
                    int i14 = this.f2;
                    rn0 rn0Var6 = new rn0(5, false);
                    rn0Var6.k = X02;
                    rn0Var6.i = i14;
                    arrayList.add(rn0Var6);
                    arrayList.add(rn0.c(kh6.M0(2131753180, null), false));
                }
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                this.g2 = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
            }
            arrayList.add(rn0.f(kh6.M0(2131753544, null)));
            if (!Y0()) {
                arrayList.add(rn0.b(V0(), chat, false));
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                arrayList.add(rn0.b(prepaidGiveaway.quantity, chat, false));
            } else {
                arrayList.add(rn0.b(wo0.h() * prepaidGiveaway.quantity, chat, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.Chat) {
                    arrayList.add(rn0.b(V0(), (TLRPC.Chat) tLObject, true));
                }
                if (tLObject instanceof TLRPC.InputPeer) {
                    int V02 = V0();
                    rn0 rn0Var7 = new rn0(9, false);
                    rn0Var7.d = (TLRPC.InputPeer) tLObject;
                    rn0Var7.e = null;
                    rn0Var7.g = true;
                    rn0Var7.i = V02;
                    arrayList.add(rn0Var7);
                }
            }
            if (arrayList5.size() < wo0.g()) {
                r103 = 0;
                arrayList.add(new rn0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(rn0.c(kh6.M0(2131753539, null), r103));
            arrayList.add(rn0.f(kh6.M0(2131753522, null)));
            int i16 = f68.w;
            arrayList.add(rn0.e(r103, this.a2, arrayList4, true));
            arrayList.add(rn0.e(1, this.a2, arrayList4, r103));
            arrayList.add(rn0.c(kh6.M0(V ? 2131753537 : 2131753536, null), r103));
        } else {
            String str2 = null;
            if (this.Z1 == 0) {
                if (!Y0()) {
                    String M02 = kh6.M0(2131753309, null);
                    int V03 = V0();
                    rn0 rn0Var8 = new rn0(13, false);
                    rn0Var8.c = M02;
                    rn0Var8.i = V03;
                    arrayList.add(rn0Var8);
                    int i17 = this.e2;
                    rn0 rn0Var9 = new rn0(5, false);
                    rn0Var9.k = this.P1;
                    rn0Var9.i = i17;
                    arrayList.add(rn0Var9);
                    str2 = null;
                    arrayList.add(rn0.c(kh6.M0(2131753538, null), false));
                }
                arrayList.add(rn0.f(kh6.M0(2131753544, str2)));
                if (!Y0()) {
                    arrayList.add(rn0.b(V0(), chat, false));
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    arrayList.add(rn0.b(prepaidGiveaway.quantity, chat, false));
                } else {
                    arrayList.add(rn0.b(wo0.h() * prepaidGiveaway.quantity, chat, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof TLRPC.Chat) {
                        arrayList.add(rn0.b(V0(), (TLRPC.Chat) tLObject2, true));
                    }
                    if (tLObject2 instanceof TLRPC.InputPeer) {
                        int V04 = V0();
                        rn0 rn0Var10 = new rn0(9, false);
                        rn0Var10.d = (TLRPC.InputPeer) tLObject2;
                        rn0Var10.e = null;
                        rn0Var10.g = true;
                        rn0Var10.i = V04;
                        arrayList.add(rn0Var10);
                    }
                }
                if (arrayList5.size() < wo0.g()) {
                    r10 = 0;
                    arrayList.add(new rn0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(rn0.c(kh6.M0(2131753539, null), r10));
                arrayList.add(rn0.f(kh6.M0(2131753522, null)));
                int i19 = f68.w;
                arrayList.add(rn0.e(r10, this.a2, arrayList4, true));
                arrayList.add(rn0.e(1, this.a2, arrayList4, r10));
                str2 = null;
                arrayList.add(rn0.c(kh6.M0(V ? 2131753537 : 2131753536, null), r10));
            }
            if (!Y0()) {
                arrayList.add(rn0.f(kh6.M0(2131753523, str2)));
                int i20 = this.Z1;
                int i21 = xo0.w;
                ArrayList c = wo0.c(i20 == 0 ? U0() : arrayList3.size(), this.W1);
                int i22 = 0;
                while (i22 < c.size()) {
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i22);
                    int i23 = tL_premiumGiftCodeOption.months;
                    int i24 = this.Z1;
                    int i25 = xo0.w;
                    int U0 = i24 == 0 ? U0() : arrayList3.size();
                    long j2 = tL_premiumGiftCodeOption.amount;
                    int i26 = this.c2;
                    String str3 = tL_premiumGiftCodeOption.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    rn0 rn0Var11 = new rn0(12, i23 == i26);
                    rn0Var11.i = i23;
                    rn0Var11.j = U0;
                    rn0Var11.h = j2;
                    rn0Var11.g = z5;
                    rn0Var11.c = str3;
                    rn0Var11.m = tL_premiumGiftCodeOption;
                    arrayList.add(rn0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Y0()) {
                b = 3;
                arrayList.add(rn0.c(bm.Q2(kh6.M0(2131753173, null), nwb.Xc, 0, new zo0(this, b), this.H0), true));
                i = this.Y1;
                int i28 = xo0.w;
                if (i != b || this.Z1 == 0) {
                    String M03 = kh6.M0(2131753470, null);
                    boolean z6 = this.n2;
                    int i29 = bpb.M;
                    rn0 rn0Var12 = new rn0(15, z6);
                    rn0Var12.c = M03;
                    rn0Var12.g = z6;
                    rn0Var12.l = (byte) 1;
                    arrayList.add(rn0Var12);
                    if (this.n2) {
                        z3 = false;
                        str = null;
                        arrayList.add(rn0.c(kh6.M0(this.Y1 == 3 ? 2131753223 : 2131753471, null), false));
                    } else {
                        int U02 = Y0() ? prepaidGiveaway.quantity : U0();
                        z3 = false;
                        rn0 rn0Var13 = new rn0(16, false);
                        rn0Var13.i = U02;
                        arrayList.add(rn0Var13);
                        String G = kh6.G(this.c2, "BoldMonths", new Object[0]);
                        int i30 = this.Y1;
                        String str4 = this.m2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.g2;
                            if (isEmpty) {
                                arrayList.add(rn0.c(bm.V2(kh6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(rn0.c(bm.V2(kh6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(U02), this.m2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(rn0.c(bm.V2(kh6.G(U02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(rn0.c(bm.V2(kh6.G(U02, "BoostingGiveawayAdditionPrizeCountNameHint", this.m2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(rn0.f(kh6.M0(2131753524, str)));
                    long j4 = this.d2;
                    rn0 rn0Var14 = new rn0(10, z3);
                    rn0Var14.h = j4;
                    arrayList.add(rn0Var14);
                    if (this.Y1 != 3) {
                        if (Y0()) {
                            r102 = 0;
                            arrayList.add(rn0.c(kh6.G(prepaidGiveaway.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", kh6.G((int) this.g2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(rn0.c(kh6.G(U0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", kh6.G((int) this.g2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Y0()) {
                            arrayList.add(rn0.c(kh6.G(prepaidGiveaway.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(rn0.c(kh6.G(U0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = kh6.M0(2131753354, null);
                    rn0 rn0Var15 = new rn0(15, this.o2);
                    rn0Var15.c = M04;
                    rn0Var15.g = r102;
                    rn0Var15.l = r102;
                    arrayList.add(rn0Var15);
                    if (Y0()) {
                        arrayList.add(rn0.c(kh6.M0(2131753353, null), r102));
                    } else {
                        arrayList.add(rn0.c(bm.Q2(kh6.M0(2131753353, null).concat(this.Y1 != 3 ? "\n\n".concat(kh6.M0(2131753173, null)) : ""), nwb.Xc, 0, new zo0(this, (byte) 4), this.H0), true));
                    }
                }
                sn0Var = this.X1;
                if (sn0Var == null && z2) {
                    if (z) {
                        sn0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        sn0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.Y1;
        int i282 = xo0.w;
        if (i != b) {
        }
        String M032 = kh6.M0(2131753470, null);
        boolean z62 = this.n2;
        int i292 = bpb.M;
        rn0 rn0Var122 = new rn0(15, z62);
        rn0Var122.c = M032;
        rn0Var122.g = z62;
        rn0Var122.l = (byte) 1;
        arrayList.add(rn0Var122);
        if (this.n2) {
        }
        arrayList.add(rn0.f(kh6.M0(2131753524, str)));
        long j42 = this.d2;
        rn0 rn0Var142 = new rn0(10, z3);
        rn0Var142.h = j42;
        arrayList.add(rn0Var142);
        if (this.Y1 != 3) {
        }
        String M042 = kh6.M0(2131753354, null);
        rn0 rn0Var152 = new rn0(15, this.o2);
        rn0Var152.c = M042;
        rn0Var152.g = r102;
        rn0Var152.l = r102;
        arrayList.add(rn0Var152);
        if (Y0()) {
        }
        sn0Var = this.X1;
        if (sn0Var == null) {
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hf9 hf9Var;
        if (i == dv7.A3 && (hf9Var = this.j1) != null && hf9Var.H) {
            a1(true, true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        ho0 ho0Var = this.k2;
        if (ho0Var != null) {
            ho0Var.run();
        }
        dv7.f(this.a).n(this, dv7.A3);
    }
}
