// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class o64 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final fn e;
    public boolean f;
    public final /* synthetic */ p64 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o64(p64 p64Var, Context context) {
        super(context);
        this.h = p64Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new fn(this, 0L, 250L, r63.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(am.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{am.M(10.0f), am.M(10.0f)}, 0.5f));
        paint.setShadowLayer(am.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(am.O(2.66f));
        paint3.setShadowLayer(am.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = am.M(1.0f);
        float M2 = am.M(19.5f);
        float f3 = M + M2;
        float f4 = f3 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f4;
        float y = kq1.y(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - M2 && f2 > y - M2 && f < f3 + M2 && f2 < y + M2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - M2 || f2 <= y - M2 || f >= f5 + M2 || f2 >= y + M2) ? 0 : 2;
    }

    public final void b() {
        p64 p64Var = this.h;
        vd9 selectionBounds = p64Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(p64Var.getRotation());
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
        n64 n64Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        p64 p64Var = this.h;
        n64 n64Var2 = p64Var.H;
        k64 k64Var = p64Var.K;
        float[] fArr = p64Var.h0;
        float[] fArr2 = p64Var.g0;
        n64Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = p64Var.i0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (p64Var.e0 != z) {
                    p64Var.b = fArr2[0];
                    p64Var.c = fArr2[1];
                    p64Var.d = fArr[0];
                    p64Var.e = fArr[1];
                    p64Var.f = fArr3[0];
                    p64Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                p64Var.e0 = z;
                float[] fArr4 = p64Var.i0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = p64Var.g0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = p64Var.h0;
                                z2 = p64Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - p64Var.b;
                                float f6 = f2 - p64Var.c;
                                if (p64Var.w || Math.abs(f5) > am.M(2.0f) || Math.abs(f6) > am.M(2.0f)) {
                                    if (!p64Var.w && (n64Var = p64Var.H) != null) {
                                        n64Var.x();
                                    }
                                    p64Var.w = true;
                                    am.r(k64Var);
                                    int[] v = p64Var.H.v(p64Var);
                                    float a = e2f.a(v[0], v[1], p64Var.b, p64Var.c);
                                    float a2 = e2f.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        p64Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        p64Var.f((float) Math.toDegrees(f7));
                                        p64Var.b = f;
                                        p64Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    p64Var.f((float) Math.toDegrees(f7));
                                    p64Var.b = f;
                                    p64Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    p64Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    p64Var.f0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        p64Var.b = fArr2[0];
                        p64Var.c = fArr2[1];
                        p64Var.f = f;
                        p64Var.h = f2;
                        p64Var.r = false;
                        p64Var.s = true;
                        if (getParent() instanceof i64) {
                            ((i64) getParent()).invalidate();
                        }
                        if (a3 == 3 && (p64Var instanceof qb9)) {
                            am.g3(k64Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                p64Var.f0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            p64Var.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = p64Var.i0;
        if (z) {
        }
        if (p64Var.e0 != z) {
        }
        p64Var.e0 = z;
        float[] fArr42 = p64Var.i0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        p64Var.f0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
