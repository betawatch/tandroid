// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js0 implements sm5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ js0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // sm5
    public final void a(mkb mkbVar, RectF rectF) {
        byte b = this.a;
        mkbVar.b = true;
    }

    @Override // sm5
    public final void e(Canvas canvas, RectF rectF) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                os0 os0Var = (os0) obj;
                RectF rectF2 = os0Var.E;
                if (os0Var.s == null) {
                    ps0 ps0Var = os0Var.d;
                    rl0.a(ps0Var, canvas, rectF, ps0Var, os0Var.c);
                    break;
                } else {
                    os0Var.i0(rectF2);
                    canvas.save();
                    canvas.clipRect(rectF2);
                    ps0 ps0Var2 = os0Var.d;
                    rl0.b(ps0Var2, canvas, rectF, ps0Var2, os0Var.c, (int) ((os0Var.s == null ? 1.0f : Math.min(1.0f, os0Var.x / 0.22f)) * 255.0f));
                    canvas.restore();
                    break;
                }
            case 1:
                ky0 ky0Var = (ky0) obj;
                ViewGroup viewGroup = ky0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == ky0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 2:
                ((vg1) obj).Z(canvas, rectF);
                break;
            case 3:
                w22 w22Var = (w22) obj;
                Paint paint = w22Var.d4;
                if (w22Var.d != null) {
                    xy xyVar = w22Var.f3;
                    float f = xyVar.h;
                    float f2 = xyVar.u;
                    float f3 = xyVar.i;
                    float max = Math.max(f2, rectF.bottom);
                    if (max > f2 && f3 > f) {
                        paint.setColor(w22Var.f4);
                        paint.setAlpha((int) (Color.alpha(w22Var.f4) * 1.0f));
                        canvas.drawRect(f, f2, f3, max, paint);
                    }
                    int childCount = w22Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = w22Var.d.getChildAt(i);
                        if (childAt instanceof k22) {
                            k22 k22Var = (k22) childAt;
                            j22 j22Var = k22Var.I;
                            if (k22Var.getVisibility() == 0 && k22Var.getAlpha() > 0.0f) {
                                if (xyVar.m) {
                                    canvas.save();
                                    float f4 = xyVar.h;
                                    float f5 = xyVar.u;
                                    canvas.clipRect(f4, f5, xyVar.i, Math.max(f5, rectF.bottom));
                                    rl0.c(canvas, rectF, k22Var, j22Var);
                                    canvas.restore();
                                } else {
                                    rl0.c(canvas, rectF, k22Var, j22Var);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 4:
                r44 r44Var = (r44) obj;
                e34 e34Var = r44Var.Q;
                rl0.a(e34Var, canvas, rectF, e34Var, r44Var);
                u14 u14Var = r44Var.i0;
                rl0.a(u14Var, canvas, rectF, u14Var, r44Var);
                z14 z14Var = r44Var.E0;
                rl0.a(z14Var, canvas, rectF, z14Var, r44Var);
                break;
            case 5:
                ((ug6) obj).e0(canvas, rectF);
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                lc9 lc9Var = premiumPreviewFragment.a;
                rl0.a(lc9Var, canvas, rectF, lc9Var, premiumPreviewFragment.e0);
                break;
            case 7:
                RectF rectF3 = ProfileActivity.Z6;
                canvas.save();
                canvas.translate(-r0.getScrollX(), -r0.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                break;
            case 8:
                RectF rectF4 = ProfileActivity.Z6;
                rx8 rx8Var = ((ProfileActivity) obj).d1;
                int i2 = rx8.R;
                rx8Var.P = true;
                rx8Var.draw(canvas);
                rx8Var.P = false;
                break;
            case 9:
                hv8 hv8Var = (hv8) obj;
                wk0 wk0Var = hv8Var.S2;
                if (wk0Var != null) {
                    wk0Var.e(canvas, rectF);
                    break;
                } else {
                    xb9 xb9Var = hv8Var.H2;
                    if (xb9Var != null) {
                        xb9Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 10:
                b7a b7aVar = (b7a) obj;
                lc9 lc9Var2 = b7aVar.j1;
                rl0.b(lc9Var2, canvas, rectF, lc9Var2, b7aVar.b, ds7.d4);
                break;
            case 11:
                yja yjaVar = (yja) obj;
                yia yiaVar = yjaVar.w1;
                rl0.a(yiaVar, canvas, rectF, yiaVar, yjaVar.b);
                break;
            default:
                xwc xwcVar = (xwc) obj;
                wa waVar = xwcVar.a;
                rl0.a(waVar, canvas, rectF, waVar, (ViewGroup) xwcVar.fragmentView);
                lwc lwcVar = xwcVar.e;
                if (lwcVar != null && xwcVar.n != null && lwcVar.getVisibility() == 0 && xwcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(xwcVar.n.getX() + xwcVar.e.getLeft(), xwcVar.n.getY() + xwcVar.e.getTop());
                    canvas.concat(xwcVar.e.getMatrix());
                    if (xwcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, xwcVar.e.getWidth(), xwcVar.e.getHeight(), (int) (xwcVar.e.getAlpha() * 255.0f));
                    }
                    xwcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
