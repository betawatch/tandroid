// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mc8 extends FrameLayout implements oxb {
    public final TextView a;
    public mub b;
    public final om c;
    public final /* synthetic */ nc8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc8(nc8 nc8Var, Context context) {
        super(context);
        this.d = nc8Var;
        int i = vxb.X5;
        uc8 uc8Var = nc8Var.q0;
        xyb.h(i, uc8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        xyb.X(textView, vxb.A6, uc8Var.getResourceProvider());
        boolean z = nc8Var.n0;
        boolean z2 = uc8Var.a;
        if (z) {
            textView.setText(fi6.M0(z2 ? 2131752272 : 2131743288, null));
        } else {
            textView.setText(fi6.M0(z2 ? 2131752285 : 2131743291, null));
        }
        addView(textView, x2f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        yi7 yi7Var;
        xi7 d;
        int i2;
        rxb rxbVar;
        rxb rxbVar2;
        rxb rxbVar3;
        rxb rxbVar4;
        nc8 nc8Var = this.d;
        uc8 uc8Var = nc8Var.q0;
        int i3 = nc8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return uc8Var.getThemedColor(vxb.l8[i3]);
            }
            if (nc8Var.n0) {
                i2 = ((e) uc8Var).currentAccount;
                yi7Var = ij7.s1(i2).H3;
            } else {
                i = ((e) uc8Var).currentAccount;
                yi7Var = ij7.s1(i).I3;
            }
            return (yi7Var == null || (d = yi7Var.d(nc8Var.h)) == null) ? uc8Var.getThemedColor(vxb.l8[0]) : d.f();
        }
        int i4 = vxb.m8;
        if (bm.B(uc8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = vxb.h6;
            rxbVar4 = ((e) uc8Var).resourceProvider;
            return vxb.u0(i5, rxbVar4);
        }
        if (bm.B(uc8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = vxb.u8;
            rxbVar3 = ((e) uc8Var).resourceProvider;
            return vxb.p1(0.5f, vxb.u0(i6, rxbVar3));
        }
        int i7 = vxb.X5;
        rxbVar = ((e) uc8Var).resourceProvider;
        int u0 = vxb.u0(i7, rxbVar);
        rxbVar2 = ((e) uc8Var).resourceProvider;
        return vxb.s(u0, vxb.p1(0.7f, uc8.A0(vxb.u0(i4, rxbVar2))));
    }

    public final void b(boolean z) {
        nc8 nc8Var = this.d;
        long j = nc8Var.n;
        om omVar = this.c;
        if (j != 0) {
            omVar.j(j, z);
            this.b = null;
        } else {
            omVar.g(null, z);
            if (this.b == null) {
                this.b = new mub(fi6.M0(nc8Var.q0.a ? 2131752271 : 2131743287, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = fi6.a0;
        om omVar = this.c;
        int M = z ? bm.M(21.0f) : (getWidth() - omVar.s) - bm.M(21.0f);
        int height = getHeight();
        int i = omVar.s;
        int i2 = omVar.s;
        omVar.setBounds(M, (height - i) / 2, fi6.a0 ? bm.M(21.0f) + i2 : getWidth() - bm.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        om omVar = this.c;
        omVar.k(valueOf);
        mub mubVar = this.b;
        if (mubVar != null) {
            mubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(vxb.k6), canvas);
        } else {
            omVar.draw(canvas);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
    }

    @Override // oxb
    public final void updateColors() {
        uc8 uc8Var = this.d.q0;
        setBackgroundColor(uc8Var.getThemedColor(vxb.X5));
        this.a.setTextColor(uc8Var.getThemedColor(vxb.A6));
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
