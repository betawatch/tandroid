// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i8c extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r18 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8c(f9c f9cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = f9cVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = f9cVar;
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
                vbd vbdVar = (vbd) this.b;
                if (view != vbdVar.D0 || !vbdVar.J) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(vbdVar.M);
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
                m7 m7Var = ((f9c) this.b).y0;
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
                getViewTreeObserver().addOnPreDrawListener((od) this.c);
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
                getViewTreeObserver().removeOnPreDrawListener((od) this.c);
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
        r18 r18Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = j6c.c3.getIntrinsicHeight();
                j6c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                j6c.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((f9c) r18Var).getThemedColor(j6c.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                f9c f9cVar = (f9c) r18Var;
                if (!cm.D) {
                    getLocationInWindow(iArr);
                    if (f9cVar.x0.getTranslationY() != iArr[1]) {
                        f9cVar.x0.setTranslationY(-r0);
                        f9cVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < f9cVar.U) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                z5d z5dVar = ((a6d) r18Var).b;
                canvas.scale(z5dVar.getScaleX(), z5dVar.getScaleY(), z5dVar.getPivotX() + z5dVar.getLeft(), z5dVar.getPivotY() + z5dVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(z5dVar.getLeft() - cm.M(2.0f), z5dVar.getTop() - cm.M(2.0f), cm.M(2.0f) + z5dVar.getRight(), cm.M(2.0f) + z5dVar.getBottom());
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
    public i8c(vbd vbdVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = vbdVar;
        this.c = new od(this, (byte) 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8c(a6d a6dVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = a6dVar;
        this.c = drawable;
    }
}
