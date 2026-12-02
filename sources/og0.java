// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class og0 implements yl5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ og0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // yl5
    public final void a(ujb ujbVar, RectF rectF) {
        byte b = this.a;
        ujbVar.b = true;
    }

    @Override // yl5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                i3a i3aVar = (i3a) obj2;
                fl0.a(i3aVar, canvas, rectF3, i3aVar, (FrameLayout) obj);
                break;
            case 1:
                ub9 ub9Var = (ub9) obj2;
                fl0.a(ub9Var, canvas, rectF3, ub9Var, (FrameLayout) obj);
                break;
            case 2:
                ((mt0) obj2).f.d(canvas, rectF3, (jd) obj);
                break;
            case 3:
                ((l71) obj2).c0.d(canvas, rectF3, (ng0) obj);
                break;
            case 4:
                ga3 ga3Var = (ga3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = ga3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ga3Var.a.getChildAt(i);
                    if (childAt instanceof ub9) {
                        ub9 ub9Var2 = (ub9) childAt;
                        fl0.a(ub9Var2, canvas, rectF3, ub9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((th5) obj2).n.v(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((jp6) obj2).S.v(canvas, rectF3, (f56) obj);
                break;
            case 7:
                hq7 hq7Var = (hq7) obj2;
                f56 f56Var = (f56) obj;
                eq7[] eq7VarArr = hq7Var.b;
                int length = eq7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    eq7 eq7Var = eq7VarArr[i2];
                    dq7 dq7Var = eq7Var.g;
                    if (dq7Var != null && dq7Var.H && dq7Var.getVisibility() == 0 && dq7Var.getAlpha() > 0.0f) {
                        float alpha = dq7Var.getAlpha();
                        if (eq7Var != eq7VarArr[2]) {
                            if (hq7Var.w.getVisibility() == 0 && hq7Var.w.getAlpha() > 0.0f) {
                                alpha *= hq7Var.w.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        fl0.b(dq7Var, canvas, rectF2, dq7Var, f56Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                smc smcVar = (smc) obj;
                RectF rectF4 = ProfileActivity.Z6;
                Paint paint = profileActivity.T6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                zv8 zv8Var = profileActivity.O;
                float f = (zv8Var == null || zv8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.W5;
                if (f < 1.0f) {
                    bx8 bx8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.Z6;
                    if (eoc.c(bx8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        fl0.a(new xr0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    su8 su8Var = profileActivity.a;
                    Objects.requireNonNull(su8Var);
                    fl0.a(new xr0(su8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    smcVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(etb.v0(etb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.O.v(canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.n0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((m4b) obj2).V.d(canvas, rectF3, (j3b) obj);
                break;
            default:
                ((wmb) obj2).V.d(canvas, rectF3, (j3b) obj);
                break;
        }
    }
}
