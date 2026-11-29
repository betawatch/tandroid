// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class rpa extends FrameLayout implements tqb {
    public static boolean l0;
    public float E;
    public int F;
    public boolean G;
    public final qm5 H;
    public hb I;
    public int J;
    public boolean K;
    public sqa L;
    public fi9 M;
    public boolean N;
    public final ArrayList O;
    public final ArrayList P;
    public final Matrix Q;
    public final Matrix R;
    public final Paint S;
    public final Paint T;
    public final Paint U;
    public final Paint V;
    public Paint W;
    public final Rect a;
    public Paint a0;
    public Drawable b;
    public int b0;
    public boolean c;
    public int c0;
    public Drawable d;
    public float d0;
    public boolean e;
    public float e0;
    public int f;
    public float f0;
    public RenderNode[] g0;
    public int h;
    public final boolean[] h0;
    public final boolean[] i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public qpa n;
    public final ArrayList r;
    public boolean s;
    public uyc w;
    public float x;
    public float y;

    public rpa(Context context, qm5 qm5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.E = 1.0f;
        this.G = true;
        this.O = new ArrayList(10);
        this.P = new ArrayList();
        this.Q = new Matrix();
        this.R = new Matrix();
        this.S = new Paint();
        this.T = new Paint();
        this.U = new Paint();
        this.V = new Paint();
        this.d0 = 1.0f;
        new mpa((Object) this, (byte) 0);
        this.h0 = new boolean[2];
        this.i0 = new boolean[2];
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        setWillNotDraw(false);
        this.H = qm5Var;
        this.I = null;
    }

    public static boolean E() {
        return Build.VERSION.SDK_INT >= 31 && rha.X;
    }

    public static float getBlurRadius() {
        int o = rha.o();
        if (o != 1) {
            return o != 2 ? 3.0f : 60.0f;
        }
        return 4.0f;
    }

    public static float getRenderNodeScale() {
        int L;
        int o = rha.o();
        if (o == 1) {
            L = hm.L(12.0f);
        } else {
            if (o == 2) {
                return hm.p;
            }
            L = hm.L(15.0f);
        }
        return L;
    }

    public final void F() {
        if (!this.e && !this.c) {
            uyc uycVar = this.w;
            if (uycVar != null) {
                uycVar.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
                return;
            }
            return;
        }
        if (this.w == null) {
            uyc uycVar2 = new uyc(getContext());
            this.w = uycVar2;
            uycVar2.n = new eha(this, (byte) 4);
            if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                uyc uycVar3 = this.w;
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                uycVar3.getClass();
                this.E = uyc.a(measuredWidth, measuredHeight);
            }
        }
        if (this.G) {
            return;
        }
        this.w.b(true);
    }

    public final void G(Canvas canvas) {
        if (this.M != null && brb.G1 && ga6.e(32)) {
            if (this.L == null) {
                sqa sqaVar = new sqa(1);
                this.L = sqaVar;
                sqaVar.g = -1;
                sqaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        I(canvas, f, rect, paint, z, Color.alpha(brb.v0((E() && rha.o() == 2) ? brb.og : brb.pg, getResourceProvider())));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z, int i) {
        int i2;
        boolean z2;
        float f2;
        RenderNode renderNode;
        float f3;
        boolean z3;
        boolean z4;
        Shader.TileMode tileMode;
        if (!rha.f()) {
            canvas.drawRect(rect, paint);
            return;
        }
        if (!E()) {
            canvas.drawRect(rect, paint);
            return;
        }
        if (!canvas.isHardwareAccelerated()) {
            canvas.drawRect(rect, paint);
            return;
        }
        if (this.g0 == null) {
            this.g0 = new RenderNode[2];
        }
        float renderNodeScale = getRenderNodeScale();
        int i3 = !z ? 1 : 0;
        boolean[] zArr = this.i0;
        if (!z && !zArr[i3] && Math.abs(getBottomOffset() - this.e0) > 0.1f) {
            zArr[i3] = true;
        }
        int L = hm.L(36.0f);
        if (i < 255 && zArr[i3]) {
            boolean[] zArr2 = this.h0;
            if (!zArr2[i3]) {
                RenderNode[] renderNodeArr = this.g0;
                if (renderNodeArr[i3] == null) {
                    vl1.p();
                    f2 = 1.0f;
                    renderNodeArr[i3] = new RenderNode("blurNode" + i3);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(2.0f);
                    RenderNode renderNode2 = this.g0[i3];
                    float blurRadiusInternal = getBlurRadiusInternal();
                    z3 = true;
                    float blurRadiusInternal2 = getBlurRadiusInternal();
                    tileMode = Shader.TileMode.DECAL;
                    renderNode2.setRenderEffect(RenderEffect.createChainEffect(RenderEffect.createBlurEffect(blurRadiusInternal, blurRadiusInternal2, tileMode), RenderEffect.createColorFilterEffect(new ColorMatrixColorFilter(colorMatrix))));
                } else {
                    z3 = true;
                    f2 = 1.0f;
                }
                int measuredWidth = getMeasuredWidth();
                int L2 = hm.L(100.0f) + a.getCurrentActionBarHeight() + hm.m;
                int i4 = 0;
                this.g0[i3].setPosition(0, 0, (int) (measuredWidth / renderNodeScale), (int) (((L << 1) + L2) / renderNodeScale));
                RecordingCanvas beginRecording = this.g0[i3].beginRecording();
                l0 = z3;
                float f4 = f2 / renderNodeScale;
                beginRecording.scale(f4, f4);
                beginRecording.drawPaint(paint);
                beginRecording.translate(0.0f, L);
                if (!z) {
                    float bottomOffset = getBottomOffset();
                    this.e0 = bottomOffset;
                    float f5 = bottomOffset - L2;
                    this.f0 = f5;
                    beginRecording.translate(0.0f, -f5);
                }
                if (N()) {
                    ArrayList arrayList = this.j0;
                    arrayList.clear();
                    ArrayList arrayList2 = this.k0;
                    arrayList.addAll(arrayList2);
                    arrayList2.clear();
                    J(beginRecording, arrayList2);
                    int size = arrayList.size();
                    z4 = false;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ((opa) obj).d(null);
                        i3 = i3;
                    }
                    i2 = i3;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        ((opa) obj2).d(new mma(this, z3 ? (byte) 1 : (byte) 0));
                    }
                } else {
                    J(beginRecording, null);
                    i2 = i3;
                    z4 = false;
                }
                z2 = z3;
                l0 = z4;
                this.g0[i2].endRecording();
                zArr2[i2] = z2;
                zArr[i2] = z4;
                if (!N()) {
                    zArr[i2] = z2;
                    M();
                }
                canvas.save();
                canvas.drawRect(rect, paint);
                canvas.clipRect(rect);
                renderNode = this.g0[i2];
                if (renderNode != null && i < 255) {
                    renderNode.setAlpha(f2 - (i / 255.0f));
                    if (z) {
                        f3 = 0.0f;
                        canvas.translate(0.0f, ((-f) + this.f0) - (this.e0 - (getListTranslationY() + getBottomOffset())));
                    } else {
                        f3 = 0.0f;
                        canvas.translate(0.0f, (-f) - getTranslationY());
                    }
                    canvas.translate(f3, -L);
                    canvas.scale(renderNodeScale, renderNodeScale);
                    canvas.drawRenderNode(this.g0[i2]);
                }
                canvas.restore();
            }
        }
        i2 = i3;
        z2 = true;
        f2 = 1.0f;
        if (!N()) {
        }
        canvas.save();
        canvas.drawRect(rect, paint);
        canvas.clipRect(rect);
        renderNode = this.g0[i2];
        if (renderNode != null) {
            renderNode.setAlpha(f2 - (i / 255.0f));
            if (z) {
            }
            canvas.translate(f3, -L);
            canvas.scale(renderNodeScale, renderNodeScale);
            canvas.drawRenderNode(this.g0[i2]);
        }
        canvas.restore();
    }

    public void K() {
        rha.f();
    }

    public final void M() {
        boolean[] zArr = this.i0;
        int i = 0;
        zArr[0] = true;
        zArr[1] = true;
        while (true) {
            ArrayList arrayList = this.P;
            if (i >= arrayList.size()) {
                return;
            }
            ((View) arrayList.get(i)).invalidate();
            i++;
        }
    }

    public boolean N() {
        return this instanceof nu1;
    }

    public boolean O() {
        return !(this instanceof mg1);
    }

    public boolean P() {
        return !(this instanceof mg1);
    }

    public int Q() {
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int max = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? hm.m : 0)) - hm.o1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void R() {
        if (this.w != null) {
            this.E = uyc.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = Q();
        Point point = hm.q;
        post(new z58((byte) 15, (Object) this, point.x > point.y));
    }

    public final void U(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            fi9 fi9Var = new fi9((byte) 8, getContext(), this);
            this.M = fi9Var;
            addView(fi9Var, 0, dve.c(-1.0f, -1));
        }
        if (drawable instanceof lj7) {
            ((lj7) drawable).p(this.M);
        }
        if (this.N) {
            Drawable drawable2 = this.b;
            if (drawable2 instanceof j92) {
                ((j92) drawable2).g(this.M);
            }
        }
        this.b = drawable;
        if (this.N && (drawable instanceof j92)) {
            ((j92) drawable).f(this.M);
        }
        if (this.N) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof lj7) {
                ((lj7) drawable3).l();
            }
        }
        if (this.N) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof lj7) {
                ((lj7) drawable4).k();
            }
        }
        T(this.b);
        F();
        this.M.invalidate();
    }

    public void V() {
        if (E()) {
            M();
        }
    }

    public boolean W() {
        return !(this instanceof m7a);
    }

    public void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.pg));
        hashSet.add(Integer.valueOf(brb.og));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean[] zArr = this.h0;
        zArr[0] = false;
        zArr[1] = false;
        super.dispatchDraw(canvas);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        return getMeasuredHeight() - (this.b instanceof j92 ? this.F : 0);
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof lj7) {
            return this.F;
        }
        if (drawable instanceof j92) {
            return this.F;
        }
        return 0;
    }

    public float getBlurRadiusInternal() {
        return getBlurRadius();
    }

    public float getBottomOffset() {
        return getMeasuredHeight();
    }

    public int getBottomPadding() {
        return 0;
    }

    public float getBottomTranslation() {
        return 0.0f;
    }

    public int getHeightWithKeyboard() {
        return getMeasuredHeight() + this.f;
    }

    public int getKeyboardHeight() {
        return this.f;
    }

    public float getListTranslationY() {
        return 0.0f;
    }

    public Drawable getNewDrawable() {
        return brb.s0();
    }

    public boolean getNewDrawableMotion() {
        return brb.h0;
    }

    public wqb getResourceProvider() {
        return null;
    }

    public int getScrollOffset() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.N = true;
        Drawable drawable = this.b;
        if (drawable instanceof j92) {
            ((j92) drawable).f(this.M);
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof lj7) {
            ((lj7) drawable2).k();
        }
        Drawable drawable3 = this.d;
        if (drawable3 instanceof j92) {
            ((j92) drawable3).f(this.M);
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof lj7) {
            ((lj7) drawable4).k();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.N = false;
        this.S.setShader(null);
        this.T.setShader(null);
        this.U.setShader(null);
        this.V.setShader(null);
        while (true) {
            ArrayList arrayList = this.O;
            if (i >= arrayList.size()) {
                arrayList.clear();
                Drawable drawable = this.b;
                if (drawable instanceof j92) {
                    ((j92) drawable).g(this.M);
                }
                Drawable drawable2 = this.d;
                if (drawable2 instanceof j92) {
                    ((j92) drawable2).g(this.M);
                }
                Drawable drawable3 = this.b;
                if (drawable3 instanceof lj7) {
                    ((lj7) drawable3).l();
                }
                Drawable drawable4 = this.d;
                if (drawable4 instanceof lj7) {
                    ((lj7) drawable4).l();
                    return;
                }
                return;
            }
            if (arrayList.get(i) != null) {
                ((npa) arrayList.get(i)).getClass();
                throw null;
            }
            i++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        R();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.F) {
            this.F = i;
            fi9 fi9Var = this.M;
            if (fi9Var != null) {
                fi9Var.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            fi9 fi9Var = this.M;
            if (fi9Var != null) {
                fi9Var.invalidate();
            }
        }
    }

    public void setDelegate(qpa qpaVar) {
        this.n = qpaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            fi9 fi9Var = this.M;
            if (fi9Var != null) {
                fi9Var.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            fi9 fi9Var = this.M;
            if (fi9Var != null) {
                fi9Var.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == getBackgroundImage() || super.verifyDrawable(drawable);
    }

    public void S() {
    }

    public void updateColors() {
    }

    public void T(Drawable drawable) {
    }

    public void J(Canvas canvas, ArrayList arrayList) {
    }
}
