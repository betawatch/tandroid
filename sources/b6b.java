// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class b6b extends FrameLayout implements hrd {
    public static final /* synthetic */ int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final yw5 K;
    public kb L;
    public int M;
    public boolean N;
    public a7b O;
    public y5b P;
    public z5b Q;
    public y5b R;
    public boolean S;
    public float T;
    public final yu7 U;
    public final yja V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public a6b n;
    public final ArrayList r;
    public boolean s;
    public x2f w;
    public float x;
    public float y;

    public b6b(Context context, yw5 yw5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new yu7();
        this.V = new yja(this, (byte) 25);
        setWillNotDraw(false);
        this.K = yw5Var;
        this.L = null;
    }

    public static void N(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams.width == i && layoutParams.height == i2 && view.getWidth() == i && view.getHeight() == i2) {
            return;
        }
        layoutParams.width = i;
        layoutParams.height = i2;
        view.requestLayout();
        view.measure(View.MeasureSpec.makeMeasureSpec(i, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(i2, TLObject.FLAG_30));
        view.layout(view.getLeft(), view.getTop(), view.getLeft() + i, view.getTop() + i2);
    }

    public final void E() {
        if (this.P != null) {
            Drawable drawable = this.b;
            int i = ((drawable instanceof zu7) && ((zu7) drawable).l() && this.w == null && this.d == null && this.O == null) ? 2 : 0;
            if (this.P.getLayerType() != i) {
                this.P.setLayerType(i, null);
            }
        }
    }

    public final void F() {
        if (this.e || this.c) {
            if (this.w == null) {
                x2f x2fVar = new x2f(getContext());
                this.w = x2fVar;
                x2fVar.n = new qha(this, (byte) 9);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    x2f x2fVar2 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    x2fVar2.getClass();
                    this.H = x2f.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        } else {
            x2f x2fVar3 = this.w;
            if (x2fVar3 != null) {
                x2fVar3.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        }
        an.h3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && ord.E1 && il6.e(32)) {
            if (this.O == null) {
                a7b a7bVar = new a7b(1);
                this.O = a7bVar;
                a7bVar.g = -1;
                a7bVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof li1);
    }

    public boolean I() {
        return !(this instanceof li1);
    }

    public int J() {
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int max = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? an.m : 0)) - an.s1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        if (this.w != null) {
            this.H = x2f.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = an.q;
        post(new vc8((byte) 12, (Object) this, point.x > point.y));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            y5b y5bVar = new y5b(this, getContext(), (byte) 0);
            this.P = y5bVar;
            addView(y5bVar, 0, tzg.c(-1.0f, -1));
            z5b z5bVar = new z5b(this, getContext());
            this.Q = z5bVar;
            addView(z5bVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof zu7) {
            ((zu7) drawable2).s(null);
            ((zu7) this.b).r(null);
        }
        if (drawable instanceof zu7) {
            zu7 zu7Var = (zu7) drawable;
            zu7Var.t(this.P);
            zu7Var.s(this.V);
            zu7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof xb2) {
                ((xb2) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof xb2)) {
            ((xb2) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof zu7) {
                ((zu7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof zu7) {
                ((zu7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean P() {
        return !(this instanceof zma);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        return getMeasuredHeight() - (this.b instanceof xb2 ? this.I : 0);
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof zu7) {
            return this.I;
        }
        if (drawable instanceof xb2) {
            return this.I;
        }
        return 0;
    }

    public int getBottomPadding() {
        return 0;
    }

    public int getHeightWithKeyboard() {
        return getMeasuredHeight() + this.f;
    }

    public int getIndexAboveBackground() {
        View childAt;
        int i = 0;
        while (i < getChildCount() && (childAt = getChildAt(i)) != null && (childAt == this.P || childAt == this.Q)) {
            i++;
        }
        return i;
    }

    public int getKeyboardHeight() {
        return this.f;
    }

    public Drawable getNewDrawable() {
        return ord.r0();
    }

    public boolean getNewDrawableMotion() {
        return ord.f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof zu7) {
            ((zu7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof xb2) {
            ((xb2) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof zu7) {
            ((zu7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof xb2) {
            ((xb2) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof zu7) {
            ((zu7) drawable5).m();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof zu7) {
            ((zu7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof xb2) {
            ((xb2) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof xb2) {
            ((xb2) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof zu7) {
            ((zu7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof zu7) {
            ((zu7) drawable5).n();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.I) {
            this.I = i;
            y5b y5bVar = this.P;
            if (y5bVar != null) {
                y5bVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            y5b y5bVar = this.P;
            if (y5bVar != null) {
                y5bVar.invalidate();
            }
        }
    }

    public void setDelegate(a6b a6bVar) {
        this.n = a6bVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            y5b y5bVar = this.P;
            if (y5bVar != null) {
                y5bVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            y5b y5bVar = this.P;
            if (y5bVar != null) {
                y5bVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == getBackgroundImage() || super.verifyDrawable(drawable);
    }

    public void L() {
    }

    @Override // hrd
    public void updateColors() {
    }

    public void M(Drawable drawable) {
    }

    @Override // hrd
    public void addColorKeys(HashSet hashSet) {
    }
}
