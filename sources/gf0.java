// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class gf0 extends LinearLayout implements as7 {
    public final int a;
    public final stb b;
    public final TextView c;
    public final oa6 d;
    public xj e;
    public final no2[] f;
    public boolean h;
    public boolean n;

    public gf0(Context context, int i, xj xjVar, stb stbVar) {
        super(context);
        this.f = new no2[1];
        this.a = i;
        this.b = stbVar;
        this.e = xjVar;
        setOrientation(1);
        setPadding(pl.M(18.0f), pl.M(9.0f), pl.M(18.0f), pl.M(9.0f));
        int M = pl.M(24.0f);
        int i2 = wtb.wj;
        Drawable b0 = wtb.b0(M, wtb.v0(i2, stbVar));
        qub M2 = uub.M(i2);
        setBackground(b0);
        uub.j(this, b0, M2, null, stbVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        uub.X(textView, wtb.yj, stbVar);
        textView.setGravity(17);
        addView(textView, sye.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        oa6 oa6Var = new oa6(context, stbVar);
        this.d = oa6Var;
        oa6Var.setTextSize(1, 12.0f);
        oa6Var.setText(pl.G2(pl.P2(qf6.M0(2131750066, null), -1, 0, new ff0(context, stbVar, (byte) 0), null), true, pl.M(2.6666667f), pl.M(1.0f)));
        oa6Var.setGravity(17);
        addView(oa6Var, sye.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = xj.b;
        setPadding(pl.M(14.0f), pl.M(7.0f), pl.M(12.0f), pl.M(7.0f));
        int M = pl.M(18.0f);
        int i = wtb.h5;
        stb stbVar = this.b;
        ShapeDrawable b0 = wtb.b0(M, wtb.v0(i, stbVar));
        qub M2 = uub.M(i);
        setBackground(b0);
        uub.j(this, b0, M2, null, stbVar);
        setElevation(pl.M(2.0f));
        int i2 = wtb.G6;
        TextView textView = this.c;
        uub.X(textView, i2, stbVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        xj xjVar = xj.b;
        wj j = (this.h || (this.n && this.e == xjVar)) ? wj.j(c.D(this.a).A(), xjVar) : c3b.u(this.a, this.e).p();
        if (this.h) {
            this.c.setText(pl.G2(f5b.b1(true, qf6.a0(null, null, 2131749563, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, pl.M(2.0f), pl.M(0.5f)));
            return;
        }
        xj xjVar2 = this.e;
        if (xjVar2 == xj.a) {
            this.c.setText(f5b.b1(false, qf6.a0(null, null, 2131750067, qf6.E(j.a(), ',')), 0.6f, null));
            oa6 oa6Var = this.d;
            int i = wtb.xj;
            uub.X(oa6Var, i, this.b);
            uub.G(this.d, i, this.b);
            this.d.setText(pl.G2(pl.P2(qf6.M0(2131750066, null), -1, 0, new f00(this, (byte) 9), null), true, pl.M(2.6666667f), pl.M(1.0f)));
            return;
        }
        if (xjVar2 == xjVar) {
            this.c.setText(f5b.b1(true, pl.U2(qf6.a0(null, null, 2131750065, this.n ? j.o(2).d() : j.b())), 0.6f, this.f));
            this.f[0].a(wtb.xj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            bj0.h();
            sb.append(bj0.f("USD", 2, (long) (j.c() * ah7.s1(this.a).n4.k.i * 100.0d), false));
            oa6 oa6Var2 = this.d;
            int i2 = wtb.yj;
            int i3 = wtb.wj;
            tub tubVar = uub.a;
            uub.m(oa6Var2, i2, i3, 3, 0.33f, this.b);
            uub.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.z3) {
            if (i != es7.c4) {
                return;
            }
            if (!this.h && !this.n) {
                return;
            }
        }
        b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return isEnabled() && super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        int i = this.a;
        es7.f(i).b(this, es7.z3);
        es7.f(i).b(this, es7.D3);
        es7.f(i).b(this, es7.c4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        es7.f(i).n(this, es7.z3);
        es7.f(i).n(this, es7.D3);
        es7.f(i).n(this, es7.c4);
    }

    public gf0(int i, stb stbVar, Context context) {
        this(context, i, xj.a, stbVar);
    }
}
