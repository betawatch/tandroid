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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class dg9 extends FrameLayout {
    public final lm a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ ig9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dg9(ig9 ig9Var, Context context) {
        super(context);
        this.e = ig9Var;
        this.a = new lm(250L, this, q53.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qec qecVar;
        View[] viewArr;
        hdc G;
        ig9 ig9Var = this.e;
        View[] viewPages = ig9Var.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                hg9 hg9Var = (hg9) view;
                FrameLayout frameLayout = hg9Var.e;
                vec vecVar = hg9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(hg9Var.getTranslationX() / hg9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = vecVar.getChildCount();
                    qecVar = vecVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = vecVar.getChildAt(i3);
                    vecVar.f3.getClass();
                    int G2 = kc9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < qecVar.E.size() && (G = qecVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (hg9Var.getVisibility() == 0) {
                    uo0 uo0Var = hg9Var.h;
                    float f3 = -uo0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= vecVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = vecVar.getChildAt(i4);
                        vecVar.f3.getClass();
                        if (qecVar.G(kc9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    uo0Var.setTranslationY(Math.max(gl.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) gl.m) ? 1.0f : 0.0f);
        float f4 = gl.m;
        float f5 = f4 * e;
        float max = Math.max(f4, this.b) - (gl.m * e);
        this.b = max;
        RectF rectF = gl.P;
        rectF.set(ig9Var.s0, max, getWidth() - ig9Var.s0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, ig9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f5 > ((float) gl.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = gl.B(etb.v0(etb.h5, ig9Var.H0)) > 0.721f;
            boolean z3 = gl.B(etb.v(etb.v0(etb.s8, ig9Var.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            gl.o3(ig9Var.getWindow(), z2);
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
