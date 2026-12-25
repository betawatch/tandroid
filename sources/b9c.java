// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b9c extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r28 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9c(y9c y9cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = y9cVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = y9cVar;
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
                ycd ycdVar = (ycd) this.b;
                if (view != ycdVar.D0 || !ycdVar.J) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(ycdVar.M);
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
                m7 m7Var = ((y9c) this.b).y0;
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
                getViewTreeObserver().addOnPreDrawListener((gc) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((gc) this.c);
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
        r28 r28Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = d7c.c3.getIntrinsicHeight();
                d7c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                d7c.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((y9c) r28Var).getThemedColor(d7c.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                y9c y9cVar = (y9c) r28Var;
                if (!cn.D) {
                    getLocationInWindow(iArr);
                    if (y9cVar.x0.getTranslationY() != iArr[1]) {
                        y9cVar.x0.setTranslationY(-r0);
                        y9cVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < y9cVar.U) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                y6d y6dVar = ((z6d) r28Var).b;
                canvas.scale(y6dVar.getScaleX(), y6dVar.getScaleY(), y6dVar.getPivotX() + y6dVar.getLeft(), y6dVar.getPivotY() + y6dVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(y6dVar.getLeft() - cn.M(2.0f), y6dVar.getTop() - cn.M(2.0f), cn.M(2.0f) + y6dVar.getRight(), cn.M(2.0f) + y6dVar.getBottom());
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
    public b9c(ycd ycdVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = ycdVar;
        this.c = new gc(this, (byte) 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b9c(z6d z6dVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = z6dVar;
        this.c = drawable;
    }
}
