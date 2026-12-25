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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bs9 extends FrameLayout {
    public final io a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ gs9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bs9(gs9 gs9Var, Context context) {
        super(context);
        this.e = gs9Var;
        this.a = new io(250L, this, k93.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jtc jtcVar;
        View[] viewArr;
        yrc G;
        gs9 gs9Var = this.e;
        View[] viewPages = gs9Var.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                fs9 fs9Var = (fs9) view;
                FrameLayout frameLayout = fs9Var.e;
                ptc ptcVar = fs9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(fs9Var.getTranslationX() / fs9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = ptcVar.getChildCount();
                    jtcVar = ptcVar.j3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = ptcVar.getChildAt(i3);
                    ptcVar.i3.getClass();
                    int G2 = go9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < jtcVar.H.size() && (G = jtcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (fs9Var.getVisibility() == 0) {
                    hr0 hr0Var = fs9Var.h;
                    float f3 = -hr0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= ptcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = ptcVar.getChildAt(i4);
                        ptcVar.i3.getClass();
                        if (jtcVar.G(go9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    hr0Var.setTranslationY(Math.max(cn.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float f4 = this.a.f(false, this.b <= ((float) cn.m) ? 1.0f : 0.0f);
        float f5 = cn.m;
        float f6 = f5 * f4;
        float max = Math.max(f5, this.b) - (cn.m * f4);
        this.b = max;
        RectF rectF = cn.P;
        rectF.set(gs9Var.v0, max, getWidth() - gs9Var.v0, cn.M(8.0f) + getHeight());
        float Y1 = cn.Y1(f4, cn.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, gs9Var.l1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f6 > ((float) cn.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = cn.B(d7c.u0(d7c.b5, gs9Var.K0)) > 0.721f;
            boolean z3 = cn.B(d7c.s(d7c.u0(d7c.m8, gs9Var.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cn.r3(gs9Var.getWindow(), z2);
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
