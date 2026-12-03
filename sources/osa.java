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
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class osa extends FrameLayout implements otb {
    public static boolean p0;
    public float E;
    public int F;
    public boolean G;
    public final qo5 H;
    public hb I;
    public int J;
    public boolean K;
    public ota L;
    public isa M;
    public ksa N;
    public isa O;
    public boolean P;
    public final ArrayList Q;
    public final ArrayList R;
    public final Matrix S;
    public final Matrix T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final Rect a;
    public final Paint a0;
    public Drawable b;
    public Paint b0;
    public boolean c;
    public Paint c0;
    public Drawable d;
    public int d0;
    public boolean e;
    public int e0;
    public int f;
    public float f0;
    public final ll7 g0;
    public int h;
    public final hsa h0;
    public float i0;
    public float j0;
    public RenderNode[] k0;
    public final boolean[] l0;
    public final boolean[] m0;
    public nsa n;
    public final ArrayList n0;
    public final ArrayList o0;
    public final ArrayList r;
    public boolean s;
    public d2d w;
    public float x;
    public float y;

    public osa(Context context, qo5 qo5Var) {
        super(context);
        this.a = new Rect();
        this.r = new ArrayList();
        this.s = true;
        this.E = 1.0f;
        this.G = true;
        this.Q = new ArrayList(10);
        this.R = new ArrayList();
        this.S = new Matrix();
        this.T = new Matrix();
        this.U = new Paint();
        this.V = new Paint();
        this.W = new Paint();
        this.a0 = new Paint();
        this.f0 = 1.0f;
        this.g0 = new ll7();
        this.h0 = new hsa(this, (byte) 0);
        new opa((Object) this, (byte) 2);
        this.l0 = new boolean[2];
        this.m0 = new boolean[2];
        this.n0 = new ArrayList();
        this.o0 = new ArrayList();
        setWillNotDraw(false);
        this.H = qo5Var;
        this.I = null;
    }

    public static boolean E() {
        return Build.VERSION.SDK_INT >= 31 && lka.W;
    }

    public static void V(View view, int i, int i2) {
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

    public static float getBlurRadius() {
        int o = lka.o();
        if (o != 1) {
            return o != 2 ? 3.0f : 60.0f;
        }
        return 4.0f;
    }

    public static float getRenderNodeScale() {
        int M;
        int o = lka.o();
        if (o == 1) {
            M = ol.M(12.0f);
        } else {
            if (o == 2) {
                return ol.p;
            }
            M = ol.M(15.0f);
        }
        return M;
    }

    public final void F() {
        if (this.M != null) {
            Drawable drawable = this.b;
            int i = ((drawable instanceof ml7) && ((ml7) drawable).k() && this.w == null && this.d == null && this.L == null) ? 2 : 0;
            if (this.M.getLayerType() != i) {
                this.M.setLayerType(i, null);
            }
        }
    }

    public final void G() {
        if (this.e || this.c) {
            byte b = 1;
            if (this.w == null) {
                d2d d2dVar = new d2d(getContext());
                this.w = d2dVar;
                d2dVar.n = new woa(this, b);
                if (getMeasuredWidth() != 0 && getMeasuredHeight() != 0) {
                    d2d d2dVar2 = this.w;
                    int measuredWidth = getMeasuredWidth();
                    int measuredHeight = getMeasuredHeight();
                    d2dVar2.getClass();
                    this.E = d2d.a(measuredWidth, measuredHeight);
                }
            }
            if (!this.G) {
                this.w.b(true);
            }
        } else {
            d2d d2dVar3 = this.w;
            if (d2dVar3 != null) {
                d2dVar3.b(false);
                this.w = null;
                this.E = 1.0f;
                this.x = 0.0f;
                this.y = 0.0f;
            }
        }
        ol.d3(this.h0);
    }

    public final void H(Canvas canvas) {
        if (this.M != null && wtb.G1 && fc6.e(32)) {
            if (this.L == null) {
                ota otaVar = new ota(1);
                this.L = otaVar;
                otaVar.g = -1;
                otaVar.c();
            }
            this.L.b(canvas, this.M);
        }
    }

    public void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
        J(canvas, f, rect, paint, z, Color.alpha(wtb.v0((E() && lka.o() == 2) ? wtb.og : wtb.pg, getResourceProvider())));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(Canvas canvas, float f, Rect rect, Paint paint, boolean z, int i) {
        int i2;
        boolean z2;
        float f2;
        RenderNode renderNode;
        float f3;
        boolean z3;
        boolean z4;
        Shader.TileMode tileMode;
        if (!lka.f()) {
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
        if (this.k0 == null) {
            this.k0 = new RenderNode[2];
        }
        float renderNodeScale = getRenderNodeScale();
        int i3 = !z ? 1 : 0;
        boolean[] zArr = this.m0;
        if (!z && !zArr[i3] && Math.abs(getBottomOffset() - this.i0) > 0.1f) {
            zArr[i3] = true;
        }
        int M = ol.M(36.0f);
        if (i < 255 && zArr[i3]) {
            boolean[] zArr2 = this.l0;
            if (!zArr2[i3]) {
                RenderNode[] renderNodeArr = this.k0;
                if (renderNodeArr[i3] == null) {
                    wl1.p();
                    f2 = 1.0f;
                    renderNodeArr[i3] = new RenderNode("blurNode" + i3);
                    ColorMatrix colorMatrix = new ColorMatrix();
                    colorMatrix.setSaturation(2.0f);
                    RenderNode renderNode2 = this.k0[i3];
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
                int M2 = ol.M(100.0f) + a.getCurrentActionBarHeight() + ol.m;
                int i4 = 0;
                this.k0[i3].setPosition(0, 0, (int) (measuredWidth / renderNodeScale), (int) (((M << 1) + M2) / renderNodeScale));
                RecordingCanvas beginRecording = this.k0[i3].beginRecording();
                p0 = z3;
                float f4 = f2 / renderNodeScale;
                beginRecording.scale(f4, f4);
                beginRecording.drawPaint(paint);
                beginRecording.translate(0.0f, M);
                if (!z) {
                    float bottomOffset = getBottomOffset();
                    this.i0 = bottomOffset;
                    float f5 = bottomOffset - M2;
                    this.j0 = f5;
                    beginRecording.translate(0.0f, -f5);
                }
                if (O()) {
                    ArrayList arrayList = this.n0;
                    arrayList.clear();
                    ArrayList arrayList2 = this.o0;
                    arrayList.addAll(arrayList2);
                    arrayList2.clear();
                    K(beginRecording, arrayList2);
                    int size = arrayList.size();
                    z4 = false;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ((lsa) obj).d(null);
                        i3 = i3;
                    }
                    i2 = i3;
                    int size2 = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        ((lsa) obj2).d(new hsa(this, z3 ? (byte) 1 : (byte) 0));
                    }
                } else {
                    K(beginRecording, null);
                    i2 = i3;
                    z4 = false;
                }
                z2 = z3;
                p0 = z4;
                this.k0[i2].endRecording();
                zArr2[i2] = z2;
                zArr[i2] = z4;
                if (!O()) {
                    zArr[i2] = z2;
                    N();
                }
                canvas.save();
                canvas.drawRect(rect, paint);
                canvas.clipRect(rect);
                renderNode = this.k0[i2];
                if (renderNode != null && i < 255) {
                    renderNode.setAlpha(f2 - (i / 255.0f));
                    if (z) {
                        f3 = 0.0f;
                        canvas.translate(0.0f, ((-f) + this.j0) - (this.i0 - (getListTranslationY() + getBottomOffset())));
                    } else {
                        f3 = 0.0f;
                        canvas.translate(0.0f, (-f) - getTranslationY());
                    }
                    canvas.translate(f3, -M);
                    canvas.scale(renderNodeScale, renderNodeScale);
                    canvas.drawRenderNode(this.k0[i2]);
                }
                canvas.restore();
            }
        }
        i2 = i3;
        z2 = true;
        f2 = 1.0f;
        if (!O()) {
        }
        canvas.save();
        canvas.drawRect(rect, paint);
        canvas.clipRect(rect);
        renderNode = this.k0[i2];
        if (renderNode != null) {
            renderNode.setAlpha(f2 - (i / 255.0f));
            if (z) {
            }
            canvas.translate(f3, -M);
            canvas.scale(renderNodeScale, renderNodeScale);
            canvas.drawRenderNode(this.k0[i2]);
        }
        canvas.restore();
    }

    public void L() {
        lka.f();
    }

    public final void N() {
        boolean[] zArr = this.m0;
        int i = 0;
        zArr[0] = true;
        zArr[1] = true;
        while (true) {
            ArrayList arrayList = this.R;
            if (i >= arrayList.size()) {
                return;
            }
            ((View) arrayList.get(i)).invalidate();
            i++;
        }
    }

    public boolean O() {
        return this instanceof pu1;
    }

    public boolean P() {
        return !(this instanceof ng1);
    }

    public boolean Q() {
        return !(this instanceof ng1);
    }

    public int R() {
        View rootView = getRootView();
        Rect rect = this.a;
        getWindowVisibleDisplayFrame(rect);
        if (rect.bottom == 0 && rect.top == 0) {
            return 0;
        }
        int max = Math.max(0, ((rootView.getHeight() - (rect.top != 0 ? ol.m : 0)) - ol.p1(rootView)) - (rect.bottom - rect.top));
        this.f = max;
        return max;
    }

    public void S() {
        if (this.w != null) {
            this.E = d2d.a(getMeasuredWidth(), getMeasuredHeight());
        }
        if (this.n == null && this.r.isEmpty()) {
            return;
        }
        this.f = R();
        Point point = ol.q;
        post(new q88((byte) 15, (Object) this, point.x > point.y));
    }

    public final void W(Drawable drawable) {
        if (this.b == drawable) {
            return;
        }
        if (this.M == null) {
            isa isaVar = new isa(this, getContext(), (byte) 0);
            this.M = isaVar;
            addView(isaVar, 0, sye.c(-1.0f, -1));
            ksa ksaVar = new ksa(this, getContext());
            this.N = ksaVar;
            addView(ksaVar, 1, new FrameLayout.LayoutParams(0, 0, 51));
            this.O = this.N.a;
            F();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof ml7) {
            ((ml7) drawable2).r(null);
            ((ml7) this.b).q(null);
        }
        if (drawable instanceof ml7) {
            ml7 ml7Var = (ml7) drawable;
            ml7Var.s(this.M);
            ml7Var.r(this.h0);
            ml7Var.q(this.O);
        }
        if (this.P) {
            Drawable drawable3 = this.b;
            if (drawable3 instanceof u92) {
                ((u92) drawable3).g(this.M);
            }
        }
        this.b = drawable;
        if (this.P && (drawable instanceof u92)) {
            ((u92) drawable).f(this.M);
        }
        if (this.P) {
            Drawable drawable4 = this.b;
            if (drawable4 instanceof ml7) {
                ((ml7) drawable4).m();
            }
        }
        if (this.P) {
            Drawable drawable5 = this.b;
            if (drawable5 instanceof ml7) {
                ((ml7) drawable5).l();
            }
        }
        U(this.b);
        G();
        this.M.invalidate();
        F();
    }

    public void X() {
        if (E()) {
            N();
        }
    }

    public boolean Y() {
        return !(this instanceof eaa);
    }

    public void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.pg));
        hashSet.add(Integer.valueOf(wtb.og));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean[] zArr = this.l0;
        zArr[0] = false;
        zArr[1] = false;
        super.dispatchDraw(canvas);
    }

    public Drawable getBackgroundImage() {
        return this.b;
    }

    public int getBackgroundSizeY() {
        return getMeasuredHeight() - (this.b instanceof u92 ? this.F : 0);
    }

    public int getBackgroundTranslationY() {
        Drawable drawable = this.b;
        if (drawable instanceof ml7) {
            return this.F;
        }
        if (drawable instanceof u92) {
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
        return wtb.s0();
    }

    public boolean getNewDrawableMotion() {
        return wtb.h0;
    }

    public rtb getResourceProvider() {
        return null;
    }

    public int getScrollOffset() {
        return 0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.P = true;
        Drawable drawable = this.b;
        if (drawable instanceof ml7) {
            ((ml7) drawable).r(this.h0);
            F();
        }
        Drawable drawable2 = this.b;
        if (drawable2 instanceof u92) {
            ((u92) drawable2).f(this.M);
        }
        Drawable drawable3 = this.b;
        if (drawable3 instanceof ml7) {
            ((ml7) drawable3).l();
        }
        Drawable drawable4 = this.d;
        if (drawable4 instanceof u92) {
            ((u92) drawable4).f(this.M);
        }
        Drawable drawable5 = this.d;
        if (drawable5 instanceof ml7) {
            ((ml7) drawable5).l();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.P = false;
        Drawable drawable = this.b;
        if (drawable instanceof ml7) {
            ((ml7) drawable).r(null);
        }
        this.U.setShader(null);
        this.V.setShader(null);
        this.W.setShader(null);
        this.a0.setShader(null);
        while (true) {
            ArrayList arrayList = this.Q;
            if (i >= arrayList.size()) {
                arrayList.clear();
                Drawable drawable2 = this.b;
                if (drawable2 instanceof u92) {
                    ((u92) drawable2).g(this.M);
                }
                Drawable drawable3 = this.d;
                if (drawable3 instanceof u92) {
                    ((u92) drawable3).g(this.M);
                }
                Drawable drawable4 = this.b;
                if (drawable4 instanceof ml7) {
                    ((ml7) drawable4).m();
                }
                Drawable drawable5 = this.d;
                if (drawable5 instanceof ml7) {
                    ((ml7) drawable5).m();
                    return;
                }
                return;
            }
            if (arrayList.get(i) != null) {
                ((jsa) arrayList.get(i)).getClass();
                throw null;
            }
            i++;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        S();
    }

    public void setBackgroundTranslation(int i) {
        if (i != this.F) {
            this.F = i;
            isa isaVar = this.M;
            if (isaVar != null) {
                isaVar.invalidate();
            }
        }
    }

    public void setBottomClip(int i) {
        if (i != this.h) {
            this.h = i;
            isa isaVar = this.M;
            if (isaVar != null) {
                isaVar.invalidate();
            }
        }
    }

    public void setDelegate(nsa nsaVar) {
        this.n = nsaVar;
    }

    public void setEmojiKeyboardHeight(int i) {
        if (this.J != i) {
            this.J = i;
            isa isaVar = this.M;
            if (isaVar != null) {
                isaVar.invalidate();
            }
        }
    }

    public void setOccupyStatusBar(boolean z) {
        this.s = z;
    }

    public void setSkipBackgroundDrawing(boolean z) {
        if (this.K != z) {
            this.K = z;
            isa isaVar = this.M;
            if (isaVar != null) {
                isaVar.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == getBackgroundImage() || super.verifyDrawable(drawable);
    }

    public void T() {
    }

    public void U(Drawable drawable) {
    }

    public void updateColors() {
    }

    public void K(Canvas canvas, ArrayList arrayList) {
    }
}
