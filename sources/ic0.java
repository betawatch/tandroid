// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic0 implements ko5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ic0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ko5
    public final void a(anb anbVar, RectF rectF) {
        byte b = this.a;
        anbVar.b = true;
    }

    @Override // ko5
    public final void f(Canvas canvas, RectF rectF) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wc0 wc0Var = (wc0) obj;
                Paint paint = wc0Var.Y;
                paint.setColor(wc0Var.getThemedColor(jwb.a7));
                canvas.drawRect(rectF, paint);
                if (!wc0Var.T) {
                    nc0 nc0Var = wc0Var.a;
                    r65 r65Var = nc0Var.d;
                    r65 r65Var2 = nc0Var.e;
                    wc0 wc0Var2 = nc0Var.P;
                    if (nc0Var.h != null && !Float.isNaN(nc0Var.I)) {
                        canvas.save();
                        canvas.translate(nc0Var.G, nc0Var.H);
                        canvas.clipRect(0.0f, (-r5) / 2.0f, nc0Var.getMeasuredWidth(), (((wc0Var2.d - wc0Var2.c) / 2.0f) * wc0Var2.F) + nc0Var.getMeasuredHeight());
                        float M = am.M(50.0f);
                        if (nc0Var.f != 1.0f) {
                            r65Var2.c.setAlpha(ru7.d4);
                            f = M;
                            nc0Var.a(canvas, nc0Var.E, nc0Var.F, f, nc0Var.y, r65Var2.c);
                        } else {
                            f = M;
                        }
                        r65Var.c.setAlpha((int) (nc0Var.f * 255.0f));
                        nc0Var.a(canvas, nc0Var.E, nc0Var.F, f, nc0Var.y, r65Var.c);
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
                ((dh1) obj).R(canvas, rectF);
                break;
            case 4:
                b32 b32Var = (b32) obj;
                Paint paint2 = b32Var.d4;
                if (b32Var.d != null) {
                    hz hzVar = b32Var.f3;
                    float f2 = hzVar.h;
                    float f3 = hzVar.u;
                    float f4 = hzVar.i;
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
                                if (hzVar.m) {
                                    canvas.save();
                                    float f5 = hzVar.h;
                                    float f6 = hzVar.u;
                                    canvas.clipRect(f5, f6, hzVar.i, Math.max(f6, rectF.bottom));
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
                y44 y44Var = (y44) obj;
                l34 l34Var = y44Var.Q;
                em0.a(l34Var, canvas, rectF, l34Var, y44Var);
                c24 c24Var = y44Var.i0;
                em0.a(c24Var, canvas, rectF, c24Var, y44Var);
                h24 h24Var = y44Var.E0;
                em0.a(h24Var, canvas, rectF, h24Var, y44Var);
                break;
            case 6:
                ((pi6) obj).f0(canvas, rectF);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ye9 ye9Var = premiumPreviewFragment.a;
                em0.a(ye9Var, canvas, rectF, ye9Var, premiumPreviewFragment.e0);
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
                h09 h09Var = ((ProfileActivity) obj).d1;
                int i2 = h09.R;
                h09Var.P = true;
                h09Var.draw(canvas);
                h09Var.P = false;
                break;
            case 10:
                ux8 ux8Var = (ux8) obj;
                jl0 jl0Var = ux8Var.S2;
                if (jl0Var != null) {
                    jl0Var.f(canvas, rectF);
                    break;
                } else {
                    ke9 ke9Var = ux8Var.H2;
                    if (ke9Var != null) {
                        ke9Var.f(canvas, rectF);
                        break;
                    }
                }
                break;
            case 11:
                i9a i9aVar = (i9a) obj;
                ye9 ye9Var2 = i9aVar.j1;
                em0.b(ye9Var2, canvas, rectF, ye9Var2, i9aVar.b, ru7.d4);
                break;
            case 12:
                gma gmaVar = (gma) obj;
                gla glaVar = gmaVar.w1;
                em0.a(glaVar, canvas, rectF, glaVar, gmaVar.b);
                break;
            default:
                hzc hzcVar = (hzc) obj;
                ya yaVar = hzcVar.a;
                em0.a(yaVar, canvas, rectF, yaVar, (ViewGroup) hzcVar.fragmentView);
                vyc vycVar = hzcVar.e;
                if (vycVar != null && hzcVar.n != null && vycVar.getVisibility() == 0 && hzcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(hzcVar.n.getX() + hzcVar.e.getLeft(), hzcVar.n.getY() + hzcVar.e.getTop());
                    canvas.concat(hzcVar.e.getMatrix());
                    if (hzcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, hzcVar.e.getWidth(), hzcVar.e.getHeight(), (int) (hzcVar.e.getAlpha() * 255.0f));
                    }
                    hzcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
