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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class bva extends FrameLayout implements bwb {
    public float E;
    public int F;
    public boolean G;
    public final iq5 H;
    public jb I;
    public int J;
    public boolean K;
    public awa L;
    public yua M;
    public zua N;
    public yua O;
    public boolean P;
    public float Q;
    public final wm7 R;
    public final jia S;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public ava n;
    public final ArrayList r;
    public boolean s;
    public m4d w;
    public float x;
    public float y;

    public bva(Context context, iq5 iq5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.E = 1.0f;
        this.G = true;
        this.Q = 1.0f;
        this.R = new wm7();
        this.S = new jia(this, (byte) 13);
        setWillNotDraw(false);
        this.H = iq5Var;
        this.I = null;
    }

    public static void O(View view, int i, int i2) {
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
        if (this.M != null) {
            Drawable drawable = this.b;
            int i = ((drawable instanceof xm7) && ((xm7) drawable).k() && this.w == null && this.d == null && this.L == null) ? 2 : 0;
            if (this.M.getLayerType() != i) {
                this.M.setLayerType(i, null);
            }
        }
    }

    public final void F() {
        if (this.e || this.c) {
            if (this.w == null) {
                m4d m4dVar = new m4d(getContext());
                this.w = m4dVar;
                m4dVar.n = new una(this, (byte) 3);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    m4d m4dVar2 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    m4dVar2.getClass();
                    this.E = m4d.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.G) {
                this.w.b(true);
            }
        } else {
            m4d m4dVar3 = this.w;
            if (m4dVar3 != null) {
                m4dVar3.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        }
        am.f3(this.S);
    }

    public final void G(Canvas canvas) {
        if (this.M != null && jwb.G1 && ae6.e(32)) {
            if (this.L == null) {
                awa awaVar = new awa(1);
                this.L = awaVar;
                awaVar.g = -1;
                awaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public boolean H() {
        return !(this instanceof vg1);
    }

    public boolean I() {
        return !(this instanceof vg1);
    }

    public int J() {
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int max = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? am.m : 0)) - am.r1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        if (this.w != null) {
            this.E = m4d.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = am.q;
        post(new cb8((byte) 12, (Object) this, point.x > point.y));
    }

    public final void P(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            yua yuaVar = new yua(this, getContext(), (byte) 0);
            this.M = yuaVar;
            addView(yuaVar, 0, b1f.c(-1.0f, -1));
            zua zuaVar = new zua(this, getContext());
            this.N = zuaVar;
            addView(zuaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.O = this.N.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof xm7) {
            ((xm7) drawable2).r(null);
            ((xm7) this.b).q(null);
        }
        if (drawable instanceof xm7) {
            xm7 xm7Var = (xm7) drawable;
            xm7Var.s(this.M);
            xm7Var.r(this.S);
            xm7Var.q(this.O);
        }
        if (this.P) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof ba2) {
                ((ba2) drawable3).g(this.M);
            }
        }
        this.b = drawable;
        if (this.P && (drawable instanceof ba2)) {
            ((ba2) drawable).f(this.M);
        }
        if (this.P) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof xm7) {
                ((xm7) drawable4).m();
            }
        }
        if (this.P) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof xm7) {
                ((xm7) drawable5).l();
            }
        }
        N(this.b);
        F();
        this.M.invalidate();
        E();
    }

    public boolean Q() {
        return !(this instanceof lca);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        return getMeasuredHeight() - (this.b instanceof ba2 ? this.F : 0);
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof xm7) {
            return this.F;
        }
        if (drawable instanceof ba2) {
            return this.F;
        }
        return 0;
    }

    public int getBottomPadding() {
        return 0;
    }

    public int getHeightWithKeyboard() {
        return getMeasuredHeight() + this.f;
    }

    public int getKeyboardHeight() {
        return this.f;
    }

    public Drawable getNewDrawable() {
        return jwb.s0();
    }

    public boolean getNewDrawableMotion() {
        return jwb.h0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        Drawable drawable = this.b;
        if (drawable instanceof xm7) {
            ((xm7) drawable).r(this.S);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof ba2) {
            ((ba2) drawable2).f(this.M);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof xm7) {
            ((xm7) drawable3).l();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof ba2) {
            ((ba2) drawable4).f(this.M);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof xm7) {
            ((xm7) drawable5).l();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.P = false;
        Drawable drawable = this.b;
        if (drawable instanceof xm7) {
            ((xm7) drawable).r(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof ba2) {
            ((ba2) drawable2).g(this.M);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof ba2) {
            ((ba2) drawable3).g(this.M);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof xm7) {
            ((xm7) drawable4).m();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof xm7) {
            ((xm7) drawable5).m();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        K();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.F) {
            this.F = i;
            yua yuaVar = this.M;
            if (yuaVar != null) {
                yuaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            yua yuaVar = this.M;
            if (yuaVar != null) {
                yuaVar.invalidate();
            }
        }
    }

    public void setDelegate(ava avaVar) {
        this.n = avaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            yua yuaVar = this.M;
            if (yuaVar != null) {
                yuaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            yua yuaVar = this.M;
            if (yuaVar != null) {
                yuaVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == getBackgroundImage() || super.verifyDrawable(drawable);
    }

    public void L() {
    }

    public void N(Drawable drawable) {
    }

    @Override // bwb
    public void addColorKeys(HashSet hashSet) {
    }

    @Override // bwb
    public void updateColors() {
    }
}
