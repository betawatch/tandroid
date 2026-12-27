// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sma extends View {
    public final /* synthetic */ byte a = 0;
    public final Paint b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sma(Activity activity, krd krdVar) {
        super(activity);
        this.c = new bp0(380L, this, d93.h);
        this.b = new Paint(1);
        this.d = krdVar;
        jce jceVar = new jce(true);
        this.e = jceVar;
        jceVar.setCallback(this);
        jceVar.b(-1);
        jceVar.i = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                ((jce) this.e).d();
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 0:
                super.onDetachedFromWindow();
                ((jce) this.e).e();
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        int i2;
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                float width = getWidth() / 2.0f;
                float height = getHeight() / 2.0f;
                super.onDraw(canvas);
                int u0 = ord.u0(ord.Je, (krd) obj);
                Paint paint = this.b;
                paint.setColor(u0);
                canvas.drawCircle(width, height, an.M(19.0f), paint);
                float f = ((bp0) obj2).e;
                float f2 = 1.0f - f;
                if (f2 > 0.0f) {
                    sx3.b(canvas, (jce) obj3, f2 * 1.35f);
                    invalidate();
                }
                if (f > 0.0f) {
                    float M = an.M(6.666f) * f;
                    float M2 = an.M(2.666f) * f;
                    canvas.drawRoundRect(width - M, height - M, width + M, height + M, M2, M2, ord.k0(-1));
                    break;
                }
                break;
            default:
                qwe qweVar = (qwe) obj3;
                int U0 = qweVar.U0();
                Paint paint2 = this.b;
                paint2.setColor(U0);
                ViewGroup viewGroup = qweVar.V1;
                int[] iArr = (int[]) obj2;
                viewGroup.getLocationInWindow(iArr);
                int[] iArr2 = (int[]) obj;
                getLocationInWindow(iArr2);
                float f3 = iArr[0] - iArr2[0];
                View view = ((fpe) viewGroup).getViewPages()[0];
                if (view != null) {
                    i2 = view.getPaddingLeft();
                    i = view.getPaddingRight();
                } else {
                    i = 0;
                    i2 = 0;
                }
                canvas.save();
                canvas.clipRect(i2 + f3, 0.0f, (f3 + viewGroup.getWidth()) - i, getHeight());
                for (View view2 : ((fpe) viewGroup).getViewPages()) {
                    if (view2 != null && view2.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(view2.getLeft() + (iArr[0] - iArr2[0]), view2.getTop() + (iArr[1] - iArr2[1]));
                        canvas.concat(view2.getMatrix());
                        canvas.drawRect(view2.getPaddingLeft(), 0.0f, view2.getWidth() - view2.getPaddingRight(), an.M(100.0f) + view2.getHeight(), paint2);
                        canvas.restore();
                    }
                }
                canvas.restore();
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                super.onSizeChanged(i, i2, i3, i4);
                sx3.d((jce) this.e, i / 2.0f, i2 / 2.0f, 17);
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        switch (this.a) {
            case 0:
                return super.verifyDrawable(drawable) || (drawable == ((jce) this.e) && !((bp0) this.c).f);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sma(qwe qweVar, Context context) {
        super(context);
        this.e = qweVar;
        this.b = new Paint(1);
        this.c = new int[2];
        this.d = new int[2];
    }
}
