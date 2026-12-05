// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class i64 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final um e;
    public boolean f;
    public final /* synthetic */ j64 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i64(j64 j64Var, Context context) {
        super(context);
        this.h = j64Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new um(this, 0L, 250L, j63.h);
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
        float y = cq1.y(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - M2 && f2 > y - M2 && f < f3 + M2 && f2 < y + M2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - M2 || f2 <= y - M2 || f >= f5 + M2 || f2 >= y + M2) ? 0 : 2;
    }

    public final void b() {
        j64 j64Var = this.h;
        rc9 selectionBounds = j64Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(j64Var.getRotation());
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
        h64 h64Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        j64 j64Var = this.h;
        h64 h64Var2 = j64Var.H;
        e64 e64Var = j64Var.K;
        float[] fArr = j64Var.h0;
        float[] fArr2 = j64Var.g0;
        h64Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = j64Var.i0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (j64Var.e0 != z) {
                    j64Var.b = fArr2[0];
                    j64Var.c = fArr2[1];
                    j64Var.d = fArr[0];
                    j64Var.e = fArr[1];
                    j64Var.f = fArr3[0];
                    j64Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                j64Var.e0 = z;
                float[] fArr4 = j64Var.i0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = j64Var.g0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = j64Var.h0;
                                z2 = j64Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - j64Var.b;
                                float f6 = f2 - j64Var.c;
                                if (j64Var.w || Math.abs(f5) > pl.M(2.0f) || Math.abs(f6) > pl.M(2.0f)) {
                                    if (!j64Var.w && (h64Var = j64Var.H) != null) {
                                        h64Var.x();
                                    }
                                    j64Var.w = true;
                                    pl.r(e64Var);
                                    int[] v = j64Var.H.v(j64Var);
                                    float a = o1f.a(v[0], v[1], j64Var.b, j64Var.c);
                                    float a2 = o1f.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        j64Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        j64Var.f((float) Math.toDegrees(f7));
                                        j64Var.b = f;
                                        j64Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    j64Var.f((float) Math.toDegrees(f7));
                                    j64Var.b = f;
                                    j64Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    j64Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    j64Var.f0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        j64Var.b = fArr2[0];
                        j64Var.c = fArr2[1];
                        j64Var.f = f;
                        j64Var.h = f2;
                        j64Var.r = false;
                        j64Var.s = true;
                        if (getParent() instanceof c64) {
                            ((c64) getParent()).invalidate();
                        }
                        if (a3 == 3 && (j64Var instanceof ka9)) {
                            pl.f3(e64Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                j64Var.f0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            j64Var.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = j64Var.i0;
        if (z) {
        }
        if (j64Var.e0 != z) {
        }
        j64Var.e0 = z;
        float[] fArr42 = j64Var.i0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        j64Var.f0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
