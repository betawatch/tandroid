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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class c5b extends FrameLayout implements ypd {
    public static final /* synthetic */ int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final ww5 K;
    public kb L;
    public int M;
    public boolean N;
    public b6b O;
    public z4b P;
    public a5b Q;
    public z4b R;
    public boolean S;
    public float T;
    public final ku7 U;
    public final xia V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public b5b n;
    public final ArrayList r;
    public boolean s;
    public i1f w;
    public float x;
    public float y;

    public c5b(Context context, ww5 ww5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new ku7();
        this.V = new xia(this, (byte) 25);
        setWillNotDraw(false);
        this.K = ww5Var;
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
            int i = ((drawable instanceof lu7) && ((lu7) drawable).l() && this.w == null && this.d == null && this.O == null) ? 2 : 0;
            if (this.P.getLayerType() != i) {
                this.P.setLayerType(i, null);
            }
        }
    }

    public final void F() {
        if (this.e || this.c) {
            if (this.w == null) {
                i1f i1fVar = new i1f(getContext());
                this.w = i1fVar;
                i1fVar.n = new vja(this, (byte) 7);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    i1f i1fVar2 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    i1fVar2.getClass();
                    this.H = i1f.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        } else {
            i1f i1fVar3 = this.w;
            if (i1fVar3 != null) {
                i1fVar3.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        }
        an.h3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && fqd.E1 && gl6.e(32)) {
            if (this.O == null) {
                b6b b6bVar = new b6b(1);
                this.O = b6bVar;
                b6bVar.g = -1;
                b6bVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof ki1);
    }

    public boolean I() {
        return !(this instanceof ki1);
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
            this.H = i1f.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = an.q;
        post(new hj8((byte) 11, (Object) this, point.x > point.y));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            z4b z4bVar = new z4b(this, getContext(), (byte) 0);
            this.P = z4bVar;
            addView(z4bVar, 0, hyg.c(-1.0f, -1));
            a5b a5bVar = new a5b(this, getContext());
            this.Q = a5bVar;
            addView(a5bVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof lu7) {
            ((lu7) drawable2).s(null);
            ((lu7) this.b).r(null);
        }
        if (drawable instanceof lu7) {
            lu7 lu7Var = (lu7) drawable;
            lu7Var.t(this.P);
            lu7Var.s(this.V);
            lu7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof wb2) {
                ((wb2) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof wb2)) {
            ((wb2) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof lu7) {
                ((lu7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof lu7) {
                ((lu7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean P() {
        return !(this instanceof zla);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        return getMeasuredHeight() - (this.b instanceof wb2 ? this.I : 0);
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof lu7) {
            return this.I;
        }
        if (drawable instanceof wb2) {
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
        return fqd.r0();
    }

    public boolean getNewDrawableMotion() {
        return fqd.f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof lu7) {
            ((lu7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof wb2) {
            ((wb2) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof lu7) {
            ((lu7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof wb2) {
            ((wb2) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof lu7) {
            ((lu7) drawable5).m();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof lu7) {
            ((lu7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof wb2) {
            ((wb2) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof wb2) {
            ((wb2) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof lu7) {
            ((lu7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof lu7) {
            ((lu7) drawable5).n();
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
            z4b z4bVar = this.P;
            if (z4bVar != null) {
                z4bVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            z4b z4bVar = this.P;
            if (z4bVar != null) {
                z4bVar.invalidate();
            }
        }
    }

    public void setDelegate(b5b b5bVar) {
        this.n = b5bVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            z4b z4bVar = this.P;
            if (z4bVar != null) {
                z4bVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            z4b z4bVar = this.P;
            if (z4bVar != null) {
                z4bVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == getBackgroundImage() || super.verifyDrawable(drawable);
    }

    public void L() {
    }

    @Override // ypd
    public void updateColors() {
    }

    public void M(Drawable drawable) {
    }

    @Override // ypd
    public void addColorKeys(HashSet hashSet) {
    }
}
