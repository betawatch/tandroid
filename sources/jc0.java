// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc0 implements kp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kp5
    public final void a(xob xobVar, RectF rectF) {
        byte b = this.a;
        xobVar.b = true;
    }

    @Override // kp5
    public final void e(Canvas canvas, RectF rectF) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xc0 xc0Var = (xc0) obj;
                Paint paint = xc0Var.Y;
                paint.setColor(xc0Var.getThemedColor(gyb.U6));
                canvas.drawRect(rectF, paint);
                if (!xc0Var.T) {
                    oc0 oc0Var = xc0Var.a;
                    m75 m75Var = oc0Var.d;
                    m75 m75Var2 = oc0Var.e;
                    xc0 xc0Var2 = oc0Var.P;
                    if (oc0Var.h != null && !Float.isNaN(oc0Var.I)) {
                        canvas.save();
                        canvas.translate(oc0Var.G, oc0Var.H);
                        canvas.clipRect(0.0f, (-r5) / 2.0f, oc0Var.getMeasuredWidth(), (((xc0Var2.d - xc0Var2.c) / 2.0f) * xc0Var2.F) + oc0Var.getMeasuredHeight());
                        float M = bm.M(50.0f);
                        if (oc0Var.f != 1.0f) {
                            m75Var2.c.setAlpha(uv7.d4);
                            f = M;
                            oc0Var.a(canvas, oc0Var.E, oc0Var.F, f, oc0Var.y, m75Var2.c);
                        } else {
                            f = M;
                        }
                        m75Var.c.setAlpha((int) (oc0Var.f * 255.0f));
                        oc0Var.a(canvas, oc0Var.E, oc0Var.F, f, oc0Var.y, m75Var.c);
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
                ((qj6) obj).f0(canvas, rectF);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                gg9 gg9Var = premiumPreviewFragment.a;
                em0.a(gg9Var, canvas, rectF, gg9Var, premiumPreviewFragment.e0);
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
                p19 p19Var = ((ProfileActivity) obj).d1;
                int i2 = p19.R;
                p19Var.P = true;
                p19Var.draw(canvas);
                p19Var.P = false;
                break;
            case 10:
                bz8 bz8Var = (bz8) obj;
                jl0 jl0Var = bz8Var.S2;
                if (jl0Var != null) {
                    jl0Var.e(canvas, rectF);
                    break;
                } else {
                    sf9 sf9Var = bz8Var.H2;
                    if (sf9Var != null) {
                        sf9Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 11:
                taa taaVar = (taa) obj;
                gg9 gg9Var2 = taaVar.j1;
                em0.b(gg9Var2, canvas, rectF, gg9Var2, taaVar.b, uv7.d4);
                break;
            case 12:
                wna wnaVar = (wna) obj;
                wma wmaVar = wnaVar.w1;
                em0.a(wmaVar, canvas, rectF, wmaVar, wnaVar.b);
                break;
            default:
                m1d m1dVar = (m1d) obj;
                za zaVar = m1dVar.a;
                em0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) m1dVar.fragmentView);
                a1d a1dVar = m1dVar.e;
                if (a1dVar != null && m1dVar.n != null && a1dVar.getVisibility() == 0 && m1dVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(m1dVar.n.getX() + m1dVar.e.getLeft(), m1dVar.n.getY() + m1dVar.e.getTop());
                    canvas.concat(m1dVar.e.getMatrix());
                    if (m1dVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, m1dVar.e.getWidth(), m1dVar.e.getHeight(), (int) (m1dVar.e.getAlpha() * 255.0f));
                    }
                    m1dVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
