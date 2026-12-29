// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ee8 extends FrameLayout implements rle {
    public final TextView a;
    public mie b;
    public final an c;
    public final /* synthetic */ fe8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee8(fe8 fe8Var, Context context) {
        super(context);
        this.d = fe8Var;
        int i = yle.X5;
        ne8 ne8Var = fe8Var.t0;
        ane.h(i, ne8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        ane.X(textView, yle.A6, ne8Var.getResourceProvider());
        boolean z = fe8Var.q0;
        boolean z2 = ne8Var.a;
        if (z) {
            textView.setText(fj6.M0(z2 ? 2131752237 : 2131743145, null));
        } else {
            textView.setText(fj6.M0(z2 ? 2131752250 : 2131743148, null));
        }
        addView(textView, euh.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new an(nm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        l01 l01Var;
        ck7 g;
        int i2;
        ule uleVar;
        ule uleVar2;
        ule uleVar3;
        ule uleVar4;
        fe8 fe8Var = this.d;
        ne8 ne8Var = fe8Var.t0;
        int i3 = fe8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return ne8Var.getThemedColor(yle.l8[i3]);
            }
            if (fe8Var.q0) {
                i2 = ((e) ne8Var).currentAccount;
                l01Var = mk7.w1(i2).K3;
            } else {
                i = ((e) ne8Var).currentAccount;
                l01Var = mk7.w1(i).L3;
            }
            return (l01Var == null || (g = l01Var.g(fe8Var.h)) == null) ? ne8Var.getThemedColor(yle.l8[0]) : g.f();
        }
        int i4 = yle.m8;
        if (nm.B(ne8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = yle.h6;
            uleVar4 = ((e) ne8Var).resourceProvider;
            return yle.u0(i5, uleVar4);
        }
        if (nm.B(ne8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = yle.u8;
            uleVar3 = ((e) ne8Var).resourceProvider;
            return yle.q1(0.5f, yle.u0(i6, uleVar3));
        }
        int i7 = yle.X5;
        uleVar = ((e) ne8Var).resourceProvider;
        int u0 = yle.u0(i7, uleVar);
        uleVar2 = ((e) ne8Var).resourceProvider;
        return yle.s(u0, yle.q1(0.7f, ne8.H0(yle.u0(i4, uleVar2))));
    }

    public final void b(boolean z) {
        fe8 fe8Var = this.d;
        long j = fe8Var.n;
        an anVar = this.c;
        if (j != 0) {
            anVar.j(j, z);
            this.b = null;
        } else {
            anVar.g(null, z);
            if (this.b == null) {
                this.b = new mie(fj6.M0(fe8Var.t0.a ? 2131752236 : 2131743144, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = fj6.a0;
        an anVar = this.c;
        int M = z ? nm.M(21.0f) : (getWidth() - anVar.s) - nm.M(21.0f);
        int height = getHeight();
        int i = anVar.s;
        int i2 = anVar.s;
        anVar.setBounds(M, (height - i) / 2, fj6.a0 ? nm.M(21.0f) + i2 : getWidth() - nm.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        an anVar = this.c;
        anVar.k(valueOf);
        mie mieVar = this.b;
        if (mieVar != null) {
            mieVar.c((getMeasuredWidth() - this.b.j()) - nm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.t0.getThemedColor(yle.k6), canvas);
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

    @Override // rle
    public final void updateColors() {
        ne8 ne8Var = this.d.t0;
        setBackgroundColor(ne8Var.getThemedColor(yle.X5));
        this.a.setTextColor(ne8Var.getThemedColor(yle.A6));
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
