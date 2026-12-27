// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sd0 implements yu5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sd0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yu5
    public final void a(mxb mxbVar, RectF rectF) {
        byte b = this.a;
        mxbVar.b = true;
    }

    @Override // yu5
    public final void e(Canvas canvas, RectF rectF) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ge0 ge0Var = (ge0) obj;
                Paint paint = ge0Var.b0;
                paint.setColor(ge0Var.getThemedColor(fqd.U6));
                canvas.drawRect(rectF, paint);
                if (!ge0Var.W) {
                    xd0 xd0Var = ge0Var.a;
                    cd5 cd5Var = xd0Var.d;
                    cd5 cd5Var2 = xd0Var.e;
                    ge0 ge0Var2 = xd0Var.S;
                    if (xd0Var.h != null && !Float.isNaN(xd0Var.L)) {
                        canvas.save();
                        canvas.translate(xd0Var.J, xd0Var.K);
                        canvas.clipRect(0.0f, (-r5) / 2.0f, xd0Var.getMeasuredWidth(), (((ge0Var2.d - ge0Var2.c) / 2.0f) * ge0Var2.I) + xd0Var.getMeasuredHeight());
                        float M = an.M(50.0f);
                        if (xd0Var.f != 1.0f) {
                            cd5Var2.c.setAlpha(q28.d4);
                            f = M;
                            xd0Var.a(canvas, xd0Var.H, xd0Var.I, f, xd0Var.y, cd5Var2.c);
                        } else {
                            f = M;
                        }
                        cd5Var.c.setAlpha((int) (xd0Var.f * 255.0f));
                        xd0Var.a(canvas, xd0Var.H, xd0Var.I, f, xd0Var.y, cd5Var.c);
                        canvas.restore();
                        break;
                    }
                }
                break;
            case 1:
                iu0 iu0Var = (iu0) obj;
                RectF rectF2 = iu0Var.H;
                if (iu0Var.s == null) {
                    ju0 ju0Var = iu0Var.d;
                    rn0.a(ju0Var, canvas, rectF, ju0Var, iu0Var.c);
                    break;
                } else {
                    iu0Var.q0(rectF2);
                    canvas.save();
                    canvas.clipRect(rectF2);
                    ju0 ju0Var2 = iu0Var.d;
                    rn0.b(ju0Var2, canvas, rectF, ju0Var2, iu0Var.c, (int) ((iu0Var.s != null ? Math.min(1.0f, iu0Var.x / 0.22f) : 1.0f) * 255.0f));
                    canvas.restore();
                    break;
                }
            case 2:
                d01 d01Var = (d01) obj;
                ViewGroup viewGroup = d01Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == d01Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            case 3:
                ((ri1) obj).R(canvas, rectF);
                break;
            case 4:
                s42 s42Var = (s42) obj;
                Paint paint2 = s42Var.g4;
                if (s42Var.d != null) {
                    n00 n00Var = s42Var.i3;
                    float f2 = n00Var.h;
                    float f3 = n00Var.u;
                    float f4 = n00Var.i;
                    float max = Math.max(f3, rectF.bottom);
                    if (max > f3 && f4 > f2) {
                        paint2.setColor(s42Var.i4);
                        paint2.setAlpha((int) (Color.alpha(s42Var.i4) * 1.0f));
                        canvas.drawRect(f2, f3, f4, max, paint2);
                    }
                    int childCount = s42Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = s42Var.d.getChildAt(i);
                        if (childAt instanceof g42) {
                            g42 g42Var = (g42) childAt;
                            f42 f42Var = g42Var.L;
                            if (g42Var.getVisibility() == 0 && g42Var.getAlpha() > 0.0f) {
                                if (n00Var.m) {
                                    canvas.save();
                                    float f5 = n00Var.h;
                                    float f6 = n00Var.u;
                                    canvas.clipRect(f5, f6, n00Var.i, Math.max(f6, rectF.bottom));
                                    rn0.c(canvas, rectF, g42Var, f42Var);
                                    canvas.restore();
                                } else {
                                    rn0.c(canvas, rectF, g42Var, f42Var);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 5:
                i94 i94Var = (i94) obj;
                v74 v74Var = i94Var.T;
                rn0.a(v74Var, canvas, rectF, v74Var, i94Var);
                n64 n64Var = i94Var.l0;
                rn0.a(n64Var, canvas, rectF, n64Var, i94Var);
                s64 s64Var = i94Var.H0;
                rn0.a(s64Var, canvas, rectF, s64Var, i94Var);
                break;
            case 6:
                ((vp6) obj).m0(canvas, rectF);
                break;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                pn9 pn9Var = premiumPreviewFragment.a;
                rn0.a(pn9Var, canvas, rectF, pn9Var, premiumPreviewFragment.h0);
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
                q89 q89Var = ((ProfileActivity) obj).g1;
                int i2 = q89.V;
                q89Var.S = true;
                q89Var.draw(canvas);
                q89Var.S = false;
                break;
            case 10:
                d69 d69Var = (d69) obj;
                rm0 rm0Var = d69Var.V2;
                if (rm0Var != null) {
                    rm0Var.e(canvas, rectF);
                    break;
                } else {
                    bn9 bn9Var = d69Var.K2;
                    if (bn9Var != null) {
                        bn9Var.e(canvas, rectF);
                        break;
                    }
                }
                break;
            case 11:
                uia uiaVar = (uia) obj;
                pn9 pn9Var2 = uiaVar.m1;
                rn0.b(pn9Var2, canvas, rectF, pn9Var2, uiaVar.b, q28.d4);
                break;
            case 12:
                bwa bwaVar = (bwa) obj;
                cva cvaVar = bwaVar.z1;
                rn0.a(cvaVar, canvas, rectF, cvaVar, bwaVar.b);
                break;
            case 13:
                bwe bweVar = (bwe) obj;
                za zaVar = bweVar.a;
                rn0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) bweVar.fragmentView);
                ove oveVar = bweVar.e;
                if (oveVar != null && bweVar.n != null && oveVar.getVisibility() == 0 && bweVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(bweVar.n.getX() + bweVar.e.getLeft(), bweVar.n.getY() + bweVar.e.getTop());
                    canvas.concat(bweVar.e.getMatrix());
                    if (bweVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, bweVar.e.getWidth(), bweVar.e.getHeight(), (int) (bweVar.e.getAlpha() * 255.0f));
                    }
                    bweVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    break;
                }
                break;
            case 14:
                ((nze) obj).w.draw(canvas);
                break;
            default:
                ((c0f) obj).r.draw(canvas);
                break;
        }
    }
}
