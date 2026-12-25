// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class gb4 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final io e;
    public boolean f;
    public final /* synthetic */ hb4 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb4(hb4 hb4Var, Context context) {
        super(context);
        this.h = hb4Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new io(this, 0L, 250L, k93.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(cn.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{cn.M(10.0f), cn.M(10.0f)}, 0.5f));
        paint.setShadowLayer(cn.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(cn.O(2.66f));
        paint3.setShadowLayer(cn.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = cn.M(1.0f);
        float M2 = cn.M(19.5f);
        float f3 = M + M2;
        float f4 = f3 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f4;
        float x = bs1.x(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - M2 && f2 > x - M2 && f < f3 + M2 && f2 < x + M2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - M2 || f2 <= x - M2 || f >= f5 + M2 || f2 >= x + M2) ? 0 : 2;
    }

    public final void b() {
        hb4 hb4Var = this.h;
        sm9 selectionBounds = hb4Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(hb4Var.getRotation());
    }

    public float getShowAlpha() {
        return this.e.e(this.f);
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
        fb4 fb4Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        hb4 hb4Var = this.h;
        fb4 fb4Var2 = hb4Var.K;
        cb4 cb4Var = hb4Var.N;
        float[] fArr = hb4Var.k0;
        float[] fArr2 = hb4Var.j0;
        fb4Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = hb4Var.l0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (hb4Var.h0 != z) {
                    hb4Var.b = fArr2[0];
                    hb4Var.c = fArr2[1];
                    hb4Var.d = fArr[0];
                    hb4Var.e = fArr[1];
                    hb4Var.f = fArr3[0];
                    hb4Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                hb4Var.h0 = z;
                float[] fArr4 = hb4Var.l0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = hb4Var.j0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = hb4Var.k0;
                                z2 = hb4Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - hb4Var.b;
                                float f6 = f2 - hb4Var.c;
                                if (hb4Var.w || Math.abs(f5) > cn.M(2.0f) || Math.abs(f6) > cn.M(2.0f)) {
                                    if (!hb4Var.w && (fb4Var = hb4Var.K) != null) {
                                        fb4Var.x();
                                    }
                                    hb4Var.w = true;
                                    cn.r(cb4Var);
                                    int[] v = hb4Var.K.v(hb4Var);
                                    float a = hgf.a(v[0], v[1], hb4Var.b, hb4Var.c);
                                    float a2 = hgf.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        hb4Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        hb4Var.f((float) Math.toDegrees(f7));
                                        hb4Var.b = f;
                                        hb4Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    hb4Var.f((float) Math.toDegrees(f7));
                                    hb4Var.b = f;
                                    hb4Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    hb4Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    hb4Var.i0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        hb4Var.b = fArr2[0];
                        hb4Var.c = fArr2[1];
                        hb4Var.f = f;
                        hb4Var.h = f2;
                        hb4Var.r = false;
                        hb4Var.s = true;
                        if (getParent() instanceof ab4) {
                            ((ab4) getParent()).invalidate();
                        }
                        if (a3 == 3 && (hb4Var instanceof nk9)) {
                            cn.h3(cb4Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                hb4Var.i0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            hb4Var.K.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = hb4Var.l0;
        if (z) {
        }
        if (hb4Var.h0 != z) {
        }
        hb4Var.h0 = z;
        float[] fArr42 = hb4Var.l0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        hb4Var.i0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
