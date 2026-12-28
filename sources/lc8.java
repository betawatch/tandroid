// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class lc8 extends FrameLayout implements tie {
    public final TextView a;
    public qfe b;
    public final an c;
    public final /* synthetic */ mc8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc8(mc8 mc8Var, Context context) {
        super(context);
        this.d = mc8Var;
        int i = aje.X5;
        uc8 uc8Var = mc8Var.t0;
        cke.h(i, uc8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        cke.X(textView, aje.A6, uc8Var.getResourceProvider());
        boolean z = mc8Var.q0;
        boolean z2 = uc8Var.a;
        if (z) {
            textView.setText(ki6.M0(z2 ? 2131752237 : 2131743179, null));
        } else {
            textView.setText(ki6.M0(z2 ? 2131752250 : 2131743182, null));
        }
        addView(textView, nqh.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new an(nm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        l01 l01Var;
        xi7 g;
        int i2;
        wie wieVar;
        wie wieVar2;
        wie wieVar3;
        wie wieVar4;
        mc8 mc8Var = this.d;
        uc8 uc8Var = mc8Var.t0;
        int i3 = mc8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return uc8Var.getThemedColor(aje.l8[i3]);
            }
            if (mc8Var.q0) {
                i2 = ((e) uc8Var).currentAccount;
                l01Var = gj7.w1(i2).K3;
            } else {
                i = ((e) uc8Var).currentAccount;
                l01Var = gj7.w1(i).L3;
            }
            return (l01Var == null || (g = l01Var.g(mc8Var.h)) == null) ? uc8Var.getThemedColor(aje.l8[0]) : g.f();
        }
        int i4 = aje.m8;
        if (nm.B(uc8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = aje.h6;
            wieVar4 = ((e) uc8Var).resourceProvider;
            return aje.u0(i5, wieVar4);
        }
        if (nm.B(uc8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = aje.u8;
            wieVar3 = ((e) uc8Var).resourceProvider;
            return aje.q1(0.5f, aje.u0(i6, wieVar3));
        }
        int i7 = aje.X5;
        wieVar = ((e) uc8Var).resourceProvider;
        int u0 = aje.u0(i7, wieVar);
        wieVar2 = ((e) uc8Var).resourceProvider;
        return aje.s(u0, aje.q1(0.7f, uc8.H0(aje.u0(i4, wieVar2))));
    }

    public final void b(boolean z) {
        mc8 mc8Var = this.d;
        long j = mc8Var.n;
        an anVar = this.c;
        if (j != 0) {
            anVar.j(j, z);
            this.b = null;
        } else {
            anVar.g(null, z);
            if (this.b == null) {
                this.b = new qfe(ki6.M0(mc8Var.t0.a ? 2131752236 : 2131743178, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = ki6.a0;
        an anVar = this.c;
        int M = z ? nm.M(21.0f) : (getWidth() - anVar.s) - nm.M(21.0f);
        int height = getHeight();
        int i = anVar.s;
        int i2 = anVar.s;
        anVar.setBounds(M, (height - i) / 2, ki6.a0 ? nm.M(21.0f) + i2 : getWidth() - nm.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        an anVar = this.c;
        anVar.k(valueOf);
        qfe qfeVar = this.b;
        if (qfeVar != null) {
            qfeVar.c((getMeasuredWidth() - this.b.j()) - nm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(aje.k6), canvas);
        } else {
            anVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // tie
    public final void updateColors() {
        uc8 uc8Var = this.d.t0;
        setBackgroundColor(uc8Var.getThemedColor(aje.X5));
        this.a.setTextColor(uc8Var.getThemedColor(aje.A6));
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
