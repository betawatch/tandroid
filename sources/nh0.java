// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh0 implements ko5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // ko5
    public final void a(anb anbVar, RectF rectF) {
        byte b = this.a;
        anbVar.b = true;
    }

    @Override // ko5
    public final void f(Canvas canvas, RectF rectF) {
        RectF rectF2;
        float f;
        Canvas canvas2 = canvas;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                c6a c6aVar = (c6a) obj2;
                em0.a(c6aVar, canvas2, rectF3, c6aVar, (FrameLayout) obj);
                break;
            case 1:
                ye9 ye9Var = (ye9) obj2;
                em0.a(ye9Var, canvas2, rectF3, ye9Var, (FrameLayout) obj);
                break;
            case 2:
                ((ju0) obj2).f.d(canvas2, rectF3, (ee) obj);
                break;
            case 3:
                ((i81) obj2).c0.d(canvas2, rectF3, (mh0) obj);
                break;
            case 4:
                hb3 hb3Var = (hb3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = hb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = hb3Var.a.getChildAt(i);
                    if (childAt instanceof ye9) {
                        ye9 ye9Var2 = (ye9) childAt;
                        em0.a(ye9Var2, canvas2, rectF3, ye9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((gk5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((zr6) obj2).S.x(canvas2, rectF3, (u76) obj);
                break;
            case 7:
                ms7 ms7Var = (ms7) obj2;
                u76 u76Var = (u76) obj;
                is7[] is7VarArr = ms7Var.b;
                int length = is7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    is7 is7Var = is7VarArr[i2];
                    hs7 hs7Var = is7Var.g;
                    if (hs7Var != null && hs7Var.H && hs7Var.getVisibility() == 0 && hs7Var.getAlpha() > 0.0f) {
                        float alpha = hs7Var.getAlpha();
                        if (is7Var != is7VarArr[2]) {
                            if (ms7Var.x.getVisibility() == 0 && ms7Var.x.getAlpha() > 0.0f) {
                                alpha *= ms7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        em0.b(hs7Var, canvas2, rectF2, hs7Var, u76Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                tpc tpcVar = (tpc) obj;
                RectF rectF4 = ProfileActivity.s7;
                i09 i09Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float g2 = profileActivity.g2();
                if (g2 > 0.0f) {
                    i09Var.a(canvas2, g2);
                }
                sx8 sx8Var = profileActivity.O;
                float f2 = (sx8Var == null || sx8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.n6;
                if (f2 < 1.0f) {
                    h09 h09Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (frc.c(h09Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        em0.a(new ic0(profileActivity, (byte) 9), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    ux8 ux8Var = profileActivity.a;
                    Objects.requireNonNull(ux8Var);
                    f = 255.0f;
                    em0.a(new ic0(ux8Var, (byte) 10), canvas2, rectF3, profileActivity.a, viewGroup);
                    tpcVar.f(canvas2, rectF3);
                } else {
                    f = 255.0f;
                }
                if (f2 > 0.0f) {
                    float y = f2 < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    if (g2 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y));
                        i09Var.a(canvas2, f2);
                        canvas2.restore();
                    }
                    if (g2 < 1.0f) {
                        paint.setColor(jwb.w0(jwb.a7, profileActivity.A0));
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
                ((t7b) obj2).V.d(canvas2, rectF3, (o6b) obj);
                break;
            default:
                ((cqb) obj2).V.d(canvas2, rectF3, (o6b) obj);
                break;
        }
    }
}
