// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh0 implements kp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // kp5
    public final void a(xob xobVar, RectF rectF) {
        byte b = this.a;
        xobVar.b = true;
    }

    @Override // kp5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        float f;
        Canvas canvas2 = canvas;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                m7a m7aVar = (m7a) obj2;
                em0.a(m7aVar, canvas2, rectF3, m7aVar, (FrameLayout) obj);
                break;
            case 1:
                gg9 gg9Var = (gg9) obj2;
                em0.a(gg9Var, canvas2, rectF3, gg9Var, (FrameLayout) obj);
                break;
            case 2:
                ((ju0) obj2).f.d(canvas2, rectF3, (fe) obj);
                break;
            case 3:
                ((l81) obj2).c0.d(canvas2, rectF3, (mh0) obj);
                break;
            case 4:
                vb3 vb3Var = (vb3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = vb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = vb3Var.a.getChildAt(i);
                    if (childAt instanceof gg9) {
                        gg9 gg9Var2 = (gg9) childAt;
                        em0.a(gg9Var2, canvas2, rectF3, gg9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((gl5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((zs6) obj2).S.x(canvas2, rectF3, (v86) obj);
                break;
            case 7:
                pt7 pt7Var = (pt7) obj2;
                v86 v86Var = (v86) obj;
                lt7[] lt7VarArr = pt7Var.b;
                int length = lt7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    lt7 lt7Var = lt7VarArr[i2];
                    kt7 kt7Var = lt7Var.g;
                    if (kt7Var != null && kt7Var.H && kt7Var.getVisibility() == 0 && kt7Var.getAlpha() > 0.0f) {
                        float alpha = kt7Var.getAlpha();
                        if (lt7Var != lt7VarArr[2]) {
                            if (pt7Var.x.getVisibility() == 0 && pt7Var.x.getAlpha() > 0.0f) {
                                alpha *= pt7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        em0.b(kt7Var, canvas2, rectF2, kt7Var, v86Var, (int) (Math.min(1.0f, alpha) * 255.0f));
                        i2++;
                        rectF3 = rectF2;
                    }
                    rectF2 = rectF3;
                    i2++;
                    rectF3 = rectF2;
                }
                break;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                yrc yrcVar = (yrc) obj;
                RectF rectF4 = ProfileActivity.s7;
                q19 q19Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float g2 = profileActivity.g2();
                if (g2 > 0.0f) {
                    q19Var.a(canvas2, g2);
                }
                zy8 zy8Var = profileActivity.O;
                float f2 = (zy8Var == null || zy8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.n6;
                if (f2 < 1.0f) {
                    p19 p19Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (ktc.c(p19Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        em0.a(new jc0(profileActivity, (byte) 9), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    bz8 bz8Var = profileActivity.a;
                    Objects.requireNonNull(bz8Var);
                    f = 255.0f;
                    em0.a(new jc0(bz8Var, (byte) 10), canvas2, rectF3, profileActivity.a, viewGroup);
                    yrcVar.e(canvas2, rectF3);
                } else {
                    f = 255.0f;
                }
                if (f2 > 0.0f) {
                    float y = f2 < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    if (g2 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y));
                        q19Var.a(canvas2, f2);
                        canvas2.restore();
                    }
                    if (g2 < 1.0f) {
                        paint.setColor(gyb.u0(gyb.U6, profileActivity.A0));
                        paint.setAlpha((int) ((1.0f - g2) * f2 * f));
                        canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                        canvas2 = canvas;
                    }
                }
                profileActivity.O.x(canvas2, rectF3, viewGroup);
                ProfileActivity.L1(profileActivity.u0, canvas2, rectF3, viewGroup);
                ProfileActivity.L1(profileActivity.o0, canvas2, rectF3, viewGroup);
                ProfileActivity.L1(profileActivity.n0, canvas2, rectF3, viewGroup);
                break;
            case 9:
                ((m9b) obj2).V.d(canvas2, rectF3, (h8b) obj);
                break;
            default:
                ((bsb) obj2).V.d(canvas2, rectF3, (h8b) obj);
                break;
        }
    }
}
