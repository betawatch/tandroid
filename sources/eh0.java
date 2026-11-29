// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh0 implements sk5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // sk5
    public final void a(rhb rhbVar, RectF rectF) {
        byte b = this.a;
        rhbVar.b = true;
    }

    @Override // sk5
    public final void g(Canvas canvas, RectF rectF) {
        Canvas canvas2;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                g1a g1aVar = (g1a) obj2;
                ul0.a(g1aVar, canvas, rectF, g1aVar, (FrameLayout) obj);
                break;
            case 1:
                u99 u99Var = (u99) obj2;
                ul0.a(u99Var, canvas, rectF, u99Var, (FrameLayout) obj);
                break;
            case 2:
                ((au0) obj2).f.d(canvas, rectF, (ke) obj);
                break;
            case 3:
                ((z71) obj2).c0.d(canvas, rectF, (zg0) obj);
                break;
            case 4:
                ia3 ia3Var = (ia3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = ia3Var.a.getChildCount();
                while (i < childCount) {
                    View childAt = ia3Var.a.getChildAt(i);
                    if (childAt instanceof u99) {
                        u99 u99Var2 = (u99) childAt;
                        ul0.a(u99Var2, canvas, rectF, u99Var2, b6Var);
                    }
                    i++;
                }
                break;
            case 5:
                ((ng5) obj2).n.w(canvas, rectF, (FrameLayout) obj);
                break;
            case 6:
                ((co6) obj2).S.w(canvas, rectF, (a46) obj);
                break;
            case 7:
                a46 a46Var = (a46) obj;
                oo7[] oo7VarArr = ((qo7) obj2).b;
                int length = oo7VarArr.length;
                while (i < length) {
                    no7 no7Var = oo7VarArr[i].f;
                    if (no7Var != null && no7Var.H && no7Var.getVisibility() == 0 && no7Var.getAlpha() > 0.0f) {
                        ul0.a(no7Var, canvas, rectF, no7Var, a46Var);
                    }
                    i++;
                }
                break;
            case 8:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                okc okcVar = (okc) obj;
                RectF rectF2 = ProfileActivity.e7;
                Paint paint = profileActivity.Y6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                vt8 vt8Var = profileActivity.O;
                float f = (vt8Var == null || vt8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.b6;
                if (f < 1.0f) {
                    xu8 xu8Var = profileActivity.d1;
                    RectF rectF3 = ProfileActivity.e7;
                    if (amc.c(xu8Var, viewGroup, rectF3) && RectF.intersects(rectF3, rectF)) {
                        ul0.a(new ms0(profileActivity, (byte) 8), canvas, rectF, profileActivity.d1, viewGroup);
                    }
                    os8 os8Var = profileActivity.a;
                    Objects.requireNonNull(os8Var);
                    ul0.a(new ms0(os8Var, (byte) 9), canvas, rectF, profileActivity.a, viewGroup);
                    okcVar.g(canvas, rectF);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(brb.v0(brb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(rectF.left, rectF.top, rectF.right, Math.min(rectF.bottom, y), paint);
                } else {
                    canvas2 = canvas;
                }
                profileActivity.O.w(canvas2, rectF, viewGroup);
                ProfileActivity.G1(profileActivity.u0, canvas2, rectF, viewGroup);
                ProfileActivity.G1(profileActivity.o0, canvas2, rectF, viewGroup);
                ProfileActivity.G1(profileActivity.n0, canvas2, rectF, viewGroup);
                break;
            case 9:
                ((h2b) obj2).V.d(canvas, rectF, (e1b) obj);
                break;
            default:
                ((tkb) obj2).V.d(canvas, rectF, (e1b) obj);
                break;
        }
    }
}
