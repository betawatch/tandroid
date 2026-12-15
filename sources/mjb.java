// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mjb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mjb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ojb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                bob bobVar = (bob) obj;
                bobVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bobVar.a.invalidate();
                break;
            case 2:
                kwb kwbVar = (kwb) obj;
                kwbVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kwbVar.C.invalidate();
                break;
            case 3:
                myb mybVar = (myb) obj;
                mybVar.getClass();
                mybVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mybVar.getTextView().setAlpha(mybVar.F);
                mybVar.requestLayout();
                mybVar.invalidate();
                break;
            case 4:
                p0c p0cVar = (p0c) obj;
                p0cVar.getClass();
                p0cVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0cVar.z0.invalidate();
                p0cVar.E0.invalidate();
                p0cVar.T1.setAlpha(p0cVar.q1);
                p0cVar.S1.invalidate();
                p0cVar.Y0();
                break;
            case 5:
                p0c p0cVar2 = ((e0c) obj).a;
                p0cVar2.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0cVar2.z0.invalidate();
                p0cVar2.E0.invalidate();
                p0cVar2.T1.setAlpha(p0cVar2.q1);
                p0cVar2.S1.invalidate();
                p0cVar2.Y0();
                break;
            case 6:
                r0c r0cVar = (r0c) ((qo3) ((jb) obj).b).b;
                r0cVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r0cVar.invalidate();
                break;
            case 7:
                a1c a1cVar = (a1c) obj;
                a1cVar.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a1cVar.invalidate();
                break;
            case 8:
                c7c c7cVar = (c7c) obj;
                c7cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = c7cVar.a.getChildCount();
                while (r3 < childCount) {
                    int T = RecyclerView.T(c7cVar.a.getChildAt(r3));
                    int i = c7cVar.d.e;
                    if (T < i || i <= 0) {
                        c7cVar.a.getChildAt(r3).setAlpha(1.0f);
                    } else {
                        c7cVar.a.getChildAt(r3).setAlpha(c7cVar.F);
                    }
                    r3++;
                }
                break;
            case 9:
                w7c w7cVar = (w7c) obj;
                w7cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w7cVar.invalidate();
                break;
            case 10:
                s9c s9cVar = (s9c) obj;
                s9cVar.getClass();
                s9cVar.X0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                p9c p9cVar = (p9c) obj;
                p9cVar.j5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p9cVar.n0();
                break;
            case 12:
                ((q9c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                kbc kbcVar = (kbc) obj;
                kbcVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kbcVar.m();
                break;
            case 14:
                ((kcc) obj).g(valueAnimator);
                break;
            case 15:
                ofc ofcVar = (ofc) obj;
                ofcVar.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ofcVar.invalidate();
                break;
            case 16:
                ((mhc) obj).w0(valueAnimator);
                break;
            case 17:
                xjc xjcVar = (xjc) obj;
                xjcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xjcVar.c0 = valueAnimator.getAnimatedFraction();
                xjcVar.invalidate();
                break;
            case 18:
                ulc ulcVar = (ulc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ulcVar.b = floatValue;
                ulcVar.setTranslationY(floatValue);
                break;
            case 19:
                usc uscVar = (usc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uscVar.setAnimationIdicatorProgress(floatValue2);
                tsc tscVar = uscVar.E;
                if (tscVar != null) {
                    tscVar.a(floatValue2);
                    break;
                }
                break;
            case 20:
                wtc wtcVar = (wtc) obj;
                wtcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wtcVar.invalidate();
                break;
            case 21:
                ouc oucVar = (ouc) obj;
                oucVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oucVar.x();
                break;
            case 22:
                fvc fvcVar = (fvc) obj;
                fvcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fvcVar.b.invalidate();
                break;
            case 23:
                p0d p0dVar = (p0d) obj;
                p0dVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p0dVar.invalidate();
                break;
            case 24:
                x0d x0dVar = (x0d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x0dVar.c.setRotationY(floatValue3);
                boolean z = floatValue3 > 90.0f;
                x0dVar.d.setVisibility(z ? 4 : 0);
                x0dVar.e.setVisibility(z ? 0 : 4);
                break;
            case 25:
                t1d t1dVar = (t1d) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r1d r1dVar = t1dVar.q;
                f2d f2dVar = t1dVar.i;
                RectF rectF = t1dVar.n;
                RectF rectF2 = t1dVar.o;
                if (!t1dVar.v) {
                    t1dVar.e();
                    float interpolation = t1dVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    b32 b32Var = t1dVar.c;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        t1dVar.b.setTranslationY(r9.getHeight() * interpolation);
                    }
                    if (t1dVar.p != null && !rectF2.isEmpty()) {
                        li2 L6 = t1dVar.e.L6(t1dVar.f);
                        li2 li2Var = t1dVar.p;
                        if (L6 != li2Var) {
                            li2Var.E0.q(false);
                            t1dVar.p = L6;
                        } else {
                            L6 = li2Var;
                        }
                        if (L6 != null && !t1dVar.s) {
                            L6.E0.q(true);
                            czc czcVar = t1dVar.p.E0.m;
                            if (czcVar != null && czcVar.isAttachedToWindow()) {
                                rectF2.set(t1dVar.c(czcVar));
                                t1dVar.r = floatValue4;
                                float g = zu2.g(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float z2 = c4c.z(g, 2.0f, 3.0f, g * g);
                                f2dVar.setAlpha((1.0f - z2) * t1dVar.l);
                                r1dVar.setAlpha(z2);
                                t1dVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                t1dVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    t1dVar.j.g(centerX2, centerY);
                                }
                                t1dVar.h.invalidate();
                                break;
                            } else {
                                rectF2.setEmpty();
                                f2dVar.setAlpha(0.0f);
                                r1dVar.setAlpha(0.0f);
                                break;
                            }
                        } else {
                            rectF2.setEmpty();
                            f2dVar.setAlpha(0.0f);
                            r1dVar.setAlpha(0.0f);
                            break;
                        }
                    }
                }
                break;
            case 26:
                f2d f2dVar2 = (f2d) obj;
                f2dVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f2dVar2.b();
                break;
            case 27:
                ((s2d) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                q3d q3dVar = (q3d) obj;
                q3dVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q3dVar.invalidate();
                break;
            default:
                s3d s3dVar = (s3d) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                s3dVar.w = f5.floatValue();
                s3dVar.f.a(f5);
                View view = s3dVar.a;
                view.setAlpha(1.0f - s3d.c(0.05f, 0.45f, s3dVar.w));
                view.setScaleX(1.0f - (s3dVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = s3dVar.b;
                editTextBoldCursor.setAlpha(s3d.c(0.3f, 0.9f, s3dVar.w));
                editTextBoldCursor.setTranslationX((1.0f - s3dVar.w) * o40.d(80.0f, s3dVar.getWidth(), 0));
                s3dVar.invalidate();
                break;
        }
    }
}
