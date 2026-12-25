// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class uj8 extends FrameLayout implements w6c {
    public final TextView a;
    public t3c b;
    public final pn c;
    public final /* synthetic */ vj8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj8(vj8 vj8Var, Context context) {
        super(context);
        this.d = vj8Var;
        int i = d7c.X5;
        ck8 ck8Var = vj8Var.t0;
        f8c.h(i, ck8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        f8c.X(textView, d7c.A6, ck8Var.getResourceProvider());
        boolean z = vj8Var.q0;
        boolean z2 = ck8Var.a;
        if (z) {
            textView.setText(uo6.M0(z2 ? 2131752237 : 2131743179, null));
        } else {
            textView.setText(uo6.M0(z2 ? 2131752250 : 2131743182, null));
        }
        addView(textView, eff.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new pn(cn.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        tp7 tp7Var;
        sp7 d;
        int i2;
        z6c z6cVar;
        z6c z6cVar2;
        z6c z6cVar3;
        z6c z6cVar4;
        vj8 vj8Var = this.d;
        ck8 ck8Var = vj8Var.t0;
        int i3 = vj8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return ck8Var.getThemedColor(d7c.l8[i3]);
            }
            if (vj8Var.q0) {
                i2 = ((e) ck8Var).currentAccount;
                tp7Var = cq7.w1(i2).K3;
            } else {
                i = ((e) ck8Var).currentAccount;
                tp7Var = cq7.w1(i).L3;
            }
            return (tp7Var == null || (d = tp7Var.d(vj8Var.h)) == null) ? ck8Var.getThemedColor(d7c.l8[0]) : d.f();
        }
        int i4 = d7c.m8;
        if (cn.B(ck8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = d7c.h6;
            z6cVar4 = ((e) ck8Var).resourceProvider;
            return d7c.u0(i5, z6cVar4);
        }
        if (cn.B(ck8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = d7c.u8;
            z6cVar3 = ((e) ck8Var).resourceProvider;
            return d7c.q1(0.5f, d7c.u0(i6, z6cVar3));
        }
        int i7 = d7c.X5;
        z6cVar = ((e) ck8Var).resourceProvider;
        int u0 = d7c.u0(i7, z6cVar);
        z6cVar2 = ((e) ck8Var).resourceProvider;
        return d7c.s(u0, d7c.q1(0.7f, ck8.H0(d7c.u0(i4, z6cVar2))));
    }

    public final void b(boolean z) {
        vj8 vj8Var = this.d;
        long j = vj8Var.n;
        pn pnVar = this.c;
        if (j != 0) {
            pnVar.j(j, z);
            this.b = null;
        } else {
            pnVar.g(null, z);
            if (this.b == null) {
                this.b = new t3c(uo6.M0(vj8Var.t0.a ? 2131752236 : 2131743178, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = uo6.a0;
        pn pnVar = this.c;
        int M = z ? cn.M(21.0f) : (getWidth() - pnVar.s) - cn.M(21.0f);
        int height = getHeight();
        int i = pnVar.s;
        int i2 = pnVar.s;
        pnVar.setBounds(M, (height - i) / 2, uo6.a0 ? cn.M(21.0f) + i2 : getWidth() - cn.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        pn pnVar = this.c;
        pnVar.k(valueOf);
        t3c t3cVar = this.b;
        if (t3cVar != null) {
            t3cVar.c((getMeasuredWidth() - this.b.j()) - cn.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(d7c.k6), canvas);
        } else {
            pnVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), TLObject.FLAG_30));
    }

    @Override // w6c
    public final void updateColors() {
        ck8 ck8Var = this.d.t0;
        setBackgroundColor(ck8Var.getThemedColor(d7c.X5));
        this.a.setTextColor(ck8Var.getThemedColor(d7c.A6));
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
