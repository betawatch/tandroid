// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public abstract class q64 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final gn e;
    public boolean f;
    public final /* synthetic */ r64 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q64(r64 r64Var, Context context) {
        super(context);
        this.h = r64Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new gn(this, 0L, 250L, t63.h);
        this.f = true;
        setWillNotDraw(false);
        paint.setColor(-1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setPathEffect(new DashPathEffect(new float[]{bm.M(10.0f), bm.M(10.0f)}, 0.5f));
        paint.setShadowLayer(bm.O(0.75f), 0.0f, 0.0f, 1342177280);
        paint2.setColor(-15033089);
        paint3.setColor(-1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.O(2.66f));
        paint3.setShadowLayer(bm.O(0.75f), 0.0f, 0.0f, 1342177280);
    }

    public int a(float f, float f2) {
        float M = bm.M(1.0f);
        float M2 = bm.M(19.5f);
        float f3 = M + M2;
        float f4 = f3 * 2.0f;
        float measuredWidth = getMeasuredWidth() - f4;
        float y = nq1.y(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - M2 && f2 > y - M2 && f < f3 + M2 && f2 < y + M2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - M2 || f2 <= y - M2 || f >= f5 + M2 || f2 >= y + M2) ? 0 : 2;
    }

    public final void b() {
        r64 r64Var = this.h;
        ee9 selectionBounds = r64Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(r64Var.getRotation());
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
        p64 p64Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        r64 r64Var = this.h;
        p64 p64Var2 = r64Var.H;
        m64 m64Var = r64Var.K;
        float[] fArr = r64Var.h0;
        float[] fArr2 = r64Var.g0;
        p64Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = r64Var.i0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (r64Var.e0 != z) {
                    r64Var.b = fArr2[0];
                    r64Var.c = fArr2[1];
                    r64Var.d = fArr[0];
                    r64Var.e = fArr[1];
                    r64Var.f = fArr3[0];
                    r64Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                r64Var.e0 = z;
                float[] fArr4 = r64Var.i0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = r64Var.g0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = r64Var.h0;
                                z2 = r64Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - r64Var.b;
                                float f6 = f2 - r64Var.c;
                                if (r64Var.w || Math.abs(f5) > bm.M(2.0f) || Math.abs(f6) > bm.M(2.0f)) {
                                    if (!r64Var.w && (p64Var = r64Var.H) != null) {
                                        p64Var.x();
                                    }
                                    r64Var.w = true;
                                    bm.r(m64Var);
                                    int[] v = r64Var.H.v(r64Var);
                                    float a = n2f.a(v[0], v[1], r64Var.b, r64Var.c);
                                    float a2 = n2f.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        r64Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        r64Var.f((float) Math.toDegrees(f7));
                                        r64Var.b = f;
                                        r64Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    r64Var.f((float) Math.toDegrees(f7));
                                    r64Var.b = f;
                                    r64Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    r64Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    r64Var.f0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        r64Var.b = fArr2[0];
                        r64Var.c = fArr2[1];
                        r64Var.f = f;
                        r64Var.h = f2;
                        r64Var.r = false;
                        r64Var.s = true;
                        if (getParent() instanceof k64) {
                            ((k64) getParent()).invalidate();
                        }
                        if (a3 == 3 && (r64Var instanceof zb9)) {
                            bm.g3(m64Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                r64Var.f0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            r64Var.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = r64Var.i0;
        if (z) {
        }
        if (r64Var.e0 != z) {
        }
        r64Var.e0 = z;
        float[] fArr42 = r64Var.i0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        r64Var.f0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
