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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class sg9 extends FrameLayout {
    public final tm a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ xg9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sg9(xg9 xg9Var, Context context) {
        super(context);
        this.e = xg9Var;
        this.a = new tm(250L, this, j63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        kfc kfcVar;
        View[] viewArr;
        bec G;
        xg9 xg9Var = this.e;
        View[] viewPages = xg9Var.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                wg9 wg9Var = (wg9) view;
                FrameLayout frameLayout = wg9Var.e;
                pfc pfcVar = wg9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(wg9Var.getTranslationX() / wg9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = pfcVar.getChildCount();
                    kfcVar = pfcVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = pfcVar.getChildAt(i3);
                    pfcVar.f3.getClass();
                    int G2 = zc9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < kfcVar.E.size() && (G = kfcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (wg9Var.getVisibility() == 0) {
                    gp0 gp0Var = wg9Var.h;
                    float f3 = -gp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= pfcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = pfcVar.getChildAt(i4);
                        pfcVar.f3.getClass();
                        if (kfcVar.G(zc9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    gp0Var.setTranslationY(Math.max(ol.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) ol.m) ? 1.0f : 0.0f);
        float f4 = ol.m;
        float f5 = f4 * e;
        float max = Math.max(f4, this.b) - (ol.m * e);
        this.b = max;
        RectF rectF = ol.P;
        rectF.set(xg9Var.s0, max, getWidth() - xg9Var.s0, ol.M(8.0f) + getHeight());
        float V1 = ol.V1(e, ol.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, xg9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f5 > ((float) ol.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = ol.B(wtb.v0(wtb.h5, xg9Var.H0)) > 0.721f;
            boolean z3 = ol.B(wtb.v(wtb.v0(wtb.s8, xg9Var.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ol.o3(xg9Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.e.dismiss();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}
