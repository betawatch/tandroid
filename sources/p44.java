// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class p44 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final lm e;
    public boolean f;
    public final /* synthetic */ q44 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p44(q44 q44Var, Context context) {
        super(context);
        this.h = q44Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new lm(this, 0L, 250L, t43.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(gl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{gl.M(10.0f), gl.M(10.0f)}, 0.5f));
        paint.setShadowLayer(gl.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(gl.O(2.66f));
        paint3.setShadowLayer(gl.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = gl.M(1.0f);
        float M2 = gl.M(19.5f);
        float f3 = M + M2;
        float f4 = f3 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f4;
        float z = dp1.z(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - M2 && f2 > z - M2 && f < f3 + M2 && f2 < z + M2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - M2 || f2 <= z - M2 || f >= f5 + M2 || f2 >= z + M2) ? 0 : 2;
    }

    public final void b() {
        q44 q44Var = this.h;
        i89 selectionBounds = q44Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(q44Var.getRotation());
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
        o44 o44Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        q44 q44Var = this.h;
        o44 o44Var2 = q44Var.H;
        l44 l44Var = q44Var.K;
        float[] fArr = q44Var.h0;
        float[] fArr2 = q44Var.g0;
        o44Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = q44Var.i0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (q44Var.e0 != z) {
                    q44Var.b = fArr2[0];
                    q44Var.c = fArr2[1];
                    q44Var.d = fArr[0];
                    q44Var.e = fArr[1];
                    q44Var.f = fArr3[0];
                    q44Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                q44Var.e0 = z;
                float[] fArr4 = q44Var.i0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = q44Var.g0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = q44Var.h0;
                                z2 = q44Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - q44Var.b;
                                float f6 = f2 - q44Var.c;
                                if (q44Var.w || Math.abs(f5) > gl.M(2.0f) || Math.abs(f6) > gl.M(2.0f)) {
                                    if (!q44Var.w && (o44Var = q44Var.H) != null) {
                                        o44Var.x();
                                    }
                                    q44Var.w = true;
                                    gl.r(l44Var);
                                    int[] v = q44Var.H.v(q44Var);
                                    float a = awe.a(v[0], v[1], q44Var.b, q44Var.c);
                                    float a2 = awe.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        q44Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        q44Var.f((float) Math.toDegrees(f7));
                                        q44Var.b = f;
                                        q44Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    q44Var.f((float) Math.toDegrees(f7));
                                    q44Var.b = f;
                                    q44Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    q44Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    q44Var.f0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        q44Var.b = fArr2[0];
                        q44Var.c = fArr2[1];
                        q44Var.f = f;
                        q44Var.h = f2;
                        q44Var.r = false;
                        q44Var.s = true;
                        if (getParent() instanceof j44) {
                            ((j44) getParent()).invalidate();
                        }
                        if (a3 == 3 && (q44Var instanceof a69)) {
                            gl.e3(l44Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                q44Var.f0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            q44Var.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = q44Var.i0;
        if (z) {
        }
        if (q44Var.e0 != z) {
        }
        q44Var.e0 = z;
        float[] fArr42 = q44Var.i0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        q44Var.f0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
