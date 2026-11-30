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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ty extends oy0 implements kw4 {
    public final long S1;
    public final tac T1;
    public final ie0 U1;
    public final tb V1;
    public final ky2 W1;
    public final ny X1;
    public final st Y1;
    public final st Z1;
    public final st a2;
    public final kg5 b2;
    public final hn c2;
    public final ry d2;
    public final ry[] e2;
    public final FrameLayout f2;
    public hw4 g2;
    public final sy h2;
    public Runnable i2;
    public long j2;
    public long k2;
    public boolean l2;
    public final fn2[] m2;
    public gm n2;
    public final fm0 o2;
    public final fm0 p2;
    public final fn2[] q2;
    public boolean r2;
    public ccc s2;
    public boolean t2;
    public boolean u2;

    public ty(Context context, kqb kqbVar, sy syVar, hw4 hw4Var) {
        super(context, null, false, false, 2, kqbVar);
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.e2 = new ry[3];
        this.l2 = true;
        this.m2 = new fn2[1];
        hy hyVar = new hy(this);
        t43 t43Var = t43.h;
        this.o2 = new fm0(0, hyVar, t43Var, 380L, false);
        this.p2 = new fm0(0, new hy(this), t43Var, 380L, false);
        this.q2 = new fn2[1];
        this.g2 = hw4Var;
        this.h2 = syVar;
        long j = hw4Var.b;
        this.S1 = j;
        this.L1 = true;
        this.u1 = 0.2f;
        hw4 l = lw4.c(this.a).l(j, this);
        this.W1 = new ky2(new hy(this));
        this.F1 = false;
        this.E1 = gl.M(12.0f);
        J();
        ez.Z0(this.o1, context, kqbVar, l.d);
        TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(pdc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.T1 = tac.j(-1, linearLayout);
        ny nyVar = new ny(this, context, kqbVar);
        this.X1 = nyVar;
        nyVar.P = true;
        this.g2.e();
        hw4 hw4Var2 = this.g2;
        long j2 = hw4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = hw4Var2.f;
        long j3 = (tL_starGiftAuctionState == null || (arrayList = tL_starGiftAuctionState.bid_levels) == null || arrayList.isEmpty()) ? 0L : hw4Var2.f.bid_levels.get(0).amount;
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
        ny nyVar2 = this.X1;
        nyVar2.f0 = iArr2;
        linearLayout.addView(nyVar2, que.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        st stVar = new st(context, kqbVar, (byte) 1);
        this.Y1 = stVar;
        int M = gl.M(12.0f);
        int i6 = pqb.a7;
        int v0 = pqb.v0(i6, this.J0);
        int k = en2.k(pqb.v0(pqb.i6, this.J0), pqb.v0(i6, this.J0));
        hf0 i0 = pqb.i0(M, M, M, M, v0, k, k);
        jrb M2 = nrb.M(i6);
        stVar.setBackground(i0);
        nrb.j(stVar, i0, M2, null, kqbVar);
        stVar.setOnClickListener(new iy(this, b));
        ((TextView) stVar.c).setText(sc6.M0(2131750328, null));
        st stVar2 = new st(context, kqbVar, (byte) 1);
        this.Z1 = stVar2;
        ShapeDrawable b0 = pqb.b0(gl.M(12.0f), pqb.v0(i6, this.J0));
        jrb M3 = nrb.M(i6);
        stVar2.setBackground(b0);
        nrb.j(stVar2, b0, M3, null, kqbVar);
        ((TextView) stVar2.c).setText(sc6.M0(2131750326, null));
        st stVar3 = new st(context, kqbVar, (byte) 1);
        this.a2 = stVar3;
        ShapeDrawable b02 = pqb.b0(gl.M(12.0f), pqb.v0(i6, this.J0));
        jrb M4 = nrb.M(i6);
        stVar3.setBackground(b02);
        nrb.j(stVar3, b02, M4, null, kqbVar);
        ((TextView) stVar3.c).setText(sc6.M0(2131750329, null));
        linearLayout2.addView(stVar, que.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), que.l(0.0f, 10, -1));
        linearLayout2.addView(stVar2, que.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), que.l(0.0f, 10, -1));
        linearLayout2.addView(stVar3, que.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, que.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            s76 s76Var = new s76(context, kqbVar);
            s76Var.setGravity(17);
            s76Var.setTextSize(1, 16.0f);
            int i7 = pqb.J6;
            nrb.X(s76Var, i7, kqbVar);
            nrb.G(s76Var, i7, kqbVar);
            s76Var.setOnClickListener(new c0(this, new boolean[1], kqbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new gm(l.c, s76Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            s76Var.setText(TextUtils.concat(gl.F2(sc6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, gl.M(2.6666667f), gl.M(1.0f))));
            g1f.b(s76Var, 0.02f, 1.5f);
            linearLayout.addView(s76Var, que.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = pqb.L6;
        kg5 kg5Var = new kg5(context, i8, 21, 0, 0, false, true, kqbVar);
        this.b2 = kg5Var;
        linearLayout.addView(kg5Var, que.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        hn hnVar = new hn(context, false, false, false);
        this.c2 = hnVar;
        hnVar.setTextSize(gl.M(12.5f));
        hnVar.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        hnVar.setSizeableBackground(pqb.Z(0, 0, 9, 9));
        hnVar.setHideBackgroundIfEmpty(true);
        kg5Var.setOnWidthUpdateListener(new c1(this, (byte) 27));
        kg5Var.addView(hnVar, que.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        ry ryVar = new ry(context, kqbVar);
        this.d2 = ryVar;
        hn hnVar2 = ryVar.b;
        nrb.q(hnVar2);
        hnVar2.setTextColor(pqb.v0(i8, this.J0));
        ryVar.b(X1);
        linearLayout.addView(ryVar, que.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        kg5 kg5Var2 = new kg5(context, i8, 21, 15, 0, false, false, kqbVar);
        kg5Var2.setText(sc6.M0(2131750273, null));
        linearLayout.addView(kg5Var2, que.o(-1, -2));
        int i9 = 0;
        while (true) {
            ry[] ryVarArr = this.e2;
            if (i9 >= ryVarArr.length) {
                break;
            }
            ryVarArr[i9] = new ry(context, kqbVar);
            int i10 = i9 + 1;
            this.e2[i9].a(i10, true, false);
            this.e2[i9].setBackground(pqb.L0(false));
            ry ryVar2 = this.e2[i9];
            ryVar2.f = i9 < 2;
            ryVar2.setOnClickListener(new x00((byte) 1));
            linearLayout.addView(this.e2[i9], que.o(-1, -2));
            i9 = i10;
        }
        tb tbVar = new tb(context, true, kqbVar, (byte) 1);
        this.V1 = tbVar;
        tbVar.f();
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.u0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(tbVar, d);
        l99 l99Var = this.n1;
        int i13 = this.u0;
        l99Var.setPadding(i13, 0, i13, gl.M(64.0f));
        this.n1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        ny nyVar3 = this.X1;
        if (j4 > 0) {
            nyVar3.setValue((int) j4);
        } else {
            nyVar3.setValue((int) l.e());
        }
        j1(false);
        this.n1.setOverScrollMode(2);
        ie0 ie0Var = new ie0(this.a, kqbVar, context);
        this.U1 = ie0Var;
        ie0Var.setScaleX(0.6f);
        ie0Var.setScaleY(0.6f);
        ie0Var.setAlpha(0.0f);
        ie0Var.setEnabled(false);
        ie0Var.setClickable(false);
        this.c.addView(ie0Var, que.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        g1f.a(ie0Var);
        ie0Var.setOnClickListener(new ky(context, kqbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f2 = frameLayout;
        this.c.addView(frameLayout, que.e(-1, 100, 48));
        f1();
        this.s2.O(false);
    }

    @Override // oy0
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(this.n1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.J0);
        this.s2 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override // oy0
    public final CharSequence K0() {
        return sc6.M0(2131750297, null);
    }

    public final void Z0() {
        boolean z = this.r2 && !this.J;
        if (this.t2 != z) {
            this.t2 = z;
            ie0 ie0Var = this.U1;
            if (ie0Var != null) {
                ie0Var.setEnabled(z);
                ie0Var.setClickable(z);
                km8.s(ie0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void a1() {
        ny nyVar = this.X1;
        int value = nyVar.getValue();
        if (nyVar.getProgress() > 0.99f) {
            nyVar.g(sc6.M0(2131750275, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.g2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            nyVar.g(sc6.M0(2131750270, null));
            return;
        }
        if (j2 <= 0 || tL_StarGiftAuctionUserState.returned) {
            nyVar.g(null);
            return;
        }
        long j3 = j - j2;
        if (j3 > 0) {
            nyVar.g("+".concat(sc6.E(j3, ',')));
        } else {
            nyVar.g(null);
        }
    }

    public final void b1(int i) {
        this.X1.f(ch5.b(this.a, i, 3), ch5.b(this.a, i, 4), true);
        h1(this.r2);
        i1(this.r2);
        e1(this.r2);
        a1();
    }

    public final void c1(int i) {
        if (this.u2) {
            return;
        }
        long j = this.g2.e.bid_amount;
        long j2 = j > 0 ? i - j : i;
        byte b = 0;
        if (wza.v(this.a, false).e && wza.v(this.a, false).n(null, false, false).amount < j2) {
            new r1b(getContext(), this.J0, j2, 14, null, null, 0L).show();
            return;
        }
        this.u2 = true;
        this.V1.setLoading(true);
        lw4.c(this.a).k(this.S1, this.h2, i, new jy(this, j, b));
    }

    @Override // nx0
    public final void d0(float f) {
        super.d0(f);
        Z0();
    }

    public final void d1() {
        FrameLayout frameLayout;
        if (this.s0 == null || this.b == null || (frameLayout = this.f2) == null) {
            return;
        }
        frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + r0.getBounds().top) - frameLayout.getMeasuredHeight()) + gl.M(10.0f)));
    }

    @Override // nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        lw4.c(this.a).n(this.S1, this);
        this.W1.b();
        super.dismiss();
    }

    public final void e1(boolean z) {
        long value = this.X1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.g2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        byte b = 0;
        byte b2 = 1;
        tb tbVar = this.V1;
        if (value == j) {
            tbVar.i(sc6.M0(2131747550, null), z, true);
            tbVar.setOnClickListener(new iy(this, b));
            return;
        }
        fn2[] fn2VarArr = this.q2;
        if (j >= value || tL_StarGiftAuctionUserState.returned) {
            tbVar.i(b2b.Y0(false, sc6.a0(null, null, 2131750292, sc6.E(value, ',')), fn2VarArr), z, true);
        } else {
            tbVar.i(b2b.Y0(false, sc6.a0(null, null, 2131750291, sc6.E(value - j, ',')), fn2VarArr), z, true);
        }
        tbVar.setOnClickListener(new iy(this, b2));
    }

    public final void f1() {
        int f = en2.f(this.o2.e, en2.f(this.p2.e, pqb.v0(pqb.L6, this.J0), pqb.v0(pqb.q7, this.J0)), pqb.v0(pqb.lk, this.J0));
        this.b2.setTextColor(f);
        hn hnVar = this.c2;
        hnVar.setTextColor(f);
        this.d2.b.setTextColor(f);
        if (pqb.F1(hnVar.getSizeableBackground(), pqb.p1(0.15f, f), false)) {
            hnVar.invalidate();
        }
    }

    public final void g1(long j, boolean z) {
        int i = (int) j;
        ((hn) this.Z1.b).c(j >= 3600 ? gl.k0(i) : gl.i0(i, true), z, true);
    }

    public final void h1(boolean z) {
        long value = this.X1.getValue();
        hw4 hw4Var = this.g2;
        int i = hw4Var.i;
        int c = hw4Var.c(ConnectionsManager.getInstance(hw4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.g2.e.bid_amount);
        ry ryVar = this.d2;
        ryVar.d.c(b2b.a1(false, "⭐️".concat(sc6.E((int) max, ',')), 0.78f, ryVar.e), false, true);
        if (i > 0) {
            c = Math.min(i, c);
        }
        ryVar.a(c, false, z);
        hw4 hw4Var2 = this.g2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = hw4Var2.f;
        hn hnVar = this.c2;
        if (tL_starGiftAuctionState != null && c > 0 && hw4Var2.d.title != null && hw4Var2.d() == 1) {
            hw4 hw4Var3 = this.g2;
            hw4Var3.getClass();
            if (!hw4Var3.g(ConnectionsManager.getInstance(pdc.t0).getCurrentTime())) {
                hw4 hw4Var4 = this.g2;
                int i2 = hw4Var4.f.last_gift_num + c;
                if (i2 <= hw4Var4.d.availability_total) {
                    hnVar.setText(this.g2.d.title + " #" + sc6.E(i2, ','));
                    return;
                }
            }
        }
        hnVar.setText(null);
    }

    public final void i1(boolean z) {
        boolean z2;
        int d = this.g2.d();
        long value = this.X1.getValue();
        long j = this.g2.e.bid_amount;
        kg5 kg5Var = this.b2;
        boolean z3 = false;
        if (value <= j) {
            z2 = true;
            if (d == 2) {
                kg5Var.c(sc6.M0(2131750322, null), z);
            } else if (d == 3) {
                kg5Var.c(sc6.M0(2131750322, null), z);
            } else if (d == 1) {
                kg5Var.c(sc6.M0(2131750321, null), z);
                z2 = false;
                z3 = true;
            } else {
                kg5Var.c(sc6.M0(2131750324, null), z);
            }
            this.o2.a(z3, z);
            this.p2.a(z2, z);
        }
        kg5Var.c(sc6.M0(2131750324, null), z);
        z2 = false;
        this.o2.a(z3, z);
        this.p2.a(z2, z);
    }

    public final void j1(boolean z) {
        e Q;
        int i;
        hn hnVar = (hn) this.Y1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.g2.e();
        sb.append(e < 1000000 ? sc6.E(e, ',') : gl.p0((int) e, 1000000));
        byte b = 0;
        hnVar.c(b2b.a1(false, sb.toString(), 0.78f, this.m2), z, true);
        if (this.g2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.g2.g(currentTime);
            hw4 hw4Var = this.g2;
            ky2 ky2Var = this.W1;
            if (g) {
                long max = Math.max(0, hw4Var.f.start_date - currentTime);
                ky2Var.a(max);
                g1(max, z);
            } else {
                long max2 = Math.max(0, hw4Var.f.next_round_at - currentTime);
                ky2Var.a(max2);
                g1(max2, z);
            }
            gm gmVar = this.n2;
            st stVar = this.a2;
            if (gmVar == null && this.g2.d.sticker != null) {
                this.n2 = new gm(this.g2.d.sticker.id, ((hn) stVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.n2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.n2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) sc6.E(this.g2.f.gifts_left, ','));
            ((hn) stVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Z1.c;
            hw4 hw4Var2 = this.g2;
            hw4Var2.getClass();
            if (hw4Var2.g(ConnectionsManager.getInstance(pdc.t0).getCurrentTime())) {
                i = 2131750325;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.g2.f;
                i = tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds ? 2131750327 : 2131750326;
            }
            textView.setText(sc6.M0(i, null));
            ry[] ryVarArr = this.e2;
            int min = Math.min(ryVarArr.length, this.g2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.g2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = ce7.s1(this.a).X1(l);
                    if (X1 != null) {
                        ryVarArr[i2].b(X1);
                    }
                    ry ryVar = ryVarArr[i2];
                    ryVar.d.c(b2b.a1(false, "⭐️".concat(sc6.E((int) this.g2.b(i3), ',')), 0.78f, ryVar.e), z, true);
                    ryVarArr[i2].setOnClickListener(new ly(this, longValue, b));
                    i2 = i3;
                }
            }
        }
        hw4 hw4Var3 = this.g2;
        long b2 = hw4Var3.b(hw4Var3.d.gifts_per_round) + 1;
        ny nyVar = this.X1;
        nyVar.setStarsTop(b2);
        nyVar.setTopText(sc6.G(this.g2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        h1(z);
        i1(z);
        e1(z);
        a1();
        long n = fg3.n(this.g2.e.peer);
        long j = this.g2.e.acquired_count;
        if (this.k2 < j && !this.l2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.j2;
            if (j2 != 0) {
                cv1 ga = cv1.ga(j2);
                ga.whenFullyVisible(new my(ga, b));
                Q.presentFragment(ga);
                Runnable runnable = this.i2;
                if (runnable != null) {
                    runnable.run();
                }
                dismiss();
            }
        }
        if (n != 0) {
            this.j2 = n;
        }
        this.k2 = j;
        this.l2 = false;
    }

    @Override // nx0
    public final void k0() {
        this.r2 = false;
        Z0();
        w21.h(this.c);
    }

    @Override // nx0
    public final void p0() {
        super.p0();
        try {
            if (this.b2 == null || this.c2 == null || this.d2 == null) {
                return;
            }
            f1();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // kw4
    public final void q(hw4 hw4Var) {
        this.g2 = hw4Var;
        j1(this.r2);
    }

    @Override // nx0
    public final void x() {
        this.r2 = true;
        Z0();
        w21.a(this.c, new oy((byte) 0));
    }
}
