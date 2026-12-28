// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd0 implements lp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lp5
    public final void a(wmb wmbVar, RectF rectF) {
        byte b = this.a;
        wmbVar.b = true;
    }

    @Override // lp5
    public final void e(Canvas canvas, RectF rectF) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qd0 qd0Var = (qd0) obj;
                Paint paint = qd0Var.b0;
                paint.setColor(qd0Var.getThemedColor(aje.U6));
                canvas.drawRect(rectF, paint);
                if (!qd0Var.W) {
                    hd0 hd0Var = qd0Var.a;
                    a95 a95Var = hd0Var.d;
                    a95 a95Var2 = hd0Var.e;
                    qd0 qd0Var2 = hd0Var.S;
                    if (hd0Var.h != null && !Float.isNaN(hd0Var.L)) {
                        canvas.save();
                        canvas.translate(hd0Var.J, hd0Var.K);
                        canvas.clipRect(0.0f, (-r5) / 2.0f, hd0Var.getMeasuredWidth(), (((qd0Var2.d - qd0Var2.c) / 2.0f) * qd0Var2.I) + hd0Var.getMeasuredHeight());
                        float M = nm.M(50.0f);
                        if (hd0Var.f != 1.0f) {
                            a95Var2.c.setAlpha(yv7.d4);
                            f = M;
                            hd0Var.a(canvas, hd0Var.H, hd0Var.I, f, hd0Var.y, a95Var2.c);
                        } else {
                            f = M;
                        }
                        a95Var.c.setAlpha((int) (hd0Var.f * 255.0f));
                        hd0Var.a(canvas, hd0Var.H, hd0Var.I, f, hd0Var.y, a95Var.c);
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
                ((bh1) obj).Q(canvas, rectF);
                break;
            case 4:
                v22 v22Var = (v22) obj;
                Paint paint2 = v22Var.g4;
                if (v22Var.d != null) {
                    yz yzVar = v22Var.i3;
                    float f2 = yzVar.h;
                    float f3 = yzVar.u;
                    float f4 = yzVar.i;
                    float max = Math.max(f3, rectF.bottom);
                    if (max > f3 && f4 > f2) {
                        paint2.setColor(v22Var.i4);
                        paint2.setAlpha((int) (Color.alpha(v22Var.i4) * 1.0f));
                        canvas.drawRect(f2, f3, f4, max, paint2);
                    }
                    int childCount = v22Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = v22Var.d.getChildAt(i);
                        if (childAt instanceof j22) {
                            j22 j22Var = (j22) childAt;
                            i22 i22Var = j22Var.L;
                            if (j22Var.getVisibility() == 0 && j22Var.getAlpha() > 0.0f) {
                                if (yzVar.m) {
                                    canvas.save();
                                    float f5 = yzVar.h;
                                    float f6 = yzVar.u;
                                    canvas.clipRect(f5, f6, yzVar.i, Math.max(f6, rectF.bottom));
                                    vm0.c(canvas, rectF, j22Var, i22Var);
                                    canvas.restore();
                                } else {
                                    vm0.c(canvas, rectF, j22Var, i22Var);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 5:
                t54 t54Var = (t54) obj;
                h44 h44Var = t54Var.T;
                vm0.a(h44Var, canvas, rectF, h44Var, t54Var);
                j34 j34Var = t54Var.l0;
                vm0.a(j34Var, canvas, rectF, j34Var, t54Var);
                j34 j34Var2 = t54Var.H0;
                vm0.a(j34Var2, canvas, rectF, j34Var2, t54Var);
                break;
            case 6:
                ((qj6) obj).m0(canvas, rectF);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                kf9 kf9Var = premiumPreviewFragment.a;
                vm0.a(kf9Var, canvas, rectF, kf9Var, premiumPreviewFragment.h0);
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
                v09 v09Var = ((ProfileActivity) obj).g1;
                int i2 = v09.V;
                v09Var.S = true;
                v09Var.draw(canvas);
                v09Var.S = false;
                break;
            case 10:
                oy8 oy8Var = (oy8) obj;
                vl0 vl0Var = oy8Var.V2;
                if (vl0Var != null) {
                    vl0Var.e(canvas, rectF);
                    break;
                } else {
                    we9 we9Var = oy8Var.K2;
                    if (we9Var != null) {
                        we9Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 11:
                z9a z9aVar = (z9a) obj;
                kf9 kf9Var2 = z9aVar.m1;
                vm0.b(kf9Var2, canvas, rectF, kf9Var2, z9aVar.b, yv7.d4);
                break;
            case 12:
                rma rmaVar = (rma) obj;
                sla slaVar = rmaVar.z1;
                vm0.a(slaVar, canvas, rectF, slaVar, rmaVar.b);
                break;
            case 13:
                cof cofVar = (cof) obj;
                xa xaVar = cofVar.a;
                vm0.a(xaVar, canvas, rectF, xaVar, (ViewGroup) cofVar.fragmentView);
                pnf pnfVar = cofVar.e;
                if (pnfVar != null && cofVar.n != null && pnfVar.getVisibility() == 0 && cofVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(cofVar.n.getX() + cofVar.e.getLeft(), cofVar.n.getY() + cofVar.e.getTop());
                    canvas.concat(cofVar.e.getMatrix());
                    if (cofVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, cofVar.e.getWidth(), cofVar.e.getHeight(), (int) (cofVar.e.getAlpha() * 255.0f));
                    }
                    cofVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
            case 14:
                ((nrf) obj).w.draw(canvas);
                break;
            default:
                ((dsf) obj).r.draw(canvas);
                break;
        }
    }
}
