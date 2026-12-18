// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.text.Layout;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class es8 extends NestedScrollView {
    public final Paint c0;
    public final j7b d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final Method i0;
    public final OverScroller j0;
    public boolean k0;
    public int l0;
    public int m0;
    public float n0;
    public boolean o0;
    public int p0;
    public final hs8 q0;
    public final FrameLayout r0;

    public es8(Context context, hs8 hs8Var, FrameLayout frameLayout) {
        super(context);
        Paint paint = new Paint(1);
        this.c0 = paint;
        this.n0 = 1.0f;
        this.p0 = -1;
        this.q0 = hs8Var;
        this.r0 = frameLayout;
        setClipChildren(false);
        setOverScrollMode(2);
        paint.setColor(-16777216);
        setFadingEdgeLength(cm.M(12.0f));
        setVerticalFadingEdgeEnabled(true);
        setWillNotDraw(false);
        j7b j7bVar = new j7b((Object) hs8Var, (ls4) j7b.p, 0.0f);
        this.d0 = j7bVar;
        j7bVar.m.b(100.0f);
        j7bVar.f(1.0f);
        j7bVar.b(new z20(this, (byte) 11));
        j7bVar.a(new ey0(this, (byte) 8));
        j7bVar.m.a(1.0f);
        try {
            Method declaredMethod = NestedScrollView.class.getDeclaredMethod("a", null);
            this.i0 = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Exception e) {
            this.i0 = null;
            pj4.g(e, true);
        }
        try {
            Field declaredField = NestedScrollView.class.getDeclaredField("d");
            declaredField.setAccessible(true);
            this.j0 = (OverScroller) declaredField.get(this);
        } catch (Exception e2) {
            this.j0 = null;
            pj4.g(e2, true);
        }
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean A(int i, int i2) {
        if (i2 == 0) {
            this.d0.d();
            this.e0 = true;
            this.f0 = this.q0.getTranslationY();
            F();
        }
        return true;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void C(int i) {
        OverScroller overScroller;
        if (this.e0 && i == 0) {
            this.e0 = false;
            if (this.f0 != 0.0f && (overScroller = this.j0) != null && overScroller.isFinished()) {
                float f = this.h0;
                j7b j7bVar = this.d0;
                if (!j7bVar.f) {
                    j7bVar.a = f;
                    j7bVar.h();
                }
            }
            E();
        }
    }

    public boolean D() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r4 > 2) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r10 = r10 - r2.getMeasuredHeight();
        r9 = r1.getPaddingBottom();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005c, code lost:
    
        r1 = java.lang.Math.min(r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        if (r1 <= 1) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0062, code lost:
    
        r4 = r1 - 1;
        r5 = r9.getLineStart(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
    
        if (r5 >= r9.getLineEnd(r4)) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0076, code lost:
    
        if (java.lang.Character.isWhitespace(r3.charAt(r5)) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0078, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007e, code lost:
    
        r10 = r10 - (r2.getPaint().getFontMetricsInt(null) * r1);
        r9 = cm.M(8.0f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
    
        r1 = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x004f, code lost:
    
        if (r4 <= 5) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(int i, int i2) {
        int i3;
        int fontMetricsInt;
        int M;
        if (i != 0 && i2 != 0) {
            hs8 hs8Var = this.q0;
            TextView currentView = hs8Var.getCurrentView();
            CharSequence text = currentView.getText();
            int hashCode = text.hashCode();
            Point point = cm.q;
            boolean z = point.x > point.y;
            if (this.l0 != hashCode || this.k0 != z || this.m0 != i2) {
                this.l0 = hashCode;
                this.k0 = z;
                this.m0 = i2;
                currentView.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_31));
                Layout layout = currentView.getLayout();
                int lineCount = layout.getLineCount();
                int i4 = z ? 2 : 5;
                i3 = fontMetricsInt - M;
                if (i3 < 0) {
                    if (this.o0) {
                        this.p0 = i3;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) this.r0.getLayoutParams()).topMargin = i3;
                        this.p0 = -1;
                        return;
                    }
                }
                return;
            }
        }
        i3 = -1;
        if (i3 < 0) {
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void computeScroll() {
        OverScroller overScroller;
        super.computeScroll();
        if (!this.e0 && this.f0 != 0.0f && (overScroller = this.j0) != null && overScroller.isFinished()) {
            j7b j7bVar = this.d0;
            if (!j7bVar.f) {
                j7bVar.a = 0.0f;
                j7bVar.h();
            }
        }
        G();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final void draw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        int scrollY = getScrollY();
        int save = canvas.save();
        int i = height + scrollY;
        canvas.clipRect(0, scrollY, width, i);
        int i2 = (int) (this.n0 * 127.0f);
        Paint paint = this.c0;
        paint.setAlpha(i2);
        canvas.drawRect(0.0f, this.q0.getTranslationY() + this.r0.getTop(), width, i, paint);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // androidx.core.widget.NestedScrollView
    public final boolean e(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        iArr[1] = 0;
        if (this.e0) {
            float f = this.f0;
            if ((f > 0.0f && i2 > 0) || (f < 0.0f && i2 < 0)) {
                float f2 = i2;
                float f3 = f - f2;
                if (f > 0.0f) {
                    if (f3 < 0.0f) {
                        this.f0 = 0.0f;
                        iArr[1] = (int) (f2 + f3 + 0.0f);
                    } else {
                        this.f0 = f3;
                        iArr[1] = i2;
                    }
                } else if (f3 > 0.0f) {
                    this.f0 = 0.0f;
                    iArr[1] = (int) (f2 + f3 + 0.0f);
                } else {
                    this.f0 = f3;
                    iArr[1] = i2;
                }
                G();
                this.q0.setTranslationY(this.f0);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void g(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        float f;
        if (i4 != 0) {
            int round = Math.round((1.0f - Math.abs((-this.f0) / (this.r0.getTop() - (a.getCurrentActionBarHeight() + (D() ? cm.m : 0))))) * i4);
            if (round != 0) {
                boolean z = this.e0;
                hs8 hs8Var = this.q0;
                if (z) {
                    float f2 = this.f0 - round;
                    this.f0 = f2;
                    hs8Var.setTranslationY(f2);
                } else {
                    j7b j7bVar = this.d0;
                    if (!j7bVar.f) {
                        OverScroller overScroller = this.j0;
                        float currVelocity = overScroller != null ? overScroller.getCurrVelocity() : Float.NaN;
                        if (Float.isNaN(currVelocity)) {
                            f = 0.0f;
                        } else {
                            Point point = cm.q;
                            float min = Math.min(point.x > point.y ? 3000.0f : 5000.0f, currVelocity);
                            round = (int) ((round * min) / currVelocity);
                            f = min * (-this.g0);
                        }
                        if (round != 0) {
                            float f3 = this.f0 - round;
                            this.f0 = f3;
                            hs8Var.setTranslationY(f3);
                        }
                        if (!j7bVar.f) {
                            j7bVar.a = f;
                            j7bVar.h();
                        }
                    }
                }
            }
            G();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public float getBottomFadingEdgeStrength() {
        return 1.0f;
    }

    public int getPendingMarginTopDiff() {
        int i = this.p0;
        if (i >= 0) {
            return i - ((ViewGroup.MarginLayoutParams) this.r0.getLayoutParams()).topMargin;
        }
        return 0;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public float getTopFadingEdgeStrength() {
        return 1.0f;
    }

    @Override // androidx.core.widget.NestedScrollView
    public final void i(int i) {
        super.i(i);
        this.g0 = Math.signum(i);
        this.h0 = 0.0f;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        H(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        super.onMeasure(i, i2);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            if (motionEvent.getY() < this.q0.getTranslationY() + (this.r0.getTop() - getScrollY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void E() {
    }

    public void F() {
    }

    public void G() {
    }
}
