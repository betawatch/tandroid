// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class gyb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zu7 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gyb(dzb dzbVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = dzbVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = dzbVar;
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
                ozc ozcVar = (ozc) this.b;
                if (view != ozcVar.A0 || !ozcVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(ozcVar.J);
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
                m7 m7Var = ((dzb) this.b).v0;
                if (m7Var != null) {
                    m7Var.invalidate();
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
                getViewTreeObserver().addOnPreDrawListener((nd) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((nd) this.c);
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
        zu7 zu7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = nwb.i3.getIntrinsicHeight();
                nwb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                nwb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((dzb) zu7Var).getThemedColor(nwb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                dzb dzbVar = (dzb) zu7Var;
                if (!bm.D) {
                    getLocationInWindow(iArr);
                    if (dzbVar.u0.getTranslationY() != iArr[1]) {
                        dzbVar.u0.setTranslationY(-r0);
                        dzbVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < dzbVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                utc utcVar = ((vtc) zu7Var).b;
                canvas.scale(utcVar.getScaleX(), utcVar.getScaleY(), utcVar.getPivotX() + utcVar.getLeft(), utcVar.getPivotY() + utcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(utcVar.getLeft() - bm.M(2.0f), utcVar.getTop() - bm.M(2.0f), bm.M(2.0f) + utcVar.getRight(), bm.M(2.0f) + utcVar.getBottom());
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
    public gyb(ozc ozcVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = ozcVar;
        this.c = new nd(this, (byte) 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gyb(vtc vtcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = vtcVar;
        this.c = drawable;
    }
}
