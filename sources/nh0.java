// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh0 implements fp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // fp5
    public final void a(lob lobVar, RectF rectF) {
        byte b = this.a;
        lobVar.b = true;
    }

    @Override // fp5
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
                g7a g7aVar = (g7a) obj2;
                em0.a(g7aVar, canvas2, rectF3, g7aVar, (FrameLayout) obj);
                break;
            case 1:
                ag9 ag9Var = (ag9) obj2;
                em0.a(ag9Var, canvas2, rectF3, ag9Var, (FrameLayout) obj);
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
                    if (childAt instanceof ag9) {
                        ag9 ag9Var2 = (ag9) childAt;
                        em0.a(ag9Var2, canvas2, rectF3, ag9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((bl5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((us6) obj2).S.x(canvas2, rectF3, (q86) obj);
                break;
            case 7:
                jt7 jt7Var = (jt7) obj2;
                q86 q86Var = (q86) obj;
                ft7[] ft7VarArr = jt7Var.b;
                int length = ft7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    ft7 ft7Var = ft7VarArr[i2];
                    et7 et7Var = ft7Var.g;
                    if (et7Var != null && et7Var.H && et7Var.getVisibility() == 0 && et7Var.getAlpha() > 0.0f) {
                        float alpha = et7Var.getAlpha();
                        if (ft7Var != ft7VarArr[2]) {
                            if (jt7Var.x.getVisibility() == 0 && jt7Var.x.getAlpha() > 0.0f) {
                                alpha *= jt7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        em0.b(et7Var, canvas2, rectF2, et7Var, q86Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                mrc mrcVar = (mrc) obj;
                RectF rectF4 = ProfileActivity.s7;
                k19 k19Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float g2 = profileActivity.g2();
                if (g2 > 0.0f) {
                    k19Var.a(canvas2, g2);
                }
                sy8 sy8Var = profileActivity.O;
                float f2 = (sy8Var == null || sy8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.n6;
                if (f2 < 1.0f) {
                    j19 j19Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (ysc.c(j19Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        em0.a(new jc0(profileActivity, (byte) 9), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    uy8 uy8Var = profileActivity.a;
                    Objects.requireNonNull(uy8Var);
                    f = 255.0f;
                    em0.a(new jc0(uy8Var, (byte) 10), canvas2, rectF3, profileActivity.a, viewGroup);
                    mrcVar.e(canvas2, rectF3);
                } else {
                    f = 255.0f;
                }
                if (f2 > 0.0f) {
                    float y = f2 < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    if (g2 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y));
                        k19Var.a(canvas2, f2);
                        canvas2.restore();
                    }
                    if (g2 < 1.0f) {
                        paint.setColor(vxb.u0(vxb.U6, profileActivity.A0));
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
                ((g9b) obj2).V.d(canvas2, rectF3, (a8b) obj);
                break;
            default:
                ((nrb) obj2).V.d(canvas2, rectF3, (a8b) obj);
                break;
        }
    }
}
