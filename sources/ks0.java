// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks0 implements bn5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ks0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bn5
    public final void a(amb ambVar, RectF rectF) {
        byte b = this.a;
        ambVar.b = true;
    }

    @Override // bn5
    public final void e(Canvas canvas, RectF rectF) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ps0 ps0Var = (ps0) obj;
                RectF rectF2 = ps0Var.E;
                if (ps0Var.s == null) {
                    qs0 qs0Var = ps0Var.d;
                    sl0.a(qs0Var, canvas, rectF, qs0Var, ps0Var.c);
                    break;
                } else {
                    ps0Var.i0(rectF2);
                    canvas.save();
                    canvas.clipRect(rectF2);
                    qs0 qs0Var2 = ps0Var.d;
                    sl0.b(qs0Var2, canvas, rectF, qs0Var2, ps0Var.c, (int) ((ps0Var.s == null ? 1.0f : Math.min(1.0f, ps0Var.x / 0.22f)) * 255.0f));
                    canvas.restore();
                    break;
                }
            case 1:
                ly0 ly0Var = (ly0) obj;
                ViewGroup viewGroup = ly0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == ly0Var.c) {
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
                    yy yyVar = w22Var.f3;
                    float f = yyVar.h;
                    float f2 = yyVar.u;
                    float f3 = yyVar.i;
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
                                if (yyVar.m) {
                                    canvas.save();
                                    float f4 = yyVar.h;
                                    float f5 = yyVar.u;
                                    canvas.clipRect(f4, f5, yyVar.i, Math.max(f5, rectF.bottom));
                                    sl0.c(canvas, rectF, k22Var, j22Var);
                                    canvas.restore();
                                } else {
                                    sl0.c(canvas, rectF, k22Var, j22Var);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 4:
                s44 s44Var = (s44) obj;
                f34 f34Var = s44Var.Q;
                sl0.a(f34Var, canvas, rectF, f34Var, s44Var);
                v14 v14Var = s44Var.i0;
                sl0.a(v14Var, canvas, rectF, v14Var, s44Var);
                a24 a24Var = s44Var.E0;
                sl0.a(a24Var, canvas, rectF, a24Var, s44Var);
                break;
            case 5:
                ((gh6) obj).e0(canvas, rectF);
                break;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                td9 td9Var = premiumPreviewFragment.a;
                sl0.a(td9Var, canvas, rectF, td9Var, premiumPreviewFragment.e0);
                break;
            case 7:
                RectF rectF3 = ProfileActivity.a7;
                canvas.save();
                canvas.translate(-r0.getScrollX(), -r0.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                break;
            case 8:
                RectF rectF4 = ProfileActivity.a7;
                az8 az8Var = ((ProfileActivity) obj).d1;
                int i2 = az8.R;
                az8Var.P = true;
                az8Var.draw(canvas);
                az8Var.P = false;
                break;
            case 9:
                pw8 pw8Var = (pw8) obj;
                xk0 xk0Var = pw8Var.S2;
                if (xk0Var != null) {
                    xk0Var.e(canvas, rectF);
                    break;
                } else {
                    fd9 fd9Var = pw8Var.H2;
                    if (fd9Var != null) {
                        fd9Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 10:
                k8a k8aVar = (k8a) obj;
                td9 td9Var2 = k8aVar.j1;
                sl0.b(td9Var2, canvas, rectF, td9Var2, k8aVar.b, rt7.d4);
                break;
            case 11:
                fla flaVar = (fla) obj;
                gka gkaVar = flaVar.w1;
                sl0.a(gkaVar, canvas, rectF, gkaVar, flaVar.b);
                break;
            default:
                pyc pycVar = (pyc) obj;
                wa waVar = pycVar.a;
                sl0.a(waVar, canvas, rectF, waVar, (ViewGroup) pycVar.fragmentView);
                dyc dycVar = pycVar.e;
                if (dycVar != null && pycVar.n != null && dycVar.getVisibility() == 0 && pycVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(pycVar.n.getX() + pycVar.e.getLeft(), pycVar.n.getY() + pycVar.e.getTop());
                    canvas.concat(pycVar.e.getMatrix());
                    if (pycVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, pycVar.e.getWidth(), pycVar.e.getHeight(), (int) (pycVar.e.getAlpha() * 255.0f));
                    }
                    pycVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
