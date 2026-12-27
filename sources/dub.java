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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class dub extends we1 {
    private final Path U1;
    public final /* synthetic */ nub V1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dub(nub nubVar, Activity activity, FrameLayout frameLayout, c5b c5bVar, FrameLayout frameLayout2, ta3 ta3Var, po0 po0Var) {
        super(activity, frameLayout, c5bVar, frameLayout2, ta3Var, po0Var);
        this.V1 = nubVar;
        this.U1 = new Path();
    }

    @Override // me1
    public final boolean e() {
        p51 p51Var;
        if (wp7.w1(this.b0).T3() || ((p51Var = p51.x) != null && p51Var.a == 2)) {
            return false;
        }
        int f = wp7.w1(this.b0).r4.z1.f();
        SpannableStringBuilder X2 = an.X2(oo6.G(Math.round(f / wp7.w1(this.b0).r4.y1.f()), "CaptionPremiumSubtitle", String.valueOf(f)));
        int indexOf = X2.toString().indexOf("__");
        if (indexOf >= 0) {
            X2.replace(indexOf, indexOf + 2, (CharSequence) "");
            int indexOf2 = X2.toString().indexOf("__");
            if (indexOf2 >= 0) {
                X2.replace(indexOf2, indexOf2 + 2, (CharSequence) "");
                X2.setSpan(new yw4(fqd.Rc, this.a), indexOf, indexOf2, 33);
                X2.setSpan(new t51(this, (byte) 11), indexOf, indexOf2, 33);
            }
        }
        p51 I = new w51(this.V1.p0, this.a).I(R.raw.caption_limit, oo6.M0(2131752499, null), X2);
        I.a = 2;
        I.j = 5000;
        I.k(false);
        return true;
    }

    @Override // me1
    public final boolean g() {
        return this.V1.v0.c();
    }

    @Override // we1
    public final int getTimelineHeight() {
        bvd bvdVar;
        nub nubVar = this.V1;
        if (nubVar.c1 == null || (bvdVar = nubVar.d1) == null || bvdVar.getVisibility() != 0) {
            return 0;
        }
        return nubVar.d1.getTimelineHeight();
    }

    @Override // me1
    public final void h(to0 to0Var, Canvas canvas, RectF rectF, float f, boolean z, float f2, float f3, boolean z2) {
        if (canvas.isHardwareAccelerated()) {
            canvas.save();
            this.U1.rewind();
            this.U1.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.U1);
            canvas.translate(f2, f3);
            to0Var.b(canvas, true);
            canvas.restore();
        }
    }

    @Override // me1
    public final void i(Bitmap bitmap) {
        this.V1.n.R(12.0f, bitmap);
        Utilities.stackBlurBitmap(bitmap, 12);
    }

    @Override // me1
    public final boolean l(float f, float f2) {
        nub nubVar = this.V1;
        rtb rtbVar = nubVar.z1;
        if (rtbVar != null && rtbVar.v0 != null) {
            dub dubVar = nubVar.g1;
            if (!dubVar.s0) {
                float x = dubVar.getX() + f;
                float y = nubVar.g1.getY() + f2;
                float x2 = nubVar.p0.getX() + x;
                float y2 = nubVar.p0.getY() + y;
                float x3 = x2 - nubVar.l0.getX();
                float y3 = y2 - nubVar.l0.getY();
                for (int i = 0; i < nubVar.z1.v0.getChildCount(); i++) {
                    View childAt = nubVar.z1.v0.getChildAt(i);
                    if (childAt instanceof cb4) {
                        nm9 selectionBounds = ((cb4) childAt).getSelectionBounds();
                        RectF rectF = an.P;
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

    @Override // me1
    public final void n() {
        v69 v69Var = this.V1.x0;
        if (v69Var != null) {
            v69Var.invalidate();
        }
    }

    @Override // me1
    public final void q(boolean z) {
        boolean z2;
        vqb vqbVar;
        nub nubVar = this.V1;
        j29 j29Var = nubVar.f1;
        if (!nubVar.R1 && !z) {
            nob S1 = wp7.w1(this.b0).S1();
            int A = nubVar.A();
            xz n = S1.n();
            if (n == null || !n.a(S1.a, A) || ((vqbVar = nubVar.O1) != null && vqbVar.g)) {
                z2 = true;
                j29Var.setShareEnabled(z2);
            }
        }
        z2 = false;
        j29Var.setShareEnabled(z2);
    }
}
