// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class es0 extends FrameLayout {
    public final gab E;
    public final u8 F;
    public final b61 G;
    public final ty5 H;
    public boolean I;
    public boolean J;
    public final bs0 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public float Q;
    public float R;
    public boolean S;
    public int T;
    public int U;
    public int V;
    public final Rect W;
    public zcb a;
    public final /* synthetic */ zma a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final wr0 f;
    public final dhc h;
    public final yd3 n;
    public final woa r;
    public final yr0 s;
    public final zr0 w;
    public final ds0 x;
    public final as0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public es0(zma zmaVar, Context context) {
        super(context);
        this.a0 = zmaVar;
        this.d = Utilities.j(tla.p1, 6, 2);
        this.e = Utilities.j(tla.p1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        dhc dhcVar = new dhc();
        this.h = dhcVar;
        byte b2 = 1;
        dhcVar.O = new vr0(this, b2);
        dhcVar.x1(this.d);
        yd3 yd3Var = new yd3();
        this.n = yd3Var;
        yd3Var.n(280L);
        yd3Var.o(j63.h);
        yd3Var.m = false;
        wr0 wr0Var = new wr0(this, context);
        this.f = wr0Var;
        wr0Var.setScrollingTouchSlop(1);
        wr0Var.setPinnedSectionOffsetY(-pl.M(2.0f));
        wr0Var.setPadding(0, 0, 0, 0);
        wr0Var.setItemAnimator(null);
        wr0Var.setClipToPadding(false);
        wr0Var.setSectionsType(2);
        wr0Var.setLayoutManager(dhcVar);
        addView(wr0Var, j0f.c(-1.0f, -1));
        wr0Var.i(new xr0(this, b));
        wr0Var.setOnItemClickListener(new u(this, (byte) 7));
        wr0Var.setOnItemLongClickListener(new bh0(this, (byte) 11));
        woa woaVar = new woa(context, null);
        this.r = woaVar;
        yr0 yr0Var = new yr0(this, b);
        this.s = yr0Var;
        woaVar.setLayoutManager(yr0Var);
        woaVar.i(new xr0(this, b2));
        yr0Var.x1(this.e);
        woaVar.setVisibility(8);
        addView(woaVar, j0f.c(-1.0f, -1));
        zr0 zr0Var = new zr0(this, context);
        this.w = zr0Var;
        wr0Var.setAdapter(zr0Var);
        ds0 ds0Var = new ds0(this, getContext());
        zr0Var.f = ds0Var;
        this.x = ds0Var;
        woaVar.setAdapter(ds0Var);
        as0 as0Var = new as0(this, context);
        this.y = as0Var;
        as0Var.x = false;
        gab gabVar = new gab(context, as0Var, 1, null);
        this.E = gabVar;
        gabVar.setVisibility(8);
        gabVar.setAnimateLayoutChange(true);
        addView(gabVar, j0f.c(-1.0f, -1));
        gabVar.setOnTouchListener(new q8((byte) 18));
        gabVar.e(true, false);
        gabVar.b.setVisibility(8);
        gabVar.d.setText(ag6.M0(2131746372, null));
        gabVar.e.setText(ag6.G(kh7.s1(zmaVar.b).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = ag6.M0(2131746376, null);
        b61 b61Var = gabVar.f;
        b61Var.i(M0, false, true);
        b61Var.setVisibility(0);
        b61Var.setOnClickListener(new ur0(this, b));
        u8 u8Var = new u8(this, context);
        this.F = u8Var;
        int i = lvb.y6;
        hvb hvbVar = zmaVar.c;
        jwb.X(u8Var, i, hvbVar);
        u8Var.setText(ag6.M0(2131746377, null));
        u8Var.setTextSize(1, 14.0f);
        u8Var.setTextAlignment(4);
        u8Var.setGravity(17);
        u8Var.setTypeface(pl.o());
        LinearLayout.LayoutParams t = j0f.t(rt7.u2, -2, 17, 0, 17, 0, 12);
        zvb zvbVar = gabVar.a;
        zvbVar.addView(u8Var, t);
        b61 b61Var2 = new b61(hvbVar, context, false);
        this.G = b61Var2;
        b61Var2.setMinWidth(pl.M(200.0f));
        zvbVar.addView(b61Var2, j0f.r(-2, 44, 17));
        gabVar.addView(as0Var, 0, j0f.c(-1.0f, -1));
        wr0Var.setEmptyView(gabVar);
        wr0Var.X1 = true;
        wr0Var.Y1 = false;
        ty5 ty5Var = new ty5(new q20(this, b2));
        this.H = ty5Var;
        ty5Var.h(wr0Var);
        bs0 bs0Var = new bs0(context, hvbVar);
        this.K = bs0Var;
        addView(bs0Var, j0f.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            woa woaVar = this.r;
            wr0 wr0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    woaVar.setVisibility(8);
                    wr0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new af0(this, b));
                ofFloat.addListener(new z7((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(j63.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            tla.E(i);
            zr0 zr0Var = this.w;
            int b2 = zr0Var.b();
            woaVar.setVisibility(8);
            int i2 = this.d;
            dhc dhcVar = this.h;
            dhcVar.x1(i2);
            wr0Var.c0();
            wr0Var.invalidate();
            if (zr0Var.b() == b2) {
                pl.X3(wr0Var);
            } else {
                zr0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                dhcVar.g1(this.T, (-wr0Var.getPaddingTop()) + this.U);
            }
        }
    }

    public final void b(boolean z) {
        if (this.b || this.a0.H.F1) {
            return;
        }
        int i = this.d + (!z ? 1 : -1);
        if (i > 6) {
            i = !z ? 9 : 6;
        }
        int j = Utilities.j(i, 6, this.I ? 1 : 2);
        this.e = j;
        if (j == this.d || this.I) {
            return;
        }
        woa woaVar = this.r;
        woaVar.setVisibility(0);
        woaVar.setAdapter(this.x);
        woaVar.setPadding(woaVar.getPaddingLeft(), 0, woaVar.getPaddingRight(), this.K.getMeasuredHeight() + pl.M(42.0f));
        yr0 yr0Var = this.s;
        yr0Var.x1(j);
        woaVar.c0();
        yr0Var.O = new vr0(this, (byte) 0);
        pl.X3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            yr0Var.g1(i2, this.U - woaVar.getPaddingTop());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        int i;
        String M0;
        int i2 = this.a0.b;
        zcb zcbVar = this.a;
        int size = zcbVar == null ? 0 : zcbVar.i.size();
        zcb zcbVar2 = this.a;
        byte b = 1;
        boolean z = zcbVar2 == null || TextUtils.isEmpty(zcbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        bs0 bs0Var = this.K;
        bs0Var.setVisibility(i3);
        String M02 = z ? ag6.M0(2131746369, null) : ag6.a0(null, null, 2131746368, dbc.F0(this.a.E, null, null));
        String M03 = ag6.M0(2131746391, null);
        f00 f00Var = new f00(this, (byte) 25);
        if (z) {
            i = 2131746371;
        } else {
            if (size > 0) {
                M0 = null;
                mic micVar = (!z || size <= 0) ? new mic((byte) 4, this, z) : null;
                b61 b61Var = (b61) bs0Var.e;
                ((TextView) bs0Var.b).setText(M02);
                ub ubVar = (ub) bs0Var.c;
                ubVar.i(M03, false, true);
                ubVar.setOnClickListener(new k1(f00Var, (byte) 19));
                u8 u8Var = (u8) bs0Var.d;
                if (M0 != null) {
                    u8Var.setVisibility(8);
                    b61Var.setVisibility(8);
                } else {
                    u8Var.setVisibility(0);
                    b61Var.setVisibility(0);
                    b61Var.i(M0, false, true);
                    b61Var.setOnClickListener(new k1(micVar, (byte) 20));
                }
                u8 u8Var2 = this.F;
                b61 b61Var2 = this.G;
                gab gabVar = this.E;
                if (z) {
                    gabVar.d.setVisibility(8);
                    gabVar.e.setText(ag6.a0(null, null, 2131746368, dbc.F0(this.a.E, null, null)));
                    gabVar.f.i(ag6.M0(2131746376, null), false, true);
                    u8Var2.setVisibility(0);
                    b61Var2.setVisibility(0);
                    b61Var2.i(ag6.M0(2131746370, null), false, true);
                    b61Var2.setOnClickListener(new ur0(this, b));
                } else {
                    gabVar.d.setVisibility(0);
                    gabVar.d.setText(ag6.M0(2131746372, null));
                    gabVar.e.setText(ag6.G(kh7.s1(i2).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    gabVar.f.i(ag6.M0(2131746376, null), false, true);
                    u8Var2.setVisibility(8);
                    b61Var2.setVisibility(8);
                }
                gabVar.f.setVisibility(this.w.b() >= kh7.s1(i2).n4.D2.f() ? 8 : 0);
            }
            i = 2131746370;
        }
        M0 = ag6.M0(i, null);
        if (z) {
        }
        b61 b61Var3 = (b61) bs0Var.e;
        ((TextView) bs0Var.b).setText(M02);
        ub ubVar2 = (ub) bs0Var.c;
        ubVar2.i(M03, false, true);
        ubVar2.setOnClickListener(new k1(f00Var, (byte) 19));
        u8 u8Var3 = (u8) bs0Var.d;
        if (M0 != null) {
        }
        u8 u8Var22 = this.F;
        b61 b61Var22 = this.G;
        gab gabVar2 = this.E;
        if (z) {
        }
        gabVar2.f.setVisibility(this.w.b() >= kh7.s1(i2).n4.D2.f() ? 8 : 0);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.r) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        wr0 wr0Var = this.f;
        wr0Var.setPadding(wr0Var.getPaddingLeft(), wr0Var.f3, wr0Var.getPaddingRight(), this.K.getMeasuredHeight() + pl.M(42.0f));
    }

    public void setList(zcb zcbVar) {
        if (this.a != zcbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = zcbVar;
        zr0 zr0Var = this.w;
        zr0Var.e = zcbVar;
        if (zr0Var != zr0Var.s.x) {
            zr0Var.M();
        }
        zr0Var.f();
        ds0 ds0Var = this.x;
        ds0Var.e = zcbVar;
        if (ds0Var != ds0Var.s.x) {
            ds0Var.M();
        }
        ds0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, pl.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
