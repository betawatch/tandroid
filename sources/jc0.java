// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc0 implements ip5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ip5
    public final void a(vob vobVar, RectF rectF) {
        byte b = this.a;
        vobVar.b = true;
    }

    @Override // ip5
    public final void e(Canvas canvas, RectF rectF) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xc0 xc0Var = (xc0) obj;
                Paint paint = xc0Var.Y;
                paint.setColor(xc0Var.getThemedColor(eyb.U6));
                canvas.drawRect(rectF, paint);
                if (!xc0Var.T) {
                    oc0 oc0Var = xc0Var.a;
                    k75 k75Var = oc0Var.d;
                    k75 k75Var2 = oc0Var.e;
                    xc0 xc0Var2 = oc0Var.P;
                    if (oc0Var.h != null && !Float.isNaN(oc0Var.I)) {
                        canvas.save();
                        canvas.translate(oc0Var.G, oc0Var.H);
                        canvas.clipRect(0.0f, (-r5) / 2.0f, oc0Var.getMeasuredWidth(), (((xc0Var2.d - xc0Var2.c) / 2.0f) * xc0Var2.F) + oc0Var.getMeasuredHeight());
                        float M = bm.M(50.0f);
                        if (oc0Var.f != 1.0f) {
                            k75Var2.c.setAlpha(sv7.d4);
                            f = M;
                            oc0Var.a(canvas, oc0Var.E, oc0Var.F, f, oc0Var.y, k75Var2.c);
                        } else {
                            f = M;
                        }
                        k75Var.c.setAlpha((int) (oc0Var.f * 255.0f));
                        oc0Var.a(canvas, oc0Var.E, oc0Var.F, f, oc0Var.y, k75Var.c);
                        canvas.restore();
                        break;
                    }
                }
                break;
            case 1:
                zs0 zs0Var = (zs0) obj;
                RectF rectF2 = zs0Var.E;
                if (zs0Var.s == null) {
                    at0 at0Var = zs0Var.d;
                    em0.a(at0Var, canvas, rectF, at0Var, zs0Var.c);
                    break;
                } else {
                    zs0Var.j0(rectF2);
                    canvas.save();
                    canvas.clipRect(rectF2);
                    at0 at0Var2 = zs0Var.d;
                    em0.b(at0Var2, canvas, rectF, at0Var2, zs0Var.c, (int) ((zs0Var.s != null ? Math.min(1.0f, zs0Var.x / 0.22f) : 1.0f) * 255.0f));
                    canvas.restore();
                    break;
                }
            case 2:
                vy0 vy0Var = (vy0) obj;
                ViewGroup viewGroup = vy0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == vy0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 3:
                ((gh1) obj).R(canvas, rectF);
                break;
            case 4:
                b32 b32Var = (b32) obj;
                Paint paint2 = b32Var.d4;
                if (b32Var.d != null) {
                    iz izVar = b32Var.f3;
                    float f2 = izVar.h;
                    float f3 = izVar.u;
                    float f4 = izVar.i;
                    float max = Math.max(f3, rectF.bottom);
                    if (max > f3 && f4 > f2) {
                        paint2.setColor(b32Var.f4);
                        paint2.setAlpha((int) (Color.alpha(b32Var.f4) * 1.0f));
                        canvas.drawRect(f2, f3, f4, max, paint2);
                    }
                    int childCount = b32Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = b32Var.d.getChildAt(i);
                        if (childAt instanceof p22) {
                            p22 p22Var = (p22) childAt;
                            o22 o22Var = p22Var.I;
                            if (p22Var.getVisibility() == 0 && p22Var.getAlpha() > 0.0f) {
                                if (izVar.m) {
                                    canvas.save();
                                    float f5 = izVar.h;
                                    float f6 = izVar.u;
                                    canvas.clipRect(f5, f6, izVar.i, Math.max(f6, rectF.bottom));
                                    em0.c(canvas, rectF, p22Var, o22Var);
                                    canvas.restore();
                                } else {
                                    em0.c(canvas, rectF, p22Var, o22Var);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 5:
                p54 p54Var = (p54) obj;
                c44 c44Var = p54Var.Q;
                em0.a(c44Var, canvas, rectF, c44Var, p54Var);
                s24 s24Var = p54Var.i0;
                em0.a(s24Var, canvas, rectF, s24Var, p54Var);
                x24 x24Var = p54Var.E0;
                em0.a(x24Var, canvas, rectF, x24Var, p54Var);
                break;
            case 6:
                ((oj6) obj).f0(canvas, rectF);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                eg9 eg9Var = premiumPreviewFragment.a;
                em0.a(eg9Var, canvas, rectF, eg9Var, premiumPreviewFragment.e0);
                break;
            case 8:
                RectF rectF3 = ProfileActivity.s7;
                canvas.save();
                canvas.translate(-r0.getScrollX(), -r0.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                break;
            case 9:
                RectF rectF4 = ProfileActivity.s7;
                n19 n19Var = ((ProfileActivity) obj).d1;
                int i2 = n19.R;
                n19Var.P = true;
                n19Var.draw(canvas);
                n19Var.P = false;
                break;
            case 10:
                zy8 zy8Var = (zy8) obj;
                jl0 jl0Var = zy8Var.S2;
                if (jl0Var != null) {
                    jl0Var.e(canvas, rectF);
                    break;
                } else {
                    qf9 qf9Var = zy8Var.H2;
                    if (qf9Var != null) {
                        qf9Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 11:
                raa raaVar = (raa) obj;
                eg9 eg9Var2 = raaVar.j1;
                em0.b(eg9Var2, canvas, rectF, eg9Var2, raaVar.b, sv7.d4);
                break;
            case 12:
                una unaVar = (una) obj;
                uma umaVar = unaVar.w1;
                em0.a(umaVar, canvas, rectF, umaVar, unaVar.b);
                break;
            default:
                k1d k1dVar = (k1d) obj;
                za zaVar = k1dVar.a;
                em0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) k1dVar.fragmentView);
                y0d y0dVar = k1dVar.e;
                if (y0dVar != null && k1dVar.n != null && y0dVar.getVisibility() == 0 && k1dVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(k1dVar.n.getX() + k1dVar.e.getLeft(), k1dVar.n.getY() + k1dVar.e.getTop());
                    canvas.concat(k1dVar.e.getMatrix());
                    if (k1dVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, k1dVar.e.getWidth(), k1dVar.e.getHeight(), (int) (k1dVar.e.getAlpha() * 255.0f));
                    }
                    k1dVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
