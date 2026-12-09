// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class rhb extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public final /* synthetic */ kib d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rhb(kib kibVar, Context context) {
        super(context);
        this.d = kibVar;
        this.a = new gn(250L, this, t63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        kib kibVar = this.d;
        View[] viewPages = kibVar.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                fib fibVar = (fib) view;
                float i2 = Utilities.i(1.0f - Math.abs(fibVar.getTranslationX() / fibVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                hf9 hf9Var = fibVar.f;
                FrameLayout frameLayout = fibVar.e;
                ra6 ra6Var = fibVar.h;
                float f3 = (ra6Var.t || fibVar.a == 0) ? bm.q.y : f;
                for (int i3 = 0; i3 < hf9Var.getChildCount(); i3++) {
                    View childAt = hf9Var.getChildAt(i3);
                    if (!ra6Var.t) {
                        if (fibVar.a != 0) {
                            if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 33) {
                                paddingTop = childAt.getBottom() + frameLayout.getPaddingTop();
                                y = childAt.getTranslationY();
                            } else if ((childAt.getTag() instanceof Integer) && ((Integer) childAt.getTag()).intValue() == 35) {
                                paddingTop = frameLayout.getPaddingTop();
                                y = childAt.getY();
                            }
                            f3 = y + paddingTop;
                            break;
                        }
                        if (!(childAt instanceof eib)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = bm.U1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (fibVar.getVisibility() == 0) {
                    fibVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) bm.m) ? 1.0f : 0.0f);
        float max = Math.max(bm.m, this.b) - (bm.m * e);
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(kibVar.s0, max, getWidth() - kibVar.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, kibVar.H1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.d.dismiss();
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
