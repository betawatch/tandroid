// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class l54 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final mn e;
    public boolean f;
    public final /* synthetic */ m54 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l54(m54 m54Var, Context context) {
        super(context);
        this.h = m54Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new mn(this, 0L, 250L, r53.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hm.L(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{hm.L(10.0f), hm.L(10.0f)}, 0.5f));
        paint.setShadowLayer(hm.N(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(hm.N(2.66f));
        paint3.setShadowLayer(hm.N(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float L = hm.L(1.0f);
        float L2 = hm.L(19.5f);
        float f3 = L + L2;
        float f4 = f3 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f4;
        float z = bq1.z(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - L2 && f2 > z - L2 && f < f3 + L2 && f2 < z + L2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - L2 || f2 <= z - L2 || f >= f5 + L2 || f2 >= z + L2) ? 0 : 2;
    }

    public final void b() {
        m54 m54Var = this.h;
        p89 selectionBounds = m54Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(m54Var.getRotation());
    }

    public float getShowAlpha() {
        return this.e.d(this.f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0093, code lost:
    
        if (r0 != 3) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0059  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        double atan2;
        k54 k54Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        m54 m54Var = this.h;
        k54 k54Var2 = m54Var.H;
        h54 h54Var = m54Var.K;
        float[] fArr = m54Var.h0;
        float[] fArr2 = m54Var.g0;
        k54Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = m54Var.i0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (m54Var.e0 != z) {
                    m54Var.b = fArr2[0];
                    m54Var.c = fArr2[1];
                    m54Var.d = fArr[0];
                    m54Var.e = fArr[1];
                    m54Var.f = fArr3[0];
                    m54Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                m54Var.e0 = z;
                float[] fArr4 = m54Var.i0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = m54Var.g0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = m54Var.h0;
                                z2 = m54Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - m54Var.b;
                                float f6 = f2 - m54Var.c;
                                if (m54Var.w || Math.abs(f5) > hm.L(2.0f) || Math.abs(f6) > hm.L(2.0f)) {
                                    if (!m54Var.w && (k54Var = m54Var.H) != null) {
                                        k54Var.x();
                                    }
                                    m54Var.w = true;
                                    hm.r(h54Var);
                                    int[] v = m54Var.H.v(m54Var);
                                    float a = nwe.a(v[0], v[1], m54Var.b, m54Var.c);
                                    float a2 = nwe.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        m54Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        m54Var.f((float) Math.toDegrees(f7));
                                        m54Var.b = f;
                                        m54Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    m54Var.f((float) Math.toDegrees(f7));
                                    m54Var.b = f;
                                    m54Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    m54Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    m54Var.f0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        m54Var.b = fArr2[0];
                        m54Var.c = fArr2[1];
                        m54Var.f = f;
                        m54Var.h = f2;
                        m54Var.r = false;
                        m54Var.s = true;
                        if (getParent() instanceof f54) {
                            ((f54) getParent()).invalidate();
                        }
                        if (a3 == 3 && (m54Var instanceof i69)) {
                            hm.d3(h54Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                m54Var.f0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            m54Var.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = m54Var.i0;
        if (z) {
        }
        if (m54Var.e0 != z) {
        }
        m54Var.e0 = z;
        float[] fArr42 = m54Var.i0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        m54Var.f0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
