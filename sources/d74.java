// default package

import android.content.Context;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class d74 extends FrameLayout {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public int d;
    public final gn e;
    public boolean f;
    public final /* synthetic */ e74 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d74(e74 e74Var, Context context) {
        super(context);
        this.h = e74Var;
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.e = new gn(this, 0L, 250L, f73.h);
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
        float y = ds1.y(getMeasuredHeight(), f4, 2.0f, f3);
        if (f > f3 - M2 && f2 > y - M2 && f < f3 + M2 && f2 < y + M2) {
            return 1;
        }
        float f5 = f3 + measuredWidth;
        return (f <= f5 - M2 || f2 <= y - M2 || f >= f5 + M2 || f2 >= y + M2) ? 0 : 2;
    }

    public final void b() {
        e74 e74Var = this.h;
        xe9 selectionBounds = e74Var.getSelectionBounds();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = (int) selectionBounds.a;
        layoutParams.topMargin = (int) selectionBounds.b;
        layoutParams.width = (int) selectionBounds.c;
        layoutParams.height = (int) selectionBounds.d;
        setLayoutParams(layoutParams);
        setRotation(e74Var.getRotation());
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
        c74 c74Var;
        int actionMasked = motionEvent.getActionMasked();
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        e74 e74Var = this.h;
        c74 c74Var2 = e74Var.H;
        z64 z64Var = e74Var.K;
        float[] fArr = e74Var.h0;
        float[] fArr2 = e74Var.g0;
        c74Var2.u(rawX, rawY, fArr2);
        boolean z3 = motionEvent.getPointerCount() > 1 && this.d == 3;
        if (z3) {
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
                float[] fArr3 = e74Var.i0;
                if (z) {
                    fArr3[0] = fArr2[0];
                    fArr3[1] = fArr2[1];
                } else {
                    fArr3[0] = (fArr2[0] + fArr[0]) / 2.0f;
                    fArr3[1] = (fArr2[1] + fArr[1]) / 2.0f;
                }
                if (e74Var.e0 != z) {
                    e74Var.b = fArr2[0];
                    e74Var.c = fArr2[1];
                    e74Var.d = fArr[0];
                    e74Var.e = fArr[1];
                    e74Var.f = fArr3[0];
                    e74Var.h = fArr3[1];
                    this.f = !z;
                    invalidate();
                }
                e74Var.e0 = z;
                float[] fArr4 = e74Var.i0;
                float f = fArr4[0];
                float f2 = fArr4[1];
                if (actionMasked == 0) {
                    if (actionMasked != 1) {
                        if (actionMasked == 2) {
                            int i = this.d;
                            if (i == 3) {
                                float[] fArr5 = e74Var.g0;
                                float f3 = fArr5[0];
                                float f4 = fArr5[1];
                                float[] fArr6 = e74Var.h0;
                                z2 = e74Var.c(f3, f4, fArr6[0], fArr6[1], z);
                            } else if (i != 0) {
                                float f5 = f - e74Var.b;
                                float f6 = f2 - e74Var.c;
                                if (e74Var.w || Math.abs(f5) > bm.M(2.0f) || Math.abs(f6) > bm.M(2.0f)) {
                                    if (!e74Var.w && (c74Var = e74Var.H) != null) {
                                        c74Var.x();
                                    }
                                    e74Var.w = true;
                                    bm.r(z64Var);
                                    int[] v = e74Var.H.v(e74Var);
                                    float a = b4f.a(v[0], v[1], e74Var.b, e74Var.c);
                                    float a2 = b4f.a(v[0], v[1], f, f2);
                                    float f7 = 0.0f;
                                    if (a > 0.0f) {
                                        e74Var.j(a2 / a);
                                    }
                                    int i2 = this.d;
                                    if (i2 == 1) {
                                        atan2 = Math.atan2(v[1] - f2, v[0] - f);
                                    } else {
                                        if (i2 == 2) {
                                            atan2 = Math.atan2(f2 - v[1], f - v[0]);
                                        }
                                        e74Var.f((float) Math.toDegrees(f7));
                                        e74Var.b = f;
                                        e74Var.c = f2;
                                    }
                                    f7 = (float) atan2;
                                    e74Var.f((float) Math.toDegrees(f7));
                                    e74Var.b = f;
                                    e74Var.c = f2;
                                }
                                z2 = true;
                            }
                        }
                        z2 = false;
                    }
                    e74Var.d(actionMasked == 3);
                    this.d = 0;
                    this.f = true;
                    invalidate();
                    z2 = true;
                } else {
                    e74Var.f0 = false;
                    int a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != 0) {
                        this.d = a3;
                        e74Var.b = fArr2[0];
                        e74Var.c = fArr2[1];
                        e74Var.f = f;
                        e74Var.h = f2;
                        e74Var.r = false;
                        e74Var.s = true;
                        if (getParent() instanceof x64) {
                            ((x64) getParent()).invalidate();
                        }
                        if (a3 == 3 && (e74Var instanceof rc9)) {
                            bm.g3(z64Var, ViewConfiguration.getLongPressTimeout());
                        }
                        z2 = true;
                    }
                    z2 = false;
                }
                e74Var.f0 = z;
                return !super.onTouchEvent(motionEvent) || z2;
            }
            e74Var.H.u(motionEvent.getRawX(1), motionEvent.getRawY(1), fArr);
        }
        z = z3;
        float[] fArr32 = e74Var.i0;
        if (z) {
        }
        if (e74Var.e0 != z) {
        }
        e74Var.e0 = z;
        float[] fArr42 = e74Var.i0;
        float f8 = fArr42[0];
        float f22 = fArr42[1];
        if (actionMasked == 0) {
        }
        e74Var.f0 = z;
        if (super.onTouchEvent(motionEvent)) {
        }
    }
}
