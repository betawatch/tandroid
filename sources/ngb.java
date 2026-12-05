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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ngb extends FrameLayout {
    public final um a;
    public float b;
    private final Path c;
    public final /* synthetic */ fhb d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ngb(fhb fhbVar, Context context) {
        super(context);
        this.d = fhbVar;
        this.a = new um(250L, this, j63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float paddingTop;
        float y;
        fhb fhbVar = this.d;
        View[] viewPages = fhbVar.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int i = 0;
        while (i < viewPages.length) {
            View view = viewPages[i];
            if (view != null) {
                ahb ahbVar = (ahb) view;
                float i2 = Utilities.i(1.0f - Math.abs(ahbVar.getTranslationX() / ahbVar.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                td9 td9Var = ahbVar.f;
                FrameLayout frameLayout = ahbVar.e;
                g96 g96Var = ahbVar.h;
                float f3 = (g96Var.t || ahbVar.a == 0) ? pl.q.y : f;
                for (int i3 = 0; i3 < td9Var.getChildCount(); i3++) {
                    View childAt = td9Var.getChildAt(i3);
                    if (!g96Var.t) {
                        if (ahbVar.a != 0) {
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
                        if (!(childAt instanceof zgb)) {
                            f3 = Math.min(childAt.getY() + frameLayout.getPaddingTop(), f3);
                        }
                    } else {
                        float y2 = childAt.getY() + frameLayout.getPaddingTop();
                        float alpha = childAt.getAlpha();
                        if (y2 < f3) {
                            f3 = pl.T1(f3, y2, alpha);
                        }
                    }
                }
                this.b = (f3 * i2) + f2;
                if (ahbVar.getVisibility() == 0) {
                    ahbVar.k();
                }
            }
            i++;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) pl.m) ? 1.0f : 0.0f);
        float max = Math.max(pl.m, this.b) - (pl.m * e);
        this.b = max;
        RectF rectF = pl.P;
        rectF.set(fhbVar.s0, max, getWidth() - fhbVar.s0, pl.M(8.0f) + getHeight());
        float W1 = pl.W1(e, pl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, fhbVar.H1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, W1, W1, Path.Direction.CW);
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
