// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc0 implements fp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // fp5
    public final void a(lob lobVar, RectF rectF) {
        byte b = this.a;
        lobVar.b = true;
    }

    @Override // fp5
    public final void e(Canvas canvas, RectF rectF) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xc0 xc0Var = (xc0) obj;
                Paint paint = xc0Var.Y;
                paint.setColor(xc0Var.getThemedColor(vxb.U6));
                canvas.drawRect(rectF, paint);
                if (!xc0Var.T) {
                    oc0 oc0Var = xc0Var.a;
                    h75 h75Var = oc0Var.d;
                    h75 h75Var2 = oc0Var.e;
                    xc0 xc0Var2 = oc0Var.P;
                    if (oc0Var.h != null && !Float.isNaN(oc0Var.I)) {
                        canvas.save();
                        canvas.translate(oc0Var.G, oc0Var.H);
                        canvas.clipRect(0.0f, (-r5) / 2.0f, oc0Var.getMeasuredWidth(), (((xc0Var2.d - xc0Var2.c) / 2.0f) * xc0Var2.F) + oc0Var.getMeasuredHeight());
                        float M = bm.M(50.0f);
                        if (oc0Var.f != 1.0f) {
                            h75Var2.c.setAlpha(ov7.d4);
                            f = M;
                            oc0Var.a(canvas, oc0Var.E, oc0Var.F, f, oc0Var.y, h75Var2.c);
                        } else {
                            f = M;
                        }
                        h75Var.c.setAlpha((int) (oc0Var.f * 255.0f));
                        oc0Var.a(canvas, oc0Var.E, oc0Var.F, f, oc0Var.y, h75Var.c);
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
                m54 m54Var = (m54) obj;
                z34 z34Var = m54Var.Q;
                em0.a(z34Var, canvas, rectF, z34Var, m54Var);
                p24 p24Var = m54Var.i0;
                em0.a(p24Var, canvas, rectF, p24Var, m54Var);
                u24 u24Var = m54Var.E0;
                em0.a(u24Var, canvas, rectF, u24Var, m54Var);
                break;
            case 6:
                ((lj6) obj).f0(canvas, rectF);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ag9 ag9Var = premiumPreviewFragment.a;
                em0.a(ag9Var, canvas, rectF, ag9Var, premiumPreviewFragment.e0);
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
                j19 j19Var = ((ProfileActivity) obj).d1;
                int i2 = j19.R;
                j19Var.P = true;
                j19Var.draw(canvas);
                j19Var.P = false;
                break;
            case 10:
                uy8 uy8Var = (uy8) obj;
                jl0 jl0Var = uy8Var.S2;
                if (jl0Var != null) {
                    jl0Var.e(canvas, rectF);
                    break;
                } else {
                    mf9 mf9Var = uy8Var.H2;
                    if (mf9Var != null) {
                        mf9Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 11:
                naa naaVar = (naa) obj;
                ag9 ag9Var2 = naaVar.j1;
                em0.b(ag9Var2, canvas, rectF, ag9Var2, naaVar.b, ov7.d4);
                break;
            case 12:
                qna qnaVar = (qna) obj;
                qma qmaVar = qnaVar.w1;
                em0.a(qmaVar, canvas, rectF, qmaVar, qnaVar.b);
                break;
            default:
                z0d z0dVar = (z0d) obj;
                za zaVar = z0dVar.a;
                em0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) z0dVar.fragmentView);
                n0d n0dVar = z0dVar.e;
                if (n0dVar != null && z0dVar.n != null && n0dVar.getVisibility() == 0 && z0dVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(z0dVar.n.getX() + z0dVar.e.getLeft(), z0dVar.n.getY() + z0dVar.e.getTop());
                    canvas.concat(z0dVar.e.getMatrix());
                    if (z0dVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, z0dVar.e.getWidth(), z0dVar.e.getHeight(), (int) (z0dVar.e.getAlpha() * 255.0f));
                    }
                    z0dVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
        }
    }
}
