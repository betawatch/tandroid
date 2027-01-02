// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ta5 extends sg8 {
    public final /* synthetic */ byte T;
    public final /* synthetic */ fq7 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ta5(fq7 fq7Var, ViewGroup viewGroup, ViewGroup viewGroup2, byte b) {
        super(viewGroup, viewGroup2);
        this.T = b;
        this.U = fq7Var;
    }

    @Override // sg8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        a aVar;
        a aVar2;
        a aVar3;
        byte b = this.T;
        fq7 fq7Var = this.U;
        switch (b) {
            case 0:
                vb5 vb5Var = (vb5) fq7Var;
                ja5 ja5Var = vb5Var.k1;
                la5 la5Var = vb5Var.r4;
                if (f > 0.0f) {
                    float x = vb5Var.b.getX() + la5Var.getX();
                    float y = vb5Var.b.getY() + la5Var.getY();
                    RectF rectF = pm.P;
                    rectF.set(x, y, ja5Var.getMeasuredWidth() + x, ja5Var.getMeasuredHeight() + y);
                    canvas.saveLayerAlpha(rectF, (int) (f * 255.0f), 31);
                    canvas.translate(x, y);
                    la5Var.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                ProfileActivity profileActivity = (ProfileActivity) fq7Var;
                if (f > 0.0f) {
                    RectF rectF2 = pm.P;
                    rectF2.set(0.0f, 0.0f, profileActivity.r0.getMeasuredWidth(), pm.M(30.0f) + profileActivity.r0.getMeasuredHeight());
                    canvas.saveLayerAlpha(rectF2, (int) (255.0f * f), 31);
                    profileActivity.c0.draw(canvas);
                    canvas.save();
                    aVar = ((e) profileActivity).actionBar;
                    float x2 = aVar.getX();
                    aVar2 = ((e) profileActivity).actionBar;
                    canvas.translate(x2, aVar2.getY());
                    aVar3 = ((e) profileActivity).actionBar;
                    aVar3.draw(canvas);
                    canvas.restore();
                    p39 p39Var = profileActivity.s;
                    if (p39Var != null && p39Var.getVisibility() == 0 && profileActivity.s.getAlpha() > 0.0f) {
                        canvas.save();
                        float f6 = (f * 0.5f) + 0.5f;
                        canvas.scale(f6, f6, (profileActivity.s.getMeasuredWidth() / 2.0f) + profileActivity.s.getX(), (profileActivity.s.getMeasuredHeight() / 2.0f) + profileActivity.s.getY());
                        canvas.translate(profileActivity.s.getX(), profileActivity.s.getY());
                        profileActivity.s.draw(canvas);
                        canvas.restore();
                    }
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // sg8
    public final void f() {
        byte b = this.T;
        int i = 0;
        fq7 fq7Var = this.U;
        switch (b) {
            case 0:
                ja5 ja5Var = ((vb5) fq7Var).k1;
                super.f();
                while (i < ja5Var.getChildCount()) {
                    ja5Var.getChildAt(i).invalidate();
                    i++;
                }
                break;
            default:
                super.f();
                ProfileActivity profileActivity = (ProfileActivity) fq7Var;
                profileActivity.fragmentView.invalidate();
                while (i < profileActivity.r0.getChildCount()) {
                    profileActivity.r0.getChildAt(i).invalidate();
                    i++;
                }
                p39 p39Var = profileActivity.s;
                if (p39Var != null) {
                    p39Var.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // sg8
    public final boolean j(ViewGroup viewGroup, ImageReceiver imageReceiver) {
        switch (this.T) {
            case 1:
                return super.j(viewGroup, imageReceiver) && ((ProfileActivity) this.U).a.getScrollState() != 1;
            default:
                return super.j(viewGroup, imageReceiver);
        }
    }
}
