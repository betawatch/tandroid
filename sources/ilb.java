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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ilb extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public final /* synthetic */ bmb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ilb(bmb bmbVar, Context context) {
        super(context);
        this.d = bmbVar;
        this.a = new gn(250L, this, a73.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        bmb bmbVar = this.d;
        View[] viewPages = bmbVar.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                vlb vlbVar = (vlb) view;
                float i2 = Utilities.i(1.0f - Math.abs(vlbVar.getTranslationX() / vlbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                bi9 bi9Var = vlbVar.f;
                FrameLayout frameLayout = vlbVar.e;
                cc6 cc6Var = vlbVar.h;
                float f3 = (cc6Var.t || vlbVar.a == 0) ? bm.q.y : f;
                for (int i3 = 0; i3 < bi9Var.getChildCount(); i3++) {
                    View childAt = bi9Var.getChildAt(i3);
                    if (!cc6Var.t) {
                        if (vlbVar.a != 0) {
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
                        if (!(childAt instanceof ulb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = bm.V1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (vlbVar.getVisibility() == 0) {
                    vlbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) bm.m) ? 1.0f : 0.0f);
        float max = Math.max(bm.m, this.b) - (bm.m * f4);
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(bmbVar.s0, max, getWidth() - bmbVar.s0, bm.M(8.0f) + getHeight());
        float Y1 = bm.Y1(f4, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, bmbVar.H1);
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
