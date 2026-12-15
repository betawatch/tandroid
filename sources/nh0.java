// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh0 implements hp5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // hp5
    public final void a(sob sobVar, RectF rectF) {
        byte b = this.a;
        sobVar.b = true;
    }

    @Override // hp5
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
                j7a j7aVar = (j7a) obj2;
                em0.a(j7aVar, canvas2, rectF3, j7aVar, (FrameLayout) obj);
                break;
            case 1:
                dg9 dg9Var = (dg9) obj2;
                em0.a(dg9Var, canvas2, rectF3, dg9Var, (FrameLayout) obj);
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
                    if (childAt instanceof dg9) {
                        dg9 dg9Var2 = (dg9) childAt;
                        em0.a(dg9Var2, canvas2, rectF3, dg9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((dl5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((ws6) obj2).S.x(canvas2, rectF3, (s86) obj);
                break;
            case 7:
                mt7 mt7Var = (mt7) obj2;
                s86 s86Var = (s86) obj;
                it7[] it7VarArr = mt7Var.b;
                int length = it7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    it7 it7Var = it7VarArr[i2];
                    ht7 ht7Var = it7Var.g;
                    if (ht7Var != null && ht7Var.H && ht7Var.getVisibility() == 0 && ht7Var.getAlpha() > 0.0f) {
                        float alpha = ht7Var.getAlpha();
                        if (it7Var != it7VarArr[2]) {
                            if (mt7Var.x.getVisibility() == 0 && mt7Var.x.getAlpha() > 0.0f) {
                                alpha *= mt7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        em0.b(ht7Var, canvas2, rectF2, ht7Var, s86Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                urc urcVar = (urc) obj;
                RectF rectF4 = ProfileActivity.s7;
                n19 n19Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float g2 = profileActivity.g2();
                if (g2 > 0.0f) {
                    n19Var.a(canvas2, g2);
                }
                wy8 wy8Var = profileActivity.O;
                float f2 = (wy8Var == null || wy8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.n6;
                if (f2 < 1.0f) {
                    m19 m19Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (gtc.c(m19Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        em0.a(new jc0(profileActivity, (byte) 9), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    yy8 yy8Var = profileActivity.a;
                    Objects.requireNonNull(yy8Var);
                    f = 255.0f;
                    em0.a(new jc0(yy8Var, (byte) 10), canvas2, rectF3, profileActivity.a, viewGroup);
                    urcVar.e(canvas2, rectF3);
                } else {
                    f = 255.0f;
                }
                if (f2 > 0.0f) {
                    float y = f2 < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    if (g2 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y));
                        n19Var.a(canvas2, f2);
                        canvas2.restore();
                    }
                    if (g2 < 1.0f) {
                        paint.setColor(cyb.u0(cyb.U6, profileActivity.A0));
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
                ((j9b) obj2).V.d(canvas2, rectF3, (d8b) obj);
                break;
            default:
                ((urb) obj2).V.d(canvas2, rectF3, (d8b) obj);
                break;
        }
    }
}
