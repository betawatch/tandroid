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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class js0 extends FrameLayout {
    public final pab E;
    public final v8 F;
    public final g61 G;
    public final yy5 H;
    public boolean I;
    public boolean J;
    public final gs0 K;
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
    public idb a;
    public final /* synthetic */ lna a0;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public final bs0 f;
    public final khc h;
    public final ee3 n;
    public final ipa r;
    public final ds0 s;
    public final es0 w;
    public final is0 x;
    public final fs0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js0(lna lnaVar, Context context) {
        super(context);
        this.a0 = lnaVar;
        this.d = Utilities.j(fma.p1, 6, 2);
        this.e = Utilities.j(fma.p1, 6, 2);
        byte b = 0;
        this.I = false;
        this.J = false;
        this.W = new Rect();
        khc khcVar = new khc();
        this.h = khcVar;
        byte b2 = 1;
        khcVar.O = new as0(this, b2);
        khcVar.x1(this.d);
        ee3 ee3Var = new ee3();
        this.n = ee3Var;
        ee3Var.n(280L);
        ee3Var.o(n63.h);
        ee3Var.m = false;
        bs0 bs0Var = new bs0(this, context);
        this.f = bs0Var;
        bs0Var.setScrollingTouchSlop(1);
        bs0Var.setPinnedSectionOffsetY(-ul.M(2.0f));
        bs0Var.setPadding(0, 0, 0, 0);
        bs0Var.setItemAnimator(null);
        bs0Var.setClipToPadding(false);
        bs0Var.setSectionsType(2);
        bs0Var.setLayoutManager(khcVar);
        addView(bs0Var, n0f.c(-1.0f, -1));
        bs0Var.i(new cs0(this, b));
        bs0Var.setOnItemClickListener(new u(this, (byte) 7));
        bs0Var.setOnItemLongClickListener(new wh0(this, (byte) 10));
        ipa ipaVar = new ipa(context, null);
        this.r = ipaVar;
        ds0 ds0Var = new ds0(this, b);
        this.s = ds0Var;
        ipaVar.setLayoutManager(ds0Var);
        ipaVar.i(new cs0(this, b2));
        ds0Var.x1(this.e);
        ipaVar.setVisibility(8);
        addView(ipaVar, n0f.c(-1.0f, -1));
        es0 es0Var = new es0(this, context);
        this.w = es0Var;
        bs0Var.setAdapter(es0Var);
        is0 is0Var = new is0(this, getContext());
        es0Var.f = is0Var;
        this.x = is0Var;
        ipaVar.setAdapter(is0Var);
        fs0 fs0Var = new fs0(this, context);
        this.y = fs0Var;
        fs0Var.x = false;
        pab pabVar = new pab(context, fs0Var, 1, null);
        this.E = pabVar;
        pabVar.setVisibility(8);
        pabVar.setAnimateLayoutChange(true);
        addView(pabVar, n0f.c(-1.0f, -1));
        pabVar.setOnTouchListener(new r8((byte) 18));
        pabVar.e(true, false);
        pabVar.b.setVisibility(8);
        pabVar.d.setText(fg6.M0(2131746373, null));
        pabVar.e.setText(fg6.G(qh7.s1(lnaVar.b).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = fg6.M0(2131746377, null);
        g61 g61Var = pabVar.f;
        g61Var.i(M0, false, true);
        g61Var.setVisibility(0);
        g61Var.setOnClickListener(new zr0(this, b));
        v8 v8Var = new v8(this, context);
        this.F = v8Var;
        int i = svb.y6;
        nvb nvbVar = lnaVar.c;
        qwb.X(v8Var, i, nvbVar);
        v8Var.setText(fg6.M0(2131746378, null));
        v8Var.setTextSize(1, 14.0f);
        v8Var.setTextAlignment(4);
        v8Var.setGravity(17);
        v8Var.setTypeface(ul.o());
        LinearLayout.LayoutParams t = n0f.t(yt7.u2, -2, 17, 0, 17, 0, 12);
        gwb gwbVar = pabVar.a;
        gwbVar.addView(v8Var, t);
        g61 g61Var2 = new g61(nvbVar, context, false);
        this.G = g61Var2;
        g61Var2.setMinWidth(ul.M(200.0f));
        gwbVar.addView(g61Var2, n0f.r(-2, 44, 17));
        pabVar.addView(fs0Var, 0, n0f.c(-1.0f, -1));
        bs0Var.setEmptyView(pabVar);
        bs0Var.X1 = true;
        bs0Var.Y1 = false;
        yy5 yy5Var = new yy5(new v20(this, b2));
        this.H = yy5Var;
        yy5Var.h(bs0Var);
        gs0 gs0Var = new gs0(context, nvbVar);
        this.K = gs0Var;
        addView(gs0Var, n0f.e(-1, -2, 48));
    }

    public final void a() {
        if (this.b) {
            float f = this.c;
            ipa ipaVar = this.r;
            bs0 bs0Var = this.f;
            if (f != 1.0f) {
                if (f == 0.0f) {
                    this.b = false;
                    ipaVar.setVisibility(8);
                    bs0Var.invalidate();
                    return;
                }
                byte b = 1;
                boolean z = f > 0.2f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f, z ? 1.0f : 0.0f);
                ofFloat.addUpdateListener(new ff0(this, b));
                ofFloat.addListener(new a8((byte) 7, (Object) this, z));
                ofFloat.setInterpolator(n63.f);
                ofFloat.setDuration(200L);
                ofFloat.start();
                return;
            }
            this.b = false;
            int i = this.e;
            this.d = i;
            this.a0.E = i;
            fma.E(i);
            es0 es0Var = this.w;
            int b2 = es0Var.b();
            ipaVar.setVisibility(8);
            int i2 = this.d;
            khc khcVar = this.h;
            khcVar.x1(i2);
            bs0Var.c0();
            bs0Var.invalidate();
            if (es0Var.b() == b2) {
                ul.X3(bs0Var);
            } else {
                es0Var.f();
            }
            int i3 = this.T;
            if (i3 >= 0) {
                View m = this.s.m(i3);
                if (m != null) {
                    this.U = m.getTop();
                }
                khcVar.g1(this.T, (-bs0Var.getPaddingTop()) + this.U);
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
        ipa ipaVar = this.r;
        ipaVar.setVisibility(0);
        ipaVar.setAdapter(this.x);
        ipaVar.setPadding(ipaVar.getPaddingLeft(), 0, ipaVar.getPaddingRight(), this.K.getMeasuredHeight() + ul.M(42.0f));
        ds0 ds0Var = this.s;
        ds0Var.x1(j);
        ipaVar.c0();
        ds0Var.O = new as0(this, (byte) 0);
        ul.X3(this.f);
        this.b = true;
        this.c = 0.0f;
        int i2 = this.T;
        if (i2 >= 0) {
            ds0Var.g1(i2, this.U - ipaVar.getPaddingTop());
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
        idb idbVar = this.a;
        int size = idbVar == null ? 0 : idbVar.i.size();
        idb idbVar2 = this.a;
        byte b = 1;
        boolean z = idbVar2 == null || TextUtils.isEmpty(idbVar2.E);
        int i3 = size > 0 ? 0 : 8;
        gs0 gs0Var = this.K;
        gs0Var.setVisibility(i3);
        String M02 = z ? fg6.M0(2131746370, null) : fg6.a0(null, null, 2131746369, jbc.F0(this.a.E, null, null, false));
        String M03 = fg6.M0(2131746392, null);
        k00 k00Var = new k00(this, (byte) 25);
        if (z) {
            i = 2131746372;
        } else {
            if (size > 0) {
                M0 = null;
                tic ticVar = (!z || size <= 0) ? new tic((byte) 4, this, z) : null;
                g61 g61Var = (g61) gs0Var.e;
                ((TextView) gs0Var.b).setText(M02);
                wb wbVar = (wb) gs0Var.c;
                wbVar.i(M03, false, true);
                wbVar.setOnClickListener(new k1(k00Var, (byte) 19));
                v8 v8Var = (v8) gs0Var.d;
                if (M0 != null) {
                    v8Var.setVisibility(8);
                    g61Var.setVisibility(8);
                } else {
                    v8Var.setVisibility(0);
                    g61Var.setVisibility(0);
                    g61Var.i(M0, false, true);
                    g61Var.setOnClickListener(new k1(ticVar, (byte) 20));
                }
                v8 v8Var2 = this.F;
                g61 g61Var2 = this.G;
                pab pabVar = this.E;
                if (z) {
                    pabVar.d.setVisibility(8);
                    pabVar.e.setText(fg6.a0(null, null, 2131746369, jbc.F0(this.a.E, null, null, false)));
                    pabVar.f.i(fg6.M0(2131746377, null), false, true);
                    v8Var2.setVisibility(0);
                    g61Var2.setVisibility(0);
                    g61Var2.i(fg6.M0(2131746371, null), false, true);
                    g61Var2.setOnClickListener(new zr0(this, b));
                } else {
                    pabVar.d.setVisibility(0);
                    pabVar.d.setText(fg6.M0(2131746373, null));
                    pabVar.e.setText(fg6.G(qh7.s1(i2).n4.D2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
                    pabVar.f.i(fg6.M0(2131746377, null), false, true);
                    v8Var2.setVisibility(8);
                    g61Var2.setVisibility(8);
                }
                pabVar.f.setVisibility(this.w.b() >= qh7.s1(i2).n4.D2.f() ? 8 : 0);
            }
            i = 2131746371;
        }
        M0 = fg6.M0(i, null);
        if (z) {
        }
        g61 g61Var3 = (g61) gs0Var.e;
        ((TextView) gs0Var.b).setText(M02);
        wb wbVar2 = (wb) gs0Var.c;
        wbVar2.i(M03, false, true);
        wbVar2.setOnClickListener(new k1(k00Var, (byte) 19));
        v8 v8Var3 = (v8) gs0Var.d;
        if (M0 != null) {
        }
        v8 v8Var22 = this.F;
        g61 g61Var22 = this.G;
        pab pabVar2 = this.E;
        if (z) {
        }
        pabVar2.f.setVisibility(this.w.b() >= qh7.s1(i2).n4.D2.f() ? 8 : 0);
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
        bs0 bs0Var = this.f;
        bs0Var.setPadding(bs0Var.getPaddingLeft(), bs0Var.g3, bs0Var.getPaddingRight(), this.K.getMeasuredHeight() + ul.M(42.0f));
    }

    public void setList(idb idbVar) {
        if (this.a != idbVar) {
            this.I = false;
            this.J = false;
            this.d = this.a0.E;
        }
        this.a = idbVar;
        es0 es0Var = this.w;
        es0Var.e = idbVar;
        if (es0Var != es0Var.s.x) {
            es0Var.M();
        }
        es0Var.f();
        is0 is0Var = this.x;
        is0Var.e = idbVar;
        if (is0Var != is0Var.s.x) {
            is0Var.M();
        }
        is0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, ul.M(280.0f)))) / 2.0f;
        this.E.setTranslationY(f);
        this.y.setTranslationY(-f);
    }
}
