// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lca extends View {
    public final /* synthetic */ byte a = 0;
    public final Paint b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lca(Activity activity, iwb iwbVar) {
        super(activity);
        this.c = new nn0(380L, this, t63.h);
        this.b = new Paint(1);
        this.d = iwbVar;
        qgc qgcVar = new qgc(true);
        this.e = qgcVar;
        qgcVar.setCallback(this);
        qgcVar.b(-1);
        qgcVar.i = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 0:
                super.onAttachedToWindow();
                ((qgc) this.e).d();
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
                ((qgc) this.e).e();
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
                int w0 = nwb.w0(nwb.Pe, (iwb) obj);
                Paint paint = this.b;
                paint.setColor(w0);
                canvas.drawCircle(width, height, bm.M(19.0f), paint);
                float f = ((nn0) obj2).e;
                float f2 = 1.0f - f;
                if (f2 > 0.0f) {
                    mt3.b(canvas, (qgc) obj3, f2 * 1.35f);
                    invalidate();
                }
                if (f > 0.0f) {
                    float M = bm.M(6.666f) * f;
                    float M2 = bm.M(2.666f) * f;
                    canvas.drawRoundRect(width - M, height - M, width + M, height + M, M2, M2, nwb.l0(-1));
                    break;
                }
                break;
            default:
                qyc qycVar = (qyc) obj3;
                int T0 = qycVar.T0();
                Paint paint2 = this.b;
                paint2.setColor(T0);
                ViewGroup viewGroup = qycVar.S1;
                int[] iArr = (int[]) obj2;
                viewGroup.getLocationInWindow(iArr);
                int[] iArr2 = (int[]) obj;
                getLocationInWindow(iArr2);
                float f3 = iArr[0] - iArr2[0];
                View view = ((mrc) viewGroup).getViewPages()[0];
                if (view != null) {
                    i2 = view.getPaddingLeft();
                    i = view.getPaddingRight();
                } else {
                    i = 0;
                    i2 = 0;
                }
                canvas.save();
                canvas.clipRect(i2 + f3, 0.0f, (f3 + viewGroup.getWidth()) - i, getHeight());
                for (View view2 : ((mrc) viewGroup).getViewPages()) {
                    if (view2 != null && view2.getVisibility() == 0) {
                        canvas.save();
                        canvas.translate(view2.getLeft() + (iArr[0] - iArr2[0]), view2.getTop() + (iArr[1] - iArr2[1]));
                        canvas.concat(view2.getMatrix());
                        canvas.drawRect(view2.getPaddingLeft(), 0.0f, view2.getWidth() - view2.getPaddingRight(), bm.M(100.0f) + view2.getHeight(), paint2);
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
                mt3.d((qgc) this.e, i / 2.0f, i2 / 2.0f, 17);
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
                return super.verifyDrawable(drawable) || (drawable == ((qgc) this.e) && !((nn0) this.c).f);
            default:
                return super.verifyDrawable(drawable);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lca(qyc qycVar, Context context) {
        super(context);
        this.e = qycVar;
        this.b = new Paint(1);
        this.c = new int[2];
        this.d = new int[2];
    }
}
