// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class sz9 extends FrameLayout {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz9(oxe oxeVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 3:
                this.c = oxeVar;
                super(context);
                this.b = new int[2];
                break;
            default:
                this.c = oxeVar;
                this.b = new Paint();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 5:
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
            case 0:
                if (view != ((d1a) this.c).l0 || !ek5.b || !ek5.f) {
                    return super.drawChild(canvas, view, j);
                }
                for (int i = 0; i < ((d1a) this.c).l0.getChildCount(); i++) {
                    View childAt = ((d1a) this.c).l0.getChildAt(i);
                    if (childAt instanceof n0a) {
                        n0a n0aVar = (n0a) childAt;
                        if (n0aVar.getAnimatedScale() == 1.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        } else if (n0aVar.getAnimatedScale() > 0.0f) {
                            ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                            ((Rect) this.b).set((int) (r2.centerX() - (n0aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f))), (int) (((Rect) this.b).centerY() - (n0aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f))), (int) ((n0aVar.getAnimatedScale() * (((Rect) this.b).width() / 2.0f)) + ((Rect) this.b).centerX()), (int) ((n0aVar.getAnimatedScale() * (((Rect) this.b).height() / 2.0f)) + ((Rect) this.b).centerY()));
                            canvas.save();
                            canvas.clipRect((Rect) this.b);
                            canvas.scale(n0aVar.getAnimatedScale(), n0aVar.getAnimatedScale(), ((Rect) this.b).centerX(), ((Rect) this.b).centerY());
                            super.drawChild(canvas, view, j);
                            canvas.restore();
                        }
                    } else if ((childAt instanceof TextView) || (childAt instanceof i0a) || (childAt instanceof h0a) || (childAt instanceof j0a)) {
                        ((Rect) this.b).set(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                        canvas.save();
                        canvas.clipRect((Rect) this.b);
                        super.drawChild(canvas, view, j);
                        canvas.restore();
                    }
                }
                return false;
            case 5:
                szf szfVar = (szf) this.c;
                if (view != szfVar.D0 || !szfVar.J) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(szfVar.M);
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
            case 3:
                super.invalidate();
                m7 m7Var = ((oxe) this.c).y0;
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
            case 5:
                super.onAttachedToWindow();
                getViewTreeObserver().addOnPreDrawListener((gc) this.b);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 5:
                getViewTreeObserver().removeOnPreDrawListener((gc) this.b);
                super.onDetachedFromWindow();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                int intrinsicHeight = eve.c3.getIntrinsicHeight();
                eve.c3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                eve.c3.draw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(((oxe) this.c).getThemedColor(eve.De));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 3:
                int[] iArr = (int[]) this.b;
                oxe oxeVar = (oxe) this.c;
                if (!pm.D) {
                    getLocationInWindow(iArr);
                    if (oxeVar.x0.getTranslationY() != iArr[1]) {
                        oxeVar.x0.setTranslationY(-r9);
                        oxeVar.y0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < oxeVar.U) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 4:
                canvas.save();
                auf aufVar = ((buf) this.c).b;
                canvas.scale(aufVar.getScaleX(), aufVar.getScaleY(), aufVar.getPivotX() + aufVar.getLeft(), aufVar.getPivotY() + aufVar.getTop());
                Drawable drawable = (Drawable) this.b;
                drawable.setBounds(aufVar.getLeft() - pm.M(2.0f), aufVar.getTop() - pm.M(2.0f), pm.M(2.0f) + aufVar.getRight(), pm.M(2.0f) + aufVar.getBottom());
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
    public sz9(buf bufVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 4;
        this.c = bufVar;
        this.b = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz9(szf szfVar, Context context) {
        super(context);
        this.a = (byte) 5;
        this.c = szfVar;
        this.b = new gc(this, (byte) 13);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sz9(d1a d1aVar, Context context) {
        super(context);
        this.a = (byte) 0;
        this.c = d1aVar;
        this.b = new Rect();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sz9(Context context) {
        super(context);
        this.a = (byte) 1;
    }
}
