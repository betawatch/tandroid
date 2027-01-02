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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ec9 extends FrameLayout {
    public final un a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ ic9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ec9(ic9 ic9Var, Context context) {
        super(context);
        this.e = ic9Var;
        this.a = new un(250L, this, q33.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jgf jgfVar;
        View[] viewArr;
        zef G;
        ic9 ic9Var = this.e;
        View[] viewPages = ic9Var.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                hc9 hc9Var = (hc9) view;
                FrameLayout frameLayout = hc9Var.e;
                ogf ogfVar = hc9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(hc9Var.getTranslationX() / hc9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = ogfVar.getChildCount();
                    jgfVar = ogfVar.j3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = ogfVar.getChildAt(i3);
                    ogfVar.i3.getClass();
                    int G2 = k89.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < jgfVar.H.size() && (G = jgfVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (hc9Var.getVisibility() == 0) {
                    up0 up0Var = hc9Var.h;
                    float f3 = -up0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= ogfVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = ogfVar.getChildAt(i4);
                        ogfVar.i3.getClass();
                        if (jgfVar.G(k89.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    up0Var.setTranslationY(Math.max(pm.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) pm.m) ? 1.0f : 0.0f);
        float f5 = pm.m;
        float f6 = f5 * f4;
        float max = Math.max(f5, this.b) - (pm.m * f4);
        this.b = max;
        RectF rectF = pm.P;
        rectF.set(ic9Var.v0, max, getWidth() - ic9Var.v0, pm.M(8.0f) + getHeight());
        float Y1 = pm.Y1(f4, pm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, ic9Var.l1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f6 > ((float) pm.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = pm.B(eve.u0(eve.b5, ic9Var.K0)) > 0.721f;
            boolean z3 = pm.B(eve.s(eve.u0(eve.m8, ic9Var.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pm.s3(ic9Var.getWindow(), z2);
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
