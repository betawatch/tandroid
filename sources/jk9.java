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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jk9 extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ ok9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk9(ok9 ok9Var, Context context) {
        super(context);
        this.e = ok9Var;
        this.a = new gn(250L, this, f73.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        rjc rjcVar;
        View[] viewArr;
        gic G;
        ok9 ok9Var = this.e;
        View[] viewPages = ok9Var.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                nk9 nk9Var = (nk9) view;
                FrameLayout frameLayout = nk9Var.e;
                wjc wjcVar = nk9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(nk9Var.getTranslationX() / nk9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = wjcVar.getChildCount();
                    rjcVar = wjcVar.h3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = wjcVar.getChildAt(i3);
                    wjcVar.g3.getClass();
                    int G2 = pg9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < rjcVar.E.size() && (G = rjcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (nk9Var.getVisibility() == 0) {
                    sp0 sp0Var = nk9Var.h;
                    float f3 = -sp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= wjcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = wjcVar.getChildAt(i4);
                        wjcVar.g3.getClass();
                        if (rjcVar.G(pg9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    sp0Var.setTranslationY(Math.max(bm.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) bm.m) ? 1.0f : 0.0f);
        float f4 = bm.m;
        float f5 = f4 * e;
        float max = Math.max(f4, this.b) - (bm.m * e);
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(ok9Var.s0, max, getWidth() - ok9Var.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, ok9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f5 > ((float) bm.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = bm.B(cyb.u0(cyb.b5, ok9Var.H0)) > 0.721f;
            boolean z3 = bm.B(cyb.s(cyb.u0(cyb.m8, ok9Var.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.q3(ok9Var.getWindow(), z2);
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
