// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh0 implements vp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // vp5
    public final void a(erb erbVar, RectF rectF) {
        byte b = this.a;
        erbVar.b = true;
    }

    @Override // vp5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                h9a h9aVar = (h9a) obj2;
                dm0.a(h9aVar, canvas, rectF3, h9aVar, (FrameLayout) obj);
                break;
            case 1:
                bi9 bi9Var = (bi9) obj2;
                dm0.a(bi9Var, canvas, rectF3, bi9Var, (FrameLayout) obj);
                break;
            case 2:
                ((fu0) obj2).f.d(canvas, rectF3, (fe) obj);
                break;
            case 3:
                ((i81) obj2).c0.d(canvas, rectF3, (mh0) obj);
                break;
            case 4:
                qb3 qb3Var = (qb3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = qb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = qb3Var.a.getChildAt(i);
                    if (childAt instanceof bi9) {
                        bi9 bi9Var2 = (bi9) childAt;
                        dm0.a(bi9Var2, canvas, rectF3, bi9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((rl5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((bu6) obj2).S.x(canvas, rectF3, (bm6) obj);
                break;
            case 7:
                su7 su7Var = (su7) obj2;
                bm6 bm6Var = (bm6) obj;
                ou7[] ou7VarArr = su7Var.b;
                int length = ou7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    ou7 ou7Var = ou7VarArr[i2];
                    nu7 nu7Var = ou7Var.h;
                    if (nu7Var != null && nu7Var.H && nu7Var.getVisibility() == 0 && nu7Var.getAlpha() > 0.0f) {
                        float alpha = nu7Var.getAlpha();
                        if (ou7Var != ou7VarArr[2]) {
                            if (su7Var.x.getVisibility() == 0 && su7Var.x.getAlpha() > 0.0f) {
                                alpha *= su7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        dm0.b(nu7Var, canvas, rectF2, nu7Var, bm6Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                fvc fvcVar = (fvc) obj;
                RectF rectF4 = ProfileActivity.g7;
                Paint paint = profileActivity.a7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                o09 o09Var = profileActivity.O;
                float f = (o09Var == null || o09Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.a6;
                if (f < 1.0f) {
                    b39 b39Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.g7;
                    if (rwc.c(b39Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        dm0.a(new jc0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    q09 q09Var = profileActivity.a;
                    Objects.requireNonNull(q09Var);
                    dm0.a(new jc0(q09Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    fvcVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(p0c.u0(p0c.U6, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.O.x(canvas, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.K1(profileActivity.n0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((fbb) obj2).V.d(canvas, rectF3, (aab) obj);
                break;
            case 10:
                ((hub) obj2).V.d(canvas, rectF3, (aab) obj);
                break;
            case 11:
                e8d e8dVar = (e8d) obj2;
                dm0.a(new jc0(e8dVar, (byte) 14), canvas, rectF3, e8dVar.w, (FrameLayout) obj);
                break;
            default:
                u8d u8dVar = (u8d) obj2;
                dm0.a(new jc0(u8dVar, (byte) 15), canvas, rectF3, u8dVar.r, (FrameLayout) obj);
                break;
        }
    }
}
