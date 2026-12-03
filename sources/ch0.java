// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import j$.util.Objects;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ch0 implements um5 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ch0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // um5
    public final void a(nkb nkbVar, RectF rectF) {
        byte b = this.a;
        nkbVar.b = true;
    }

    @Override // um5
    public final void e(Canvas canvas, RectF rectF) {
        RectF rectF2;
        RectF rectF3 = rectF;
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                y3a y3aVar = (y3a) obj2;
                sl0.a(y3aVar, canvas, rectF3, y3aVar, (FrameLayout) obj);
                break;
            case 1:
                mc9 mc9Var = (mc9) obj2;
                sl0.a(mc9Var, canvas, rectF3, mc9Var, (FrameLayout) obj);
                break;
            case 2:
                ((zt0) obj2).f.d(canvas, rectF3, (sd) obj);
                break;
            case 3:
                ((y71) obj2).c0.d(canvas, rectF3, (bh0) obj);
                break;
            case 4:
                ab3 ab3Var = (ab3) obj2;
                b6 b6Var = (b6) obj;
                int childCount = ab3Var.a.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = ab3Var.a.getChildAt(i);
                    if (childAt instanceof mc9) {
                        mc9 mc9Var2 = (mc9) childAt;
                        sl0.a(mc9Var2, canvas, rectF3, mc9Var2, b6Var);
                    }
                }
                break;
            case 5:
                ((pi5) obj2).n.x(canvas, rectF3, (FrameLayout) obj);
                break;
            case 6:
                ((eq6) obj2).S.x(canvas, rectF3, (b66) obj);
                break;
            case 7:
                xq7 xq7Var = (xq7) obj2;
                b66 b66Var = (b66) obj;
                uq7[] uq7VarArr = xq7Var.b;
                int length = uq7VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    uq7 uq7Var = uq7VarArr[i2];
                    tq7 tq7Var = uq7Var.g;
                    if (tq7Var != null && tq7Var.H && tq7Var.getVisibility() == 0 && tq7Var.getAlpha() > 0.0f) {
                        float alpha = tq7Var.getAlpha();
                        if (uq7Var != uq7VarArr[2]) {
                            if (xq7Var.x.getVisibility() == 0 && xq7Var.x.getAlpha() > 0.0f) {
                                alpha *= xq7Var.x.getAlpha();
                            }
                        }
                        rectF2 = rectF3;
                        sl0.b(tq7Var, canvas, rectF2, tq7Var, b66Var, (int) (Math.min(1.0f, alpha) * 255.0f));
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
                nnc nncVar = (nnc) obj;
                RectF rectF4 = ProfileActivity.a7;
                Paint paint = profileActivity.U6;
                ViewGroup viewGroup = (ViewGroup) profileActivity.fragmentView;
                qw8 qw8Var = profileActivity.O;
                float f = (qw8Var == null || qw8Var.getParent() != profileActivity.a) ? 0.0f : profileActivity.W5;
                if (f < 1.0f) {
                    tx8 tx8Var = profileActivity.d1;
                    RectF rectF5 = ProfileActivity.a7;
                    if (zoc.c(tx8Var, viewGroup, rectF5) && RectF.intersects(rectF5, rectF3)) {
                        sl0.a(new ks0(profileActivity, (byte) 8), canvas, rectF3, profileActivity.d1, viewGroup);
                    }
                    iv8 iv8Var = profileActivity.a;
                    Objects.requireNonNull(iv8Var);
                    sl0.a(new ks0(iv8Var, (byte) 9), canvas, rectF3, profileActivity.a, viewGroup);
                    nncVar.e(canvas, rectF3);
                }
                if (f > 0.0f) {
                    float y = f < 1.0f ? profileActivity.O.getY() + profileActivity.a.getY() : Float.MAX_VALUE;
                    paint.setColor(wtb.v0(wtb.a7, profileActivity.A0));
                    paint.setAlpha((int) (f * 255.0f));
                    canvas.drawRect(rectF3.left, rectF3.top, rectF3.right, Math.min(rectF3.bottom, y), paint);
                }
                profileActivity.O.x(canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.u0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.o0, canvas, rectF3, viewGroup);
                ProfileActivity.F1(profileActivity.n0, canvas, rectF3, viewGroup);
                break;
            case 9:
                ((f5b) obj2).V.d(canvas, rectF3, (c4b) obj);
                break;
            default:
                ((pnb) obj2).V.d(canvas, rectF3, (c4b) obj);
                break;
        }
    }
}
