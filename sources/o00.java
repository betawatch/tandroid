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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class o00 extends nz0 implements ww4 {
    public final long R1;
    public final zef S1;
    public final ag0 T1;
    public final xb U1;
    public final jx2 V1;
    public final i00 W1;
    public final ey9 X1;
    public final ey9 Y1;
    public final ey9 Z1;
    public final bh5 a2;
    public final xo b2;
    public final m00 c2;
    public final m00[] d2;
    public final FrameLayout e2;
    public tw4 f2;
    public final n00 g2;
    public Runnable h2;
    public long i2;
    public long j2;
    public boolean k2;
    public final jm2[] l2;
    public pn m2;
    public final wn0 n2;
    public final wn0 o2;
    public final jm2[] p2;
    public boolean q2;
    public jgf r2;
    public boolean s2;
    public boolean t2;

    public o00(Context context, ave aveVar, n00 n00Var, tw4 tw4Var) {
        super(context, null, false, false, 2, aveVar);
        ArrayList<pfb> arrayList;
        this.d2 = new m00[3];
        this.k2 = true;
        this.l2 = new jm2[1];
        c00 c00Var = new c00(this);
        q33 q33Var = q33.h;
        this.n2 = new wn0(0, c00Var, q33Var, 380L, false);
        this.o2 = new wn0(0, new c00(this), q33Var, 380L, false);
        this.p2 = new jm2[1];
        this.f2 = tw4Var;
        this.g2 = n00Var;
        long j = tw4Var.b;
        this.R1 = j;
        this.K1 = true;
        this.t1 = 0.2f;
        tw4 l = xw4.c(this.a).l(j, this);
        this.V1 = new jx2(new c00(this));
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        D();
        z00.U0(this.n1, context, aveVar, l.d);
        w8d b2 = rd7.w1(this.a).b2(Long.valueOf(yhf.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.S1 = zef.j(-1, linearLayout);
        i00 i00Var = new i00(this, context, aveVar);
        this.W1 = i00Var;
        i00Var.S = true;
        this.f2.e();
        tw4 tw4Var2 = this.f2;
        long j2 = tw4Var2.e.bid_amount;
        cxc cxcVar = tw4Var2.f;
        long j3 = (cxcVar == null || (arrayList = cxcVar.bid_levels) == null || arrayList.isEmpty()) ? 0L : tw4Var2.f.bid_levels.get(0).amount;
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
        i00 i00Var2 = this.W1;
        i00Var2.i0 = iArr2;
        linearLayout.addView(i00Var2, f2i.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        ey9 ey9Var = new ey9(context, aveVar, (byte) 2);
        this.X1 = ey9Var;
        int M = pm.M(12.0f);
        int i6 = eve.U6;
        int u0 = eve.u0(i6, this.K0);
        int l2 = im2.l(eve.u0(eve.c6, this.K0), eve.u0(i6, this.K0));
        km9 h0 = eve.h0(M, M, M, M, u0, l2, l2);
        bwe M2 = fwe.M(i6);
        ey9Var.setBackground(h0);
        fwe.j(ey9Var, h0, M2, null, aveVar);
        ey9Var.setOnClickListener(new d00(this, b));
        ((TextView) ey9Var.c).setText(md6.M0(2131750255, null));
        ey9 ey9Var2 = new ey9(context, aveVar, (byte) 2);
        this.Y1 = ey9Var2;
        ShapeDrawable Z = eve.Z(pm.M(12.0f), eve.u0(i6, this.K0));
        bwe M3 = fwe.M(i6);
        ey9Var2.setBackground(Z);
        fwe.j(ey9Var2, Z, M3, null, aveVar);
        ((TextView) ey9Var2.c).setText(md6.M0(2131750253, null));
        ey9 ey9Var3 = new ey9(context, aveVar, (byte) 2);
        this.Z1 = ey9Var3;
        ShapeDrawable Z2 = eve.Z(pm.M(12.0f), eve.u0(i6, this.K0));
        bwe M4 = fwe.M(i6);
        ey9Var3.setBackground(Z2);
        fwe.j(ey9Var3, Z2, M4, null, aveVar);
        ((TextView) ey9Var3.c).setText(md6.M0(2131750256, null));
        linearLayout2.addView(ey9Var, f2i.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), f2i.l(0.0f, 10, -1));
        linearLayout2.addView(ey9Var2, f2i.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), f2i.l(0.0f, 10, -1));
        linearLayout2.addView(ey9Var3, f2i.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, f2i.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            x76 x76Var = new x76(context, aveVar);
            x76Var.setGravity(17);
            x76Var.setTextSize(1, 16.0f);
            int i7 = eve.D6;
            fwe.X(x76Var, i7, aveVar);
            fwe.G(x76Var, i7, aveVar);
            x76Var.setOnClickListener(new b0(this, new boolean[1], aveVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new pn(l.c, x76Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            x76Var.setText(TextUtils.concat(pm.J2(md6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, pm.M(2.6666667f), pm.M(1.0f))));
            bai.b(x76Var, 0.02f, 1.5f);
            linearLayout.addView(x76Var, f2i.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = eve.F6;
        bh5 bh5Var = new bh5(context, i8, 21, 0, 0, false, true, aveVar);
        this.a2 = bh5Var;
        linearLayout.addView(bh5Var, f2i.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        xo xoVar = new xo(context, false, false, false);
        this.b2 = xoVar;
        xoVar.setTextSize(pm.M(12.5f));
        xoVar.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        xoVar.setSizeableBackground(eve.X(0, 0, 9, 9));
        xoVar.setHideBackgroundIfEmpty(true);
        bh5Var.setOnWidthUpdateListener(new lz(this, (byte) 2));
        bh5Var.addView(xoVar, f2i.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        m00 m00Var = new m00(context, aveVar);
        this.c2 = m00Var;
        xo xoVar2 = m00Var.b;
        fwe.q(xoVar2);
        xoVar2.setTextColor(eve.u0(i8, this.K0));
        m00Var.b(b2);
        linearLayout.addView(m00Var, f2i.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        bh5 bh5Var2 = new bh5(context, i8, 21, 15, 0, false, false, aveVar);
        bh5Var2.setText(md6.M0(2131750200, null));
        linearLayout.addView(bh5Var2, f2i.o(-1, -2));
        int i9 = 0;
        while (true) {
            m00[] m00VarArr = this.d2;
            if (i9 >= m00VarArr.length) {
                break;
            }
            m00VarArr[i9] = new m00(context, aveVar);
            int i10 = i9 + 1;
            this.d2[i9].a(i10, true, false);
            this.d2[i9].setBackground(eve.L0(false));
            m00 m00Var2 = this.d2[i9];
            m00Var2.f = i9 < 2;
            m00Var2.setOnClickListener(new t20((byte) 1));
            linearLayout.addView(this.d2[i9], f2i.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, aveVar, (byte) 1);
        this.U1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = f2i.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.v0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        a89 a89Var = this.m1;
        int i13 = this.v0;
        a89Var.setPadding(i13, 0, i13, pm.M(64.0f));
        this.m1.setOnItemClickListener(new n5((byte) 0));
        long j4 = l.e.bid_amount;
        i00 i00Var3 = this.W1;
        if (j4 > 0) {
            i00Var3.setValue((int) j4);
        } else {
            i00Var3.setValue((int) l.e());
        }
        e1(false);
        this.m1.setOverScrollMode(2);
        ag0 ag0Var = new ag0(this.a, aveVar, context);
        this.T1 = ag0Var;
        ag0Var.setScaleX(0.6f);
        ag0Var.setScaleY(0.6f);
        ag0Var.setAlpha(0.0f);
        ag0Var.setEnabled(false);
        ag0Var.setClickable(false);
        this.c.addView(ag0Var, f2i.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        bai.a(ag0Var);
        ag0Var.setOnClickListener(new f00(context, aveVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e2 = frameLayout;
        this.c.addView(frameLayout, f2i.e(-1, 100, 48));
        a1();
        this.r2.O(false);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(this.m1, getContext(), this.a, 0, true, new d(this, (byte) 10), this.K0);
        this.r2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131750224, null);
    }

    public final void U0() {
        boolean z = this.q2 && !this.L;
        if (this.s2 != z) {
            this.s2 = z;
            ag0 ag0Var = this.T1;
            if (ag0Var != null) {
                ag0Var.setEnabled(z);
                ag0Var.setClickable(z);
                qm8.t(ag0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void V0() {
        i00 i00Var = this.W1;
        int value = i00Var.getValue();
        if (i00Var.getProgress() > 0.99f) {
            i00Var.g(md6.M0(2131750202, null));
            return;
        }
        long j = value;
        fxc fxcVar = this.f2.e;
        long j2 = fxcVar.bid_amount;
        if (j == j2) {
            i00Var.g(md6.M0(2131750197, null));
            return;
        }
        if (j2 <= 0 || fxcVar.returned) {
            i00Var.g(null);
            return;
        }
        long j3 = j - j2;
        if (j3 > 0) {
            i00Var.g("+".concat(md6.E(j3, ',')));
        } else {
            i00Var.g(null);
        }
    }

    public final void W0(int i) {
        this.W1.f(czh.b(this.a, i, 3), czh.b(this.a, i, 4), true);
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
        if (nva.v(this.a, false).e && nva.v(this.a, false).n(null, false, false).amount < j2) {
            new dxa(getContext(), this.K0, j2, 14, null, null, 0L).show();
            return;
        }
        this.t2 = true;
        this.U1.setLoading(true);
        xw4.c(this.a).k(this.R1, this.g2, i, new e00(this, j, b));
    }

    public final void Y0() {
        FrameLayout frameLayout;
        if (this.t0 == null || this.b == null || (frameLayout = this.e2) == null) {
            return;
        }
        frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + r0.getBounds().top) - frameLayout.getMeasuredHeight()) + pm.M(10.0f)));
    }

    public final void Z0(boolean z) {
        long value = this.W1.getValue();
        fxc fxcVar = this.f2.e;
        long j = fxcVar.bid_amount;
        byte b = 0;
        byte b2 = 1;
        xb xbVar = this.U1;
        if (value == j) {
            xbVar.i(md6.M0(2131747363, null), z, true);
            xbVar.setOnClickListener(new d00(this, b));
            return;
        }
        jm2[] jm2VarArr = this.p2;
        if (j >= value || fxcVar.returned) {
            xbVar.i(oxa.h1(false, md6.a0(null, null, 2131750219, md6.E(value, ',')), jm2VarArr), z, true);
        } else {
            xbVar.i(oxa.h1(false, md6.a0(null, null, 2131750218, md6.E(value - j, ',')), jm2VarArr), z, true);
        }
        xbVar.setOnClickListener(new d00(this, b2));
    }

    @Override // ny0
    public final void a0(float f) {
        super.a0(f);
        U0();
    }

    public final void a1() {
        int f = im2.f(this.n2.e, im2.f(this.o2.e, eve.u0(eve.F6, this.K0), eve.u0(eve.k7, this.K0)), eve.u0(eve.dk, this.K0));
        this.a2.setTextColor(f);
        xo xoVar = this.b2;
        xoVar.setTextColor(f);
        this.c2.b.setTextColor(f);
        if (eve.G1(xoVar.getSizeableBackground(), eve.q1(0.15f, f), false)) {
            xoVar.invalidate();
        }
    }

    public final void b1(long j, boolean z) {
        int i = (int) j;
        ((xo) this.Y1.b).c(j >= 3600 ? pm.k0(i) : pm.i0(i, true), z, true);
    }

    public final void c1(boolean z) {
        long value = this.W1.getValue();
        tw4 tw4Var = this.f2;
        int i = tw4Var.i;
        int c = tw4Var.c(ConnectionsManager.getInstance(tw4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.f2.e.bid_amount);
        m00 m00Var = this.c2;
        m00Var.d.c(oxa.j1(false, "⭐️".concat(md6.E((int) max, ',')), 0.78f, m00Var.e), false, true);
        if (i > 0) {
            c = Math.min(i, c);
        }
        m00Var.a(c, false, z);
        tw4 tw4Var2 = this.f2;
        cxc cxcVar = tw4Var2.f;
        xo xoVar = this.b2;
        if (cxcVar != null && c > 0 && tw4Var2.d.title != null && tw4Var2.d() == 1) {
            tw4 tw4Var3 = this.f2;
            tw4Var3.getClass();
            if (!tw4Var3.g(ConnectionsManager.getInstance(yhf.w0).getCurrentTime())) {
                tw4 tw4Var4 = this.f2;
                int i2 = tw4Var4.f.last_gift_num + c;
                if (i2 <= tw4Var4.d.availability_total) {
                    xoVar.setText(this.f2.d.title + " #" + md6.E(i2, ','));
                    return;
                }
            }
        }
        xoVar.setText(null);
    }

    public final void d1(boolean z) {
        boolean z2;
        int d = this.f2.d();
        long value = this.W1.getValue();
        long j = this.f2.e.bid_amount;
        bh5 bh5Var = this.a2;
        boolean z3 = false;
        if (value <= j) {
            z2 = true;
            if (d == 2) {
                bh5Var.c(md6.M0(2131750249, null), z);
            } else if (d == 3) {
                bh5Var.c(md6.M0(2131750249, null), z);
            } else if (d == 1) {
                bh5Var.c(md6.M0(2131750248, null), z);
                z2 = false;
                z3 = true;
            } else {
                bh5Var.c(md6.M0(2131750251, null), z);
            }
            this.n2.a(z3, z);
            this.o2.a(z2, z);
        }
        bh5Var.c(md6.M0(2131750251, null), z);
        z2 = false;
        this.n2.a(z3, z);
        this.o2.a(z2, z);
    }

    @Override // ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        xw4.c(this.a).n(this.R1, this);
        this.V1.b();
        super.dismiss();
    }

    public final void e1(boolean z) {
        e R;
        int i;
        xo xoVar = (xo) this.X1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.f2.e();
        sb.append(e < 1000000 ? md6.E(e, ',') : pm.p0((int) e, 1000000));
        byte b = 0;
        xoVar.c(oxa.j1(false, sb.toString(), 0.78f, this.l2), z, true);
        if (this.f2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.f2.g(currentTime);
            tw4 tw4Var = this.f2;
            jx2 jx2Var = this.V1;
            if (g) {
                long max = Math.max(0, tw4Var.f.start_date - currentTime);
                jx2Var.a(max);
                b1(max, z);
            } else {
                long max2 = Math.max(0, tw4Var.f.next_round_at - currentTime);
                jx2Var.a(max2);
                b1(max2, z);
            }
            pn pnVar = this.m2;
            ey9 ey9Var = this.Z1;
            if (pnVar == null && this.f2.d.sticker != null) {
                this.m2 = new pn(this.f2.d.sticker.id, ((xo) ey9Var.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.m2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.m2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) md6.E(this.f2.f.gifts_left, ','));
            ((xo) ey9Var.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.Y1.c;
            tw4 tw4Var2 = this.f2;
            tw4Var2.getClass();
            if (tw4Var2.g(ConnectionsManager.getInstance(yhf.w0).getCurrentTime())) {
                i = 2131750252;
            } else {
                cxc cxcVar = this.f2.f;
                i = cxcVar.current_round == cxcVar.total_rounds ? 2131750254 : 2131750253;
            }
            textView.setText(md6.M0(i, null));
            m00[] m00VarArr = this.d2;
            int min = Math.min(m00VarArr.length, this.f2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.f2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    w8d b2 = rd7.w1(this.a).b2(l);
                    if (b2 != null) {
                        m00VarArr[i2].b(b2);
                    }
                    m00 m00Var = m00VarArr[i2];
                    m00Var.d.c(oxa.j1(false, "⭐️".concat(md6.E((int) this.f2.b(i3), ',')), 0.78f, m00Var.e), z, true);
                    m00VarArr[i2].setOnClickListener(new g00(this, longValue, b));
                    i2 = i3;
                }
            }
        }
        tw4 tw4Var3 = this.f2;
        long b3 = tw4Var3.b(tw4Var3.d.gifts_per_round) + 1;
        i00 i00Var = this.W1;
        i00Var.setStarsTop(b3);
        i00Var.setTopText(md6.G(this.f2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        c1(z);
        d1(z);
        Z0(z);
        V0();
        long n = pth.n(this.f2.e.peer);
        long j = this.f2.e.acquired_count;
        if (this.j2 < j && !this.k2 && (R = LaunchActivity.R()) != null) {
            long j2 = this.i2;
            if (j2 != 0) {
                ku1 ra = ku1.ra(j2);
                ra.whenFullyVisible(new h00(ra, b));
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

    @Override // ny0
    public final void h0() {
        this.q2 = false;
        U0();
        w31.h(this.c);
    }

    @Override // ny0
    public final void j0() {
        this.q2 = true;
        U0();
        w31.a(this.c, new j00((byte) 0));
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            if (this.a2 == null || this.b2 == null || this.c2 == null) {
                return;
            }
            a1();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ww4
    public final void q(tw4 tw4Var) {
        this.f2 = tw4Var;
        e1(this.q2);
    }
}
