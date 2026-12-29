// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class a01 extends a {
    public final /* synthetic */ byte L1;
    public final /* synthetic */ Object M1;
    public final /* synthetic */ dz0 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a01(dz0 dz0Var, Context context, Object obj, byte b) {
        super(context, null);
        this.L1 = b;
        this.N1 = dz0Var;
        this.M1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.L1) {
            case 1:
                cj2 cj2Var = (cj2) this.M1;
                super.dispatchDraw(canvas);
                if (getAdditionalSubtitleTextView().getVisibility() == 0) {
                    canvas.save();
                    canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - nm.M(1.0f));
                    cj2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
                    cj2Var.draw(canvas);
                    canvas.restore();
                    invalidate();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        switch (this.L1) {
            case 0:
                d01 d01Var = (d01) this.N1;
                if (!d01Var.E1 || !d01Var.F1) {
                    break;
                }
                break;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        switch (this.L1) {
            case 0:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((uwa) this.M1).invalidate();
                    break;
                }
                break;
            default:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((og5) this.N1).b.invalidate();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final void setTag(Object obj) {
        switch (this.L1) {
            case 0:
                super.setTag(obj);
                ((d01) this.N1).R0();
                break;
            default:
                super.setTag(obj);
                break;
        }
    }
}
