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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class khb extends FrameLayout {
    public final sn a;
    public float b;
    private final Path c;
    public final /* synthetic */ cib d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public khb(cib cibVar, Context context) {
        super(context);
        this.d = cibVar;
        this.a = new sn(250L, this, h63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        cib cibVar = this.d;
        View[] viewPages = cibVar.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                xhb xhbVar = (xhb) view;
                float i2 = Utilities.i(1.0f - Math.abs(xhbVar.getTranslationX() / xhbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                kf9 kf9Var = xhbVar.f;
                FrameLayout frameLayout = xhbVar.e;
                tb6 tb6Var = xhbVar.h;
                float f3 = (tb6Var.t || xhbVar.a == 0) ? nm.q.y : f;
                for (int i3 = 0; i3 < kf9Var.getChildCount(); i3++) {
                    View childAt = kf9Var.getChildAt(i3);
                    if (!tb6Var.t) {
                        if (xhbVar.a != 0) {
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
                        if (!(childAt instanceof whb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = nm.V1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (xhbVar.getVisibility() == 0) {
                    xhbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) nm.m) ? 1.0f : 0.0f);
        float max = Math.max(nm.m, this.b) - (nm.m * f4);
        this.b = max;
        RectF rectF = nm.P;
        rectF.set(cibVar.v0, max, getWidth() - cibVar.v0, nm.M(8.0f) + getHeight());
        float Y1 = nm.Y1(f4, nm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, cibVar.K1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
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
