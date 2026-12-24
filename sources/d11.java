// default package

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d11 extends View {
    public float H;
    public float I;
    public long J;
    public boolean K;
    public boolean L;
    public VelocityTracker M;
    public float N;
    public boolean O;
    public float P;
    public Bitmap Q;
    public BitmapShader R;
    public Paint S;
    public Matrix T;
    public final RectF U;
    public final ArrayList V;
    public View W;
    public v01 a;
    public ValueAnimator a0;
    public a11 b;
    public boolean b0;
    public s01 c;
    public float c0;
    public ValueAnimator d;
    public ValueAnimator d0;
    public float e;
    public final int[] e0;
    public final io f;
    public final int[] f0;
    public final RectF g0;
    public final OverScroller h;
    public final RectF h0;
    public final RectF i0;
    private final Path j0;
    public z4c k0;
    public boolean l0;
    public l4a m0;
    public final int n;
    public b73 n0;
    public final int r;
    public int s;
    public final z01 w;
    public c11 x;
    public boolean y;

    public d11(LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = new io(this, 0L, 350L, m93.h);
        this.U = new RectF();
        this.V = new ArrayList();
        this.e0 = new int[2];
        this.f0 = new int[2];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Path();
        setWillNotDraw(false);
        this.h = new OverScroller(launchActivity);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(launchActivity);
        this.n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.r = viewConfiguration.getScaledMinimumFlingVelocity();
        z01 z01Var = new z01(this, this);
        this.w = z01Var;
        m4d.l(this, z01Var);
        setImportantForAccessibility(2);
        e4d.i(this, new wg0(this, (byte) 18));
    }

    public static void g(ViewGroup viewGroup, float f, final x0 x0Var) {
        if (viewGroup.getWidth() <= 0 || viewGroup.getHeight() <= 0) {
            x0Var.a(null);
            return;
        }
        final SurfaceTexture d = bm.d();
        d.setDefaultBufferSize(viewGroup.getWidth(), viewGroup.getHeight());
        final Surface surface = new Surface(d);
        final Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
        lockHardwareCanvas.translate(0.0f, f);
        viewGroup.draw(lockHardwareCanvas);
        surface.unlockCanvasAndPost(lockHardwareCanvas);
        PixelCopy.request(surface, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: y01
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                x0 x0Var2 = x0.this;
                Bitmap bitmap = createBitmap;
                Surface surface2 = surface;
                SurfaceTexture surfaceTexture = d;
                if (i == 0) {
                    x0Var2.a(bitmap);
                } else {
                    bitmap.recycle();
                    x0Var2.a(null);
                }
                surface2.release();
                surfaceTexture.release();
            }
        }, new Handler());
    }

    private float getScrollStep() {
        return cn.M(200.0f);
    }

    private void setModalAccessibility(boolean z) {
        setImportantForAccessibility(z ? 1 : 2);
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != this) {
                    childAt.setImportantForAccessibility(z ? 4 : 0);
                }
            }
        }
        z01 z01Var = this.w;
        if (z01Var != null) {
            z01Var.i();
        }
        if (z) {
            sendAccessibilityEvent(32);
        }
    }

    public final void a(boolean z) {
        if (this.b0 == z) {
            return;
        }
        ValueAnimator valueAnimator = this.d0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.b0 = z;
        v01 v01Var = this.a;
        if (v01Var != null) {
            v01Var.b = false;
            v01Var.invalidate();
        }
        setModalAccessibility(z);
        invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c0, z ? 1.0f : 0.0f);
        this.d0 = ofFloat;
        ofFloat.addUpdateListener(new w01(this, (byte) 0));
        this.d0.addListener(new q01(this, (byte) 1));
        this.d0.setInterpolator(m93.h);
        this.d0.setDuration(320L);
        this.d0.start();
    }

    public final void b(a11 a11Var) {
        ValueAnimator valueAnimator;
        if (this.a == null) {
            return;
        }
        if (this.b != null && (valueAnimator = this.d) != null) {
            valueAnimator.end();
            this.d = null;
        }
        this.b = a11Var;
        a11Var.b(false);
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        u01 c = a11Var.c();
        v01 v01Var = this.a;
        ArrayList<u01> tabs = v01Var.getTabs();
        ArrayList<s01> tabDrawables = v01Var.getTabDrawables();
        s01 s01Var = new s01(v01Var, c);
        s01Var.e.f(true, -1.0f);
        s01Var.f.f(true, 0.0f);
        tabDrawables.add(s01Var);
        tabs.add(0, c);
        for (int i = 0; i < tabDrawables.size(); i++) {
            s01 s01Var2 = tabDrawables.get(i);
            int indexOf = tabs.indexOf(s01Var2.a);
            s01Var2.d = indexOf;
            if (indexOf >= 0) {
                s01Var2.c = indexOf;
            }
        }
        v01Var.n();
        v01Var.o(true);
        v01Var.invalidate();
        t01 t01Var = v01Var.e;
        if (t01Var != null) {
            t01Var.i();
        }
        this.c = s01Var;
        post(new qu0(a11Var, (byte) 10));
        invalidate();
        this.e = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new w01(this, (byte) 2));
        this.d.addListener(new k8(this, c, a11Var, (byte) 2));
        cn.n(this.d, 220.0d, 30.0d);
        this.d.setDuration((long) (r11.getDuration() * 1.1f));
        this.d.start();
    }

    public final float c(boolean z) {
        return (e(z) - Math.min(3.0f, e(z))) - (Utilities.i(4.0f - e(z), 0.5f, 0.0f) * (Math.min(3.0f, e(z)) / 3.0f));
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.h.computeScrollOffset()) {
            setScrollOffset(r0.getCurrY() / getScrollStep());
            postInvalidateOnAnimation();
        }
    }

    public final float d(boolean z) {
        return Utilities.i(e(z), 1.0f, 0.0f) * ((-getScrollWindow()) / 3.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        RectF rectF;
        ArrayList arrayList;
        float f;
        l4a h0;
        int i;
        float f2;
        int i2;
        int i3;
        ArrayList arrayList2;
        float f3;
        float f4;
        float f5;
        Canvas canvas2 = canvas;
        super.dispatchDraw(canvas);
        a11 a11Var = this.b;
        float f6 = 1.0f;
        float f7 = 0.0f;
        int i4 = 1;
        int[] iArr = this.e0;
        int[] iArr2 = this.f0;
        int i5 = 0;
        RectF rectF2 = this.g0;
        if (a11Var != null) {
            getLocationOnScreen(iArr2);
            this.a.getLocationOnScreen(iArr);
            this.a.d(rectF2, 0.0f);
            rectF2.offset(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            canvas2.save();
            canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - this.s);
            b11 d = this.b.d();
            float f8 = this.e;
            RectF rectF3 = this.i0;
            float y = d.y(canvas2, rectF2, f8, rectF3, f8);
            if (this.c != null) {
                this.j0.rewind();
                this.j0.addRoundRect(rectF3, y, y, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.j0);
                float d2 = dg9.d(1.0f, this.e, cn.M(50.0f), rectF3.top);
                rectF2.set(rectF3.left, d2, rectF3.right, cn.M(50.0f) + d2);
                this.a.setupTab(this.c);
                this.c.a(y, this.e, 1.0f, canvas, rectF2);
                canvas2 = canvas;
                rectF = rectF2;
                canvas2.restore();
            } else {
                canvas2 = canvas2;
                rectF = rectF2;
            }
            canvas2.restore();
        } else {
            rectF = rectF2;
        }
        if (this.c0 <= 0.0f) {
            return;
        }
        canvas2.save();
        View view = this.W;
        RectF rectF4 = this.U;
        if (view != null) {
            view.getLocationOnScreen(iArr);
            getLocationOnScreen(iArr2);
            rectF4.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.W.getWidth() + r2, this.W.getHeight() + (iArr[1] - iArr2[1]));
        } else {
            iArr[1] = 0;
            iArr[0] = 0;
            rectF4.set(0.0f, 0.0f, 0.0f, 0.0f);
        }
        canvas2.clipRect(rectF4);
        canvas2.translate(rectF4.left, rectF4.top);
        float width = rectF4.width();
        float height = rectF4.height();
        float f9 = 255.0f;
        if (this.Q != null) {
            this.T.reset();
            float width2 = rectF4.width() / this.Q.getWidth();
            this.T.postScale(width2, width2);
            this.R.setLocalMatrix(this.T);
            this.S.setAlpha((int) (this.c0 * 255.0f));
            canvas2.drawRect(0.0f, 0.0f, width, height, this.S);
        }
        Canvas canvas3 = canvas;
        canvas3.saveLayerAlpha(0.0f, 0.0f, width, height, j38.d4, 31);
        float M = cn.M(55.0f) + cn.M(40.0f) + cn.m;
        float M2 = cn.M(68.0f);
        int min = (int) Math.min(cn.M(340.0f), 0.95f * width);
        int height2 = (int) (cn.S1() ? rectF4.height() * 0.5f : 0.75f * height);
        float f10 = width / 2.0f;
        float f11 = 0.0f;
        int i6 = 0;
        while (true) {
            arrayList = this.V;
            f = f9;
            if (i6 >= arrayList.size()) {
                break;
            }
            f11 += ((c11) arrayList.get(i6)).d.d >= 0 ? 1.0f : 0.0f;
            i6++;
            f9 = f;
        }
        float f12 = this.f.f(false, f11);
        float V1 = cn.V1(0.0f, 1.0f - Utilities.i(getScrollWindow() <= 0.0f ? 0.0f : ((getScrollMin() - getScrollOffset()) / (getScrollWindow() * 0.15f)) * 0.2f, 1.0f, 0.0f), this.c0);
        int i7 = 0;
        while (true) {
            int i8 = i5;
            if (i7 >= arrayList.size() + 1) {
                break;
            }
            if (i7 == arrayList.size()) {
                f2 = M2;
                i3 = min;
                f3 = V1;
                i2 = i7;
                arrayList2 = arrayList;
                f5 = f6;
                i = i4;
                f4 = M;
            } else {
                c11 c11Var = (c11) arrayList.get(i7);
                i = i4;
                if (i7 < arrayList.size()) {
                    s01 s01Var = c11Var.d;
                }
                s01 s01Var2 = c11Var.d;
                float f13 = f6;
                float[] fArr = c11Var.h;
                float f14 = f7;
                float[] fArr2 = c11Var.g;
                float f15 = M;
                Matrix matrix = c11Var.f;
                float c = (f12 - f13) - s01Var2.c();
                f2 = M2;
                i2 = i7;
                float max = (c - Math.max(getScrollMin(), getScrollOffset())) / getScrollWindow();
                float min2 = (Math.min(5.0f, c) * cn.M(6.0f)) + f15;
                float f16 = height2;
                float f17 = ((((height - f2) - (0.26f * f16)) - min2) * max) + min2;
                float f18 = min / 2.0f;
                i3 = min;
                arrayList2 = arrayList;
                RectF rectF5 = this.h0;
                rectF5.set(f10 - f18, f17, f10 + f18, f17 + f16);
                boolean z = ((rectF5.top > height || rectF5.bottom < f14 || V1 < 0.1f) && c < f12 - 3.0f) ? i : i8;
                this.a.d(rectF, Utilities.i(s01Var2.c(), f13, f14));
                rectF.offset(this.a.getX(), this.a.getY());
                cn.e2(V1, rectF, rectF5, rectF5);
                v01 v01Var = this.a;
                if (v01Var != null) {
                    v01Var.setupTab(s01Var2);
                }
                if (rectF5.top > height || rectF5.bottom < 0.0f) {
                    f3 = V1;
                    f4 = f15;
                    f5 = 1.0f;
                } else {
                    canvas3.save();
                    c11Var.a.set(rectF5);
                    matrix.reset();
                    fArr2[i8] = rectF5.left;
                    float f19 = rectF5.top;
                    fArr2[i] = f19;
                    float f20 = rectF5.right;
                    fArr2[2] = f20;
                    fArr2[3] = f19;
                    fArr2[4] = f20;
                    fArr2[5] = (rectF5.height() * 1.0f) + f19;
                    fArr2[6] = rectF5.left;
                    fArr2[7] = (rectF5.height() * 1.0f) + rectF5.top;
                    fArr[i8] = rectF5.left;
                    fArr[i] = rectF5.top - cn.M(0.0f);
                    fArr[2] = rectF5.right;
                    fArr[3] = rectF5.top - cn.M(0.0f);
                    float f21 = V1 * 1.0f;
                    fArr[4] = (cn.V1(1.0f, 0.83f, f21) * (rectF5.width() / 2.0f)) + rectF5.centerX();
                    fArr[5] = (cn.V1(1.0f, 0.6f, f21) * ((rectF5.height() * 1.0f) + cn.M(0.0f))) + (rectF5.top - cn.M(0.0f));
                    fArr[6] = rectF5.centerX() - (cn.V1(1.0f, 0.83f, f21) * (rectF5.width() / 2.0f));
                    fArr[7] = (cn.V1(1.0f, 0.6f, f21) * ((rectF5.height() * 1.0f) + cn.M(0.0f))) + (rectF5.top - cn.M(0.0f));
                    matrix.setPolyToPoly(fArr2, 0, fArr, 0, 4);
                    canvas3.concat(matrix);
                    float V12 = cn.V1(s01Var2.b(), 1.0f, this.c0);
                    float V13 = cn.V1(Utilities.l((c - f12) + 2.0f), 1.0f, Utilities.l((V1 - 0.1f) / 0.8f));
                    f5 = 1.0f;
                    f3 = V1;
                    f4 = f15;
                    Canvas canvas4 = canvas3;
                    c11Var.b(canvas4, rectF5, z, V12, f21, V13);
                    canvas3 = canvas4;
                    canvas3.restore();
                }
            }
            i7 = i2 + 1;
            M = f4;
            V1 = f3;
            i4 = i;
            i5 = i8;
            f6 = f5;
            M2 = f2;
            min = i3;
            arrayList = arrayList2;
            f7 = 0.0f;
        }
        float f22 = M;
        int i9 = i4;
        canvas3.save();
        if (this.n0 == null) {
            this.n0 = new b73((byte) 13);
        }
        RectF rectF6 = cn.P;
        rectF6.set(0.0f, 0.0f, width, f22);
        this.n0.l(canvas3, rectF6, i9, this.c0);
        canvas3.restore();
        canvas3.restore();
        if (this.k0 == null) {
            this.k0 = new z4c(xo6.M0(2131753054, null), 14.0f, cn.o());
        }
        if (this.m0 == null || this.l0 != l8c.I.o()) {
            boolean o = l8c.I.o();
            this.l0 = o;
            if (o) {
                h0 = l8c.h0(64, 64, 64, 64, 553648127, 872415231, 872415231);
                this.m0 = h0;
            } else {
                h0 = l8c.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688);
                this.m0 = h0;
            }
            h0.setCallback(this);
        }
        float M3 = this.k0.c + cn.M(24.0f);
        float f23 = (width - M3) / 2.0f;
        this.m0.setBounds((int) f23, (int) ((f22 - (cn.M(95.0f) / 2.0f)) - cn.M(14.0f)), (int) ((M3 + width) / 2.0f), (int) ((f22 - (cn.M(95.0f) / 2.0f)) + cn.M(14.0f)));
        this.m0.setAlpha((int) (this.c0 * f));
        this.m0.draw(canvas3);
        this.k0.c(f23 + cn.M(12.0f), f22 - (cn.M(95.0f) / 2.0f), this.c0, -1, canvas3);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        z01 z01Var;
        if (this.c0 <= 0.0f || (z01Var = this.w) == null || !z01Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0467  */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.VelocityTracker, c11] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ?? r8;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        boolean z2;
        c11 c11Var;
        final byte b = 0;
        if ((cn.S1() && motionEvent.getAction() == 0 && !this.U.contains(motionEvent.getX(), motionEvent.getY())) || this.c0 <= 0.0f) {
            return false;
        }
        VelocityTracker velocityTracker3 = this.M;
        if (velocityTracker3 == null) {
            velocityTracker3 = VelocityTracker.obtain();
            this.M = velocityTracker3;
        }
        velocityTracker3.addMovement(motionEvent);
        int action = motionEvent.getAction();
        OverScroller overScroller = this.h;
        if (action == 0) {
            this.J = System.currentTimeMillis();
            this.I = motionEvent.getX();
            this.H = motionEvent.getY();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.c0 >= 1.0f) {
                ArrayList arrayList = this.V;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c11Var = (c11) arrayList.get(size);
                    if (Math.abs(c11Var.i) < 0.4f && c11Var.a.contains(x, y)) {
                        break;
                    }
                }
            }
            c11Var = null;
            this.x = c11Var;
            l4a l4aVar = this.m0;
            boolean z3 = l4aVar != null && l4aVar.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
            this.O = z3;
            if (z3) {
                this.x = null;
            }
            l4a l4aVar2 = this.m0;
            if (l4aVar2 != null) {
                l4aVar2.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.m0.setState(this.O ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
            }
            this.K = false;
            this.L = false;
            this.y = false;
            c11 c11Var2 = this.x;
            if (c11Var2 != null) {
                ValueAnimator valueAnimator = c11Var2.j;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                boolean contains = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - cn.M(24.0f)));
                this.y = contains;
                if (contains) {
                    l4a l4aVar3 = this.x.d.l;
                    float x2 = motionEvent.getX();
                    RectF rectF = this.g0;
                    l4aVar3.setHotspot((int) (x2 - rectF.left), (int) (motionEvent.getY() - rectF.centerY()));
                }
                this.x.k.c(!this.y);
                this.x.d.l.setState(this.y ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
            }
            this.N = motionEvent.getY();
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
            }
            ValueAnimator valueAnimator2 = this.a0;
            if (valueAnimator2 == null) {
                return true;
            }
            valueAnimator2.cancel();
            this.a0 = null;
            return true;
        }
        if (motionEvent.getAction() == 2) {
            c11 c11Var3 = this.x;
            if (c11Var3 != null) {
                if (c11Var3.k.i) {
                    if (!this.L && !this.K && phf.a(this.I, motionEvent.getY(), motionEvent.getX(), motionEvent.getY()) > cn.e) {
                        this.L = true;
                    }
                    if (!this.K && !this.L && phf.a(motionEvent.getX(), this.H, motionEvent.getX(), motionEvent.getY()) > cn.e) {
                        if (!overScroller.isFinished()) {
                            overScroller.abortAnimation();
                        }
                        ValueAnimator valueAnimator3 = this.a0;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                            this.a0 = null;
                        }
                        this.K = true;
                    }
                    if (this.a != null && (this.K || this.L)) {
                        this.x.k.c(false);
                        ValueAnimator valueAnimator4 = this.x.j;
                        if (valueAnimator4 != null) {
                            valueAnimator4.cancel();
                        }
                    }
                } else {
                    if (!this.y && !this.L && !this.K && phf.a(this.I, motionEvent.getY(), motionEvent.getX(), motionEvent.getY()) > cn.e) {
                        this.L = true;
                    }
                    if (!this.y && !this.K && !this.L && phf.a(motionEvent.getX(), this.H, motionEvent.getX(), motionEvent.getY()) > cn.e) {
                        if (!overScroller.isFinished()) {
                            overScroller.abortAnimation();
                        }
                        ValueAnimator valueAnimator5 = this.a0;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                            this.a0 = null;
                        }
                        this.K = true;
                    }
                    if (this.y) {
                        boolean contains2 = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - cn.M(24.0f)));
                        this.y = contains2;
                        if (!contains2) {
                            this.x.d.l.setState(new int[0]);
                        }
                    }
                }
                c11 c11Var4 = this.x;
                if (!c11Var4.k.i) {
                    if (this.L) {
                        c11Var4.i = (motionEvent.getX() - this.I) / cn.M(300.0f);
                    } else if (this.K) {
                        float y2 = motionEvent.getY() - this.N;
                        if (this.P < getScrollMin()) {
                            y2 *= 1.0f - (Utilities.i((getScrollMin() - this.P) / getScrollStep(), 1.0f, 0.0f) * 0.5f);
                        }
                        setScrollOffset(Utilities.i(((getScrollOffset() * getScrollStep()) - y2) / getScrollStep(), getScrollMax(), getScrollMin() - (getScrollStep() * 1.4f)));
                        invalidate();
                    }
                }
                invalidate();
            }
            l4a l4aVar4 = this.m0;
            if (l4aVar4 != null && this.O) {
                boolean z4 = this.x == null && l4aVar4.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
                this.O = z4;
                if (!z4) {
                    this.m0.setState(new int[0]);
                }
            }
            this.N = motionEvent.getY();
            return true;
        }
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3) {
                return true;
            }
            c11 c11Var5 = this.x;
            if (c11Var5 != null) {
                c11Var5.a(0.0f);
                this.x.k.c(false);
                this.x.d.l.setState(new int[0]);
            }
            this.x = null;
            this.y = false;
            VelocityTracker velocityTracker4 = this.M;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.M = null;
            }
            this.O = false;
            l4a l4aVar5 = this.m0;
            if (l4aVar5 == null) {
                return true;
            }
            l4aVar5.setState(new int[0]);
            return true;
        }
        c11 c11Var6 = this.x;
        if (c11Var6 != null) {
            if (this.a == null || Math.abs(c11Var6.i) <= 0.4f) {
                this.x.a(0.0f);
                if (this.a != null && this.x.k.i) {
                    a(false);
                    c11 c11Var7 = this.x;
                    c11Var7.getClass();
                    this.a.e(c11Var7.c);
                } else if (this.K) {
                    if (this.P < getScrollMin() - (getScrollWindow() * 0.15f)) {
                        a(false);
                    } else if (this.P < getScrollMin()) {
                        h(getScrollMin());
                    } else {
                        this.M.computeCurrentVelocity(1000, this.n);
                        float yVelocity = this.M.getYVelocity();
                        if (Math.abs(yVelocity) > this.r) {
                            velocityTracker = null;
                            z = true;
                            overScroller.fling(0, (int) (getScrollOffset() * getScrollStep()), 0, (int) (-yVelocity), 0, 0, (int) (getScrollMin() * getScrollStep()), (int) (getScrollMax() * getScrollStep()), 0, (int) (getScrollStep() * 0.1f));
                        } else {
                            velocityTracker = null;
                            z = true;
                            overScroller.startScroll(0, (int) (getScrollOffset() * getScrollStep()), 0, 0, 0);
                        }
                        this.M.recycle();
                        this.M = velocityTracker;
                        postInvalidateOnAnimation();
                        velocityTracker2 = velocityTracker;
                        this.x.k.c(false);
                        z2 = this.y;
                        if (z2) {
                            z2 = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - cn.M(24.0f)));
                            this.y = z2;
                        }
                        if (z2) {
                            final c11 c11Var8 = this.x;
                            v01 v01Var = this.a;
                            u01 u01Var = c11Var8.c;
                            final byte b2 = z ? (byte) 1 : (byte) 0;
                            v01Var.g(u01Var, new kyc(this) { // from class: x01
                                public final /* synthetic */ d11 b;

                                {
                                    this.b = this;
                                }

                                @Override // kyc
                                public final void a(Object obj) {
                                    byte b3 = b2;
                                    c11 c11Var9 = c11Var8;
                                    d11 d11Var = this.b;
                                    Boolean bool = (Boolean) obj;
                                    switch (b3) {
                                        case 0:
                                            if (!bool.booleanValue()) {
                                                c11Var9.a(0.0f);
                                                break;
                                            } else {
                                                c11Var9.a(c11Var9.i < 0.0f ? -1.0f : 1.0f);
                                                d11Var.h(Utilities.i(d11Var.P, d11Var.c(false), d11Var.d(false)));
                                                if (d11Var.a.getTabs().isEmpty()) {
                                                    d11Var.a(false);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!bool.booleanValue()) {
                                                c11Var9.a(0.0f);
                                                break;
                                            } else {
                                                c11Var9.a(1.0f);
                                                d11Var.h(Utilities.i(d11Var.P, d11Var.c(false), d11Var.d(false)));
                                                if (d11Var.a.getTabs().isEmpty()) {
                                                    d11Var.a(false);
                                                    break;
                                                }
                                            }
                                            break;
                                    }
                                }
                            });
                        }
                        this.x.d.l.setState(new int[0]);
                        r8 = velocityTracker2;
                    }
                    velocityTracker = null;
                    z = true;
                    this.M.recycle();
                    this.M = velocityTracker;
                    postInvalidateOnAnimation();
                    velocityTracker2 = velocityTracker;
                    this.x.k.c(false);
                    z2 = this.y;
                    if (z2) {
                    }
                    if (z2) {
                    }
                    this.x.d.l.setState(new int[0]);
                    r8 = velocityTracker2;
                }
            } else {
                final c11 c11Var9 = this.x;
                this.a.g(c11Var9.c, new kyc(this) { // from class: x01
                    public final /* synthetic */ d11 b;

                    {
                        this.b = this;
                    }

                    @Override // kyc
                    public final void a(Object obj) {
                        byte b3 = b;
                        c11 c11Var92 = c11Var9;
                        d11 d11Var = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b3) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    c11Var92.a(0.0f);
                                    break;
                                } else {
                                    c11Var92.a(c11Var92.i < 0.0f ? -1.0f : 1.0f);
                                    d11Var.h(Utilities.i(d11Var.P, d11Var.c(false), d11Var.d(false)));
                                    if (d11Var.a.getTabs().isEmpty()) {
                                        d11Var.a(false);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!bool.booleanValue()) {
                                    c11Var92.a(0.0f);
                                    break;
                                } else {
                                    c11Var92.a(1.0f);
                                    d11Var.h(Utilities.i(d11Var.P, d11Var.c(false), d11Var.d(false)));
                                    if (d11Var.a.getTabs().isEmpty()) {
                                        d11Var.a(false);
                                        break;
                                    }
                                }
                                break;
                        }
                    }
                });
            }
            velocityTracker2 = null;
            z = true;
            this.x.k.c(false);
            z2 = this.y;
            if (z2) {
            }
            if (z2) {
            }
            this.x.d.l.setState(new int[0]);
            r8 = velocityTracker2;
        } else {
            Object obj = null;
            z = true;
            if (this.O) {
                this.a.f();
                a(false);
                r8 = obj;
            } else {
                r8 = obj;
                if (phf.a(this.I, this.H, motionEvent.getX(), motionEvent.getY()) <= cn.e) {
                    r8 = obj;
                    if (!this.K) {
                        r8 = obj;
                        if (!this.L) {
                            r8 = obj;
                            if (System.currentTimeMillis() - this.J <= ViewConfiguration.getTapTimeout() * 1.2f) {
                                a(false);
                                r8 = obj;
                            }
                        }
                    }
                }
            }
        }
        this.x = r8;
        this.y = false;
        VelocityTracker velocityTracker5 = this.M;
        if (velocityTracker5 != null) {
            velocityTracker5.recycle();
            this.M = r8;
        }
        this.O = false;
        l4a l4aVar6 = this.m0;
        if (l4aVar6 == null) {
            return z;
        }
        l4aVar6.setState(new int[0]);
        return z;
    }

    public final float e(boolean z) {
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                break;
            }
            f += ((c11) arrayList.get(i)).d.d >= 0 ? 1.0f : 0.0f;
            i++;
        }
        return z ? this.f.f(false, f) : f;
    }

    public final void f() {
        s01 s01Var;
        v01 v01Var = this.a;
        if (v01Var == null || !(v01Var.getParent() instanceof View)) {
            return;
        }
        HashSet hashSet = sz0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = new HashSet(hashSet).iterator();
            while (it.hasNext()) {
                ((sz0) it.next()).m(true);
            }
            cn.h3(new qu0(this, (byte) 11), 100L);
            return;
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d = null;
        }
        View view = (View) this.a.getParent();
        this.W = view;
        int[] iArr = this.e0;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        } else {
            iArr[1] = 0;
            iArr[0] = 0;
        }
        int[] iArr2 = this.f0;
        getLocationOnScreen(iArr2);
        this.U.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.W.getWidth() + r5, this.W.getHeight() + (iArr[1] - iArr2[1]));
        View view2 = this.W;
        cn.n0 = true;
        this.Q = cn.l2(14.0f, 14, view2);
        cn.n0 = false;
        Paint paint = new Paint(1);
        this.S = paint;
        Bitmap bitmap = this.Q;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.R = bitmapShader;
        paint.setShader(bitmapShader);
        ColorMatrix colorMatrix = new ColorMatrix();
        cn.i(colorMatrix, l8c.I.o() ? 0.08f : 0.25f);
        this.S.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.T = new Matrix();
        ArrayList arrayList = this.V;
        arrayList.clear();
        ArrayList<u01> tabs = this.a.getTabs();
        ArrayList<s01> tabDrawables = this.a.getTabDrawables();
        for (int size = tabs.size() - 1; size >= 0; size--) {
            u01 u01Var = tabs.get(size);
            int i = 0;
            while (true) {
                if (i >= tabDrawables.size()) {
                    s01Var = null;
                    break;
                }
                s01Var = tabDrawables.get(i);
                if (s01Var.a == u01Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (s01Var != null) {
                arrayList.add(new c11(this, u01Var, s01Var));
            }
        }
        this.f.f(true, arrayList.size());
        setScrollOffset(getScrollMax());
        a(true);
    }

    public float getScrollMax() {
        return c(true);
    }

    public float getScrollMin() {
        return d(true);
    }

    public float getScrollOffset() {
        return this.P;
    }

    public float getScrollRange() {
        return e(true);
    }

    public float getScrollWindow() {
        return Math.min(3.0f, getScrollRange());
    }

    public final void h(float f) {
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.a0 = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P, f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new w01(this, (byte) 1));
        this.a0.setDuration(250L);
        this.a0.setInterpolator(m93.h);
        this.a0.start();
    }

    public void setScrollOffset(float f) {
        this.P = f;
    }

    public void setTabsView(v01 v01Var) {
        this.a = v01Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.m0 || super.verifyDrawable(drawable);
    }

    public void setSlowerDismiss(boolean z) {
    }
}
