// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pj8 extends FrameLayout implements ypd {
    public final TextView a;
    public vmd b;
    public final nn c;
    public final /* synthetic */ qj8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj8(qj8 qj8Var, Context context) {
        super(context);
        this.d = qj8Var;
        int i = fqd.X5;
        xj8 xj8Var = qj8Var.t0;
        hrd.h(i, xj8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        hrd.X(textView, fqd.A6, xj8Var.getResourceProvider());
        boolean z = qj8Var.q0;
        boolean z2 = xj8Var.a;
        if (z) {
            textView.setText(oo6.M0(z2 ? 2131752237 : 2131743179, null));
        } else {
            textView.setText(oo6.M0(z2 ? 2131752250 : 2131743182, null));
        }
        addView(textView, hyg.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new nn(an.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        np7 np7Var;
        mp7 d;
        int i2;
        bqd bqdVar;
        bqd bqdVar2;
        bqd bqdVar3;
        bqd bqdVar4;
        qj8 qj8Var = this.d;
        xj8 xj8Var = qj8Var.t0;
        int i3 = qj8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return xj8Var.getThemedColor(fqd.l8[i3]);
            }
            if (qj8Var.q0) {
                i2 = ((e) xj8Var).currentAccount;
                np7Var = wp7.w1(i2).K3;
            } else {
                i = ((e) xj8Var).currentAccount;
                np7Var = wp7.w1(i).L3;
            }
            return (np7Var == null || (d = np7Var.d(qj8Var.h)) == null) ? xj8Var.getThemedColor(fqd.l8[0]) : d.f();
        }
        int i4 = fqd.m8;
        if (an.B(xj8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = fqd.h6;
            bqdVar4 = ((e) xj8Var).resourceProvider;
            return fqd.u0(i5, bqdVar4);
        }
        if (an.B(xj8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = fqd.u8;
            bqdVar3 = ((e) xj8Var).resourceProvider;
            return fqd.q1(0.5f, fqd.u0(i6, bqdVar3));
        }
        int i7 = fqd.X5;
        bqdVar = ((e) xj8Var).resourceProvider;
        int u0 = fqd.u0(i7, bqdVar);
        bqdVar2 = ((e) xj8Var).resourceProvider;
        return fqd.s(u0, fqd.q1(0.7f, xj8.H0(fqd.u0(i4, bqdVar2))));
    }

    public final void b(boolean z) {
        qj8 qj8Var = this.d;
        long j = qj8Var.n;
        nn nnVar = this.c;
        if (j != 0) {
            nnVar.j(j, z);
            this.b = null;
        } else {
            nnVar.g(null, z);
            if (this.b == null) {
                this.b = new vmd(oo6.M0(qj8Var.t0.a ? 2131752236 : 2131743178, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = oo6.a0;
        nn nnVar = this.c;
        int M = z ? an.M(21.0f) : (getWidth() - nnVar.s) - an.M(21.0f);
        int height = getHeight();
        int i = nnVar.s;
        int i2 = nnVar.s;
        nnVar.setBounds(M, (height - i) / 2, oo6.a0 ? an.M(21.0f) + i2 : getWidth() - an.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        nn nnVar = this.c;
        nnVar.k(valueOf);
        vmd vmdVar = this.b;
        if (vmdVar != null) {
            vmdVar.c((getMeasuredWidth() - this.b.j()) - an.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(fqd.k6), canvas);
        } else {
            nnVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        xj8 xj8Var = this.d.t0;
        setBackgroundColor(xj8Var.getThemedColor(fqd.X5));
        this.a.setTextColor(xj8Var.getThemedColor(fqd.A6));
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
