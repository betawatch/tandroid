// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dg0 implements xj5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dg0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // xj5
    public final void a(hhb hhbVar, RectF rectF) {
        byte b = this.a;
        hhbVar.b = true;
    }

    @Override // xj5
    public final void g(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                y0a y0aVar = (y0a) obj2;
                uk0.a(y0aVar, canvas, rectF3, y0aVar, (FrameLayout) obj);
                break;
            case 1:
                l99 l99Var = (l99) obj2;
                uk0.a(l99Var, canvas, rectF3, l99Var, (FrameLayout) obj);
                break;
            case 2:
                ((at0) obj2).f.d(canvas, rectF3, (jd) obj);
                break;
            case 3:
                ((a71) obj2).c0.d(canvas, rectF3, (tg0) obj);
                break;
            case 4:
                j93 j93Var = (j93) obj2;
                b6 b6Var = (b6) obj;
                int childCount = j93Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = j93Var.a.getChildAt(i);
                    if (childAt instanceof l99) {
                        l99 l99Var2 = (l99) childAt;
                        uk0.a(l99Var2, canvas, rectF3, l99Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((sf5) obj2).n.u(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((jn6) obj2).S.u(canvas, rectF3, (f36) obj);
                break;
            case 7:
                zn7 zn7Var = (zn7) obj2;
                f36 f36Var = (f36) obj;
                wn7[] wn7VarArr = zn7Var.b;
                int length = wn7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    wn7 wn7Var = wn7VarArr[i2];
                    vn7 vn7Var = wn7Var.f;
                    if (vn7Var != null && vn7Var.H && vn7Var.getVisibility() == 0 && vn7Var.getAlpha() > 0.0f) {
                        float alpha = vn7Var.getAlpha();
                        if (wn7Var != wn7VarArr[2]) {
                            if (zn7Var.w.getVisibility() == 0 && zn7Var.w.getAlpha() > 0.0f) {
                                alpha *= zn7Var.w.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        uk0.b(vn7Var, canvas, rectF2, vn7Var, f36Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                ckc ckcVar = (ckc) obj;
                RectF rectF4 = ProfileActivity.Z6;
                Paint paint = profileActivity.T6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                mt8 mt8Var = profileActivity.O;
                float f = (mt8Var == null || mt8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.W5;
                if (f < 1.0f) {
                    ou8 ou8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.Z6;
                    if (plc.c(ou8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        uk0.a(new mr0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    es8 es8Var = profileActivity.a;
                    Objects.requireNonNull(es8Var);
                    uk0.a(new mr0(es8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    ckcVar.g(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(pqb.v0(pqb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.O.u(canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.E1(profileActivity.n0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((b2b) obj2).V.d(canvas, rectF3, (y0b) obj);
                break;
            default:
                ((ikb) obj2).V.d(canvas, rectF3, (y0b) obj);
                break;
        }
    }
}
