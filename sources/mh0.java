// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh0 implements lo5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // lo5
    public final void a(enb enbVar, RectF rectF) {
        byte b = this.a;
        enbVar.b = true;
    }

    @Override // lo5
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
                k6a k6aVar = (k6a) obj2;
                dm0.a(k6aVar, canvas2, rectF3, k6aVar, (FrameLayout) obj);
                break;
            case 1:
                hf9 hf9Var = (hf9) obj2;
                dm0.a(hf9Var, canvas2, rectF3, hf9Var, (FrameLayout) obj);
                break;
            case 2:
                ((ju0) obj2).f.d(canvas2, rectF3, (fe) obj);
                break;
            case 3:
                ((i81) obj2).c0.d(canvas2, rectF3, (lh0) obj);
                break;
            case 4:
                jb3 jb3Var = (jb3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = jb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = jb3Var.a.getChildAt(i);
                    if (childAt instanceof hf9) {
                        hf9 hf9Var2 = (hf9) childAt;
                        dm0.a(hf9Var2, canvas2, rectF3, hf9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((hk5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((as6) obj2).S.x(canvas2, rectF3, (i46) obj);
                break;
            case 7:
                zs7 zs7Var = (zs7) obj2;
                i46 i46Var = (i46) obj;
                vs7[] vs7VarArr = zs7Var.b;
                int length = vs7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    vs7 vs7Var = vs7VarArr[i2];
                    us7 us7Var = vs7Var.g;
                    if (us7Var != null && us7Var.H && us7Var.getVisibility() == 0 && us7Var.getAlpha() > 0.0f) {
                        float alpha = us7Var.getAlpha();
                        if (vs7Var != vs7VarArr[2]) {
                            if (zs7Var.x.getVisibility() == 0 && zs7Var.x.getAlpha() > 0.0f) {
                                alpha *= zs7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        dm0.b(us7Var, canvas2, rectF2, us7Var, i46Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                dqc dqcVar = (dqc) obj;
                RectF rectF4 = ProfileActivity.s7;
                s09 s09Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float f2 = profileActivity.f2();
                if (f2 > 0.0f) {
                    s09Var.a(canvas2, f2);
                }
                by8 by8Var = profileActivity.O;
                float f3 = (by8Var == null || by8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.n6;
                if (f3 < 1.0f) {
                    r09 r09Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (prc.c(r09Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        dm0.a(new us0(profileActivity, (byte) 8), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    dy8 dy8Var = profileActivity.a;
                    Objects.requireNonNull(dy8Var);
                    f = 255.0f;
                    dm0.a(new us0(dy8Var, (byte) 9), canvas2, rectF3, profileActivity.a, viewGroup);
                    dqcVar.f(canvas2, rectF3);
                } else {
                    f = 255.0f;
                }
                if (f3 > 0.0f) {
                    float y = f3 < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    if (f2 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y));
                        s09Var.a(canvas2, f3);
                        canvas2.restore();
                    }
                    if (f2 < 1.0f) {
                        paint.setColor(nwb.w0(nwb.a7, profileActivity.A0));
                        paint.setAlpha((int) ((1.0f - f2) * f3 * f));
                        canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                        canvas2 = canvas;
                    }
                }
                profileActivity.O.x(canvas2, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.u0, canvas2, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.o0, canvas2, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.n0, canvas2, rectF3, viewGroup);
                break;
            case 9:
                ((y7b) obj2).V.d(canvas2, rectF3, (s6b) obj);
                break;
            default:
                ((gqb) obj2).V.d(canvas2, rectF3, (s6b) obj);
                break;
        }
    }
}
