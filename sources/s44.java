// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class s44 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final mm e;
    public boolean f;
    public final /* synthetic */ t44 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s44(t44 t44Var, Context context) {
        super(context);
        this.h = t44Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new mm(this, 0L, 250L, v43.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hl.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{hl.M(10.0f), hl.M(10.0f)}, 0.5f));
        paint.setShadowLayer(hl.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(hl.O(2.66f));
        paint3.setShadowLayer(hl.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = hl.M(1.0f);
        float M2 = hl.M(19.5f);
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
        t44 t44Var = this.h;
        o99 selectionBounds = t44Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(t44Var.getRotation());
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
        r44 r44Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        t44 t44Var = this.h;
        r44 r44Var2 = t44Var.H;
        o44 o44Var = t44Var.K;
        float[] fArr = t44Var.h0;
        float[] fArr2 = t44Var.g0;
        r44Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = t44Var.i0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (t44Var.e0 != z) {
                    t44Var.b = fArr2[0];
                    t44Var.c = fArr2[1];
                    t44Var.d = fArr[0];
                    t44Var.e = fArr[1];
                    t44Var.f = fArr3[0];
                    t44Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                t44Var.e0 = z;
                float[] fArr4 = t44Var.i0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = t44Var.g0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = t44Var.h0;
                                z2 = t44Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - t44Var.b;
                                float f6 = f2 - t44Var.c;
                                if (t44Var.w || Math.abs(f5) > hl.M(2.0f) || Math.abs(f6) > hl.M(2.0f)) {
                                    if (!t44Var.w && (r44Var = t44Var.H) != null) {
                                        r44Var.x();
                                    }
                                    t44Var.w = true;
                                    hl.r(o44Var);
                                    int[] v = t44Var.H.v(t44Var);
                                    float a = vxe.a(v[0], v[1], t44Var.b, t44Var.c);
                                    float a2 = vxe.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        t44Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        t44Var.f((float) Math.toDegrees(f7));
                                        t44Var.b = f;
                                        t44Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    t44Var.f((float) Math.toDegrees(f7));
                                    t44Var.b = f;
                                    t44Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    t44Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    t44Var.f0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        t44Var.b = fArr2[0];
                        t44Var.c = fArr2[1];
                        t44Var.f = f;
                        t44Var.h = f2;
                        t44Var.r = false;
                        t44Var.s = true;
                        if (getParent() instanceof m44) {
                            ((m44) getParent()).invalidate();
                        }
                        if (a3 == 3 && (t44Var instanceof g79)) {
                            hl.e3(o44Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                t44Var.f0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            t44Var.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = t44Var.i0;
        if (z) {
        }
        if (t44Var.e0 != z) {
        }
        t44Var.e0 = z;
        float[] fArr42 = t44Var.i0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        t44Var.f0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
