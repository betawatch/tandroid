// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.Arrays;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class onf extends View {
    public final Paint a;
    public final Paint b;
    private final Path c;
    public cn0 d;
    public nnf e;
    public int f;
    public boolean h;
    public float n;
    public float r;
    public long s;
    public int w;
    public int x;
    public final u8f y;

    public onf(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Path();
        this.w = -12566464;
        this.x = -13853712;
        this.y = new u8f(this, (byte) 24);
        vp1.r(paint, Paint.Style.STROKE, 1.6f);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    public int getSelectedShape() {
        return this.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float max;
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis();
        float min = this.s == 0 ? 0.016666668f : Math.min(0.033f, (uptimeMillis - r4) / 1000.0f);
        this.s = uptimeMillis;
        float f4 = this.h ? 1.0f : 0.0f;
        float f5 = this.r;
        float f6 = this.n;
        float f7 = ((((f4 - f6) * 273.39624f) - (26.455519f * f5)) * min) + f5;
        this.r = f7;
        float f8 = (f7 * min) + f6;
        this.n = f8;
        int i = 1;
        boolean z2 = Math.abs(f8 - f4) > 0.001f || Math.abs(this.r) > 0.01f;
        if (!z2) {
            this.n = f4;
            this.r = 0.0f;
        }
        float M = pm.M(44.0f);
        float f9 = 3.0f;
        float M2 = pm.M(3.0f);
        float M3 = ((pm.M(160.0f) - pm.M(44.0f)) * this.n) + pm.M(44.0f);
        float width = getWidth() - M2;
        float f10 = width - M3;
        float height = (getHeight() - M) / 2.0f;
        cn0 cn0Var = this.d;
        if (cn0Var != null) {
            cn0Var.s(M / 2.0f);
            f = 2.0f;
            this.d.setBounds((int) f10, (int) height, (int) width, (int) (height + M));
            this.d.draw(canvas);
        } else {
            f = 2.0f;
        }
        float f11 = M / f;
        float f12 = height + f11;
        float M4 = pm.M(34.0f);
        float M5 = pm.M(5.0f);
        float O = pm.O(8.7f);
        int i2 = 0;
        while (i2 < 2) {
            int i3 = 0;
            while (i3 < 4) {
                int i4 = i3 == this.f ? i : 0;
                if (i2 != i) {
                    i = 0;
                }
                if (i != i4) {
                    f2 = M3;
                } else {
                    f2 = M3;
                    int i5 = i4;
                    float B = c50.B(i3, f9, (M3 - (M5 * f)) - M4, (M4 / f) + f10 + M5);
                    float f13 = width - f11;
                    float f14 = this.n;
                    float f15 = ((B - f13) * f14) + f13;
                    if (i5 != 0) {
                        f3 = 0.0f;
                        max = 1.0f;
                    } else {
                        f3 = 0.0f;
                        max = Math.max(0.0f, Math.min(1.0f, (f14 * 1.4f) - 0.2f));
                    }
                    if (max > f3) {
                        z = z2;
                        nt9.c(this.c, nt9.c[i3], f15, f12, i3 == 2 ? 0.9f * O : O);
                        if (i5 != 0 && this.n > 0.02f) {
                            int i6 = this.x;
                            Paint paint = this.b;
                            paint.setColor(i6);
                            paint.setAlpha((int) (this.n * 255.0f));
                            canvas.drawPath(this.c, paint);
                        }
                        int i7 = this.w;
                        if (i5 != 0) {
                            i7 = en2.f(this.n, i7, this.x);
                        }
                        Paint paint2 = this.a;
                        paint2.setColor(i7);
                        paint2.setAlpha((int) (max * 255.0f));
                        canvas.drawPath(this.c, paint2);
                        i3++;
                        M3 = f2;
                        z2 = z;
                        i = 1;
                        f9 = 3.0f;
                    }
                }
                z = z2;
                i3++;
                M3 = f2;
                z2 = z;
                i = 1;
                f9 = 3.0f;
            }
            i2++;
            i = 1;
            f9 = 3.0f;
        }
        if (z2) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Typeface typeface = pm.a;
        float width = getWidth() - pm.M(3.0f);
        float M = ((pm.M(160.0f) - pm.M(44.0f)) * this.n) + pm.M(44.0f);
        if (motionEvent.getActionMasked() == 0) {
            if (motionEvent.getX() < (width - M) - pm.M(4.0f)) {
                return false;
            }
        } else if (motionEvent.getActionMasked() == 1) {
            if (this.h) {
                float M2 = pm.M(5.0f);
                int max = Math.max(0, Math.min(3, Math.round(((motionEvent.getX() - ((width - M) + M2)) / Math.max(1.0f, M - (M2 * 2.0f))) * 3.0f)));
                if (max != this.f) {
                    this.f = max;
                    nnf nnfVar = this.e;
                    if (nnfVar != null) {
                        b93 b93Var = (b93) nnfVar;
                        s sVar = (s) b93Var.a;
                        sVar.U1 = max;
                        kt9 kt9Var = sVar.W;
                        if (kt9Var != null) {
                            kt9Var.m.a = max;
                        }
                        gg7.g1().edit().putInt("vm_last_shape", max).apply();
                        s sVar2 = (s) b93Var.a;
                        if (!sVar2.Y1) {
                            Arrays.fill(sVar2.V1, 1.0f);
                            sVar2.Y1 = true;
                        }
                        sVar2.b2 = 0L;
                        if (!sVar2.X1) {
                            sVar2.X1 = true;
                            sVar2.postOnAnimation(sVar2.c2);
                        }
                    }
                    try {
                        performHapticFeedback(3);
                    } catch (Exception unused) {
                    }
                    removeCallbacks(this.y);
                    postDelayed(this.y, 2800L);
                } else {
                    setOpen(false);
                }
            } else {
                setOpen(true);
            }
            invalidate();
        }
        return true;
    }

    public void setGlass(cn0 cn0Var) {
        this.d = cn0Var;
        invalidate();
    }

    public void setListener(nnf nnfVar) {
        this.e = nnfVar;
    }

    public void setOpen(boolean z) {
        if (this.h != z) {
            this.h = z;
            u8f u8fVar = this.y;
            removeCallbacks(u8fVar);
            if (z) {
                postDelayed(u8fVar, 4000L);
            }
            this.s = 0L;
            invalidate();
            nnf nnfVar = this.e;
            if (nnfVar != null) {
                float M = pm.M(160.0f);
                s sVar = (s) ((b93) nnfVar).a;
                nve nveVar = sVar.L;
                float f = z ? -(M - pm.M(44.0f)) : 0.0f;
                nveVar.animate().translationXBy(0.0f).cancel();
                nveVar.animate().translationX(sVar.T1 + f).setDuration(380L).setInterpolator(t43.k).start();
            }
        }
    }

    public void setSelected(int i) {
        this.f = i;
        invalidate();
    }
}
