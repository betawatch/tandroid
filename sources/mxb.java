// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mxb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut7 b;
    public final Object c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxb(jyb jybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.b = jybVar;
                super(context);
                this.c = new int[2];
                break;
            default:
                this.b = jybVar;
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
                wyc wycVar = (wyc) this.b;
                if (view != wycVar.A0 || !wycVar.G) {
                    return super.drawChild(canvas, view, j);
                }
                int save = canvas.save();
                canvas.concat(wycVar.J);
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
                m7 m7Var = ((jyb) this.b).v0;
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
        ut7 ut7Var = this.b;
        switch (b) {
            case 0:
                int intrinsicHeight = svb.i3.getIntrinsicHeight();
                svb.i3.setBounds(0, 0, getMeasuredWidth(), intrinsicHeight);
                svb.i3.draw(canvas);
                Paint paint = (Paint) obj;
                paint.setColor(((jyb) ut7Var).getThemedColor(svb.Je));
                canvas.drawRect(0.0f, intrinsicHeight, getMeasuredWidth(), getMeasuredHeight(), paint);
                break;
            case 1:
                int[] iArr = (int[]) obj;
                jyb jybVar = (jyb) ut7Var;
                if (!ul.D) {
                    getLocationInWindow(iArr);
                    if (jybVar.u0.getTranslationY() != iArr[1]) {
                        jybVar.u0.setTranslationY(-r0);
                        jybVar.v0.invalidate();
                    }
                    if (SystemClock.elapsedRealtime() < jybVar.R) {
                        invalidate();
                        break;
                    }
                }
                break;
            case 2:
                canvas.save();
                ctc ctcVar = ((dtc) ut7Var).b;
                canvas.scale(ctcVar.getScaleX(), ctcVar.getScaleY(), ctcVar.getPivotX() + ctcVar.getLeft(), ctcVar.getPivotY() + ctcVar.getTop());
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(ctcVar.getLeft() - ul.M(2.0f), ctcVar.getTop() - ul.M(2.0f), ul.M(2.0f) + ctcVar.getRight(), ul.M(2.0f) + ctcVar.getBottom());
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
    public mxb(wyc wycVar, Context context) {
        super(context);
        this.a = (byte) 3;
        this.b = wycVar;
        this.c = new od(this, (byte) 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mxb(dtc dtcVar, Context context, Drawable drawable) {
        super(context);
        this.a = (byte) 2;
        this.b = dtcVar;
        this.c = drawable;
    }
}
