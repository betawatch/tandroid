// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ij8 extends FrameLayout implements c6c {
    public final TextView a;
    public y2c b;
    public final pm c;
    public final /* synthetic */ jj8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ij8(jj8 jj8Var, Context context) {
        super(context);
        this.d = jj8Var;
        int i = j6c.X5;
        qj8 qj8Var = jj8Var.t0;
        m7c.h(i, qj8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        m7c.X(textView, j6c.A6, qj8Var.getResourceProvider());
        boolean z = jj8Var.q0;
        boolean z2 = qj8Var.a;
        if (z) {
            textView.setText(on6.M0(z2 ? 2131752272 : 2131743252, null));
        } else {
            textView.setText(on6.M0(z2 ? 2131752285 : 2131743255, null));
        }
        addView(textView, zdf.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new pm(cm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        vo7 vo7Var;
        uo7 d;
        int i2;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        f6c f6cVar4;
        jj8 jj8Var = this.d;
        qj8 qj8Var = jj8Var.t0;
        int i3 = jj8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return qj8Var.getThemedColor(j6c.l8[i3]);
            }
            if (jj8Var.q0) {
                i2 = ((e) qj8Var).currentAccount;
                vo7Var = ep7.s1(i2).K3;
            } else {
                i = ((e) qj8Var).currentAccount;
                vo7Var = ep7.s1(i).L3;
            }
            return (vo7Var == null || (d = vo7Var.d(jj8Var.h)) == null) ? qj8Var.getThemedColor(j6c.l8[0]) : d.f();
        }
        int i4 = j6c.m8;
        if (cm.B(qj8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = j6c.h6;
            f6cVar4 = ((e) qj8Var).resourceProvider;
            return j6c.u0(i5, f6cVar4);
        }
        if (cm.B(qj8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = j6c.u8;
            f6cVar3 = ((e) qj8Var).resourceProvider;
            return j6c.p1(0.5f, j6c.u0(i6, f6cVar3));
        }
        int i7 = j6c.X5;
        f6cVar = ((e) qj8Var).resourceProvider;
        int u0 = j6c.u0(i7, f6cVar);
        f6cVar2 = ((e) qj8Var).resourceProvider;
        return j6c.s(u0, j6c.p1(0.7f, qj8.H0(j6c.u0(i4, f6cVar2))));
    }

    public final void b(boolean z) {
        jj8 jj8Var = this.d;
        long j = jj8Var.n;
        pm pmVar = this.c;
        if (j != 0) {
            pmVar.j(j, z);
            this.b = null;
        } else {
            pmVar.g(null, z);
            if (this.b == null) {
                this.b = new y2c(on6.M0(jj8Var.t0.a ? 2131752271 : 2131743251, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = on6.a0;
        pm pmVar = this.c;
        int M = z ? cm.M(21.0f) : (getWidth() - pmVar.s) - cm.M(21.0f);
        int height = getHeight();
        int i = pmVar.s;
        int i2 = pmVar.s;
        pmVar.setBounds(M, (height - i) / 2, on6.a0 ? cm.M(21.0f) + i2 : getWidth() - cm.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        pm pmVar = this.c;
        pmVar.k(valueOf);
        y2c y2cVar = this.b;
        if (y2cVar != null) {
            y2cVar.c((getMeasuredWidth() - this.b.j()) - cm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(j6c.k6), canvas);
        } else {
            pmVar.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // c6c
    public final void updateColors() {
        qj8 qj8Var = this.d.t0;
        setBackgroundColor(qj8Var.getThemedColor(j6c.X5));
        this.a.setTextColor(qj8Var.getThemedColor(j6c.A6));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
