// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pvb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as7 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pvb(mwb mwbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = mwbVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = mwbVar;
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
                ywc ywcVar = (ywc) this.b;
                if (view != ywcVar.A0 || !ywcVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(ywcVar.J);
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
                k7 k7Var = ((mwb) this.b).v0;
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
                getViewTreeObserver().addOnPreDrawListener((ft1) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((ft1) this.c);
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
        as7 as7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = wtb.i3.getIntrinsicHeight();
                wtb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                wtb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((mwb) as7Var).getThemedColor(wtb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                mwb mwbVar = (mwb) as7Var;
                if (!pl.D) {
                    getLocationInWindow(iArr);
                    if (mwbVar.u0.getTranslationY() != iArr[1]) {
                        mwbVar.u0.setTranslationY(-r0);
                        mwbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < mwbVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                grc grcVar = ((hrc) as7Var).b;
                canvas.scale(grcVar.getScaleX(), grcVar.getScaleY(), grcVar.getPivotX() + grcVar.getLeft(), grcVar.getPivotY() + grcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(grcVar.getLeft() - pl.M(2.0f), grcVar.getTop() - pl.M(2.0f), pl.M(2.0f) + grcVar.getRight(), pl.M(2.0f) + grcVar.getBottom());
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
    public pvb(ywc ywcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = ywcVar;
        this.c = new ft1(this, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pvb(hrc hrcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = hrcVar;
        this.c = drawable;
    }
}
