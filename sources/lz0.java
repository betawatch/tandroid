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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class lz0 extends View {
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
    public dz0 a;
    public ValueAnimator a0;
    public iz0 b;
    public final int[] b0;
    public az0 c;
    public final int[] c0;
    public ValueAnimator d;
    public final RectF d0;
    public float e;
    public final RectF e0;
    public final gn f;
    public final RectF f0;
    private final Path g0;
    public final OverScroller h;
    public dxb h0;
    public boolean i0;
    public tx9 j0;
    public ue3 k0;
    public final int n;
    public final int r;
    public int s;
    public final hz0 w;
    public kz0 x;
    public boolean y;

    public lz0(LaunchActivity launchActivity) {
        super(launchActivity);
        this.f = new gn(this, 0L, 350L, a73.h);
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
        hz0 hz0Var = new hz0(this, this);
        this.w = hz0Var;
        cvc.l(this, hz0Var);
        setImportantForAccessibility(2);
        uuc.i(this, new mh0(this, (byte) 16));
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
        PixelCopy.request(surface, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: gz0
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
        hz0 hz0Var = this.w;
        if (hz0Var != null) {
            hz0Var.i();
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
        dz0 dz0Var = this.a;
        if (dz0Var != null) {
            dz0Var.b = false;
            dz0Var.invalidate();
        }
        setModalAccessibility(z);
        invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.W, z ? 1.0f : 0.0f);
        this.a0 = ofFloat;
        ofFloat.addUpdateListener(new ez0(this, (byte) 0));
        this.a0.addListener(new h0(this, (byte) 29));
        this.a0.setInterpolator(a73.h);
        this.a0.setDuration(320L);
        this.a0.start();
    }

    public final void b(iz0 iz0Var) {
        ValueAnimator valueAnimator;
        if (this.a == null) {
            return;
        }
        if (this.b != null && (valueAnimator = this.d) != null) {
            valueAnimator.end();
            this.d = null;
        }
        this.b = iz0Var;
        iz0Var.b(false);
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        cz0 c = iz0Var.c();
        dz0 dz0Var = this.a;
        ArrayList<cz0> tabs = dz0Var.getTabs();
        ArrayList<az0> tabDrawables = dz0Var.getTabDrawables();
        az0 az0Var = new az0(dz0Var, c);
        az0Var.e.f(true, -1.0f);
        az0Var.f.f(true, 0.0f);
        tabDrawables.add(az0Var);
        tabs.add(0, c);
        for (int i = 0; i < tabDrawables.size(); i++) {
            az0 az0Var2 = tabDrawables.get(i);
            int indexOf = tabs.indexOf(az0Var2.a);
            az0Var2.d = indexOf;
            if (indexOf >= 0) {
                az0Var2.c = indexOf;
            }
        }
        dz0Var.n();
        dz0Var.o(true);
        dz0Var.invalidate();
        bz0 bz0Var = dz0Var.e;
        if (bz0Var != null) {
            bz0Var.i();
        }
        this.c = az0Var;
        post(new ys0(iz0Var, (byte) 9));
        invalidate();
        this.e = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.d = ofFloat;
        ofFloat.addUpdateListener(new ez0(this, (byte) 2));
        this.d.addListener(new k8(this, c, iz0Var, (byte) 2));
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
        tx9 h0;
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
        iz0 iz0Var = this.b;
        float f6 = 1.0f;
        float f7 = 0.0f;
        int i4 = 1;
        int[] iArr = this.b0;
        int[] iArr2 = this.c0;
        int i5 = 0;
        RectF rectF2 = this.d0;
        if (iz0Var != null) {
            getLocationOnScreen(iArr2);
            this.a.getLocationOnScreen(iArr);
            this.a.d(rectF2, 0.0f);
            rectF2.offset(iArr[0] - iArr2[0], iArr[1] - iArr2[1]);
            canvas2.save();
            canvas2.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight() - this.s);
            jz0 d = this.b.d();
            float f8 = this.e;
            RectF rectF3 = this.f0;
            float y = d.y(canvas2, rectF2, f8, rectF3, f8);
            if (this.c != null) {
                this.g0.rewind();
                this.g0.addRoundRect(rectF3, y, y, Path.Direction.CW);
                canvas2.save();
                canvas2.clipPath(this.g0);
                float z = j47.z(1.0f, this.e, bm.M(50.0f), rectF3.top);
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
        canvas3.saveLayerAlpha(0.0f, 0.0f, width, height, xw7.d4, 31);
        float M = bm.M(55.0f) + bm.M(40.0f) + bm.m;
        float M2 = bm.M(68.0f);
        int min = (int) Math.min(bm.M(340.0f), 0.95f * width);
        int height2 = (int) (bm.S1() ? rectF4.height() * 0.5f : 0.75f * height);
        float f10 = width / 2.0f;
        float f11 = 0.0f;
        int i6 = 0;
        while (true) {
            arrayList = this.S;
            f = f9;
            if (i6 >= arrayList.size()) {
                break;
            }
            f11 += ((kz0) arrayList.get(i6)).d.d >= 0 ? 1.0f : 0.0f;
            i6++;
            f9 = f;
        }
        float f12 = this.f.f(false, f11);
        float V1 = bm.V1(0.0f, 1.0f - Utilities.i(getScrollWindow() <= 0.0f ? 0.0f : ((getScrollMin() - getScrollOffset()) / (getScrollWindow() * 0.15f)) * 0.2f, 1.0f, 0.0f), this.W);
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
                kz0 kz0Var = (kz0) arrayList.get(i7);
                i = i4;
                if (i7 < arrayList.size()) {
                    az0 az0Var = kz0Var.d;
                }
                az0 az0Var2 = kz0Var.d;
                float f13 = f6;
                float[] fArr = kz0Var.h;
                float f14 = f7;
                float[] fArr2 = kz0Var.g;
                float f15 = M;
                Matrix matrix = kz0Var.f;
                float c = (f12 - f13) - az0Var2.c();
                f2 = M2;
                i2 = i7;
                float max = (c - Math.max(getScrollMin(), getScrollOffset())) / getScrollWindow();
                float min2 = (Math.min(5.0f, c) * bm.M(6.0f)) + f15;
                float f16 = height2;
                float f17 = ((((height - f2) - (0.26f * f16)) - min2) * max) + min2;
                float f18 = min / 2.0f;
                i3 = min;
                arrayList2 = arrayList;
                RectF rectF5 = this.e0;
                rectF5.set(f10 - f18, f17, f10 + f18, f17 + f16);
                boolean z2 = ((rectF5.top > height || rectF5.bottom < f14 || V1 < 0.1f) && c < f12 - 3.0f) ? i : i8;
                this.a.d(rectF, Utilities.i(az0Var2.c(), f13, f14));
                rectF.offset(this.a.getX(), this.a.getY());
                bm.e2(V1, rectF, rectF5, rectF5);
                dz0 dz0Var = this.a;
                if (dz0Var != null) {
                    dz0Var.setupTab(az0Var2);
                }
                if (rectF5.top > height || rectF5.bottom < 0.0f) {
                    f3 = V1;
                    f4 = f15;
                    f5 = 1.0f;
                } else {
                    canvas3.save();
                    kz0Var.a.set(rectF5);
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
                    fArr[i] = rectF5.top - bm.M(0.0f);
                    fArr[2] = rectF5.right;
                    fArr[3] = rectF5.top - bm.M(0.0f);
                    float f21 = V1 * 1.0f;
                    fArr[4] = (bm.V1(1.0f, 0.83f, f21) * (rectF5.width() / 2.0f)) + rectF5.centerX();
                    fArr[5] = (bm.V1(1.0f, 0.6f, f21) * ((rectF5.height() * 1.0f) + bm.M(0.0f))) + (rectF5.top - bm.M(0.0f));
                    fArr[6] = rectF5.centerX() - (bm.V1(1.0f, 0.83f, f21) * (rectF5.width() / 2.0f));
                    fArr[7] = (bm.V1(1.0f, 0.6f, f21) * ((rectF5.height() * 1.0f) + bm.M(0.0f))) + (rectF5.top - bm.M(0.0f));
                    matrix.setPolyToPoly(fArr2, 0, fArr, 0, 4);
                    canvas3.concat(matrix);
                    float V12 = bm.V1(az0Var2.b(), 1.0f, this.W);
                    float V13 = bm.V1(Utilities.l((c - f12) + 2.0f), 1.0f, Utilities.l((V1 - 0.1f) / 0.8f));
                    f5 = 1.0f;
                    f3 = V1;
                    f4 = f15;
                    Canvas canvas4 = canvas3;
                    kz0Var.b(canvas4, rectF5, z2, V12, f21, V13);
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
        if (this.k0 == null) {
            this.k0 = new ue3((byte) 9);
        }
        RectF rectF6 = bm.P;
        rectF6.set(0.0f, 0.0f, width, f22);
        this.k0.q(canvas3, rectF6, i9, this.W);
        canvas3.restore();
        canvas3.restore();
        if (this.h0 == null) {
            this.h0 = new dxb(wi6.M0(2131753086, null), 14.0f, bm.o());
        }
        if (this.j0 == null || this.i0 != p0c.I.o()) {
            boolean o = p0c.I.o();
            this.i0 = o;
            if (o) {
                h0 = p0c.h0(64, 64, 64, 64, 553648127, 872415231, 872415231);
                this.j0 = h0;
            } else {
                h0 = p0c.h0(64, 64, 64, 64, 771751936, 1140850688, 1140850688);
                this.j0 = h0;
            }
            h0.setCallback(this);
        }
        float M3 = this.h0.c + bm.M(24.0f);
        float f23 = (width - M3) / 2.0f;
        this.j0.setBounds((int) f23, (int) ((f22 - (bm.M(95.0f) / 2.0f)) - bm.M(14.0f)), (int) ((M3 + width) / 2.0f), (int) ((f22 - (bm.M(95.0f) / 2.0f)) + bm.M(14.0f)));
        this.j0.setAlpha((int) (this.W * f));
        this.j0.draw(canvas3);
        this.h0.c(f23 + bm.M(12.0f), f22 - (bm.M(95.0f) / 2.0f), this.W, -1, canvas3);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        hz0 hz0Var;
        if (this.W <= 0.0f || (hz0Var = this.w) == null || !hz0Var.f(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0467  */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.view.VelocityTracker, kz0] */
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
        kz0 kz0Var;
        final byte b = 0;
        if ((bm.S1() && motionEvent.getAction() == 0 && !this.R.contains(motionEvent.getX(), motionEvent.getY())) || this.W <= 0.0f) {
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
                    kz0Var = (kz0) arrayList.get(size);
                    if (Math.abs(kz0Var.i) < 0.4f && kz0Var.a.contains(x, y)) {
                        break;
                    }
                }
            }
            kz0Var = null;
            this.x = kz0Var;
            tx9 tx9Var = this.j0;
            boolean z3 = tx9Var != null && tx9Var.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
            this.L = z3;
            if (z3) {
                this.x = null;
            }
            tx9 tx9Var2 = this.j0;
            if (tx9Var2 != null) {
                tx9Var2.setHotspot(motionEvent.getX(), motionEvent.getY());
                this.j0.setState(this.L ? new int[]{R.attr.state_pressed, R.attr.state_enabled} : new int[0]);
            }
            this.H = false;
            this.I = false;
            this.y = false;
            kz0 kz0Var2 = this.x;
            if (kz0Var2 != null) {
                ValueAnimator valueAnimator = kz0Var2.j;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                boolean contains = this.x.d.l.getBounds().contains((int) (motionEvent.getX() - this.x.a.left), (int) ((motionEvent.getY() - this.x.a.top) - bm.M(24.0f)));
                this.y = contains;
                if (contains) {
                    tx9 tx9Var3 = this.x.d.l;
                    float x2 = motionEvent.getX();
                    RectF rectF = this.d0;
                    tx9Var3.setHotspot((int) (x2 - rectF.left), (int) (motionEvent.getY() - rectF.centerY()));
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
            kz0 kz0Var3 = this.x;
            if (kz0Var3 != null) {
                if (kz0Var3.k.i) {
                    if (!this.I && !this.H && t7f.a(this.F, motionEvent.getY(), motionEvent.getX(), motionEvent.getY()) > bm.e) {
                        this.I = true;
                    }
                    if (!this.H && !this.I && t7f.a(motionEvent.getX(), this.E, motionEvent.getX(), motionEvent.getY()) > bm.e) {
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
                    if (!this.y && !this.I && !this.H && t7f.a(this.F, motionEvent.getY(), motionEvent.getX(), motionEvent.getY()) > bm.e) {
                        this.I = true;
                    }
                    if (!this.y && !this.H && !this.I && t7f.a(motionEvent.getX(), this.E, motionEvent.getX(), motionEvent.getY()) > bm.e) {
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
                kz0 kz0Var4 = this.x;
                if (!kz0Var4.k.i) {
                    if (this.I) {
                        kz0Var4.i = (motionEvent.getX() - this.F) / bm.M(300.0f);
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
            tx9 tx9Var4 = this.j0;
            if (tx9Var4 != null && this.L) {
                boolean z4 = this.x == null && tx9Var4.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY());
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
            kz0 kz0Var5 = this.x;
            if (kz0Var5 != null) {
                kz0Var5.a(0.0f);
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
            tx9 tx9Var5 = this.j0;
            if (tx9Var5 == null) {
                return true;
            }
            tx9Var5.setState(new int[0]);
            return true;
        }
        kz0 kz0Var6 = this.x;
        if (kz0Var6 != null) {
            if (this.a == null || Math.abs(kz0Var6.i) <= 0.4f) {
                this.x.a(0.0f);
                if (this.a != null && this.x.k.i) {
                    a(false);
                    kz0 kz0Var7 = this.x;
                    kz0Var7.getClass();
                    this.a.e(kz0Var7.c);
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
                            final kz0 kz0Var8 = this.x;
                            dz0 dz0Var = this.a;
                            cz0 cz0Var = kz0Var8.c;
                            final byte b2 = z ? (byte) 1 : (byte) 0;
                            dz0Var.g(cz0Var, new cqc(this) { // from class: fz0
                                public final /* synthetic */ lz0 b;

                                {
                                    this.b = this;
                                }

                                @Override // cqc
                                public final void a(Object obj) {
                                    byte b3 = b2;
                                    kz0 kz0Var9 = kz0Var8;
                                    lz0 lz0Var = this.b;
                                    Boolean bool = (Boolean) obj;
                                    switch (b3) {
                                        case 0:
                                            if (!bool.booleanValue()) {
                                                kz0Var9.a(0.0f);
                                                break;
                                            } else {
                                                kz0Var9.a(kz0Var9.i < 0.0f ? -1.0f : 1.0f);
                                                lz0Var.h(Utilities.i(lz0Var.M, lz0Var.c(false), lz0Var.d(false)));
                                                if (lz0Var.a.getTabs().isEmpty()) {
                                                    lz0Var.a(false);
                                                    break;
                                                }
                                            }
                                            break;
                                        default:
                                            if (!bool.booleanValue()) {
                                                kz0Var9.a(0.0f);
                                                break;
                                            } else {
                                                kz0Var9.a(1.0f);
                                                lz0Var.h(Utilities.i(lz0Var.M, lz0Var.c(false), lz0Var.d(false)));
                                                if (lz0Var.a.getTabs().isEmpty()) {
                                                    lz0Var.a(false);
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
                final kz0 kz0Var9 = this.x;
                this.a.g(kz0Var9.c, new cqc(this) { // from class: fz0
                    public final /* synthetic */ lz0 b;

                    {
                        this.b = this;
                    }

                    @Override // cqc
                    public final void a(Object obj) {
                        byte b3 = b;
                        kz0 kz0Var92 = kz0Var9;
                        lz0 lz0Var = this.b;
                        Boolean bool = (Boolean) obj;
                        switch (b3) {
                            case 0:
                                if (!bool.booleanValue()) {
                                    kz0Var92.a(0.0f);
                                    break;
                                } else {
                                    kz0Var92.a(kz0Var92.i < 0.0f ? -1.0f : 1.0f);
                                    lz0Var.h(Utilities.i(lz0Var.M, lz0Var.c(false), lz0Var.d(false)));
                                    if (lz0Var.a.getTabs().isEmpty()) {
                                        lz0Var.a(false);
                                        break;
                                    }
                                }
                                break;
                            default:
                                if (!bool.booleanValue()) {
                                    kz0Var92.a(0.0f);
                                    break;
                                } else {
                                    kz0Var92.a(1.0f);
                                    lz0Var.h(Utilities.i(lz0Var.M, lz0Var.c(false), lz0Var.d(false)));
                                    if (lz0Var.a.getTabs().isEmpty()) {
                                        lz0Var.a(false);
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
                if (t7f.a(this.F, this.E, motionEvent.getX(), motionEvent.getY()) <= bm.e) {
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
        tx9 tx9Var6 = this.j0;
        if (tx9Var6 == null) {
            return z;
        }
        tx9Var6.setState(new int[0]);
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
            f += ((kz0) arrayList.get(i)).d.d >= 0 ? 1.0f : 0.0f;
            i++;
        }
        return z ? this.f.f(false, f) : f;
    }

    public final void f() {
        az0 az0Var;
        dz0 dz0Var = this.a;
        if (dz0Var == null || !(dz0Var.getParent() instanceof View)) {
            return;
        }
        HashSet hashSet = by0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = new HashSet(hashSet).iterator();
            while (it.hasNext()) {
                ((by0) it.next()).m(true);
            }
            bm.h3(new ys0(this, (byte) 10), 100L);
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
        this.N = bm.l2(14.0f, 14, view2);
        bm.n0 = false;
        Paint paint = new Paint(1);
        this.P = paint;
        Bitmap bitmap = this.N;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.O = bitmapShader;
        paint.setShader(bitmapShader);
        ColorMatrix colorMatrix = new ColorMatrix();
        bm.i(colorMatrix, p0c.I.o() ? 0.08f : 0.25f);
        this.P.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        this.Q = new Matrix();
        ArrayList arrayList = this.S;
        arrayList.clear();
        ArrayList<cz0> tabs = this.a.getTabs();
        ArrayList<az0> tabDrawables = this.a.getTabDrawables();
        for (int size = tabs.size() - 1; size >= 0; size--) {
            cz0 cz0Var = tabs.get(size);
            int i = 0;
            while (true) {
                if (i >= tabDrawables.size()) {
                    az0Var = null;
                    break;
                }
                az0Var = tabDrawables.get(i);
                if (az0Var.a == cz0Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (az0Var != null) {
                arrayList.add(new kz0(this, cz0Var, az0Var));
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
        ofFloat.addUpdateListener(new ez0(this, (byte) 1));
        this.U.setDuration(250L);
        this.U.setInterpolator(a73.h);
        this.U.start();
    }

    public void setScrollOffset(float f) {
        this.M = f;
    }

    public void setTabsView(dz0 dz0Var) {
        this.a = dz0Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.j0 || super.verifyDrawable(drawable);
    }

    public void setSlowerDismiss(boolean z) {
    }
}
