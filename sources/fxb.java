// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fxb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxb(cyb cybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = cybVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = cybVar;
                this.c = new Paint();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        switch (this.a) {
            case 3:
                pyc pycVar = (pyc) this.b;
                if (view != pycVar.A0 || !pycVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(pycVar.J);
                boolean drawChild = super.drawChild(canvas, view, j);
                canvas.restoreToCount(save);
                return drawChild;
            default:
                return super.drawChild(canvas, view, j);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.a) {
            case 1:
                super.invalidate();
                l7 l7Var = ((cyb) this.b).v0;
                if (l7Var != null) {
                    l7Var.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 3:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((et1) this.c);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 3:
                getViewTreeObserver().removeOnPreDrawListener((et1) this.c);
                super.onDetachedFromWindow();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        Object obj = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = lvb.i3.getIntrinsicHeight();
                lvb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                lvb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((cyb) nt7Var).getThemedColor(lvb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                cyb cybVar = (cyb) nt7Var;
                if (!pl.D) {
                    getLocationInWindow(iArr);
                    if (cybVar.u0.getTranslationY() != iArr[1]) {
                        cybVar.u0.setTranslationY(-r0);
                        cybVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < cybVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                usc uscVar = ((vsc) nt7Var).b;
                canvas.scale(uscVar.getScaleX(), uscVar.getScaleY(), uscVar.getPivotX() + uscVar.getLeft(), uscVar.getPivotY() + uscVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(uscVar.getLeft() - pl.M(2.0f), uscVar.getTop() - pl.M(2.0f), pl.M(2.0f) + uscVar.getRight(), pl.M(2.0f) + uscVar.getBottom());
                drawable.draw(canvas);
                canvas.restore();
                super.onDraw(canvas);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxb(pyc pycVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = pycVar;
        this.c = new et1(this, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fxb(vsc vscVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = vscVar;
        this.c = drawable;
    }
}
