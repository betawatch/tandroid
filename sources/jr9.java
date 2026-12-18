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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jr9 extends FrameLayout {
    public final hn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ or9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr9(or9 or9Var, Context context) {
        super(context);
        this.e = or9Var;
        this.a = new hn(250L, this, i83.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ksc kscVar;
        View[] viewArr;
        zqc G;
        or9 or9Var = this.e;
        View[] viewPages = or9Var.k1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                nr9 nr9Var = (nr9) view;
                FrameLayout frameLayout = nr9Var.e;
                qsc qscVar = nr9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(nr9Var.getTranslationX() / nr9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = qscVar.getChildCount();
                    kscVar = qscVar.k3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = qscVar.getChildAt(i3);
                    qscVar.j3.getClass();
                    int G2 = nn9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < kscVar.H.size() && (G = kscVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (nr9Var.getVisibility() == 0) {
                    iq0 iq0Var = nr9Var.h;
                    float f3 = -iq0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= qscVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = qscVar.getChildAt(i4);
                        qscVar.j3.getClass();
                        if (kscVar.G(nn9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    iq0Var.setTranslationY(Math.max(cm.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) cm.m) ? 1.0f : 0.0f);
        float f4 = cm.m;
        float f5 = f4 * e;
        float max = Math.max(f4, this.b) - (cm.m * e);
        this.b = max;
        RectF rectF = cm.P;
        rectF.set(or9Var.v0, max, getWidth() - or9Var.v0, cm.M(8.0f) + getHeight());
        float X1 = cm.X1(e, cm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, or9Var.l1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f5 > ((float) cm.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = cm.B(j6c.u0(j6c.b5, or9Var.K0)) > 0.721f;
            boolean z3 = cm.B(j6c.s(j6c.u0(j6c.m8, or9Var.K0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            cm.q3(or9Var.getWindow(), z2);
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
