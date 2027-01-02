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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class gla extends FrameLayout implements xue {
    public static final /* synthetic */ int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final hm5 K;
    public kb L;
    public int M;
    public boolean N;
    public fma O;
    public dla P;
    public ela Q;
    public dla R;
    public boolean S;
    public float T;
    public final fi7 U;
    public final j1a V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public fla n;
    public final ArrayList r;
    public boolean s;
    public u4g w;
    public float x;
    public float y;

    public gla(Context context, hm5 hm5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new fi7();
        this.V = new j1a(this, (byte) 26);
        setWillNotDraw(false);
        this.K = hm5Var;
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
            int i = ((drawable instanceof gi7) && ((gi7) drawable).l() && this.w == null && this.d == null && this.O == null) ? 2 : 0;
            if (this.P.getLayerType() != i) {
                this.P.setLayerType(i, null);
            }
        }
    }

    public final void F() {
        if (this.e || this.c) {
            if (this.w == null) {
                u4g u4gVar = new u4g(getContext());
                this.w = u4gVar;
                u4gVar.n = new mr9(this, (byte) 13);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    u4g u4gVar2 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    u4gVar2.getClass();
                    this.H = u4g.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        } else {
            u4g u4gVar3 = this.w;
            if (u4gVar3 != null) {
                u4gVar3.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        }
        pm.h3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && eve.E1 && a3i.e(32)) {
            if (this.O == null) {
                fma fmaVar = new fma(1);
                this.O = fmaVar;
                fmaVar.g = -1;
                fmaVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof hg1);
    }

    public boolean I() {
        return !(this instanceof hg1);
    }

    public int J() {
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int max = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? pm.m : 0)) - pm.s1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        if (this.w != null) {
            this.H = u4g.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = pm.q;
        post(new hu7((Object) this, point.x > point.y, (byte) 13));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            dla dlaVar = new dla(this, getContext(), (byte) 0);
            this.P = dlaVar;
            addView(dlaVar, 0, f2i.c(-1.0f, -1));
            ela elaVar = new ela(this, getContext());
            this.Q = elaVar;
            addView(elaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof gi7) {
            ((gi7) drawable2).s(null);
            ((gi7) this.b).r(null);
        }
        if (drawable instanceof gi7) {
            gi7 gi7Var = (gi7) drawable;
            gi7Var.t(this.P);
            gi7Var.s(this.V);
            gi7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof y72) {
                ((y72) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof y72)) {
            ((y72) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof gi7) {
                ((gi7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof gi7) {
                ((gi7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean P() {
        return !(this instanceof c4a);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        return getMeasuredHeight() - (this.b instanceof y72 ? this.I : 0);
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof gi7) {
            return this.I;
        }
        if (drawable instanceof y72) {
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
        return eve.r0();
    }

    public boolean getNewDrawableMotion() {
        return eve.f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof gi7) {
            ((gi7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof y72) {
            ((y72) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof gi7) {
            ((gi7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof y72) {
            ((y72) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof gi7) {
            ((gi7) drawable5).m();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof gi7) {
            ((gi7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof y72) {
            ((y72) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof y72) {
            ((y72) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof gi7) {
            ((gi7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof gi7) {
            ((gi7) drawable5).n();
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
            dla dlaVar = this.P;
            if (dlaVar != null) {
                dlaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            dla dlaVar = this.P;
            if (dlaVar != null) {
                dlaVar.invalidate();
            }
        }
    }

    public void setDelegate(fla flaVar) {
        this.n = flaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            dla dlaVar = this.P;
            if (dlaVar != null) {
                dlaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            dla dlaVar = this.P;
            if (dlaVar != null) {
                dlaVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == getBackgroundImage() || super.verifyDrawable(drawable);
    }

    public void L() {
    }

    public void updateColors() {
    }

    public void M(Drawable drawable) {
    }

    public void addColorKeys(HashSet hashSet) {
    }
}
