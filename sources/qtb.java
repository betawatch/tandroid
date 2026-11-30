// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qtb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq7 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qtb(nub nubVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = nubVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = nubVar;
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
                zuc zucVar = (zuc) this.b;
                if (view != zucVar.A0 || !zucVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(zucVar.J);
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
                k7 k7Var = ((nub) this.b).v0;
                if (k7Var != null) {
                    k7Var.invalidate();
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
                getViewTreeObserver().addOnPreDrawListener((gs1) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((gs1) this.c);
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
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = xrb.i3.getIntrinsicHeight();
                xrb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                xrb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((nub) hq7Var).getThemedColor(xrb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                nub nubVar = (nub) hq7Var;
                if (!hl.D) {
                    getLocationInWindow(iArr);
                    if (nubVar.u0.getTranslationY() != iArr[1]) {
                        nubVar.u0.setTranslationY(-r0);
                        nubVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < nubVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                epc epcVar = ((fpc) hq7Var).b;
                canvas.scale(epcVar.getScaleX(), epcVar.getScaleY(), epcVar.getPivotX() + epcVar.getLeft(), epcVar.getPivotY() + epcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(epcVar.getLeft() - hl.M(2.0f), epcVar.getTop() - hl.M(2.0f), hl.M(2.0f) + epcVar.getRight(), hl.M(2.0f) + epcVar.getBottom());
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
    public qtb(zuc zucVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = zucVar;
        this.c = new gs1(this, (byte) 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qtb(fpc fpcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = fpcVar;
        this.c = drawable;
    }
}
