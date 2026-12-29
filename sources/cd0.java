// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd0 implements np5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // np5
    public final void a(epb epbVar, RectF rectF) {
        byte b = this.a;
        epbVar.b = true;
    }

    @Override // np5
    public final void e(Canvas canvas, RectF rectF) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qd0 qd0Var = (qd0) obj;
                Paint paint = qd0Var.b0;
                paint.setColor(qd0Var.getThemedColor(yle.U6));
                canvas.drawRect(rectF, paint);
                if (!qd0Var.W) {
                    hd0 hd0Var = qd0Var.a;
                    b95 b95Var = hd0Var.d;
                    b95 b95Var2 = hd0Var.e;
                    qd0 qd0Var2 = hd0Var.S;
                    if (hd0Var.h != null && !Float.isNaN(hd0Var.L)) {
                        canvas.save();
                        canvas.translate(hd0Var.J, hd0Var.K);
                        canvas.clipRect(0.0f, (-r5) / 2.0f, hd0Var.getMeasuredWidth(), (((qd0Var2.d - qd0Var2.c) / 2.0f) * qd0Var2.I) + hd0Var.getMeasuredHeight());
                        float M = nm.M(50.0f);
                        if (hd0Var.f != 1.0f) {
                            b95Var2.c.setAlpha(ex7.d4);
                            f = M;
                            hd0Var.a(canvas, hd0Var.H, hd0Var.I, f, hd0Var.y, b95Var2.c);
                        } else {
                            f = M;
                        }
                        b95Var.c.setAlpha((int) (hd0Var.f * 255.0f));
                        hd0Var.a(canvas, hd0Var.H, hd0Var.I, f, hd0Var.y, b95Var.c);
                        canvas.restore();
                        break;
                    }
                }
                break;
            case 1:
                kt0 kt0Var = (kt0) obj;
                RectF rectF2 = kt0Var.H;
                if (kt0Var.s == null) {
                    lt0 lt0Var = kt0Var.d;
                    vm0.a(lt0Var, canvas, rectF, lt0Var, kt0Var.c);
                    break;
                } else {
                    kt0Var.q0(rectF2);
                    canvas.save();
                    canvas.clipRect(rectF2);
                    lt0 lt0Var2 = kt0Var.d;
                    vm0.b(lt0Var2, canvas, rectF, lt0Var2, kt0Var.c, (int) ((kt0Var.s != null ? Math.min(1.0f, kt0Var.x / 0.22f) : 1.0f) * 255.0f));
                    canvas.restore();
                    break;
                }
            case 2:
                dz0 dz0Var = (dz0) obj;
                ViewGroup viewGroup = dz0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == dz0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 3:
                ((ch1) obj).Q(canvas, rectF);
                break;
            case 4:
                w22 w22Var = (w22) obj;
                Paint paint2 = w22Var.g4;
                if (w22Var.d != null) {
                    yz yzVar = w22Var.i3;
                    float f2 = yzVar.h;
                    float f3 = yzVar.u;
                    float f4 = yzVar.i;
                    float max = Math.max(f3, rectF.bottom);
                    if (max > f3 && f4 > f2) {
                        paint2.setColor(w22Var.i4);
                        paint2.setAlpha((int) (Color.alpha(w22Var.i4) * 1.0f));
                        canvas.drawRect(f2, f3, f4, max, paint2);
                    }
                    int childCount = w22Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = w22Var.d.getChildAt(i);
                        if (childAt instanceof k22) {
                            k22 k22Var = (k22) childAt;
                            j22 j22Var = k22Var.L;
                            if (k22Var.getVisibility() == 0 && k22Var.getAlpha() > 0.0f) {
                                if (yzVar.m) {
                                    canvas.save();
                                    float f5 = yzVar.h;
                                    float f6 = yzVar.u;
                                    canvas.clipRect(f5, f6, yzVar.i, Math.max(f6, rectF.bottom));
                                    vm0.c(canvas, rectF, k22Var, j22Var);
                                    canvas.restore();
                                } else {
                                    vm0.c(canvas, rectF, k22Var, j22Var);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 5:
                u54 u54Var = (u54) obj;
                i44 i44Var = u54Var.T;
                vm0.a(i44Var, canvas, rectF, i44Var, u54Var);
                k34 k34Var = u54Var.l0;
                vm0.a(k34Var, canvas, rectF, k34Var, u54Var);
                k34 k34Var2 = u54Var.H0;
                vm0.a(k34Var2, canvas, rectF, k34Var2, u54Var);
                break;
            case 6:
                ((lk6) obj).m0(canvas, rectF);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ch9 ch9Var = premiumPreviewFragment.a;
                vm0.a(ch9Var, canvas, rectF, ch9Var, premiumPreviewFragment.h0);
                break;
            case 8:
                RectF rectF3 = ProfileActivity.o7;
                canvas.save();
                canvas.translate(-r0.getScrollX(), -r0.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                break;
            case 9:
                RectF rectF4 = ProfileActivity.o7;
                m29 m29Var = ((ProfileActivity) obj).g1;
                int i2 = m29.V;
                m29Var.S = true;
                m29Var.draw(canvas);
                m29Var.S = false;
                break;
            case 10:
                g09 g09Var = (g09) obj;
                vl0 vl0Var = g09Var.V2;
                if (vl0Var != null) {
                    vl0Var.e(canvas, rectF);
                    break;
                } else {
                    og9 og9Var = g09Var.K2;
                    if (og9Var != null) {
                        og9Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 11:
                uba ubaVar = (uba) obj;
                ch9 ch9Var2 = ubaVar.m1;
                vm0.b(ch9Var2, canvas, rectF, ch9Var2, ubaVar.b, ex7.d4);
                break;
            case 12:
                noa noaVar = (noa) obj;
                ona onaVar = noaVar.z1;
                vm0.a(onaVar, canvas, rectF, onaVar, noaVar.b);
                break;
            case 13:
                wrf wrfVar = (wrf) obj;
                xa xaVar = wrfVar.a;
                vm0.a(xaVar, canvas, rectF, xaVar, (ViewGroup) wrfVar.fragmentView);
                jrf jrfVar = wrfVar.e;
                if (jrfVar != null && wrfVar.n != null && jrfVar.getVisibility() == 0 && wrfVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(wrfVar.n.getX() + wrfVar.e.getLeft(), wrfVar.n.getY() + wrfVar.e.getTop());
                    canvas.concat(wrfVar.e.getMatrix());
                    if (wrfVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, wrfVar.e.getWidth(), wrfVar.e.getHeight(), (int) (wrfVar.e.getAlpha() * 255.0f));
                    }
                    wrfVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
            case 14:
                ((gvf) obj).w.draw(canvas);
                break;
            default:
                ((xvf) obj).r.draw(canvas);
                break;
        }
    }
}
