// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class dhb extends yc1 {
    private final Path R1;
    public final /* synthetic */ nhb S1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhb(nhb nhbVar, Activity activity, FrameLayout frameLayout, osa osaVar, FrameLayout frameLayout2, w73 w73Var, qm0 qm0Var) {
        super(activity, frameLayout, osaVar, frameLayout2, w73Var, qm0Var);
        this.S1 = nhbVar;
        this.R1 = new Path();
    }

    @Override // pc1
    public final boolean e() {
        t31 t31Var;
        if (yg7.s1(this.V).L3() || ((t31Var = t31.x) != null && t31Var.a == 2)) {
            return false;
        }
        int f = yg7.s1(this.V).l4.t1.f();
        SpannableStringBuilder T2 = ol.T2(of6.G(Math.round(f / yg7.s1(this.V).l4.s1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = T2.toString().indexOf("__");
        if (indexOf >= 0) {
            T2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = T2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                T2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                T2.setSpan(new zq4(wtb.Xc, this.a), indexOf, indexOf2, 33);
                T2.setSpan(new y31(this, (byte) 10), indexOf, indexOf2, 33);
            }
        }
        t31 I = new b41(this.S1.m0, this.a).I(R.raw.caption_limit, of6.M0(2131752529, null), T2);
        I.a = 2;
        I.j = 5000;
        I.k(false);
        return true;
    }

    @Override // pc1
    public final boolean g() {
        return this.S1.s0.c();
    }

    @Override // yc1
    public final int getTimelineHeight() {
        hyb hybVar;
        nhb nhbVar = this.S1;
        if (nhbVar.Z0 == null || (hybVar = nhbVar.a1) == null || hybVar.getVisibility() != 0) {
            return 0;
        }
        return nhbVar.a1.getTimelineHeight();
    }

    @Override // pc1
    public final void h(um0 um0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.R1.rewind();
            this.R1.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.R1);
            canvas.translate(f2, f3);
            um0Var.b(canvas, true);
            canvas.restore();
        }
    }

    @Override // pc1
    public final void i(Bitmap bitmap) {
        this.S1.n.Z(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override // pc1
    public final boolean l(float f, float f2) {
        nhb nhbVar = this.S1;
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null && rgbVar.L0 != null) {
            dhb dhbVar = nhbVar.d1;
            if (!dhbVar.p0) {
                float x = dhbVar.getX() + f;
                float y = nhbVar.d1.getY() + f2;
                float x2 = nhbVar.m0.getX() + x;
                float y2 = nhbVar.m0.getY() + y;
                float x3 = x2 - nhbVar.i0.getX();
                float y3 = y2 - nhbVar.i0.getY();
                for (int i = 0; i < nhbVar.w1.L0.getChildCount(); i++) {
                    View childAt = nhbVar.w1.L0.getChildAt(i);
                    if (childAt instanceof j64) {
                        ib9 selectionBounds = ((j64) childAt).getSelectionBounds();
                        RectF rectF = ol.P;
                        float f3 = selectionBounds.a;
                        float f4 = selectionBounds.b;
                        rectF.set(f3, f4, selectionBounds.c + f3, selectionBounds.d + f4);
                        if (rectF.contains(x3, y3)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // pc1
    public final void n() {
        xv8 xv8Var = this.S1.u0;
        if (xv8Var != null) {
            xv8Var.invalidate();
        }
    }

    @Override // pc1
    public final void q(boolean z) {
        boolean z2;
        vdb vdbVar;
        nhb nhbVar = this.S1;
        or8 or8Var = nhbVar.c1;
        if (!nhbVar.O1 && !z) {
            wbb O1 = yg7.s1(this.V).O1();
            int A = nhbVar.A();
            jy n = O1.n();
            if (n == null || !n.a(O1.a, A) || ((vdbVar = nhbVar.L1) != null && vdbVar.g)) {
                z2 = true;
                or8Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        or8Var.setShareEnabled(z2);
    }
}
