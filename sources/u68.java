// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u68 extends FrameLayout implements xue {
    public final TextView a;
    public tre b;
    public final cn c;
    public final /* synthetic */ v68 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u68(v68 v68Var, Context context) {
        super(context);
        this.d = v68Var;
        int i = eve.X5;
        d78 d78Var = v68Var.t0;
        fwe.h(i, d78Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        fwe.X(textView, eve.A6, d78Var.getResourceProvider());
        boolean z = v68Var.q0;
        boolean z2 = d78Var.a;
        if (z) {
            textView.setText(md6.M0(z2 ? 2131752237 : 2131743081, null));
        } else {
            textView.setText(md6.M0(z2 ? 2131752250 : 2131743084, null));
        }
        addView(textView, f2i.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new cn(pm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        vz0 vz0Var;
        hd7 g;
        int i2;
        ave aveVar;
        ave aveVar2;
        ave aveVar3;
        ave aveVar4;
        v68 v68Var = this.d;
        d78 d78Var = v68Var.t0;
        int i3 = v68Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return d78Var.getThemedColor(eve.l8[i3]);
            }
            if (v68Var.q0) {
                i2 = ((e) d78Var).currentAccount;
                vz0Var = rd7.w1(i2).K3;
            } else {
                i = ((e) d78Var).currentAccount;
                vz0Var = rd7.w1(i).L3;
            }
            return (vz0Var == null || (g = vz0Var.g(v68Var.h)) == null) ? d78Var.getThemedColor(eve.l8[0]) : g.f();
        }
        int i4 = eve.m8;
        if (pm.B(d78Var.getThemedColor(i4)) > 0.8f) {
            int i5 = eve.h6;
            aveVar4 = ((e) d78Var).resourceProvider;
            return eve.u0(i5, aveVar4);
        }
        if (pm.B(d78Var.getThemedColor(i4)) < 0.2f) {
            int i6 = eve.u8;
            aveVar3 = ((e) d78Var).resourceProvider;
            return eve.q1(0.5f, eve.u0(i6, aveVar3));
        }
        int i7 = eve.X5;
        aveVar = ((e) d78Var).resourceProvider;
        int u0 = eve.u0(i7, aveVar);
        aveVar2 = ((e) d78Var).resourceProvider;
        return eve.s(u0, eve.q1(0.7f, d78.H0(eve.u0(i4, aveVar2))));
    }

    public final void b(boolean z) {
        v68 v68Var = this.d;
        long j = v68Var.n;
        cn cnVar = this.c;
        if (j != 0) {
            cnVar.j(j, z);
            this.b = null;
        } else {
            cnVar.i(null, z);
            if (this.b == null) {
                this.b = new tre(md6.M0(v68Var.t0.a ? 2131752236 : 2131743080, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = md6.a0;
        cn cnVar = this.c;
        int M = z ? pm.M(21.0f) : (getWidth() - cnVar.s) - pm.M(21.0f);
        int height = getHeight();
        int i = cnVar.s;
        int i2 = cnVar.s;
        cnVar.setBounds(M, (height - i) / 2, md6.a0 ? pm.M(21.0f) + i2 : getWidth() - pm.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        cn cnVar = this.c;
        cnVar.k(valueOf);
        tre treVar = this.b;
        if (treVar != null) {
            treVar.c((getMeasuredWidth() - this.b.j()) - pm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(eve.k6), canvas);
        } else {
            cnVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        d78 d78Var = this.d.t0;
        setBackgroundColor(d78Var.getThemedColor(eve.X5));
        this.a.setTextColor(d78Var.getThemedColor(eve.A6));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
