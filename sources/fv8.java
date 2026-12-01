// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class fv8 extends ri8 {
    public final /* synthetic */ ProfileActivity T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fv8(ProfileActivity profileActivity, ViewGroup viewGroup, ViewGroup viewGroup2) {
        super(viewGroup, viewGroup2);
        this.T = profileActivity;
    }

    @Override // ri8
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, float f5) {
        a aVar;
        a aVar2;
        a aVar3;
        if (f > 0.0f) {
            RectF rectF = gl.P;
            ProfileActivity profileActivity = this.T;
            rectF.set(0.0f, 0.0f, profileActivity.o0.getMeasuredWidth(), gl.M(30.0f) + profileActivity.o0.getMeasuredHeight());
            canvas.saveLayerAlpha(rectF, (int) (255.0f * f), 31);
            profileActivity.Z.draw(canvas);
            canvas.save();
            aVar = ((e) profileActivity).actionBar;
            float x = aVar.getX();
            aVar2 = ((e) profileActivity).actionBar;
            canvas.translate(x, aVar2.getY());
            aVar3 = ((e) profileActivity).actionBar;
            aVar3.draw(canvas);
            canvas.restore();
            u69 u69Var = profileActivity.s;
            if (u69Var != null && u69Var.getVisibility() == 0 && profileActivity.s.getAlpha() > 0.0f) {
                canvas.save();
                float f6 = (f * 0.5f) + 0.5f;
                canvas.scale(f6, f6, (profileActivity.s.getMeasuredWidth() / 2.0f) + profileActivity.s.getX(), (profileActivity.s.getMeasuredHeight() / 2.0f) + profileActivity.s.getY());
                canvas.translate(profileActivity.s.getX(), profileActivity.s.getY());
                profileActivity.s.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
        }
    }

    @Override // ri8
    public final void f() {
        super.f();
        ProfileActivity profileActivity = this.T;
        profileActivity.fragmentView.invalidate();
        for (int i = 0; i < profileActivity.o0.getChildCount(); i++) {
            profileActivity.o0.getChildAt(i).invalidate();
        }
        u69 u69Var = profileActivity.s;
        if (u69Var != null) {
            u69Var.invalidate();
        }
    }

    @Override // ri8
    public final boolean j(ViewGroup viewGroup, ImageReceiver imageReceiver) {
        return super.j(viewGroup, imageReceiver) && this.T.a.getScrollState() != 1;
    }
}
