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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ap0 extends nz0 implements kp7 {
    public final ArrayList S1;
    public final List T1;
    public final List U1;
    public final List V1;
    public final TLRPC.Chat W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public kn0 b2;
    public int c2;
    public int d2;
    public int e2;
    public boolean f2;
    public int g2;
    public long h2;
    public int i2;
    public int j2;
    public long k2;
    public final n8 l2;
    public si2 m2;
    public int n2;
    public zn0 o2;
    public final TL_stories.PrepaidGiveaway p2;
    public String q2;
    public boolean r2;
    public boolean s2;
    public final ro0 t2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        byte b = 5;
        this.S1 = new ArrayList();
        this.T1 = oo0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.U1 = oo0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.V1 = Arrays.asList(750, 10000, 50000);
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        this.a2 = new ArrayList();
        int i = po0.w;
        this.c2 = 2;
        this.d2 = 0;
        int i2 = t08.w;
        this.e2 = 0;
        this.g2 = 12;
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
        this.h2 = calendar.getTimeInMillis();
        this.i2 = 2;
        this.j2 = 2;
        this.q2 = "";
        this.s2 = true;
        this.t2 = new ro0(this, (byte) 0);
        this.p2 = prepaidGiveaway;
        this.u1 = 0.15f;
        this.v0 = false;
        this.w0 = false;
        this.T0 = false;
        this.u0 = 0;
        X0();
        ((ViewGroup.MarginLayoutParams) this.o1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.o1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = po0.w;
            this.c2 = 3;
        }
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.n1.setItemAnimator(hd3Var);
        u99 u99Var = this.n1;
        int i5 = this.u0;
        u99Var.setPadding(i5, 0, i5, hm.L(68.0f));
        this.n1.setOnScrollListener(new zo0());
        this.n1.setOnItemClickListener(new l0(this, eVar, (byte) 1));
        TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-j));
        this.W1 = N0;
        kn0 kn0Var = this.b2;
        ArrayList arrayList = this.S1;
        u99 u99Var2 = this.n1;
        so0 so0Var = new so0(this);
        so0 so0Var2 = new so0(this);
        so0 so0Var3 = new so0(this);
        kn0Var.e = arrayList;
        kn0Var.w = N0;
        kn0Var.f = u99Var2;
        kn0Var.h = so0Var;
        kn0Var.n = so0Var2;
        kn0Var.s = so0Var3;
        g1(false, false);
        n8 n8Var = new n8(getContext(), this.J0);
        this.l2 = n8Var;
        n8Var.setOnClickListener(new yo0(this, prepaidGiveaway, j, eVar));
        f1(false);
        this.b.addView(n8Var, dve.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        oo0.l(this.a, N0, new to0(this, b));
        op7.f(this.a).b(this, op7.y3);
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        kn0 kn0Var = new kn0(this.J0);
        this.b2 = kn0Var;
        return kn0Var;
    }

    @Override // nz0
    public final CharSequence K0() {
        int i = this.d2;
        int i2 = po0.w;
        return i == 1 ? nd6.M0(2131749437, null) : nd6.a0("BoostingStartGiveaway", null, 2131753154, new Object[0]);
    }

    @Override // nz0
    public final void N0(Canvas canvas, int i) {
        this.n2 = i;
    }

    public final ArrayList Z0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption c1 = c1(j);
        if (c1 != null) {
            for (int i = 0; i < c1.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = c1.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int a1() {
        int i = this.c2;
        int i2 = po0.w;
        if (i == 2) {
            return ((Integer) this.T1.get(this.i2)).intValue();
        }
        List d1 = d1();
        int i3 = this.j2;
        if (i3 < 0 || i3 >= d1.size()) {
            this.j2 = 0;
        }
        if (this.j2 >= d1.size()) {
            return 0;
        }
        return ((Integer) d1.get(this.j2)).intValue();
    }

    public final int b1() {
        int a1;
        int h;
        int i = this.c2;
        int i2 = po0.w;
        if (i == 2) {
            a1 = ((Integer) this.T1.get(this.i2)).intValue();
            h = oo0.h();
        } else {
            TL_stars.TL_starsGiveawayOption c1 = c1(this.k2);
            if (c1 != null) {
                return c1.yearly_boosts;
            }
            a1 = a1();
            h = oo0.h();
        }
        return h * a1;
    }

    public final TL_stars.TL_starsGiveawayOption c1(long j) {
        ArrayList s = e0b.v(this.a, false).s();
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

    public final List d1() {
        int i = this.c2;
        int i2 = po0.w;
        if (i == 2) {
            return this.T1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption c1 = c1(this.k2);
        if (c1 != null) {
            for (int i3 = 0; i3 < c1.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = c1.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                }
            }
        }
        return arrayList;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        u99 u99Var;
        if (i == op7.y3 && (u99Var = this.n1) != null && u99Var.H) {
            g1(true, true);
        }
    }

    @Override // my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        zn0 zn0Var = this.o2;
        if (zn0Var != null) {
            zn0Var.run();
        }
        op7.f(this.a).n(this, op7.y3);
    }

    public final boolean e1() {
        return this.p2 != null;
    }

    public final void f1(boolean z) {
        boolean e1 = e1();
        n8 n8Var = this.l2;
        if (e1) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.p2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                n8Var.a(prepaidGiveaway.quantity, z);
                return;
            } else {
                n8Var.a(oo0.h() * prepaidGiveaway.quantity, z);
                return;
            }
        }
        int i = this.d2;
        int i2 = po0.w;
        if (i == 0) {
            n8Var.a(b1(), z);
            return;
        }
        ArrayList arrayList = this.Y1;
        int h = oo0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        n8Var.e = true;
        c61 c61Var = n8Var.a;
        c61Var.k();
        c61Var.setShowZero(true);
        c61Var.setEnabled(z2);
        c61Var.c(h, z);
        c61Var.i(nd6.M0(2131749437, null), z, true);
        asb.h(brb.h5, n8Var.c, n8Var.b);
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
    public final void g1(boolean z, boolean z2) {
        byte b;
        ?? r10;
        int i;
        boolean z3;
        String str;
        ?? r102;
        kn0 kn0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.S1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.c2;
        int i5 = po0.w;
        boolean z4 = i4 == 3;
        jn0 jn0Var = new jn0(0, false);
        jn0Var.g = z4;
        arrayList.add(jn0Var);
        boolean e1 = e1();
        ArrayList arrayList3 = this.Y1;
        TL_stories.PrepaidGiveaway prepaidGiveaway = this.p2;
        if (e1) {
            jn0 jn0Var2 = new jn0(14, false);
            jn0Var2.f = prepaidGiveaway;
            arrayList.add(jn0Var2);
        } else {
            int size = arrayList3.size();
            jn0 jn0Var3 = new jn0(2, this.c2 == 2);
            jn0Var3.l = (byte) 2;
            jn0Var3.i = size;
            jn0Var3.f = null;
            arrayList.add(jn0Var3);
            int size2 = arrayList3.size();
            jn0 jn0Var4 = new jn0(2, this.c2 == 3);
            jn0Var4.l = (byte) 3;
            jn0Var4.i = size2;
            jn0Var4.f = null;
            arrayList.add(jn0Var4);
        }
        arrayList.add(new jn0(4, false));
        TLRPC.Chat chat = this.W1;
        boolean V = de2.V(chat);
        int i6 = this.c2;
        ArrayList arrayList4 = this.Z1;
        ArrayList arrayList5 = this.X1;
        if (i6 == 3) {
            if (!e1()) {
                String M0 = nd6.M0(2131753161, null);
                int b1 = b1();
                jn0 jn0Var5 = new jn0(13, false);
                jn0Var5.c = M0;
                jn0Var5.i = b1;
                arrayList.add(jn0Var5);
                ArrayList s = e0b.v(this.a, false).s();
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
                    TL_stars.TL_starsGiveawayOption c1 = c1(((Long) arrayList6.get(i9)).longValue());
                    if (!c1.missingStorePrice) {
                        if (this.k2 == 0 && c1.isDefault) {
                            this.k2 = c1.stars;
                        }
                        if (!c1.extended || this.f2) {
                            int i10 = i8 + 1;
                            int i11 = this.f2 ? i9 : i9 + 2;
                            long j = c1.stars;
                            ArrayList Z0 = Z0(j);
                            if (Z0.isEmpty()) {
                                float f = j;
                                i2 = i9;
                                i3 = i10;
                                ArrayList Z02 = Z0(this.k2);
                                int i12 = this.j2;
                                if (i12 < 0 || i12 >= Z02.size()) {
                                    this.j2 = 0;
                                }
                                longValue = Math.round(f / (this.j2 >= Z02.size() ? 1L : ((Long) Z02.get(this.j2)).longValue()));
                            } else {
                                i2 = i9;
                                i3 = i10;
                                longValue = ((Long) Z0.get(Utilities.j(this.j2, Z0.size() - 1, 0))).longValue();
                            }
                            arrayList.add(jn0.d(c1, i11, longValue, this.k2 == c1.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.f2 && i8 < arrayList6.size()) {
                    arrayList.add(new jn0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(jn0.d(null, 0, 1L, false, true));
                    arrayList.add(jn0.d(null, 1, 1L, false, true));
                    arrayList.add(jn0.d(null, 2, 1L, false, false));
                }
                jn0Var5.i = b1();
                arrayList.add(jn0.c(nd6.M0(2131753160, null), false));
                List d1 = d1();
                int i13 = this.j2;
                if (i13 < 0 || i13 >= d1.size()) {
                    this.j2 = 0;
                }
                if (d1.size() > 1) {
                    arrayList.add(jn0.f(nd6.M0(2131753156, null)));
                    List d12 = d1();
                    int i14 = this.j2;
                    jn0 jn0Var6 = new jn0(5, false);
                    jn0Var6.k = d12;
                    jn0Var6.i = i14;
                    arrayList.add(jn0Var6);
                    arrayList.add(jn0.c(nd6.M0(2131753155, null), false));
                }
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                this.k2 = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
            }
            arrayList.add(jn0.f(nd6.M0(2131753519, null)));
            if (!e1()) {
                arrayList.add(jn0.b(b1(), chat, false));
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                arrayList.add(jn0.b(prepaidGiveaway.quantity, chat, false));
            } else {
                arrayList.add(jn0.b(oo0.h() * prepaidGiveaway.quantity, chat, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.Chat) {
                    arrayList.add(jn0.b(b1(), (TLRPC.Chat) tLObject, true));
                }
                if (tLObject instanceof TLRPC.InputPeer) {
                    int b12 = b1();
                    jn0 jn0Var7 = new jn0(9, false);
                    jn0Var7.d = (TLRPC.InputPeer) tLObject;
                    jn0Var7.e = null;
                    jn0Var7.g = true;
                    jn0Var7.i = b12;
                    arrayList.add(jn0Var7);
                }
            }
            if (arrayList5.size() < oo0.g()) {
                r103 = 0;
                arrayList.add(new jn0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(jn0.c(nd6.M0(2131753514, null), r103));
            arrayList.add(jn0.f(nd6.M0(2131753497, null)));
            int i16 = t08.w;
            arrayList.add(jn0.e(r103, this.e2, arrayList4, true));
            arrayList.add(jn0.e(1, this.e2, arrayList4, r103));
            arrayList.add(jn0.c(nd6.M0(V ? 2131753512 : 2131753511, null), r103));
        } else {
            String str2 = null;
            if (this.d2 == 0) {
                if (!e1()) {
                    String M02 = nd6.M0(2131753284, null);
                    int b13 = b1();
                    jn0 jn0Var8 = new jn0(13, false);
                    jn0Var8.c = M02;
                    jn0Var8.i = b13;
                    arrayList.add(jn0Var8);
                    int i17 = this.i2;
                    jn0 jn0Var9 = new jn0(5, false);
                    jn0Var9.k = this.T1;
                    jn0Var9.i = i17;
                    arrayList.add(jn0Var9);
                    str2 = null;
                    arrayList.add(jn0.c(nd6.M0(2131753513, null), false));
                }
                arrayList.add(jn0.f(nd6.M0(2131753519, str2)));
                if (!e1()) {
                    arrayList.add(jn0.b(b1(), chat, false));
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    arrayList.add(jn0.b(prepaidGiveaway.quantity, chat, false));
                } else {
                    arrayList.add(jn0.b(oo0.h() * prepaidGiveaway.quantity, chat, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof TLRPC.Chat) {
                        arrayList.add(jn0.b(b1(), (TLRPC.Chat) tLObject2, true));
                    }
                    if (tLObject2 instanceof TLRPC.InputPeer) {
                        int b14 = b1();
                        jn0 jn0Var10 = new jn0(9, false);
                        jn0Var10.d = (TLRPC.InputPeer) tLObject2;
                        jn0Var10.e = null;
                        jn0Var10.g = true;
                        jn0Var10.i = b14;
                        arrayList.add(jn0Var10);
                    }
                }
                if (arrayList5.size() < oo0.g()) {
                    r10 = 0;
                    arrayList.add(new jn0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(jn0.c(nd6.M0(2131753514, null), r10));
                arrayList.add(jn0.f(nd6.M0(2131753497, null)));
                int i19 = t08.w;
                arrayList.add(jn0.e(r10, this.e2, arrayList4, true));
                arrayList.add(jn0.e(1, this.e2, arrayList4, r10));
                str2 = null;
                arrayList.add(jn0.c(nd6.M0(V ? 2131753512 : 2131753511, null), r10));
            }
            if (!e1()) {
                arrayList.add(jn0.f(nd6.M0(2131753498, str2)));
                int i20 = this.d2;
                int i21 = po0.w;
                ArrayList c = oo0.c(i20 == 0 ? a1() : arrayList3.size(), this.a2);
                int i22 = 0;
                while (i22 < c.size()) {
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i22);
                    int i23 = tL_premiumGiftCodeOption.months;
                    int i24 = this.d2;
                    int i25 = po0.w;
                    int a1 = i24 == 0 ? a1() : arrayList3.size();
                    long j2 = tL_premiumGiftCodeOption.amount;
                    int i26 = this.g2;
                    String str3 = tL_premiumGiftCodeOption.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    jn0 jn0Var11 = new jn0(12, i23 == i26);
                    jn0Var11.i = i23;
                    jn0Var11.j = a1;
                    jn0Var11.h = j2;
                    jn0Var11.g = z5;
                    jn0Var11.c = str3;
                    jn0Var11.m = tL_premiumGiftCodeOption;
                    arrayList.add(jn0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!e1()) {
                b = 3;
                arrayList.add(jn0.c(hm.N2(nd6.M0(2131753148, null), brb.Xc, 0, new ro0(this, b), this.J0), true));
                i = this.c2;
                int i28 = po0.w;
                if (i != b || this.d2 == 0) {
                    String M03 = nd6.M0(2131753445, null);
                    boolean z6 = this.r2;
                    int i29 = ojb.M;
                    jn0 jn0Var12 = new jn0(15, z6);
                    jn0Var12.c = M03;
                    jn0Var12.g = z6;
                    jn0Var12.l = (byte) 1;
                    arrayList.add(jn0Var12);
                    if (this.r2) {
                        z3 = false;
                        str = null;
                        arrayList.add(jn0.c(nd6.M0(this.c2 == 3 ? 2131753198 : 2131753446, null), false));
                    } else {
                        int a12 = e1() ? prepaidGiveaway.quantity : a1();
                        z3 = false;
                        jn0 jn0Var13 = new jn0(16, false);
                        jn0Var13.i = a12;
                        arrayList.add(jn0Var13);
                        String G = nd6.G(this.g2, "BoldMonths", new Object[0]);
                        int i30 = this.c2;
                        String str4 = this.q2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.k2;
                            if (isEmpty) {
                                arrayList.add(jn0.c(hm.S2(nd6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(jn0.c(hm.S2(nd6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(a12), this.q2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(jn0.c(hm.S2(nd6.G(a12, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(jn0.c(hm.S2(nd6.G(a12, "BoostingGiveawayAdditionPrizeCountNameHint", this.q2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(jn0.f(nd6.M0(2131753499, str)));
                    long j4 = this.h2;
                    jn0 jn0Var14 = new jn0(10, z3);
                    jn0Var14.h = j4;
                    arrayList.add(jn0Var14);
                    if (this.c2 != 3) {
                        if (e1()) {
                            r102 = 0;
                            arrayList.add(jn0.c(nd6.G(prepaidGiveaway.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", nd6.G((int) this.k2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(jn0.c(nd6.G(a1(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", nd6.G((int) this.k2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (e1()) {
                            arrayList.add(jn0.c(nd6.G(prepaidGiveaway.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(jn0.c(nd6.G(a1(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = nd6.M0(2131753329, null);
                    jn0 jn0Var15 = new jn0(15, this.s2);
                    jn0Var15.c = M04;
                    jn0Var15.g = r102;
                    jn0Var15.l = r102;
                    arrayList.add(jn0Var15);
                    if (e1()) {
                        arrayList.add(jn0.c(nd6.M0(2131753328, null), r102));
                    } else {
                        arrayList.add(jn0.c(hm.N2(nd6.M0(2131753328, null).concat(this.c2 != 3 ? "\n\n".concat(nd6.M0(2131753148, null)) : ""), brb.Xc, 0, new ro0(this, (byte) 4), this.J0), true));
                    }
                }
                kn0Var = this.b2;
                if (kn0Var == null && z2) {
                    if (z) {
                        kn0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        kn0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.c2;
        int i282 = po0.w;
        if (i != b) {
        }
        String M032 = nd6.M0(2131753445, null);
        boolean z62 = this.r2;
        int i292 = ojb.M;
        jn0 jn0Var122 = new jn0(15, z62);
        jn0Var122.c = M032;
        jn0Var122.g = z62;
        jn0Var122.l = (byte) 1;
        arrayList.add(jn0Var122);
        if (this.r2) {
        }
        arrayList.add(jn0.f(nd6.M0(2131753499, str)));
        long j42 = this.h2;
        jn0 jn0Var142 = new jn0(10, z3);
        jn0Var142.h = j42;
        arrayList.add(jn0Var142);
        if (this.c2 != 3) {
        }
        String M042 = nd6.M0(2131753329, null);
        jn0 jn0Var152 = new jn0(15, this.s2);
        jn0Var152.c = M042;
        jn0Var152.g = r102;
        jn0Var152.l = r102;
        arrayList.add(jn0Var152);
        if (e1()) {
        }
        kn0Var = this.b2;
        if (kn0Var == null) {
        }
    }
}
