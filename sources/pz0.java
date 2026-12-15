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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pz0 extends View {
    public float E;
    public float F;
    public long G;
    public boolean H;
    public boolean I;
    public VelocityTracker J;
    public float K;
    public boolean L;
    public float M;
    public Bitmap N;
    public BitmapShader O;
    public Paint P;
    public Matrix Q;
    public final RectF R;
    public final ArrayList S;
    public View T;
    public ValueAnimator U;
    public boolean V;
    public float W;
    public hz0 a;
    public ValueAnimator a0;
    public mz0 b;
    public final int[] b0;
    public ez0 c;
    public final int[] c0;
    public ValueAnimator d;
    public final RectF d0;
    public float e;
    public final RectF e0;
    public final gn f;
    public final RectF f0;
    private final Path g0;
    public final OverScroller h;
    public vub h0;
    public boolean i0;
    public xv9 j0;
    public lp3 k0;
    public final int n;
    public final int r;
    public int s;
    public final lz0 w;
    public oz0 x;
    public boolean y;

    public pz0(LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = new gn(this, 0L, 350L, f73.h);
        this.R = new RectF();
        this.S = new ArrayList();
        this.b0 = new int[2];
        this.c0 = new int[2];
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Path();
        setWillNotDraw(false);
        this.h = new OverScroller(launchActivity);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(launchActivity);
        this.n = viewConfiguration.getScaledMaximumFlingVelocity();
        this.r = viewConfiguration.getScaledMinimumFlingVelocity();
        lz0 lz0Var = new lz0(this, this);
        this.w = lz0Var;
        trc.l(this, lz0Var);
        setImportantForAccessibility(2);
        lrc.i(this, new mh0(this, (byte) 16));
    }

    public static void g(ViewGroup viewGroup, float f, final y0 y0Var) {
        if (viewGroup.getWidth() <= 0 || viewGroup.getHeight() <= 0) {
            y0Var.a(null);
            return;
        }
        final SurfaceTexture d = al.d();
        d.setDefaultBufferSize(viewGroup.getWidth(), viewGroup.getHeight());
        final Surface surface = new Surface(d);
        final Bitmap createBitmap = Bitmap.createBitmap(viewGroup.getWidth(), viewGroup.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas lockHardwareCanvas = surface.lockHardwareCanvas();
        lockHardwareCanvas.translate(0.0f, f);
        viewGroup.draw(lockHardwareCanvas);
        surface.unlockCanvasAndPost(lockHardwareCanvas);
        PixelCopy.request(surface, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: kz0
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int i) {
                y0 y0Var2 = y0.this;
                Bitmap bitmap = createBitmap;
                Surface surface2 = surface;
                SurfaceTexture surfaceTexture = d;
                if (i == 0) {
                    y0Var2.a(bitmap);
                } else {
                    bitmap.recycle();
                    y0Var2.a(null);
                }
                surface2.release();
                surfaceTexture.release();
            }
        }, new Handler());
    }

    private float getScrollStep() {
        return bm.M(200.0f);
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
        lz0 lz0Var = this.w;
        if (lz0Var != null) {
            lz0Var.i();
        }
        if (z) {
            sendAccessibilityEvent(32);
        }
    }

    public final void a(boolean z) {
        if (this.V == z) {
            return;
        }
        ValueAnimator valueAnimator = this.a0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.V = z;
        hz0 hz0Var = this.a;
        if (hz0Var != null) {
            hz0Var.b = false;
            hz0Var.invalidate();
        }
        setModalAccessibility(z);
        invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, z ? 1.0f : 0.0f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new iz0(this, (byte) 0));
        this.a0.addListener(new h0(this, (byte) 29));
        this.a0.setInterpolator(f73.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    public final void b(mz0 mz0Var) {
        ValueAnimator valueAnimator;
        if (this.a == null) {
            return;
        }
        if (this.b != null && (valueAnimator = this.d) != null) {
            valueAnimator.end();
            this.d = null;
        }
        this.b = mz0Var;
        mz0Var.b(false);
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        gz0 c = mz0Var.c();
        hz0 hz0Var = this.a;
        ArrayList<gz0> tabs = hz0Var.getTabs();
        ArrayList<ez0> tabDrawables = hz0Var.getTabDrawables();
        ez0 ez0Var = new ez0(hz0Var, c);
        ez0Var.e.e(true, -1.0f);
        ez0Var.f.e(true, 0.0f);
        tabDrawables.add(ez0Var);
        tabs.add(0, c);
        for (int i = 0; i < tabDrawables.size(); i++) {
            ez0 ez0Var2 = tabDrawables.get(i);
            int indexOf = tabs.indexOf(ez0Var2.a);
            ez0Var2.d = indexOf;
            if (indexOf >= 0) {
                ez0Var2.c = indexOf;
            }
        }
        hz0Var.n();
        hz0Var.o(true);
        hz0Var.invalidate();
        fz0 fz0Var = hz0Var.e;
        if (fz0Var != null) {
            fz0Var.i();
        }
        this.c = ez0Var;
        post(new ct0(mz0Var, (byte) 9));
        invalidate();
        this.e = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new iz0(this, (byte) 2));
        this.d.addListener(new k8(this, c, mz0Var, (byte) 2));
        bm.n(this.d, 220.0d, 30.0d);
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
        xv9 g0;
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
        mz0 mz0Var = this.b;
        float f6 = 1.0f;
        float f7 = 0.0f;
        int i4 = 1;
        int[] iArr = this.b0;
        int[] iArr2 = this.c0;
        int i5 = 0;
        RectF rectF2 = this.d0;
        if (mz0Var != null) {
            getLocationOnScreen(iArr2);
            this.a.getLocationOnScreen(iArr);
            this.a.d(rectF2, 0.0f);
            rectF2.offset(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            canvas2.save();
            canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - this.s);
            nz0 d = this.b.d();
            float f8 = this.e;
            RectF rectF3 = this.f0;
            float y = d.y(canvas2, rectF2, f8, rectF3, f8);
            if (this.c != null) {
                this.g0.rewind();
                this.g0.addRoundRect(rectF3, y, y, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.g0);
                float z = e37.z(1.0f, this.e, bm.M(50.0f), rectF3.top);
                rectF2.set(rectF3.left, z, rectF3.right, bm.M(50.0f) + z);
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
        if (this.W <= 0.0f) {
            return;
        }
        canvas2.save();
        View view = this.T;
        RectF rectF4 = this.R;
        if (view != null) {
            view.getLocationOnScreen(iArr);
            getLocationOnScreen(iArr2);
            rectF4.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.T.getWidth() + r2, this.T.getHeight() + (iArr[1] - iArr2[1]));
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
        if (this.N != null) {
            this.Q.reset();
            float width2 = rectF4.width() / this.N.getWidth();
            this.Q.postScale(width2, width2);
            this.O.setLocalMatrix(this.Q);
            this.P.setAlpha((int) (this.W * 255.0f));
            canvas2.drawRect(0.0f, 0.0f, width, height, this.P);
        }
        Canvas canvas3 = canvas;
        canvas3.saveLayerAlpha(0.0f, 0.0f, width, height, sv7.d4, 31);
        float M = bm.M(55.0f) + bm.M(40.0f) + bm.m;
        float M2 = bm.M(68.0f);
        int min = (int) Math.min(bm.M(340.0f), 0.95f * width);
        int height2 = (int) (bm.R1() ? rectF4.height() * 0.5f : 0.75f * height);
        float f10 = width / 2.0f;
        float f11 = 0.0f;
        int i6 = 0;
        while (true) {
            arrayList = this.S;
            f = f9;
            if (i6 >= arrayList.size()) {
                break;
            }
            f11 += ((oz0) arrayList.get(i6)).d.d >= 0 ? 1.0f : 0.0f;
            i6++;
            f9 = f;
        }
        float e = this.f.e(false, f11);
        float U1 = bm.U1(0.0f, 1.0f - Utilities.i(getScrollWindow() <= 0.0f ? 0.0f : ((getScrollMin() - getScrollOffset()) / (getScrollWindow() * 0.15f)) * 0.2f, 1.0f, 0.0f), this.W);
        int i7 = 0;
        while (true) {
            int i8 = i5;
            if (i7 >= arrayList.size() + 1) {
                break;
            }
            if (i7 == arrayList.size()) {
                f2 = M2;
                i3 = min;
                f3 = U1;
                i2 = i7;
                arrayList2 = arrayList;
                f5 = f6;
                i = i4;
                f4 = M;
            } else {
                oz0 oz0Var = (oz0) arrayList.get(i7);
                i = i4;
                if (i7 < arrayList.size()) {
                    ez0 ez0Var = oz0Var.d;
                }
                ez0 ez0Var2 = oz0Var.d;
                float f12 = f6;
                float[] fArr = oz0Var.h;
                float f13 = f7;
                float[] fArr2 = oz0Var.g;
                float f14 = M;
                Matrix matrix = oz0Var.f;
                float c = (e - f12) - ez0Var2.c();
                f2 = M2;
                i2 = i7;
                float max = (c - Math.max(getScrollMin(), getScrollOffset())) / getScrollWindow();
                float min2 = (Math.min(5.0f, c) * bm.M(6.0f)) + f14;
                float f15 = height2;
                float f16 = ((((height - f2) - (0.26f * f15)) - min2) * max) + min2;
                float f17 = min / 2.0f;
                i3 = min;
                arrayList2 = arrayList;
                RectF rectF5 = this.e0;
                rectF5.set(f10 - f17, f16, f10 + f17, f16 + f15);
                boolean z2 = ((rectF5.top > height || rectF5.bottom < f13 || U1 < 0.1f) && c < e - 3.0f) ? i : i8;
                this.a.d(rectF, Utilities.i(ez0Var2.c(), f12, f13));
                rectF.offset(this.a.getX(), this.a.getY());
                bm.d2(U1, rectF, rectF5, rectF5);
                hz0 hz0Var = this.a;
                if (hz0Var != null) {
                    hz0Var.setupTab(ez0Var2);
                }
                if (rectF5.top > height || rectF5.bottom < 0.0f) {
                    f3 = U1;
                    f4 = f14;
                    f5 = 1.0f;
                } else {
                    canvas3.save();
                    oz0Var.a.set(rectF5);
                    matrix.reset();
                    fArr2[i8] = rectF5.left;
                    float f18 = rectF5.top;
                    fArr2[i] = f18;
                    float f19 = rectF5.right;
                    fArr2[2] = f19;
                    fArr2[3] = f18;
                    fArr2[4] = f19;
                    fArr2[5] = (rectF5.height() * 1.0f) + f18;
                    fArr2[6] = rectF5.left;
                    fArr2[7] = (rectF5.height() * 1.0f) + rectF5.top;
                    fArr[i8] = rectF5.left;
                    fArr[i] = rectF5.top - bm.M(0.0f);
                    fArr[2] = rectF5.right;
                    fArr[3] = rectF5.top - bm.M(0.0f);
                    float f20 = U1 * 1.0f;
                    fArr[4] = (bm.U1(1.0f, 0.83f, f20) * (rectF5.width() / 2.0f)) + rectF5.centerX();
                    fArr[5] = (bm.U1(1.0f, 0.6f, f20) * ((rectF5.height() * 1.0f) + bm.M(0.0f))) + (rectF5.top - bm.M(0.0f));
                    fArr[6] = rectF5.centerX() - (bm.U1(1.0f, 0.83f, f20) * (rectF5.width() / 2.0f));
                    fArr[7] = (bm.U1(1.0f, 0.6f, f20) * ((rectF5.height() * 1.0f) + bm.M(0.0f))) + (rectF5.top - bm.M(0.0f));
                    matrix.setPolyToPoly(fArr2, 0, fArr, 0, 4);
                    canvas3.concat(matrix);
                    float U12 = bm.U1(ez0Var2.b(), 1.0f, this.W);
                    float U13 = bm.U1(Utilities.l((c - e) + 2.0f), 1.0f, Utilities.l((U1 - 0.1f) / 0.8f));
                    f5 = 1.0f;
                    f3 = U1;
                    f4 = f14;
                    Canvas canvas4 = canvas3;
                    oz0Var.b(canvas4, rectF5, z2, U12, f20, U13);
                    canvas3 = canvas4;
                    canvas3.restore();
                }
            }
            i7 = i2 + 1;
            M = f4;
            U1 = f3;
            i4 = i;
            i5 = i8;
            f6 = f5;
            M2 = f2;
            min = i3;
            arrayList = arrayList2;
            f7 = 0.0f;
        }
        float f21 = M;
        int i9 = i4;
        canvas3.save();
        if (this.k0 == null) {
            this.k0 = new lp3((byte) 8);
        }
        RectF rectF6 = bm.P;
        rectF6.set(0.0f, 0.0f, width, f21);
        this.k0.q(canvas3, rectF6, i9, this.W);
        canvas3.restore();
        canvas3.restore();
        if (this.h0 == null) {
            this.h0 = new vub(ii6.M0(2131753086, null), 14.0f, bm.o());
        }
        if (this.j0 == null || this.i0 != eyb.I.o()) {
            boolean o = eyb.I.o();
            this.i0 = o;
            if (o) {
                g0 = eyb.g0(64, 64, 64, 64, 553648127, 872415231, 872415231);
                this.j0 = g0;
            } else {
                g0 = eyb.g0(64, 64, 64, 64, 771751936, 1140850688, 1140850688);
                this.j0 = g0;
            }
            g0.setCallback(this);
        }
        float M3 = this.h0.c + bm.M(24.0f);
        float f22 = (width - M3) / 2.0f;
        this.j0.setBounds((int) f22, (int) ((f21 - (bm.M(95.0f) / 2.0f)) - bm.M(14.0f)), (int) ((M3 + width) / 2.0f), (int) ((f21 - (bm.M(95.0f) / 2.0f)) + bm.M(14.0f)));
        this.j0.setAlpha((int) (this.W * f));
        this.j0.draw(canvas3);
        this.h0.c(f22 + bm.M(12.0f), f21 - (bm.M(95.0f) / 2.0f), this.W, -1, canvas3);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        lz0 lz0Var;
        if (this.W <= 0.0f || (lz0Var = this.w) == null || !lz0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0467  */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.VelocityTracker, oz0] */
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
        oz0 oz0Var;
        final byte b = 0;
        if ((bm.R1() && motionEvent.getAction() == 0 && !this.R.contains(motionEvent.getX(), motionEvent.getY())) || this.W <= 0.0f) {
            return false;
        }
        VelocityTracker velocityTracker3 = this.J;
        if (velocityTracker3 == null) {
            velocityTracker3 = VelocityTracker.obtain();
            this.J = velocityTracker3;
        }
        velocityTracker3.addMovement(motionEvent);
        int action = motionEvent.getAction();
        OverScroller overScroller = this.h;
        if (action == 0) {
            this.G = System.currentTimeMillis();
            this.F = motionEvent.getX();
            this.E = motionEvent.getY();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.W >= 1.0f) {
                ArrayList arrayList = this.S;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    oz0Var = (oz0) arrayList.get(size);
                    if (Math.abs(oz0Var.i) < 0.4f && oz0Var.a.contains(x, y)) {
                        break;
                    }
                }
            }
            oz0Var = null;
            this.x = oz0Var;
            xv9 xv9Var = this.j0;
            boolean z3 = xv9Var != null && xv9Var.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
            this.L = z3;
            if (z3) {
                this.x = null;
            }
            xv9 xv9Var2 = this.j0;
            if (xv9Var2 != null) {
                xv9Var2.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.j0.setState(this.L ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
            }
            this.H = false;
            this.I = false;
            this.y = false;
            oz0 oz0Var2 = this.x;
            if (oz0Var2 != null) {
                ValueAnimator valueAnimator = oz0Var2.j;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                boolean contains = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - bm.M(24.0f)));
                this.y = contains;
                if (contains) {
                    xv9 xv9Var3 = this.x.d.l;
                    float x2 = motionEvent.getX();
                    RectF rectF = this.d0;
                    xv9Var3.setHotspot((int) (x2 - rectF.left), (int) (motionEvent.getY() - rectF.centerY()));
                }
                this.x.k.c(!this.y);
                this.x.d.l.setState(this.y ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
            }
            this.K = motionEvent.getY();
            if (!overScroller.isFinished()) {
                overScroller.abortAnimation();
            }
            ValueAnimator valueAnimator2 = this.U;
            if (valueAnimator2 == null) {
                return true;
            }
            valueAnimator2.cancel();
            this.U = null;
            return true;
        }
        if (motionEvent.getAction() == 2) {
            oz0 oz0Var3 = this.x;
            if (oz0Var3 != null) {
                if (oz0Var3.k.i) {
                    if (!this.I && !this.H && n4f.a(this.F, motionEvent.getY(), motionEvent.getX(), motionEvent.getY()) > bm.e) {
                        this.I = true;
                    }
                    if (!this.H && !this.I && n4f.a(motionEvent.getX(), this.E, motionEvent.getX(), motionEvent.getY()) > bm.e) {
                        if (!overScroller.isFinished()) {
                            overScroller.abortAnimation();
                        }
                        ValueAnimator valueAnimator3 = this.U;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                            this.U = null;
                        }
                        this.H = true;
                    }
                    if (this.a != null && (this.H || this.I)) {
                        this.x.k.c(false);
                        ValueAnimator valueAnimator4 = this.x.j;
                        if (valueAnimator4 != null) {
                            valueAnimator4.cancel();
                        }
                    }
                } else {
                    if (!this.y && !this.I && !this.H && n4f.a(this.F, motionEvent.getY(), motionEvent.getX(), motionEvent.getY()) > bm.e) {
                        this.I = true;
                    }
                    if (!this.y && !this.H && !this.I && n4f.a(motionEvent.getX(), this.E, motionEvent.getX(), motionEvent.getY()) > bm.e) {
                        if (!overScroller.isFinished()) {
                            overScroller.abortAnimation();
                        }
                        ValueAnimator valueAnimator5 = this.U;
                        if (valueAnimator5 != null) {
                            valueAnimator5.cancel();
                            this.U = null;
                        }
                        this.H = true;
                    }
                    if (this.y) {
                        boolean contains2 = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - bm.M(24.0f)));
                        this.y = contains2;
                        if (!contains2) {
                            this.x.d.l.setState(new int[0]);
                        }
                    }
                }
                oz0 oz0Var4 = this.x;
                if (!oz0Var4.k.i) {
                    if (this.I) {
                        oz0Var4.i = (motionEvent.getX() - this.F) / bm.M(300.0f);
                    } else if (this.H) {
                        float y2 = motionEvent.getY() - this.K;
                        if (this.M < getScrollMin()) {
                            y2 *= 1.0f - (Utilities.i((getScrollMin() - this.M) / getScrollStep(), 1.0f, 0.0f) * 0.5f);
                        }
                        setScrollOffset(Utilities.i(((getScrollOffset() * getScrollStep()) - y2) / getScrollStep(), getScrollMax(), getScrollMin() - (getScrollStep() * 1.4f)));
                        invalidate();
                    }
                }
                invalidate();
            }
            xv9 xv9Var4 = this.j0;
            if (xv9Var4 != null && this.L) {
                boolean z4 = this.x == null && xv9Var4.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
                this.L = z4;
                if (!z4) {
                    this.j0.setState(new int[0]);
                }
            }
            this.K = motionEvent.getY();
            return true;
        }
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() != 3) {
                return true;
            }
            oz0 oz0Var5 = this.x;
            if (oz0Var5 != null) {
                oz0Var5.a(0.0f);
                this.x.k.c(false);
                this.x.d.l.setState(new int[0]);
            }
            this.x = null;
            this.y = false;
            VelocityTracker velocityTracker4 = this.J;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
                this.J = null;
            }
            this.L = false;
            xv9 xv9Var5 = this.j0;
            if (xv9Var5 == null) {
                return true;
            }
            xv9Var5.setState(new int[0]);
            return true;
        }
        oz0 oz0Var6 = this.x;
        if (oz0Var6 != null) {
            if (this.a == null || Math.abs(oz0Var6.i) <= 0.4f) {
                this.x.a(0.0f);
                if (this.a != null && this.x.k.i) {
                    a(false);
                    oz0 oz0Var7 = this.x;
                    oz0Var7.getClass();
                    this.a.e(oz0Var7.c);
                } else if (this.H) {
                    if (this.M < getScrollMin() - (getScrollWindow() * 0.15f)) {
                        a(false);
                    } else if (this.M < getScrollMin()) {
                        h(getScrollMin());
                    } else {
                        this.J.computeCurrentVelocity(1000, this.n);
                        float yVelocity = this.J.getYVelocity();
                        if (Math.abs(yVelocity) > this.r) {
                            velocityTracker = null;
                            z = true;
                            overScroller.fling(0, (int) (getScrollOffset() * getScrollStep()), 0, (int) (-yVelocity), 0, 0, (int) (getScrollMin() * getScrollStep()), (int) (getScrollMax() * getScrollStep()), 0, (int) (getScrollStep() * 0.1f));
                        } else {
                            velocityTracker = null;
                            z = true;
                            overScroller.startScroll(0, (int) (getScrollOffset() * getScrollStep()), 0, 0, 0);
                        }
                        this.J.recycle();
                        this.J = velocityTracker;
                        postInvalidateOnAnimation();
                        velocityTracker2 = velocityTracker;
                        this.x.k.c(false);
                        z2 = this.y;
                        if (z2) {
                            z2 = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - bm.M(24.0f)));
                            this.y = z2;
                        }
                        if (z2) {
                            final oz0 oz0Var8 = this.x;
                            hz0 hz0Var = this.a;
                            gz0 gz0Var = oz0Var8.c;
                            final byte b2 = z ? (byte) 1 : (byte) 0;
                            hz0Var.g(gz0Var, new zmc(this) { // from class: jz0
                                public final /* synthetic */ pz0 b;

                                {
                                    this.b = this;
                                }

                                @Override // zmc
                                public final void a(Object obj) {
                                    byte b3 = b2;
                                    oz0 oz0Var9 = oz0Var8;
                                    pz0 pz0Var = this.b;
                                    Boolean bool = (Boolean) obj;
                                    switch (b3) {
                                        case 0:
                                            if (!bool.booleanValue()) {
                                                oz0Var9.a(0.0f);
                                                break;
                                            } else {
                                                oz0Var9.a(oz0Var9.i < 0.0f ? -1.0f : 1.0f);
                                                pz0Var.h(Utilities.i(pz0Var.M, pz0Var.c(false), pz0Var.d(false)));
                                                if (pz0Var.a.getTabs().isEmpty()) {
                                                    pz0Var.a(false);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!bool.booleanValue()) {
                                                oz0Var9.a(0.0f);
                                                break;
                                            } else {
                                                oz0Var9.a(1.0f);
                                                pz0Var.h(Utilities.i(pz0Var.M, pz0Var.c(false), pz0Var.d(false)));
                                                if (pz0Var.a.getTabs().isEmpty()) {
                                                    pz0Var.a(false);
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
                    this.J.recycle();
                    this.J = velocityTracker;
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
                final oz0 oz0Var9 = this.x;
                this.a.g(oz0Var9.c, new zmc(this) { // from class: jz0
                    public final /* synthetic */ pz0 b;

                    {
                        this.b = this;
                    }

                    @Override // zmc
                    public final void a(Object obj) {
                        byte b3 = b;
                        oz0 oz0Var92 = oz0Var9;
                        pz0 pz0Var = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b3) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    oz0Var92.a(0.0f);
                                    break;
                                } else {
                                    oz0Var92.a(oz0Var92.i < 0.0f ? -1.0f : 1.0f);
                                    pz0Var.h(Utilities.i(pz0Var.M, pz0Var.c(false), pz0Var.d(false)));
                                    if (pz0Var.a.getTabs().isEmpty()) {
                                        pz0Var.a(false);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!bool.booleanValue()) {
                                    oz0Var92.a(0.0f);
                                    break;
                                } else {
                                    oz0Var92.a(1.0f);
                                    pz0Var.h(Utilities.i(pz0Var.M, pz0Var.c(false), pz0Var.d(false)));
                                    if (pz0Var.a.getTabs().isEmpty()) {
                                        pz0Var.a(false);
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
            if (this.L) {
                this.a.f();
                a(false);
                r8 = obj;
            } else {
                r8 = obj;
                if (n4f.a(this.F, this.E, motionEvent.getX(), motionEvent.getY()) <= bm.e) {
                    r8 = obj;
                    if (!this.H) {
                        r8 = obj;
                        if (!this.I) {
                            r8 = obj;
                            if (System.currentTimeMillis() - this.G <= ViewConfiguration.getTapTimeout() * 1.2f) {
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
        VelocityTracker velocityTracker5 = this.J;
        if (velocityTracker5 != null) {
            velocityTracker5.recycle();
            this.J = r8;
        }
        this.L = false;
        xv9 xv9Var6 = this.j0;
        if (xv9Var6 == null) {
            return z;
        }
        xv9Var6.setState(new int[0]);
        return z;
    }

    public final float e(boolean z) {
        float f = 0.0f;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.S;
            if (i >= arrayList.size()) {
                break;
            }
            f += ((oz0) arrayList.get(i)).d.d >= 0 ? 1.0f : 0.0f;
            i++;
        }
        return z ? this.f.e(false, f) : f;
    }

    public final void f() {
        ez0 ez0Var;
        hz0 hz0Var = this.a;
        if (hz0Var == null || !(hz0Var.getParent() instanceof View)) {
            return;
        }
        HashSet hashSet = fy0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = new HashSet(hashSet).iterator();
            while (it.hasNext()) {
                ((fy0) it.next()).m(true);
            }
            bm.g3(new ct0(this, (byte) 10), 100L);
            return;
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d = null;
        }
        View view = (View) this.a.getParent();
        this.T = view;
        int[] iArr = this.b0;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        } else {
            iArr[1] = 0;
            iArr[0] = 0;
        }
        int[] iArr2 = this.c0;
        getLocationOnScreen(iArr2);
        this.R.set(iArr[0] - iArr2[0], iArr[1] - iArr2[1], this.T.getWidth() + r5, this.T.getHeight() + (iArr[1] - iArr2[1]));
        View view2 = this.T;
        bm.n0 = true;
        this.N = bm.k2(14.0f, 14, view2);
        bm.n0 = false;
        Paint paint = new Paint(1);
        this.P = paint;
        Bitmap bitmap = this.N;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.O = bitmapShader;
        paint.setShader(bitmapShader);
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, eyb.I.o() ? 0.08f : 0.25f);
        this.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.Q = new Matrix();
        ArrayList arrayList = this.S;
        arrayList.clear();
        ArrayList<gz0> tabs = this.a.getTabs();
        ArrayList<ez0> tabDrawables = this.a.getTabDrawables();
        for (int size = tabs.size() - 1; size >= 0; size--) {
            gz0 gz0Var = tabs.get(size);
            int i = 0;
            while (true) {
                if (i >= tabDrawables.size()) {
                    ez0Var = null;
                    break;
                }
                ez0Var = tabDrawables.get(i);
                if (ez0Var.a == gz0Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (ez0Var != null) {
                arrayList.add(new oz0(this, gz0Var, ez0Var));
            }
        }
        this.f.e(true, arrayList.size());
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
        return this.M;
    }

    public float getScrollRange() {
        return e(true);
    }

    public float getScrollWindow() {
        return Math.min(3.0f, getScrollRange());
    }

    public final void h(float f) {
        ValueAnimator valueAnimator = this.U;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.U = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, f);
        this.U = ofFloat;
        ofFloat.addUpdateListener(new iz0(this, (byte) 1));
        this.U.setDuration(250L);
        this.U.setInterpolator(f73.h);
        this.U.start();
    }

    public void setScrollOffset(float f) {
        this.M = f;
    }

    public void setTabsView(hz0 hz0Var) {
        this.a = hz0Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.j0 || super.verifyDrawable(drawable);
    }

    public void setSlowerDismiss(boolean z) {
    }
}
