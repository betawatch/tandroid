// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i10 extends e11 implements f55 {
    public final long R1;
    public final zae S1;
    public final ah0 T1;
    public final xb U1;
    public final q23 V1;
    public final c10 W1;
    public final qfa X1;
    public final qfa Y1;
    public final qfa Z1;
    public final mr5 a2;
    public final ip b2;
    public final g10 c2;
    public final g10[] d2;
    public final FrameLayout e2;
    public c55 f2;
    public final h10 g2;
    public Runnable h2;
    public long i2;
    public long j2;
    public boolean k2;
    public final gr2[] l2;
    public ao m2;
    public final bp0 n2;
    public final bp0 o2;
    public final gr2[] p2;
    public boolean q2;
    public kce r2;
    public boolean s2;
    public boolean t2;

    public i10(Context context, bqd bqdVar, h10 h10Var, c55 c55Var) {
        super(context, null, false, false, 2, bqdVar);
        ArrayList<g0c> arrayList;
        this.d2 = new g10[3];
        this.k2 = true;
        this.l2 = new gr2[1];
        w00 w00Var = new w00(this);
        c93 c93Var = c93.h;
        this.n2 = new bp0(0, w00Var, c93Var, 380L, false);
        this.o2 = new bp0(0, new w00(this), c93Var, 380L, false);
        this.p2 = new gr2[1];
        this.f2 = c55Var;
        this.g2 = h10Var;
        long j = c55Var.b;
        this.R1 = j;
        this.K1 = true;
        this.t1 = 0.2f;
        c55 l = g55.c(this.a).l(j, this);
        this.V1 = new q23(new w00(this));
        this.E1 = false;
        this.D1 = an.M(12.0f);
        D();
        t10.U0(this.n1, context, bqdVar, l.d);
        TLRPC.User b2 = wp7.w1(this.a).b2(Long.valueOf(aee.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = zae.j(-1, linearLayout);
        c10 c10Var = new c10(this, context, bqdVar);
        this.W1 = c10Var;
        c10Var.S = true;
        this.f2.e();
        c55 c55Var2 = this.f2;
        long j2 = c55Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = c55Var2.f;
        long j3 = (tL_starGiftAuctionState == null || (arrayList = tL_starGiftAuctionState.bid_levels) == null || arrayList.isEmpty()) ? 0L : c55Var2.f.bid_levels.get(0).amount;
        int i = j3 > 100000 ? ((((int) j3) * 3) / 2000) * 1000 : j3 > 30000 ? 100000 : 50000;
        int i2 = 15;
        int[] iArr = {50, 100, 500, 1000, 2000, 5000, 7500, 10000, 25000, 50000, 100000, 500000, 1000000, 5000000, 10000000};
        ArrayList arrayList2 = new ArrayList();
        int i3 = 0;
        boolean z = false;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            int i4 = iArr[i3];
            if (i4 >= 50) {
                z = i4 == 50 ? false : z;
                if (i4 > i) {
                    arrayList2.add(Integer.valueOf(i));
                    break;
                } else {
                    arrayList2.add(Integer.valueOf(i4));
                    if (iArr[i3] == i) {
                        break;
                    }
                }
            } else {
                z = true;
            }
            i3++;
            i2 = 15;
        }
        if (z) {
            arrayList2.add(0, 50);
        }
        byte b = 2;
        if (arrayList2.size() < 2) {
            arrayList2.clear();
            arrayList2.add(1);
            arrayList2.add(10000);
        }
        int[] iArr2 = new int[arrayList2.size()];
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            iArr2[i5] = ((Integer) arrayList2.get(i5)).intValue();
        }
        c10 c10Var2 = this.W1;
        c10Var2.i0 = iArr2;
        linearLayout.addView(c10Var2, hyg.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        qfa qfaVar = new qfa(context, bqdVar, (byte) 2);
        this.X1 = qfaVar;
        int M = an.M(12.0f);
        int i6 = fqd.U6;
        int u0 = fqd.u0(i6, this.K0);
        int l2 = fr2.l(fqd.u0(fqd.c6, this.K0), fqd.u0(i6, this.K0));
        f3a h0 = fqd.h0(M, M, M, M, u0, l2, l2);
        drd M2 = hrd.M(i6);
        qfaVar.setBackground(h0);
        hrd.j(qfaVar, h0, M2, null, bqdVar);
        qfaVar.setOnClickListener(new x00(this, b));
        ((TextView) qfaVar.c).setText(oo6.M0(2131750255, null));
        qfa qfaVar2 = new qfa(context, bqdVar, (byte) 2);
        this.Y1 = qfaVar2;
        ShapeDrawable Z = fqd.Z(an.M(12.0f), fqd.u0(i6, this.K0));
        drd M3 = hrd.M(i6);
        qfaVar2.setBackground(Z);
        hrd.j(qfaVar2, Z, M3, null, bqdVar);
        ((TextView) qfaVar2.c).setText(oo6.M0(2131750253, null));
        qfa qfaVar3 = new qfa(context, bqdVar, (byte) 2);
        this.Z1 = qfaVar3;
        ShapeDrawable Z2 = fqd.Z(an.M(12.0f), fqd.u0(i6, this.K0));
        drd M4 = hrd.M(i6);
        qfaVar3.setBackground(Z2);
        hrd.j(qfaVar3, Z2, M4, null, bqdVar);
        ((TextView) qfaVar3.c).setText(oo6.M0(2131750256, null));
        linearLayout2.addView(qfaVar, hyg.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), hyg.l(0.0f, 10, -1));
        linearLayout2.addView(qfaVar2, hyg.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), hyg.l(0.0f, 10, -1));
        linearLayout2.addView(qfaVar3, hyg.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, hyg.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            nj6 nj6Var = new nj6(context, bqdVar);
            nj6Var.setGravity(17);
            nj6Var.setTextSize(1, 16.0f);
            int i7 = fqd.D6;
            hrd.X(nj6Var, i7, bqdVar);
            hrd.G(nj6Var, i7, bqdVar);
            nj6Var.setOnClickListener(new b0(this, new boolean[1], bqdVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new ao(l.c, nj6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            nj6Var.setText(TextUtils.concat(an.J2(oo6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, an.M(2.6666667f), an.M(1.0f))));
            y4h.b(nj6Var, 0.02f, 1.5f);
            linearLayout.addView(nj6Var, hyg.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = fqd.F6;
        mr5 mr5Var = new mr5(context, i8, 21, 0, 0, false, true, bqdVar);
        this.a2 = mr5Var;
        linearLayout.addView(mr5Var, hyg.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        ip ipVar = new ip(context, false, false, false);
        this.b2 = ipVar;
        ipVar.setTextSize(an.M(12.5f));
        ipVar.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
        ipVar.setSizeableBackground(fqd.X(0, 0, 9, 9));
        ipVar.setHideBackgroundIfEmpty(true);
        mr5Var.setOnWidthUpdateListener(new f00(this, (byte) 2));
        mr5Var.addView(ipVar, hyg.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        g10 g10Var = new g10(context, bqdVar);
        this.c2 = g10Var;
        ip ipVar2 = g10Var.b;
        hrd.q(ipVar2);
        ipVar2.setTextColor(fqd.u0(i8, this.K0));
        g10Var.b(b2);
        linearLayout.addView(g10Var, hyg.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        mr5 mr5Var2 = new mr5(context, i8, 21, 15, 0, false, false, bqdVar);
        mr5Var2.setText(oo6.M0(2131750200, null));
        linearLayout.addView(mr5Var2, hyg.o(-1, -2));
        int i9 = 0;
        while (true) {
            g10[] g10VarArr = this.d2;
            if (i9 >= g10VarArr.length) {
                break;
            }
            g10VarArr[i9] = new g10(context, bqdVar);
            int i10 = i9 + 1;
            this.d2[i9].a(i10, true, false);
            this.d2[i9].setBackground(fqd.L0(false));
            g10 g10Var2 = this.d2[i9];
            g10Var2.f = i9 < 2;
            g10Var2.setOnClickListener(new o30((byte) 1));
            linearLayout.addView(this.d2[i9], hyg.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, bqdVar, (byte) 1);
        this.U1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = hyg.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.v0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        pn9 pn9Var = this.m1;
        int i13 = this.v0;
        pn9Var.setPadding(i13, 0, i13, an.M(64.0f));
        this.m1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        c10 c10Var3 = this.W1;
        if (j4 > 0) {
            c10Var3.setValue((int) j4);
        } else {
            c10Var3.setValue((int) l.e());
        }
        e1(false);
        this.m1.setOverScrollMode(2);
        ah0 ah0Var = new ah0(this.a, bqdVar, context);
        this.T1 = ah0Var;
        ah0Var.setScaleX(0.6f);
        ah0Var.setScaleY(0.6f);
        ah0Var.setAlpha(0.0f);
        ah0Var.setEnabled(false);
        ah0Var.setClickable(false);
        this.c.addView(ah0Var, hyg.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        y4h.a(ah0Var);
        ah0Var.setOnClickListener(new z00(context, bqdVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        this.c.addView(frameLayout, hyg.e(-1, 100, 48));
        a1();
        this.r2.O(false);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 10), this.K0);
        this.r2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(2131750224, null);
    }

    public final void U0() {
        boolean z = this.q2 && !this.L;
        if (this.s2 != z) {
            this.s2 = z;
            ah0 ah0Var = this.T1;
            if (ah0Var != null) {
                ah0Var.setEnabled(z);
                ah0Var.setClickable(z);
                g09.t(ah0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void V0() {
        c10 c10Var = this.W1;
        int value = c10Var.getValue();
        if (c10Var.getProgress() > 0.99f) {
            c10Var.g(oo6.M0(2131750202, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.f2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            c10Var.g(oo6.M0(2131750197, null));
            return;
        }
        if (j2 <= 0 || tL_StarGiftAuctionUserState.returned) {
            c10Var.g(null);
            return;
        }
        long j3 = j - j2;
        if (j3 > 0) {
            c10Var.g("+".concat(oo6.E(j3, ',')));
        } else {
            c10Var.g(null);
        }
    }

    public final void W0(int i) {
        this.W1.f(es5.b(this.a, i, 3), es5.b(this.a, i, 4), true);
        c1(this.q2);
        d1(this.q2);
        Z0(this.q2);
        V0();
    }

    public final void X0(int i) {
        if (this.t2) {
            return;
        }
        long j = this.f2.e.bid_amount;
        long j2 = j > 0 ? i - j : i;
        byte b = 0;
        if (tfb.v(this.a, false).e && tfb.v(this.a, false).n(null, false, false).amount < j2) {
            new mhb(getContext(), this.K0, j2, 14, null, null, 0L).show();
            return;
        }
        this.t2 = true;
        this.U1.setLoading(true);
        g55.c(this.a).k(this.R1, this.g2, i, new y00(this, j, b));
    }

    public final void Y0() {
        FrameLayout frameLayout;
        if (this.t0 == null || this.b == null || (frameLayout = this.e2) == null) {
            return;
        }
        frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + r0.getBounds().top) - frameLayout.getMeasuredHeight()) + an.M(10.0f)));
    }

    public final void Z0(boolean z) {
        long value = this.W1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.f2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        byte b = 0;
        byte b2 = 1;
        xb xbVar = this.U1;
        if (value == j) {
            xbVar.i(oo6.M0(2131747396, null), z, true);
            xbVar.setOnClickListener(new x00(this, b));
            return;
        }
        gr2[] gr2VarArr = this.p2;
        if (j >= value || tL_StarGiftAuctionUserState.returned) {
            xbVar.i(xhb.h1(false, oo6.a0(null, null, 2131750219, oo6.E(value, ',')), gr2VarArr), z, true);
        } else {
            xbVar.i(xhb.h1(false, oo6.a0(null, null, 2131750218, oo6.E(value - j, ',')), gr2VarArr), z, true);
        }
        xbVar.setOnClickListener(new x00(this, b2));
    }

    @Override // d01
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    public final void a1() {
        int f = fr2.f(this.n2.e, fr2.f(this.o2.e, fqd.u0(fqd.F6, this.K0), fqd.u0(fqd.k7, this.K0)), fqd.u0(fqd.dk, this.K0));
        this.a2.setTextColor(f);
        ip ipVar = this.b2;
        ipVar.setTextColor(f);
        this.c2.b.setTextColor(f);
        if (fqd.G1(ipVar.getSizeableBackground(), fqd.q1(0.15f, f), false)) {
            ipVar.invalidate();
        }
    }

    public final void b1(long j, boolean z) {
        int i = (int) j;
        ((ip) this.Y1.b).c(j >= 3600 ? an.k0(i) : an.i0(i, true), z, true);
    }

    public final void c1(boolean z) {
        long value = this.W1.getValue();
        c55 c55Var = this.f2;
        int i = c55Var.i;
        int c = c55Var.c(ConnectionsManager.getInstance(c55Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.f2.e.bid_amount);
        g10 g10Var = this.c2;
        g10Var.d.c(xhb.j1(false, "⭐️".concat(oo6.E((int) max, ',')), 0.78f, g10Var.e), false, true);
        if (i > 0) {
            c = Math.min(i, c);
        }
        g10Var.a(c, false, z);
        c55 c55Var2 = this.f2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = c55Var2.f;
        ip ipVar = this.b2;
        if (tL_starGiftAuctionState != null && c > 0 && c55Var2.d.title != null && c55Var2.d() == 1) {
            c55 c55Var3 = this.f2;
            c55Var3.getClass();
            if (!c55Var3.g(ConnectionsManager.getInstance(aee.w0).getCurrentTime())) {
                c55 c55Var4 = this.f2;
                int i2 = c55Var4.f.last_gift_num + c;
                if (i2 <= c55Var4.d.availability_total) {
                    ipVar.setText(this.f2.d.title + " #" + oo6.E(i2, ','));
                    return;
                }
            }
        }
        ipVar.setText(null);
    }

    public final void d1(boolean z) {
        boolean z2;
        int d = this.f2.d();
        long value = this.W1.getValue();
        long j = this.f2.e.bid_amount;
        mr5 mr5Var = this.a2;
        boolean z3 = false;
        if (value <= j) {
            z2 = true;
            if (d == 2) {
                mr5Var.c(oo6.M0(2131750249, null), z);
            } else if (d == 3) {
                mr5Var.c(oo6.M0(2131750249, null), z);
            } else if (d == 1) {
                mr5Var.c(oo6.M0(2131750248, null), z);
                z2 = false;
                z3 = true;
            } else {
                mr5Var.c(oo6.M0(2131750251, null), z);
            }
            this.n2.a(z3, z);
            this.o2.a(z2, z);
        }
        mr5Var.c(oo6.M0(2131750251, null), z);
        z2 = false;
        this.n2.a(z3, z);
        this.o2.a(z2, z);
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        g55.c(this.a).n(this.R1, this);
        this.V1.b();
        super.dismiss();
    }

    public final void e1(boolean z) {
        e R;
        int i;
        ip ipVar = (ip) this.X1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.f2.e();
        sb.append(e < 1000000 ? oo6.E(e, ',') : an.p0((int) e, 1000000));
        byte b = 0;
        ipVar.c(xhb.j1(false, sb.toString(), 0.78f, this.l2), z, true);
        if (this.f2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.f2.g(currentTime);
            c55 c55Var = this.f2;
            q23 q23Var = this.V1;
            if (g) {
                long max = Math.max(0, c55Var.f.start_date - currentTime);
                q23Var.a(max);
                b1(max, z);
            } else {
                long max2 = Math.max(0, c55Var.f.next_round_at - currentTime);
                q23Var.a(max2);
                b1(max2, z);
            }
            ao aoVar = this.m2;
            qfa qfaVar = this.Z1;
            if (aoVar == null && this.f2.d.sticker != null) {
                this.m2 = new ao(this.f2.d.sticker.id, ((ip) qfaVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.m2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.m2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) oo6.E(this.f2.f.gifts_left, ','));
            ((ip) qfaVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Y1.c;
            c55 c55Var2 = this.f2;
            c55Var2.getClass();
            if (c55Var2.g(ConnectionsManager.getInstance(aee.w0).getCurrentTime())) {
                i = 2131750252;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.f2.f;
                i = tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds ? 2131750254 : 2131750253;
            }
            textView.setText(oo6.M0(i, null));
            g10[] g10VarArr = this.d2;
            int min = Math.min(g10VarArr.length, this.f2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.f2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User b2 = wp7.w1(this.a).b2(l);
                    if (b2 != null) {
                        g10VarArr[i2].b(b2);
                    }
                    g10 g10Var = g10VarArr[i2];
                    g10Var.d.c(xhb.j1(false, "⭐️".concat(oo6.E((int) this.f2.b(i3), ',')), 0.78f, g10Var.e), z, true);
                    g10VarArr[i2].setOnClickListener(new a10(this, longValue, b));
                    i2 = i3;
                }
            }
        }
        c55 c55Var3 = this.f2;
        long b3 = c55Var3.b(c55Var3.d.gifts_per_round) + 1;
        c10 c10Var = this.W1;
        c10Var.setStarsTop(b3);
        c10Var.setTopText(oo6.G(this.f2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        c1(z);
        d1(z);
        Z0(z);
        V0();
        long n = cm3.n(this.f2.e.peer);
        long j = this.f2.e.acquired_count;
        if (this.j2 < j && !this.k2 && (R = LaunchActivity.R()) != null) {
            long j2 = this.i2;
            if (j2 != 0) {
                qx1 ra = qx1.ra(j2);
                ra.whenFullyVisible(new b10(ra, b));
                R.presentFragment(ra);
                Runnable runnable = this.h2;
                if (runnable != null) {
                    runnable.run();
                }
                dismiss();
            }
        }
        if (n != 0) {
            this.i2 = n;
        }
        this.j2 = j;
        this.k2 = false;
    }

    @Override // d01
    public final void h0() {
        this.q2 = false;
        U0();
        p51.h(this.c);
    }

    @Override // d01
    public final void j0() {
        this.q2 = true;
        U0();
        p51.a(this.c, new d10((byte) 0));
    }

    @Override // d01
    public final void m0() {
        super.m0();
        try {
            if (this.a2 == null || this.b2 == null || this.c2 == null) {
                return;
            }
            a1();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // f55
    public final void q(c55 c55Var) {
        this.f2 = c55Var;
        e1(this.q2);
    }
}
