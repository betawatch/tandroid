// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pz0 extends a {
    public final /* synthetic */ byte L1;
    public final /* synthetic */ Object M1;
    public final /* synthetic */ sy0 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pz0(sy0 sy0Var, Context context, Object obj, byte b) {
        super(context, null);
        this.L1 = b;
        this.N1 = sy0Var;
        this.M1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.L1) {
            case 1:
                qh2 qh2Var = (qh2) this.M1;
                super.dispatchDraw(canvas);
                if (getAdditionalSubtitleTextView().getVisibility() == 0) {
                    canvas.save();
                    canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - pm.M(1.0f));
                    qh2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
                    qh2Var.draw(canvas);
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
                sz0 sz0Var = (sz0) this.N1;
                if (!sz0Var.E1 || !sz0Var.F1) {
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
                    ((cqa) this.M1).invalidate();
                    break;
                }
                break;
            default:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((rd5) this.N1).b.invalidate();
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
                ((sz0) this.N1).R0();
                break;
            default:
                super.setTag(obj);
                break;
        }
    }
}
