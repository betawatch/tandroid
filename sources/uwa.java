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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class uwa extends FrameLayout implements rle {
    public static final /* synthetic */ int W = 0;
    public float H;
    public int I;
    public boolean J;
    public final lr5 K;
    public ib L;
    public int M;
    public boolean N;
    public txa O;
    public rwa P;
    public swa Q;
    public rwa R;
    public boolean S;
    public float T;
    public final ap7 U;
    public final qwa V;
    public final Rect a;
    public Drawable b;
    public boolean c;
    public Drawable d;
    public boolean e;
    public int f;
    public int h;
    public twa n;
    public final ArrayList r;
    public boolean s;
    public dxf w;
    public float x;
    public float y;

    public uwa(Context context, lr5 lr5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.H = 1.0f;
        this.J = true;
        this.T = 1.0f;
        this.U = new ap7();
        this.V = new qwa((Object) this, (byte) 0);
        setWillNotDraw(false);
        this.K = lr5Var;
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
            int i = ((drawable instanceof bp7) && ((bp7) drawable).l() && this.w == null && this.d == null && this.O == null) ? 2 : 0;
            if (this.P.getLayerType() != i) {
                this.P.setLayerType(i, null);
            }
        }
    }

    public final void F() {
        if (this.e || this.c) {
            if (this.w == null) {
                dxf dxfVar = new dxf(getContext());
                this.w = dxfVar;
                dxfVar.n = new w6a(this, (byte) 11);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    dxf dxfVar2 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    dxfVar2.getClass();
                    this.H = dxf.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.J) {
                this.w.b(true);
            }
        } else {
            dxf dxfVar3 = this.w;
            if (dxfVar3 != null) {
                dxfVar3.b(false);
                this.w = null;
                this.H = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        }
        nm.h3(this.V);
    }

    public final void G(Canvas canvas) {
        if (this.P != null && yle.E1 && tuh.e(32)) {
            if (this.O == null) {
                txa txaVar = new txa(1);
                this.O = txaVar;
                txaVar.g = -1;
                txaVar.c();
            }
            this.O.b(canvas, this.P);
        }
    }

    public boolean H() {
        return !(this instanceof ch1);
    }

    public boolean I() {
        return !(this instanceof ch1);
    }

    public int J() {
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int max = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? nm.m : 0)) - nm.s1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void K() {
        if (this.w != null) {
            this.H = dxf.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = J();
        Point point = nm.q;
        post(new f18((Object) this, point.x > point.y, (byte) 13));
    }

    public final void O(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.P == null) {
            rwa rwaVar = new rwa(this, getContext(), (byte) 0);
            this.P = rwaVar;
            addView(rwaVar, 0, euh.c(-1.0f, -1));
            swa swaVar = new swa(this, getContext());
            this.Q = swaVar;
            addView(swaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.R = this.Q.a;
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof bp7) {
            ((bp7) drawable2).s(null);
            ((bp7) this.b).r(null);
        }
        if (drawable instanceof bp7) {
            bp7 bp7Var = (bp7) drawable;
            bp7Var.t(this.P);
            bp7Var.s(this.V);
            bp7Var.r(this.R);
        }
        if (this.S) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof w92) {
                ((w92) drawable3).g(this.P);
            }
        }
        this.b = drawable;
        if (this.S && (drawable instanceof w92)) {
            ((w92) drawable).f(this.P);
        }
        if (this.S) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof bp7) {
                ((bp7) drawable4).n();
            }
        }
        if (this.S) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof bp7) {
                ((bp7) drawable5).m();
            }
        }
        M(this.b);
        F();
        this.P.invalidate();
        E();
    }

    public boolean P() {
        return !(this instanceof rea);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        return getMeasuredHeight() - (this.b instanceof w92 ? this.I : 0);
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof bp7) {
            return this.I;
        }
        if (drawable instanceof w92) {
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
        return yle.r0();
    }

    public boolean getNewDrawableMotion() {
        return yle.f0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.S = true;
        Drawable drawable = this.b;
        if (drawable instanceof bp7) {
            ((bp7) drawable).s(this.V);
            E();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof w92) {
            ((w92) drawable2).f(this.P);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof bp7) {
            ((bp7) drawable3).m();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof w92) {
            ((w92) drawable4).f(this.P);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof bp7) {
            ((bp7) drawable5).m();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.S = false;
        Drawable drawable = this.b;
        if (drawable instanceof bp7) {
            ((bp7) drawable).s(null);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof w92) {
            ((w92) drawable2).g(this.P);
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof w92) {
            ((w92) drawable3).g(this.P);
        }
        Drawable drawable4 = this.b;
        if (drawable4 instanceof bp7) {
            ((bp7) drawable4).n();
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof bp7) {
            ((bp7) drawable5).n();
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
            rwa rwaVar = this.P;
            if (rwaVar != null) {
                rwaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            rwa rwaVar = this.P;
            if (rwaVar != null) {
                rwaVar.invalidate();
            }
        }
    }

    public void setDelegate(twa twaVar) {
        this.n = twaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.M != i) {
            this.M = i;
            rwa rwaVar = this.P;
            if (rwaVar != null) {
                rwaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.N != z) {
            this.N = z;
            rwa rwaVar = this.P;
            if (rwaVar != null) {
                rwaVar.invalidate();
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
