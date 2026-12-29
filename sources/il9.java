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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class il9 extends FrameLayout {
    public final sn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ ml9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il9(ml9 ml9Var, Context context) {
        super(context);
        this.e = ml9Var;
        this.a = new sn(250L, this, i63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        f8f f8fVar;
        View[] viewArr;
        v6f G;
        ml9 ml9Var = this.e;
        View[] viewPages = ml9Var.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                ll9 ll9Var = (ll9) view;
                FrameLayout frameLayout = ll9Var.e;
                l8f l8fVar = ll9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(ll9Var.getTranslationX() / ll9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = l8fVar.getChildCount();
                    f8fVar = l8fVar.j3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = l8fVar.getChildAt(i3);
                    l8fVar.i3.getClass();
                    int G2 = nh9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < f8fVar.H.size() && (G = f8fVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (ll9Var.getVisibility() == 0) {
                    fq0 fq0Var = ll9Var.h;
                    float f3 = -fq0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= l8fVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = l8fVar.getChildAt(i4);
                        l8fVar.i3.getClass();
                        if (f8fVar.G(nh9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    fq0Var.setTranslationY(Math.max(nm.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) nm.m) ? 1.0f : 0.0f);
        float f5 = nm.m;
        float f6 = f5 * f4;
        float max = Math.max(f5, this.b) - (nm.m * f4);
        this.b = max;
        RectF rectF = nm.P;
        rectF.set(ml9Var.v0, max, getWidth() - ml9Var.v0, nm.M(8.0f) + getHeight());
        float Y1 = nm.Y1(f4, nm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, ml9Var.l1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f6 > ((float) nm.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = nm.B(yle.u0(yle.b5, ml9Var.K0)) > 0.721f;
            boolean z3 = nm.B(yle.s(yle.u0(yle.m8, ml9Var.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            nm.s3(ml9Var.getWindow(), z2);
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
