// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class ba4 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final hn e;
    public boolean f;
    public final /* synthetic */ ca4 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba4(ca4 ca4Var, Context context) {
        super(context);
        this.h = ca4Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new hn(this, 0L, 250L, i83.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{cm.M(10.0f), cm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(cm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(cm.O(2.66f));
        paint3.setShadowLayer(cm.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = cm.M(1.0f);
        float M2 = cm.M(19.5f);
        float f3 = M + M2;
        float f4 = f3 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f4;
        float x = fr1.x(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - M2 && f2 > x - M2 && f < f3 + M2 && f2 < x + M2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - M2 || f2 <= x - M2 || f >= f5 + M2 || f2 >= x + M2) ? 0 : 2;
    }

    public final void b() {
        ca4 ca4Var = this.h;
        yl9 selectionBounds = ca4Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(ca4Var.getRotation());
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
        aa4 aa4Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        ca4 ca4Var = this.h;
        aa4 aa4Var2 = ca4Var.K;
        x94 x94Var = ca4Var.N;
        float[] fArr = ca4Var.k0;
        float[] fArr2 = ca4Var.j0;
        aa4Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = ca4Var.l0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (ca4Var.h0 != z) {
                    ca4Var.b = fArr2[0];
                    ca4Var.c = fArr2[1];
                    ca4Var.d = fArr[0];
                    ca4Var.e = fArr[1];
                    ca4Var.f = fArr3[0];
                    ca4Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                ca4Var.h0 = z;
                float[] fArr4 = ca4Var.l0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = ca4Var.j0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = ca4Var.k0;
                                z2 = ca4Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - ca4Var.b;
                                float f6 = f2 - ca4Var.c;
                                if (ca4Var.w || Math.abs(f5) > cm.M(2.0f) || Math.abs(f6) > cm.M(2.0f)) {
                                    if (!ca4Var.w && (aa4Var = ca4Var.K) != null) {
                                        aa4Var.x();
                                    }
                                    ca4Var.w = true;
                                    cm.r(x94Var);
                                    int[] v = ca4Var.K.v(ca4Var);
                                    float a = cff.a(v[0], v[1], ca4Var.b, ca4Var.c);
                                    float a2 = cff.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        ca4Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        ca4Var.f((float) Math.toDegrees(f7));
                                        ca4Var.b = f;
                                        ca4Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    ca4Var.f((float) Math.toDegrees(f7));
                                    ca4Var.b = f;
                                    ca4Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    ca4Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    ca4Var.i0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        ca4Var.b = fArr2[0];
                        ca4Var.c = fArr2[1];
                        ca4Var.f = f;
                        ca4Var.h = f2;
                        ca4Var.r = false;
                        ca4Var.s = true;
                        if (getParent() instanceof v94) {
                            ((v94) getParent()).invalidate();
                        }
                        if (a3 == 3 && (ca4Var instanceof tj9)) {
                            cm.g3(x94Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                ca4Var.i0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            ca4Var.K.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = ca4Var.l0;
        if (z) {
        }
        if (ca4Var.h0 != z) {
        }
        ca4Var.h0 = z;
        float[] fArr42 = ca4Var.l0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        ca4Var.i0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
