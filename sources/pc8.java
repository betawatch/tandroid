// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pc8 extends FrameLayout implements vxb {
    public final TextView a;
    public tub b;
    public final om c;
    public final /* synthetic */ qc8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc8(qc8 qc8Var, Context context) {
        super(context);
        this.d = qc8Var;
        int i = cyb.X5;
        xc8 xc8Var = qc8Var.q0;
        ezb.h(i, xc8Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        ezb.X(textView, cyb.A6, xc8Var.getResourceProvider());
        boolean z = qc8Var.n0;
        boolean z2 = xc8Var.a;
        if (z) {
            textView.setText(hi6.M0(z2 ? 2131752272 : 2131743288, null));
        } else {
            textView.setText(hi6.M0(z2 ? 2131752285 : 2131743291, null));
        }
        addView(textView, h3f.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new om(bm.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        bj7 bj7Var;
        aj7 d;
        int i2;
        yxb yxbVar;
        yxb yxbVar2;
        yxb yxbVar3;
        yxb yxbVar4;
        qc8 qc8Var = this.d;
        xc8 xc8Var = qc8Var.q0;
        int i3 = qc8Var.h;
        if (i3 >= 0) {
            if (i3 < 7) {
                return xc8Var.getThemedColor(cyb.l8[i3]);
            }
            if (qc8Var.n0) {
                i2 = ((e) xc8Var).currentAccount;
                bj7Var = lj7.s1(i2).H3;
            } else {
                i = ((e) xc8Var).currentAccount;
                bj7Var = lj7.s1(i).I3;
            }
            return (bj7Var == null || (d = bj7Var.d(qc8Var.h)) == null) ? xc8Var.getThemedColor(cyb.l8[0]) : d.f();
        }
        int i4 = cyb.m8;
        if (bm.B(xc8Var.getThemedColor(i4)) > 0.8f) {
            int i5 = cyb.h6;
            yxbVar4 = ((e) xc8Var).resourceProvider;
            return cyb.u0(i5, yxbVar4);
        }
        if (bm.B(xc8Var.getThemedColor(i4)) < 0.2f) {
            int i6 = cyb.u8;
            yxbVar3 = ((e) xc8Var).resourceProvider;
            return cyb.p1(0.5f, cyb.u0(i6, yxbVar3));
        }
        int i7 = cyb.X5;
        yxbVar = ((e) xc8Var).resourceProvider;
        int u0 = cyb.u0(i7, yxbVar);
        yxbVar2 = ((e) xc8Var).resourceProvider;
        return cyb.s(u0, cyb.p1(0.7f, xc8.A0(cyb.u0(i4, yxbVar2))));
    }

    public final void b(boolean z) {
        qc8 qc8Var = this.d;
        long j = qc8Var.n;
        om omVar = this.c;
        if (j != 0) {
            omVar.j(j, z);
            this.b = null;
        } else {
            omVar.g(null, z);
            if (this.b == null) {
                this.b = new tub(hi6.M0(qc8Var.q0.a ? 2131752271 : 2131743287, null), 16.0f, null);
            }
        }
    }

    public final void c() {
        boolean z = hi6.a0;
        om omVar = this.c;
        int M = z ? bm.M(21.0f) : (getWidth() - omVar.s) - bm.M(21.0f);
        int height = getHeight();
        int i = omVar.s;
        int i2 = omVar.s;
        omVar.setBounds(M, (height - i) / 2, hi6.a0 ? bm.M(21.0f) + i2 : getWidth() - bm.M(21.0f), (getHeight() + i2) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        om omVar = this.c;
        omVar.k(valueOf);
        tub tubVar = this.b;
        if (tubVar != null) {
            tubVar.c((getMeasuredWidth() - this.b.j()) - bm.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(cyb.k6), canvas);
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

    @Override // vxb
    public final void updateColors() {
        xc8 xc8Var = this.d.q0;
        setBackgroundColor(xc8Var.getThemedColor(cyb.X5));
        this.a.setTextColor(xc8Var.getThemedColor(cyb.A6));
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
