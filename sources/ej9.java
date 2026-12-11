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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ej9 extends FrameLayout {
    public final fn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ kj9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej9(kj9 kj9Var, Context context) {
        super(context);
        this.e = kj9Var;
        this.a = new fn(250L, this, r63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rhc rhcVar;
        View[] viewArr;
        ggc G;
        kj9 kj9Var = this.e;
        View[] viewPages = kj9Var.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                jj9 jj9Var = (jj9) view;
                FrameLayout frameLayout = jj9Var.e;
                whc whcVar = jj9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(jj9Var.getTranslationX() / jj9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = whcVar.getChildCount();
                    rhcVar = whcVar.h3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = whcVar.getChildAt(i3);
                    whcVar.g3.getClass();
                    int G2 = kf9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < rhcVar.E.size() && (G = rhcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (jj9Var.getVisibility() == 0) {
                    sp0 sp0Var = jj9Var.h;
                    float f3 = -sp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= whcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = whcVar.getChildAt(i4);
                        whcVar.g3.getClass();
                        if (rhcVar.G(kf9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    sp0Var.setTranslationY(Math.max(am.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) am.m) ? 1.0f : 0.0f);
        float f4 = am.m;
        float f5 = f4 * e;
        float max = Math.max(f4, this.b) - (am.m * e);
        this.b = max;
        RectF rectF = am.P;
        rectF.set(kj9Var.s0, max, getWidth() - kj9Var.s0, am.M(8.0f) + getHeight());
        float X1 = am.X1(e, am.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, kj9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f5 > ((float) am.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = am.B(jwb.w0(jwb.h5, kj9Var.H0)) > 0.721f;
            boolean z3 = am.B(jwb.v(jwb.w0(jwb.s8, kj9Var.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            am.q3(kj9Var.getWindow(), z2);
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
