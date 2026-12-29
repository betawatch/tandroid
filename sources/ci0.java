// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci0 implements np5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ci0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // np5
    public final void a(epb epbVar, RectF rectF) {
        byte b = this.a;
        epbVar.b = true;
    }

    @Override // np5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                m8a m8aVar = (m8a) obj2;
                vm0.a(m8aVar, canvas, rectF3, m8aVar, (FrameLayout) obj);
                break;
            case 1:
                ch9 ch9Var = (ch9) obj2;
                vm0.a(ch9Var, canvas, rectF3, ch9Var, (FrameLayout) obj);
                break;
            case 2:
                ((ru0) obj2).f.d(canvas, rectF3, (bf) obj);
                break;
            case 3:
                ((t81) obj2).f0.d(canvas, rectF3, (ag0) obj);
                break;
            case 4:
                bb3 bb3Var = (bb3) obj2;
                a6 a6Var = (a6) obj;
                int childCount = bb3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = bb3Var.a.getChildAt(i);
                    if (childAt instanceof ch9) {
                        ch9 ch9Var2 = (ch9) childAt;
                        vm0.a(ch9Var2, canvas, rectF3, ch9Var2, a6Var);
                    }
                }
                break;
            case 5:
                ((kl5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((gu6) obj2).V.x(canvas, rectF3, (tx5) obj);
                break;
            case 7:
                xu7 xu7Var = (xu7) obj2;
                tx5 tx5Var = (tx5) obj;
                tu7[] tu7VarArr = xu7Var.b;
                int length = tu7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    tu7 tu7Var = tu7VarArr[i2];
                    su7 su7Var = tu7Var.h;
                    if (su7Var != null && su7Var.K && su7Var.getVisibility() == 0 && su7Var.getAlpha() > 0.0f) {
                        float alpha = su7Var.getAlpha();
                        if (tu7Var != tu7VarArr[2]) {
                            if (xu7Var.x.getVisibility() == 0 && xu7Var.x.getAlpha() > 0.0f) {
                                alpha *= xu7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        vm0.b(su7Var, canvas, rectF2, su7Var, tx5Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                fif fifVar = (fif) obj;
                RectF rectF4 = ProfileActivity.o7;
                Paint paint = profileActivity.i7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                e09 e09Var = profileActivity.R;
                float f = (e09Var == null || e09Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.i6;
                if (f < 1.0f) {
                    m29 m29Var = profileActivity.g1;
                    RectF rectF5 = ProfileActivity.o7;
                    if (tjf.c(m29Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        vm0.a(new cd0(profileActivity, (byte) 9), canvas, rectF3, profileActivity.g1, viewGroup);
                    }
                    g09 g09Var = profileActivity.a;
                    Objects.requireNonNull(g09Var);
                    vm0.a(new cd0(g09Var, (byte) 10), canvas, rectF3, profileActivity.a, viewGroup);
                    fifVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.R.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(yle.u0(yle.U6, profileActivity.D0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.R.x(canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.x0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.r0, canvas, rectF3, viewGroup);
                ProfileActivity.S1(profileActivity.q0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((l9b) obj2).Y.d(canvas, rectF3, (h8b) obj);
                break;
            case 10:
                ((wfe) obj2).Y.d(canvas, rectF3, (h8b) obj);
                break;
            case 11:
                gvf gvfVar = (gvf) obj2;
                vm0.a(new cd0(gvfVar, (byte) 14), canvas, rectF3, gvfVar.w, (FrameLayout) obj);
                break;
            default:
                xvf xvfVar = (xvf) obj2;
                vm0.a(new cd0(xvfVar, (byte) 15), canvas, rectF3, xvfVar.r, (FrameLayout) obj);
                break;
        }
    }
}
