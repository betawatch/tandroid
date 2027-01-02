// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class kz0 extends a {
    public final /* synthetic */ byte L1;
    public final /* synthetic */ Object M1;
    public final /* synthetic */ ny0 N1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kz0(ny0 ny0Var, Context context, Object obj, byte b) {
        super(context, null);
        this.L1 = b;
        this.N1 = ny0Var;
        this.M1 = obj;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.L1) {
            case 1:
                ug2 ug2Var = (ug2) this.M1;
                super.dispatchDraw(canvas);
                if (getAdditionalSubtitleTextView().getVisibility() == 0) {
                    canvas.save();
                    canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - pm.M(1.0f));
                    ug2Var.f = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
                    ug2Var.draw(canvas);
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
                nz0 nz0Var = (nz0) this.N1;
                if (!nz0Var.E1 || !nz0Var.F1) {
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
                    ((gla) this.M1).invalidate();
                    break;
                }
                break;
            default:
                if (getAlpha() != f) {
                    super.setAlpha(f);
                    ((vb5) this.N1).b.invalidate();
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
                ((nz0) this.N1).R0();
                break;
            default:
                super.setTag(obj);
                break;
        }
    }
}
