// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dsd extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsd(atd atdVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = atdVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = atdVar;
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
                bwe bweVar = (bwe) this.b;
                if (view != bweVar.D0 || !bweVar.J) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(bweVar.M);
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
                m7 m7Var = ((atd) this.b).y0;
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
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = fqd.c3.getIntrinsicHeight();
                fqd.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                fqd.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((atd) m28Var).getThemedColor(fqd.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                atd atdVar = (atd) m28Var;
                if (!an.D) {
                    getLocationInWindow(iArr);
                    if (atdVar.x0.getTranslationY() != iArr[1]) {
                        atdVar.x0.setTranslationY(-r0);
                        atdVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < atdVar.U) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                cqe cqeVar = ((dqe) m28Var).b;
                canvas.scale(cqeVar.getScaleX(), cqeVar.getScaleY(), cqeVar.getPivotX() + cqeVar.getLeft(), cqeVar.getPivotY() + cqeVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(cqeVar.getLeft() - an.M(2.0f), cqeVar.getTop() - an.M(2.0f), an.M(2.0f) + cqeVar.getRight(), an.M(2.0f) + cqeVar.getBottom());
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
    public dsd(bwe bweVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = bweVar;
        this.c = new gc(this, (byte) 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsd(dqe dqeVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = dqeVar;
        this.c = drawable;
    }
}
