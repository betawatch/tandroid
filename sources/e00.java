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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class e00 extends wz0 implements b05 {
    public final long O1;
    public final zhc P1;
    public final rf0 Q1;
    public final xb R1;
    public final s03 S1;
    public final yz T1;
    public final j7a U1;
    public final j7a V1;
    public final j7a W1;
    public final tl5 X1;
    public final jo Y1;
    public final c00 Z1;
    public final c00[] a2;
    public final FrameLayout b2;
    public yz4 c2;
    public final d00 d2;
    public Runnable e2;
    public long f2;
    public long g2;
    public boolean h2;
    public final ip2[] i2;
    public bn j2;
    public final on0 k2;
    public final on0 l2;
    public final ip2[] m2;
    public boolean n2;
    public kjc o2;
    public boolean p2;
    public boolean q2;

    public e00(Context context, rxb rxbVar, d00 d00Var, yz4 yz4Var) {
        super(context, null, false, false, 2, rxbVar);
        ArrayList<TL_stars.TL_AuctionBidLevel> arrayList;
        this.a2 = new c00[3];
        this.h2 = true;
        this.i2 = new ip2[1];
        rz rzVar = new rz(this);
        f73 f73Var = f73.h;
        this.k2 = new on0(0, rzVar, f73Var, 380L, false);
        this.l2 = new on0(0, new rz(this), f73Var, 380L, false);
        this.m2 = new ip2[1];
        this.c2 = yz4Var;
        this.d2 = d00Var;
        long j = yz4Var.b;
        this.O1 = j;
        this.H1 = true;
        this.q1 = 0.2f;
        yz4 l = c05.c(this.a).l(j, this);
        this.S1 = new s03(new rz(this));
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        G();
        p00.T0(this.k1, context, rxbVar, l.d);
        TLRPC.User X1 = ij7.s1(this.a).X1(Long.valueOf(wkc.h(this.a).e()));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        linearLayout.setClickable(true);
        this.P1 = zhc.j(-1, linearLayout);
        yz yzVar = new yz(this, context, rxbVar);
        this.T1 = yzVar;
        yzVar.P = true;
        this.c2.e();
        yz4 yz4Var2 = this.c2;
        long j2 = yz4Var2.e.bid_amount;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yz4Var2.f;
        long j3 = (tL_starGiftAuctionState == null || (arrayList = tL_starGiftAuctionState.bid_levels) == null || arrayList.isEmpty()) ? 0L : yz4Var2.f.bid_levels.get(0).amount;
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
        yz yzVar2 = this.T1;
        yzVar2.f0 = iArr2;
        linearLayout.addView(yzVar2, x2f.t(-1, -2, 0, 0, -40, 0, -48));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        j7a j7aVar = new j7a(context, rxbVar, (byte) 2);
        this.U1 = j7aVar;
        int M = bm.M(12.0f);
        int i6 = vxb.U6;
        int u0 = vxb.u0(i6, this.H0);
        int k = hp2.k(vxb.u0(vxb.c6, this.H0), vxb.u0(i6, this.H0));
        tv9 g0 = vxb.g0(M, M, M, M, u0, k, k);
        tyb M2 = xyb.M(i6);
        j7aVar.setBackground(g0);
        xyb.j(j7aVar, g0, M2, null, rxbVar);
        j7aVar.setOnClickListener(new sz(this, b));
        ((TextView) j7aVar.c).setText(fi6.M0(2131750326, null));
        j7a j7aVar2 = new j7a(context, rxbVar, (byte) 2);
        this.V1 = j7aVar2;
        ShapeDrawable Y = vxb.Y(bm.M(12.0f), vxb.u0(i6, this.H0));
        tyb M3 = xyb.M(i6);
        j7aVar2.setBackground(Y);
        xyb.j(j7aVar2, Y, M3, null, rxbVar);
        ((TextView) j7aVar2.c).setText(fi6.M0(2131750324, null));
        j7a j7aVar3 = new j7a(context, rxbVar, (byte) 2);
        this.W1 = j7aVar3;
        ShapeDrawable Y2 = vxb.Y(bm.M(12.0f), vxb.u0(i6, this.H0));
        tyb M4 = xyb.M(i6);
        j7aVar3.setBackground(Y2);
        xyb.j(j7aVar3, Y2, M4, null, rxbVar);
        ((TextView) j7aVar3.c).setText(fi6.M0(2131750327, null));
        linearLayout2.addView(j7aVar, x2f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), x2f.l(0.0f, 10, -1));
        linearLayout2.addView(j7aVar2, x2f.l(1.0f, 0, -1));
        linearLayout2.addView(new View(context), x2f.l(0.0f, 10, -1));
        linearLayout2.addView(j7aVar3, x2f.l(1.0f, 0, -1));
        linearLayout.addView(linearLayout2, x2f.k(16.0f, 0.0f, 16.0f, 15.0f, -1, 56));
        if (l.e.acquired_count > 0) {
            dd6 dd6Var = new dd6(context, rxbVar);
            dd6Var.setGravity(17);
            dd6Var.setTextSize(1, 16.0f);
            int i7 = vxb.D6;
            xyb.X(dd6Var, i7, rxbVar);
            xyb.G(dd6Var, i7, rxbVar);
            dd6Var.setOnClickListener(new c0(this, new boolean[1], rxbVar, (byte) 7));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("*");
            spannableStringBuilder.setSpan(new bn(l.c, dd6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
            dd6Var.setText(TextUtils.concat(bm.H2(fi6.F("Gift2AuctionsItemsBought2", l.e.acquired_count, spannableStringBuilder), true, bm.M(2.6666667f), bm.M(1.0f))));
            h9f.b(dd6Var, 0.02f, 1.5f);
            linearLayout.addView(dd6Var, x2f.k(16.0f, 4.0f, 16.0f, 4.0f, -1, -2));
        }
        int i8 = vxb.F6;
        tl5 tl5Var = new tl5(context, i8, 21, 0, 0, false, true, rxbVar);
        this.X1 = tl5Var;
        linearLayout.addView(tl5Var, x2f.k(0.0f, 5.0f, 0.0f, 0.0f, -1, -2));
        jo joVar = new jo(context, false, false, false);
        this.Y1 = joVar;
        joVar.setTextSize(bm.M(12.5f));
        joVar.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        joVar.setSizeableBackground(vxb.W(0, 0, 9, 9));
        joVar.setHideBackgroundIfEmpty(true);
        tl5Var.setOnWidthUpdateListener(new uz(this, (byte) 0));
        tl5Var.addView(joVar, x2f.d(-1, 17.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
        c00 c00Var = new c00(context, rxbVar);
        this.Z1 = c00Var;
        jo joVar2 = c00Var.b;
        xyb.q(joVar2);
        joVar2.setTextColor(vxb.u0(i8, this.H0));
        c00Var.b(X1);
        linearLayout.addView(c00Var, x2f.k(0.0f, 0.0f, 0.0f, -7.0f, -1, -2));
        tl5 tl5Var2 = new tl5(context, i8, 21, 15, 0, false, false, rxbVar);
        tl5Var2.setText(fi6.M0(2131750271, null));
        linearLayout.addView(tl5Var2, x2f.o(-1, -2));
        int i9 = 0;
        while (true) {
            c00[] c00VarArr = this.a2;
            if (i9 >= c00VarArr.length) {
                break;
            }
            c00VarArr[i9] = new c00(context, rxbVar);
            int i10 = i9 + 1;
            this.a2[i9].a(i10, true, false);
            this.a2[i9].setBackground(vxb.K0(false));
            c00 c00Var2 = this.a2[i9];
            c00Var2.f = i9 < 2;
            c00Var2.setOnClickListener(new f20((byte) 1));
            linearLayout.addView(this.a2[i9], x2f.o(-1, -2));
            i9 = i10;
        }
        xb xbVar = new xb(context, true, rxbVar, (byte) 1);
        this.R1 = xbVar;
        xbVar.f();
        FrameLayout.LayoutParams d = x2f.d(-1, 48.0f, 80, 16.0f, 16.0f, 16.0f, 16.0f);
        int i11 = d.leftMargin;
        int i12 = this.s0;
        d.leftMargin = i11 + i12;
        d.rightMargin += i12;
        this.b.addView(xbVar, d);
        ag9 ag9Var = this.j1;
        int i13 = this.s0;
        ag9Var.setPadding(i13, 0, i13, bm.M(64.0f));
        this.j1.setOnItemClickListener(new m5((byte) 0));
        long j4 = l.e.bid_amount;
        yz yzVar3 = this.T1;
        if (j4 > 0) {
            yzVar3.setValue((int) j4);
        } else {
            yzVar3.setValue((int) l.e());
        }
        d1(false);
        this.j1.setOverScrollMode(2);
        rf0 rf0Var = new rf0(this.a, rxbVar, context);
        this.Q1 = rf0Var;
        rf0Var.setScaleX(0.6f);
        rf0Var.setScaleY(0.6f);
        rf0Var.setAlpha(0.0f);
        rf0Var.setEnabled(false);
        rf0Var.setClickable(false);
        this.c.addView(rf0Var, x2f.d(-2, -2.0f, 49, 0.0f, 48.0f, 0.0f, 0.0f));
        h9f.a(rf0Var);
        rf0Var.setOnClickListener(new vz(context, rxbVar, (byte) 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b2 = frameLayout;
        this.c.addView(frameLayout, x2f.e(-1, 100, 48));
        Z0();
        this.o2.O(false);
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(this.j1, getContext(), this.a, 0, true, new c(this, (byte) 10), this.H0);
        this.o2 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return fi6.M0(2131750295, null);
    }

    public final void T0() {
        boolean z = this.n2 && !this.I;
        if (this.p2 != z) {
            this.p2 = z;
            rf0 rf0Var = this.Q1;
            if (rf0Var != null) {
                rf0Var.setEnabled(z);
                rf0Var.setClickable(z);
                zs8.t(rf0Var.animate().scaleX(z ? 1.0f : 0.6f).scaleY(z ? 1.0f : 0.6f), z ? 1.0f : 0.0f, 180L);
            }
        }
    }

    public final void U0() {
        yz yzVar = this.T1;
        int value = yzVar.getValue();
        if (yzVar.getProgress() > 0.99f) {
            yzVar.g(fi6.M0(2131750273, null));
            return;
        }
        long j = value;
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j2 = tL_StarGiftAuctionUserState.bid_amount;
        if (j == j2) {
            yzVar.g(fi6.M0(2131750268, null));
            return;
        }
        if (j2 <= 0 || tL_StarGiftAuctionUserState.returned) {
            yzVar.g(null);
            return;
        }
        long j3 = j - j2;
        if (j3 > 0) {
            yzVar.g("+".concat(fi6.E(j3, ',')));
        } else {
            yzVar.g(null);
        }
    }

    public final void V0(int i) {
        this.T1.f(lm5.b(this.a, i, 3), lm5.b(this.a, i, 4), true);
        b1(this.n2);
        c1(this.n2);
        Y0(this.n2);
        U0();
    }

    public final void W0(int i) {
        if (this.q2) {
            return;
        }
        long j = this.c2.e.bid_amount;
        long j2 = j > 0 ? i - j : i;
        byte b = 0;
        if (a7b.v(this.a, false).e && a7b.v(this.a, false).n(null, false, false).amount < j2) {
            new v8b(getContext(), this.H0, j2, 14, null, null, 0L).show();
            return;
        }
        this.q2 = true;
        this.R1.setLoading(true);
        c05.c(this.a).k(this.O1, this.d2, i, new tz(this, j, b));
    }

    public final void X0() {
        FrameLayout frameLayout;
        if (this.q0 == null || this.b == null || (frameLayout = this.b2) == null) {
            return;
        }
        frameLayout.setTranslationY(Math.max(0.0f, ((this.b.getY() + r0.getBounds().top) - frameLayout.getMeasuredHeight()) + bm.M(10.0f)));
    }

    public final void Y0(boolean z) {
        long value = this.T1.getValue();
        TL_stars.TL_StarGiftAuctionUserState tL_StarGiftAuctionUserState = this.c2.e;
        long j = tL_StarGiftAuctionUserState.bid_amount;
        byte b = 0;
        byte b2 = 1;
        xb xbVar = this.R1;
        if (value == j) {
            xbVar.i(fi6.M0(2131747473, null), z, true);
            xbVar.setOnClickListener(new sz(this, b));
            return;
        }
        ip2[] ip2VarArr = this.m2;
        if (j >= value || tL_StarGiftAuctionUserState.returned) {
            xbVar.i(g9b.a1(false, fi6.a0(null, null, 2131750290, fi6.E(value, ',')), ip2VarArr), z, true);
        } else {
            xbVar.i(g9b.a1(false, fi6.a0(null, null, 2131750289, fi6.E(value - j, ',')), ip2VarArr), z, true);
        }
        xbVar.setOnClickListener(new sz(this, b2));
    }

    public final void Z0() {
        int f = hp2.f(this.k2.e, hp2.f(this.l2.e, vxb.u0(vxb.F6, this.H0), vxb.u0(vxb.k7, this.H0)), vxb.u0(vxb.dk, this.H0));
        this.X1.setTextColor(f);
        jo joVar = this.Y1;
        joVar.setTextColor(f);
        this.Z1.b.setTextColor(f);
        if (vxb.F1(joVar.getSizeableBackground(), vxb.p1(0.15f, f), false)) {
            joVar.invalidate();
        }
    }

    @Override // vy0
    public final void a0(float f) {
        super.a0(f);
        T0();
    }

    public final void a1(long j, boolean z) {
        int i = (int) j;
        ((jo) this.V1.b).c(j >= 3600 ? bm.k0(i) : bm.i0(i, true), z, true);
    }

    public final void b1(boolean z) {
        long value = this.T1.getValue();
        yz4 yz4Var = this.c2;
        int i = yz4Var.i;
        int c = yz4Var.c(ConnectionsManager.getInstance(yz4Var.a).getCurrentTime(), value);
        long max = Math.max(value, this.c2.e.bid_amount);
        c00 c00Var = this.Z1;
        c00Var.d.c(g9b.c1(false, "⭐️".concat(fi6.E((int) max, ',')), 0.78f, c00Var.e), false, true);
        if (i > 0) {
            c = Math.min(i, c);
        }
        c00Var.a(c, false, z);
        yz4 yz4Var2 = this.c2;
        TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yz4Var2.f;
        jo joVar = this.Y1;
        if (tL_starGiftAuctionState != null && c > 0 && yz4Var2.d.title != null && yz4Var2.d() == 1) {
            yz4 yz4Var3 = this.c2;
            yz4Var3.getClass();
            if (!yz4Var3.g(ConnectionsManager.getInstance(wkc.t0).getCurrentTime())) {
                yz4 yz4Var4 = this.c2;
                int i2 = yz4Var4.f.last_gift_num + c;
                if (i2 <= yz4Var4.d.availability_total) {
                    joVar.setText(this.c2.d.title + " #" + fi6.E(i2, ','));
                    return;
                }
            }
        }
        joVar.setText(null);
    }

    public final void c1(boolean z) {
        boolean z2;
        int d = this.c2.d();
        long value = this.T1.getValue();
        long j = this.c2.e.bid_amount;
        tl5 tl5Var = this.X1;
        boolean z3 = false;
        if (value <= j) {
            z2 = true;
            if (d == 2) {
                tl5Var.c(fi6.M0(2131750320, null), z);
            } else if (d == 3) {
                tl5Var.c(fi6.M0(2131750320, null), z);
            } else if (d == 1) {
                tl5Var.c(fi6.M0(2131750319, null), z);
                z2 = false;
                z3 = true;
            } else {
                tl5Var.c(fi6.M0(2131750322, null), z);
            }
            this.k2.a(z3, z);
            this.l2.a(z2, z);
        }
        tl5Var.c(fi6.M0(2131750322, null), z);
        z2 = false;
        this.k2.a(z3, z);
        this.l2.a(z2, z);
    }

    public final void d1(boolean z) {
        e Q;
        int i;
        jo joVar = (jo) this.U1.b;
        StringBuilder sb = new StringBuilder("⭐️");
        long e = (int) this.c2.e();
        sb.append(e < 1000000 ? fi6.E(e, ',') : bm.p0((int) e, 1000000));
        byte b = 0;
        joVar.c(g9b.c1(false, sb.toString(), 0.78f, this.i2), z, true);
        if (this.c2.f != null) {
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            boolean g = this.c2.g(currentTime);
            yz4 yz4Var = this.c2;
            s03 s03Var = this.S1;
            if (g) {
                long max = Math.max(0, yz4Var.f.start_date - currentTime);
                s03Var.a(max);
                a1(max, z);
            } else {
                long max2 = Math.max(0, yz4Var.f.next_round_at - currentTime);
                s03Var.a(max2);
                a1(max2, z);
            }
            bn bnVar = this.j2;
            j7a j7aVar = this.W1;
            if (bnVar == null && this.c2.d.sticker != null) {
                this.j2 = new bn(this.c2.d.sticker.id, ((jo) j7aVar.b).getPaint().getFontMetricsInt());
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (this.j2 != null) {
                spannableStringBuilder.append((CharSequence) "* ");
                spannableStringBuilder.setSpan(this.j2, 0, 1, 33);
            }
            spannableStringBuilder.append((CharSequence) fi6.E(this.c2.f.gifts_left, ','));
            ((jo) j7aVar.b).c(spannableStringBuilder, z, true);
            TextView textView = (TextView) this.V1.c;
            yz4 yz4Var2 = this.c2;
            yz4Var2.getClass();
            if (yz4Var2.g(ConnectionsManager.getInstance(wkc.t0).getCurrentTime())) {
                i = 2131750323;
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = this.c2.f;
                i = tL_starGiftAuctionState.current_round == tL_starGiftAuctionState.total_rounds ? 2131750325 : 2131750324;
            }
            textView.setText(fi6.M0(i, null));
            c00[] c00VarArr = this.a2;
            int min = Math.min(c00VarArr.length, this.c2.f.top_bidders.size());
            if (min > 0) {
                int i2 = 0;
                while (i2 < min) {
                    int i3 = i2 + 1;
                    Long l = this.c2.f.top_bidders.get(i2);
                    long longValue = l.longValue();
                    TLRPC.User X1 = ij7.s1(this.a).X1(l);
                    if (X1 != null) {
                        c00VarArr[i2].b(X1);
                    }
                    c00 c00Var = c00VarArr[i2];
                    c00Var.d.c(g9b.c1(false, "⭐️".concat(fi6.E((int) this.c2.b(i3), ',')), 0.78f, c00Var.e), z, true);
                    c00VarArr[i2].setOnClickListener(new wz(this, longValue, b));
                    i2 = i3;
                }
            }
        }
        yz4 yz4Var3 = this.c2;
        long b2 = yz4Var3.b(yz4Var3.d.gifts_per_round) + 1;
        yz yzVar = this.T1;
        yzVar.setStarsTop(b2);
        yzVar.setTopText(fi6.G(this.c2.d.gifts_per_round, "StarsReactionTopX", new Object[0]));
        b1(z);
        c1(z);
        Y0(z);
        U0();
        long n = ri3.n(this.c2.e.peer);
        long j = this.c2.e.acquired_count;
        if (this.g2 < j && !this.h2 && (Q = LaunchActivity.Q()) != null) {
            long j2 = this.f2;
            if (j2 != 0) {
                gw1 da = gw1.da(j2);
                da.whenFullyVisible(new xz(da, b));
                Q.presentFragment(da);
                Runnable runnable = this.e2;
                if (runnable != null) {
                    runnable.run();
                }
                dismiss();
            }
        }
        if (n != 0) {
            this.f2 = n;
        }
        this.g2 = j;
        this.h2 = false;
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        c05.c(this.a).n(this.O1, this);
        this.S1.b();
        super.dismiss();
    }

    @Override // vy0
    public final void g0() {
        this.n2 = false;
        T0();
        e41.h(this.c);
    }

    @Override // vy0
    public final void i0() {
        this.n2 = true;
        T0();
        e41.a(this.c, new zz((byte) 0));
    }

    @Override // vy0
    public final void l0() {
        super.l0();
        try {
            if (this.X1 == null || this.Y1 == null || this.Z1 == null) {
                return;
            }
            Z0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // b05
    public final void q(yz4 yz4Var) {
        this.c2 = yz4Var;
        d1(this.n2);
    }
}
