// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class n2c extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw7 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2c(k3c k3cVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = k3cVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = k3cVar;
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
                s4d s4dVar = (s4d) this.b;
                if (view != s4dVar.A0 || !s4dVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(s4dVar.J);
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
                m7 m7Var = ((k3c) this.b).v0;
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
        tw7 tw7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = p0c.c3.getIntrinsicHeight();
                p0c.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                p0c.c3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((k3c) tw7Var).getThemedColor(p0c.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                k3c k3cVar = (k3c) tw7Var;
                if (!bm.D) {
                    getLocationInWindow(iArr);
                    if (k3cVar.u0.getTranslationY() != iArr[1]) {
                        k3cVar.u0.setTranslationY(-r0);
                        k3cVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < k3cVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                xyc xycVar = ((yyc) tw7Var).b;
                canvas.scale(xycVar.getScaleX(), xycVar.getScaleY(), xycVar.getPivotX() + xycVar.getLeft(), xycVar.getPivotY() + xycVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(xycVar.getLeft() - bm.M(2.0f), xycVar.getTop() - bm.M(2.0f), bm.M(2.0f) + xycVar.getRight(), bm.M(2.0f) + xycVar.getBottom());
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
    public n2c(s4d s4dVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = s4dVar;
        this.c = new nd(this, (byte) 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2c(yyc yycVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = yycVar;
        this.c = drawable;
    }
}
