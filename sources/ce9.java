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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ce9 extends FrameLayout {
    public final mn a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ he9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce9(he9 he9Var, Context context) {
        super(context);
        this.e = he9Var;
        this.a = new mn(250L, this, r53.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ncc nccVar;
        View[] viewArr;
        ebc G;
        he9 he9Var = this.e;
        View[] viewPages = he9Var.l1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                ge9 ge9Var = (ge9) view;
                FrameLayout frameLayout = ge9Var.e;
                scc sccVar = ge9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(ge9Var.getTranslationX() / ge9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = sccVar.getChildCount();
                    nccVar = sccVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = sccVar.getChildAt(i3);
                    sccVar.f3.getClass();
                    int G2 = ia9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < nccVar.E.size() && (G = nccVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (ge9Var.getVisibility() == 0) {
                    jp0 jp0Var = ge9Var.h;
                    float f3 = -jp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= sccVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = sccVar.getChildAt(i4);
                        sccVar.f3.getClass();
                        if (nccVar.G(ia9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    jp0Var.setTranslationY(Math.max(hm.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) hm.m) ? 1.0f : 0.0f);
        float f4 = hm.m;
        float f5 = f4 * e;
        float max = Math.max(f4, this.b) - (hm.m * e);
        this.b = max;
        RectF rectF = hm.P;
        rectF.set(he9Var.u0, max, getWidth() - he9Var.u0, hm.L(8.0f) + getHeight());
        float U1 = hm.U1(e, hm.L(14.0f), 0);
        canvas.drawRoundRect(rectF, U1, U1, he9Var.m1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, U1, U1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f5 > ((float) hm.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = hm.B(brb.v0(brb.h5, he9Var.J0)) > 0.721f;
            boolean z3 = hm.B(brb.v(brb.v0(brb.s8, he9Var.J0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hm.n3(he9Var.getWindow(), z2);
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
