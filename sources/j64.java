// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class j64 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final um e;
    public boolean f;
    public final /* synthetic */ k64 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j64(k64 k64Var, Context context) {
        super(context);
        this.h = k64Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new um(this, 0L, 250L, k63.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(pl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{pl.M(10.0f), pl.M(10.0f)}, 0.5f));
        paint.setShadowLayer(pl.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(pl.O(2.66f));
        paint3.setShadowLayer(pl.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = pl.M(1.0f);
        float M2 = pl.M(19.5f);
        float f3 = M + M2;
        float f4 = f3 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f4;
        float z = dq1.z(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - M2 && f2 > z - M2 && f < f3 + M2 && f2 < z + M2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - M2 || f2 <= z - M2 || f >= f5 + M2 || f2 >= z + M2) ? 0 : 2;
    }

    public final void b() {
        k64 k64Var = this.h;
        jb9 selectionBounds = k64Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(k64Var.getRotation());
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
        i64 i64Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        k64 k64Var = this.h;
        i64 i64Var2 = k64Var.H;
        f64 f64Var = k64Var.K;
        float[] fArr = k64Var.h0;
        float[] fArr2 = k64Var.g0;
        i64Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = k64Var.i0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (k64Var.e0 != z) {
                    k64Var.b = fArr2[0];
                    k64Var.c = fArr2[1];
                    k64Var.d = fArr[0];
                    k64Var.e = fArr[1];
                    k64Var.f = fArr3[0];
                    k64Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                k64Var.e0 = z;
                float[] fArr4 = k64Var.i0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = k64Var.g0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = k64Var.h0;
                                z2 = k64Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - k64Var.b;
                                float f6 = f2 - k64Var.c;
                                if (k64Var.w || Math.abs(f5) > pl.M(2.0f) || Math.abs(f6) > pl.M(2.0f)) {
                                    if (!k64Var.w && (i64Var = k64Var.H) != null) {
                                        i64Var.x();
                                    }
                                    k64Var.w = true;
                                    pl.r(f64Var);
                                    int[] v = k64Var.H.v(k64Var);
                                    float a = xze.a(v[0], v[1], k64Var.b, k64Var.c);
                                    float a2 = xze.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        k64Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        k64Var.f((float) Math.toDegrees(f7));
                                        k64Var.b = f;
                                        k64Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    k64Var.f((float) Math.toDegrees(f7));
                                    k64Var.b = f;
                                    k64Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    k64Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    k64Var.f0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        k64Var.b = fArr2[0];
                        k64Var.c = fArr2[1];
                        k64Var.f = f;
                        k64Var.h = f2;
                        k64Var.r = false;
                        k64Var.s = true;
                        if (getParent() instanceof d64) {
                            ((d64) getParent()).invalidate();
                        }
                        if (a3 == 3 && (k64Var instanceof c99)) {
                            pl.f3(f64Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                k64Var.f0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            k64Var.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = k64Var.i0;
        if (z) {
        }
        if (k64Var.e0 != z) {
        }
        k64Var.e0 = z;
        float[] fArr42 = k64Var.i0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        k64Var.f0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
