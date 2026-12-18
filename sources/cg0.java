// default package

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cg0 extends LinearLayout implements r18 {
    public final int a;
    public final f6c b;
    public final TextView c;
    public final mi6 d;
    public kk e;
    public final mq2[] f;
    public boolean h;
    public boolean n;

    public cg0(Context context, int i, kk kkVar, f6c f6cVar) {
        super(context);
        this.f = new mq2[1];
        this.a = i;
        this.b = f6cVar;
        this.e = kkVar;
        setOrientation(1);
        setPadding(cm.M(18.0f), cm.M(9.0f), cm.M(18.0f), cm.M(9.0f));
        int M = cm.M(24.0f);
        int i2 = j6c.oj;
        Drawable Y = j6c.Y(M, j6c.u0(i2, f6cVar));
        i7c M2 = m7c.M(i2);
        setBackground(Y);
        m7c.j(this, Y, M2, null, f6cVar);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 13.0f);
        m7c.X(textView, j6c.qj, f6cVar);
        textView.setGravity(17);
        addView(textView, zdf.q(-2, -2, 0.0f, 17, 0, 0, 0, 0));
        mi6 mi6Var = new mi6(context, f6cVar);
        this.d = mi6Var;
        mi6Var.setTextSize(1, 12.0f);
        mi6Var.setText(cm.H2(cm.Q2(on6.M0(2131750040, null), -1, 0, new bg0(context, f6cVar, (byte) 0), null), true, cm.M(2.6666667f), cm.M(1.0f)));
        mi6Var.setGravity(17);
        addView(mi6Var, zdf.q(-2, -2, 0.0f, 17, 0, 1, 0, 0));
        b();
    }

    public final void a() {
        this.h = true;
        this.e = kk.b;
        setPadding(cm.M(14.0f), cm.M(7.0f), cm.M(12.0f), cm.M(7.0f));
        int M = cm.M(18.0f);
        int i = j6c.b5;
        f6c f6cVar = this.b;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i, f6cVar));
        i7c M2 = m7c.M(i);
        setBackground(Y);
        m7c.j(this, Y, M2, null, f6cVar);
        setElevation(cm.M(2.0f));
        int i2 = j6c.A6;
        TextView textView = this.c;
        m7c.X(textView, i2, f6cVar);
        textView.setTextSize(1, 14.0f);
        this.d.setVisibility(8);
        int i3 = this.a;
        if (c.D(i3).A() == 0) {
            c.D(i3).M();
        }
        b();
    }

    public final void b() {
        kk kkVar = kk.b;
        jk j = (this.h || (this.n && this.e == kkVar)) ? jk.j(c.D(this.a).A(), kkVar) : afb.u(this.a, this.e).p();
        if (this.h) {
            this.c.setText(cm.H2(fhb.j1(true, on6.a0(null, null, 2131749514, "⭐️ ".concat(j.o(2).d())), 0.85f, this.f), true, cm.M(2.0f), cm.M(0.5f)));
            return;
        }
        kk kkVar2 = this.e;
        byte b = 10;
        if (kkVar2 == kk.a) {
            this.c.setText(fhb.j1(false, on6.a0(null, null, 2131750041, on6.E(j.a(), ',')), 0.6f, null));
            mi6 mi6Var = this.d;
            int i = j6c.pj;
            m7c.X(mi6Var, i, this.b);
            m7c.G(this.d, i, this.b);
            this.d.setText(cm.H2(cm.Q2(on6.M0(2131750040, null), -1, 0, new a00(this, b), null), true, cm.M(2.6666667f), cm.M(1.0f)));
            return;
        }
        if (kkVar2 == kkVar) {
            this.c.setText(fhb.j1(true, cm.V2(on6.a0(null, null, 2131750039, this.n ? j.o(2).d() : j.b())), 0.6f, this.f));
            this.f[0].a(j6c.pj);
            StringBuilder sb = new StringBuilder(10);
            sb.append('~');
            yj0.h();
            sb.append(yj0.f("USD", 2, (long) (j.c() * ep7.s1(this.a).q4.k.i * 100.0d), false));
            mi6 mi6Var2 = this.d;
            int i2 = j6c.qj;
            int i3 = j6c.oj;
            l7c l7cVar = m7c.a;
            m7c.m(mi6Var2, i2, i3, 3, 0.33f, this.b);
            m7c.n(this.d, 2, i2, i3, 3, 0.33f, this.b);
            this.d.setText(sb);
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.B3) {
            if (i != v18.e4) {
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
        v18.f(i).b(this, v18.B3);
        v18.f(i).b(this, v18.F3);
        v18.f(i).b(this, v18.e4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.a;
        v18.f(i).n(this, v18.B3);
        v18.f(i).n(this, v18.F3);
        v18.f(i).n(this, v18.e4);
    }

    public cg0(int i, f6c f6cVar, Context context) {
        this(context, i, kk.a, f6cVar);
    }
}
