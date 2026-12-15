// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh0 implements ip5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nh0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // ip5
    public final void a(vob vobVar, RectF rectF) {
        byte b = this.a;
        vobVar.b = true;
    }

    @Override // ip5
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
                k7a k7aVar = (k7a) obj2;
                em0.a(k7aVar, canvas2, rectF3, k7aVar, (FrameLayout) obj);
                break;
            case 1:
                eg9 eg9Var = (eg9) obj2;
                em0.a(eg9Var, canvas2, rectF3, eg9Var, (FrameLayout) obj);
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
                    if (childAt instanceof eg9) {
                        eg9 eg9Var2 = (eg9) childAt;
                        em0.a(eg9Var2, canvas2, rectF3, eg9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((el5) obj2).n.x(canvas2, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((xs6) obj2).S.x(canvas2, rectF3, (t86) obj);
                break;
            case 7:
                nt7 nt7Var = (nt7) obj2;
                t86 t86Var = (t86) obj;
                jt7[] jt7VarArr = nt7Var.b;
                int length = jt7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    jt7 jt7Var = jt7VarArr[i2];
                    it7 it7Var = jt7Var.g;
                    if (it7Var != null && it7Var.H && it7Var.getVisibility() == 0 && it7Var.getAlpha() > 0.0f) {
                        float alpha = it7Var.getAlpha();
                        if (jt7Var != jt7VarArr[2]) {
                            if (nt7Var.x.getVisibility() == 0 && nt7Var.x.getAlpha() > 0.0f) {
                                alpha *= nt7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        em0.b(it7Var, canvas2, rectF2, it7Var, t86Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                wrc wrcVar = (wrc) obj;
                RectF rectF4 = ProfileActivity.s7;
                o19 o19Var = profileActivity.G5;
                Paint paint = profileActivity.m7;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                float g2 = profileActivity.g2();
                if (g2 > 0.0f) {
                    o19Var.a(canvas2, g2);
                }
                xy8 xy8Var = profileActivity.O;
                float f2 = (xy8Var == null || xy8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.n6;
                if (f2 < 1.0f) {
                    n19 n19Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.s7;
                    if (itc.c(n19Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        em0.a(new jc0(profileActivity, (byte) 9), canvas2, rectF3, profileActivity.d1, viewGroup);
                    }
                    zy8 zy8Var = profileActivity.a;
                    Objects.requireNonNull(zy8Var);
                    f = 255.0f;
                    em0.a(new jc0(zy8Var, (byte) 10), canvas2, rectF3, profileActivity.a, viewGroup);
                    wrcVar.e(canvas2, rectF3);
                } else {
                    f = 255.0f;
                }
                if (f2 > 0.0f) {
                    float y = f2 < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    if (g2 > 0.0f) {
                        canvas2.save();
                        canvas2.clipRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y));
                        o19Var.a(canvas2, f2);
                        canvas2.restore();
                    }
                    if (g2 < 1.0f) {
                        paint.setColor(eyb.u0(eyb.U6, profileActivity.A0));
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
                ((k9b) obj2).V.d(canvas2, rectF3, (e8b) obj);
                break;
            default:
                ((yrb) obj2).V.d(canvas2, rectF3, (e8b) obj);
                break;
        }
    }
}
