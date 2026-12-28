// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci0 implements lp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ci0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // lp5
    public final void a(wmb wmbVar, RectF rectF) {
        byte b = this.a;
        wmbVar.b = true;
    }

    @Override // lp5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                q6a q6aVar = (q6a) obj2;
                vm0.a(q6aVar, canvas, rectF3, q6aVar, (FrameLayout) obj);
                break;
            case 1:
                kf9 kf9Var = (kf9) obj2;
                vm0.a(kf9Var, canvas, rectF3, kf9Var, (FrameLayout) obj);
                break;
            case 2:
                ((ru0) obj2).f.d(canvas, rectF3, (bf) obj);
                break;
            case 3:
                ((s81) obj2).f0.d(canvas, rectF3, (ag0) obj);
                break;
            case 4:
                ab3 ab3Var = (ab3) obj2;
                a6 a6Var = (a6) obj;
                int childCount = ab3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ab3Var.a.getChildAt(i);
                    if (childAt instanceof kf9) {
                        kf9 kf9Var2 = (kf9) childAt;
                        vm0.a(kf9Var2, canvas, rectF3, kf9Var2, a6Var);
                    }
                }
                break;
            case 5:
                ((il5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((zs6) obj2).V.x(canvas, rectF3, (sx5) obj);
                break;
            case 7:
                st7 st7Var = (st7) obj2;
                sx5 sx5Var = (sx5) obj;
                ot7[] ot7VarArr = st7Var.b;
                int length = ot7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    ot7 ot7Var = ot7VarArr[i2];
                    nt7 nt7Var = ot7Var.h;
                    if (nt7Var != null && nt7Var.K && nt7Var.getVisibility() == 0 && nt7Var.getAlpha() > 0.0f) {
                        float alpha = nt7Var.getAlpha();
                        if (ot7Var != ot7VarArr[2]) {
                            if (st7Var.x.getVisibility() == 0 && st7Var.x.getAlpha() > 0.0f) {
                                alpha *= st7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        vm0.b(nt7Var, canvas, rectF2, nt7Var, sx5Var, (int) (Math.min(1.0f, alpha) * 255.0f));
                        i2++;
                        rectF3 = rectF2;
                    }
                    rectF2 = rectF3;
                    i2++;
                    rectF3 = rectF2;
                }
                break;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                ief iefVar = (ief) obj;
                RectF rectF4 = ProfileActivity.o7;
                Paint paint = profileActivity.i7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                my8 my8Var = profileActivity.R;
                float f = (my8Var == null || my8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.i6;
                if (f < 1.0f) {
                    v09 v09Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.o7;
                    if (wff.c(v09Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        vm0.a(new cd0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.g1, viewGroup);
                    }
                    oy8 oy8Var = profileActivity.a;
                    Objects.requireNonNull(oy8Var);
                    vm0.a(new cd0(oy8Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    iefVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.R.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(aje.u0(aje.U6, profileActivity.D0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.R.x(canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((s7b) obj2).Y.d(canvas, rectF3, (o6b) obj);
                break;
            case 10:
                ((ade) obj2).Y.d(canvas, rectF3, (o6b) obj);
                break;
            case 11:
                nrf nrfVar = (nrf) obj2;
                vm0.a(new cd0(nrfVar, (byte) 14), canvas, rectF3, nrfVar.w, (FrameLayout) obj);
                break;
            default:
                dsf dsfVar = (dsf) obj2;
                vm0.a(new cd0(dsfVar, (byte) 15), canvas, rectF3, dsfVar.r, (FrameLayout) obj);
                break;
        }
    }
}
