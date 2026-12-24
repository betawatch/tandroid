// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.TextureView;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fh5 extends c0d {
    public float h0;
    public final /* synthetic */ ze2 i0;
    public final /* synthetic */ ki5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ jg5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ jh5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh5(jh5 jh5Var, Context context, ze2 ze2Var, ki5 ki5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, jg5 jg5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = jh5Var;
        this.i0 = ze2Var;
        this.j0 = ki5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = jg5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // c0d
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // c0d
    public final void b() {
        int i;
        af2 af2Var;
        invalidate();
        jh5 jh5Var = this.t0;
        boolean z = jh5Var.s0;
        b0d b0dVar = this.d;
        if (!z && b0dVar.getAlpha() != 1.0f) {
            b0dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = jh5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = jh5Var.x0.getAlpha();
            ImageView imageView2 = jh5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new xx4((Object) this, (byte) 7)).start();
            } else if (imageView2.getParent() != null) {
                jh5Var.a.removeView(jh5Var.x0);
            }
        }
        int i2 = b0dVar.f;
        if (i2 == 0 || (i = b0dVar.e) == 0 || (af2Var = jh5Var.x) == null) {
            return;
        }
        af2Var.a(i, i2, this.i0);
    }

    @Override // c0d, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int f4;
        float f5;
        int i;
        float f6;
        float f7;
        float f8;
        jh5 jh5Var = this.t0;
        s63 s63Var = jh5Var.u0;
        Drawable drawable = jh5Var.v0;
        fh5 fh5Var = jh5Var.a;
        ImageReceiver imageReceiver = jh5Var.l0;
        jy0 jy0Var = jh5Var.O;
        b0d b0dVar = this.d;
        boolean z = b0dVar.c.P;
        TextPaint textPaint = this.k0;
        ze2 ze2Var = this.i0;
        ki5 ki5Var = this.j0;
        if (!z || (!(b0dVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || jh5Var.s0)) {
            float f9 = jh5Var.k0;
            if (f9 != 1.0f) {
                float f10 = f9 + 0.10666667f;
                jh5Var.k0 = f10;
                if (f10 > 1.0f) {
                    jh5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (jh5Var.q0 != null) {
                canvas.save();
                float f11 = this.a0;
                canvas.scale(f11, f11, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (jh5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    jh5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(jh5Var.q0, (getMeasuredWidth() - jh5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - jh5Var.q0.getHeight()) / 2.0f, jh5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.g0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(jh5Var.k0);
                imageReceiver.g(canvas);
            }
            af2 af2Var = jh5Var.x;
            if (af2Var == ze2Var.z) {
                if (jh5Var.b || !ki5Var.b) {
                    float M = bm.M(48.0f);
                    textPaint.setAlpha(xw7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (bm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + bm.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (jy0Var.getVisibility() != 4) {
                    jy0Var.setVisibility(4);
                }
            } else if (af2Var.b && af2Var.a.self) {
                if (jy0Var.getVisibility() != 0) {
                    jy0Var.setVisibility(0);
                    jy0Var.setScaleX(1.0f);
                    jy0Var.setScaleY(1.0f);
                }
                float f12 = jh5Var.y0 ? f2 : ki5Var.c;
                int M2 = bm.M(33.0f);
                if (jh5Var.r || jh5Var.b) {
                    f3 = 400.0f;
                    f4 = (int) xu2.f(bm.M(39.0f), ki5Var.c, bm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    f4 = (int) ((Math.max(1.0f - ki5Var.c, (jh5Var.h || jh5Var.f) ? ki5Var.n : f2) * bm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - f4) / 2;
                boolean z2 = jh5Var.h;
                float f13 = (z2 || jh5Var.f) ? ki5Var.n : f2;
                if (jh5Var.b) {
                    f5 = f12;
                } else {
                    f12 = jh5Var.r ? ki5Var.c : f13;
                    f5 = (z2 || jh5Var.f) ? ki5Var.n : ki5Var.c;
                }
                float f14 = f12;
                int M3 = (int) ((bm.M(17.0f) * f5) + ((((getMeasuredHeight() - f4) / 2) - bm.M(28.0f)) - (((((jh5Var.b || jh5Var.r) ? ki5Var.c : f2) * bm.M(74.0f)) + bm.M(17.0f)) * f14)));
                int i2 = M3 + f4;
                drawable.setBounds(measuredWidth, M3, measuredWidth + f4, i2);
                drawable.draw(canvas);
                float f15 = ki5Var.c;
                if (f15 > f2 || f13 > f2) {
                    float max = Math.max(f15, f13) * f14;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (jh5Var.r || jh5Var.b) {
                        jy0Var.setAlpha((1.0f - f13) * max);
                    } else {
                        jy0Var.setAlpha(0.0f);
                    }
                    i = i2;
                    canvas.drawText(this.n0, (f4 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), bm.M(32.0f) + i2, textPaint2);
                } else {
                    jy0Var.setAlpha(f2);
                    i = i2;
                }
                jy0Var.setTranslationY(((bm.M(72.0f) + i) + jh5Var.p0) - this.O);
                jy0Var.setTranslationX(((getMeasuredWidth() - jy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (ki5Var.c < 1.0f && f13 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f13)) * 255.0d));
                    canvas.save();
                    canvas.translate((f4 / 2.0f) + (measuredWidth - (bm.M(f3) / 2.0f)), bm.M(10.0f) + i);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (jy0Var.getVisibility() != 4) {
                    jy0Var.setVisibility(4);
                }
                qf1 qf1Var = this.q0.f4;
                Paint paint2 = qf1Var.c;
                Matrix matrix = qf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = qf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f16 = (j2 / 500.0f) + qf1Var.g;
                        qf1Var.g = f16;
                        if (f16 > 4.0f) {
                            qf1Var.g = 0.0f;
                            zu8 zu8Var = qf1Var.p;
                            if (zu8Var != null) {
                                zu8Var.run();
                            }
                        }
                        qf1Var.h = currentTimeMillis;
                    }
                } else {
                    qf1Var.h = currentTimeMillis;
                }
                float f17 = qf1Var.g;
                if (f17 <= 1.0f) {
                    int i3 = qf1Var.f;
                    matrix.setTranslate((((i3 + (r10 << 1)) * f17) - qf1Var.e) - jh5Var.getX(), 0.0f);
                    qf1Var.b.setLocalMatrix(matrix);
                    qf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = bm.P;
                    rectF.set(fh5Var.P, fh5Var.O, fh5Var.getMeasuredWidth() - fh5Var.P, fh5Var.getMeasuredHeight() - fh5Var.O);
                    canvas.drawRect(rectF, qf1Var.a);
                    if (qf1Var.k) {
                        if (qf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f18 = fh5Var.b;
                        canvas.drawRoundRect(rectF, f18, f18, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = jh5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            jh5Var.x0.setScaleX(fh5Var.d.getScaleX());
            jh5Var.x0.setScaleY(fh5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - bm.M(80.0f);
        if (jh5Var.x != ze2Var.z) {
            canvas.save();
            if ((jh5Var.b || jh5Var.r) && !jg5.q5 && !jg5.r5) {
                measuredHeight = j47.z(1.0f, ki5Var.a0, bm.M(90.0f) * ki5Var.c, measuredHeight);
            }
            f6 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(jh5Var.E);
            canvas.restore();
        } else {
            f6 = 0.0f;
        }
        boolean z3 = jh5Var.s0;
        float f19 = jh5Var.t0;
        if (z3) {
            f7 = 1.0f;
            if (f19 != 1.0f) {
                float f20 = f19 + 0.064f;
                jh5Var.t0 = f20;
                if (f20 > 1.0f) {
                    jh5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else {
            if (f19 == f6) {
                return;
            }
            if (f19 != f6) {
                float f21 = f19 - 0.064f;
                jh5Var.t0 = f21;
                if (f21 < f6) {
                    jh5Var.t0 = f6;
                } else {
                    invalidate();
                }
            }
            f7 = 1.0f;
        }
        float f22 = jh5Var.t0;
        if (this.c0 != null) {
            float f23 = this.h0;
            float f24 = this.e0;
            f8 = (jh5Var.w0 * f24) + ((f7 - f24) * f23);
        } else {
            f8 = jh5Var.w0;
        }
        float f25 = f22 * f8;
        if (f25 > 0.0f) {
            float M4 = bm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (jh5Var.x == ze2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = bm.P;
            float f26 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f26);
            if (f25 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f25 * f), 31);
            } else {
                canvas.save();
            }
            s63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            s63Var.draw(canvas);
            canvas.restore();
            float f27 = f25 * ki5Var.c;
            if (f27 <= 0.0f || jh5Var.x == ze2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f27 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f26 + bm.M(16.0f), textPaint);
        }
    }

    @Override // c0d, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jh5 jh5Var = this.t0;
        if (!jh5Var.j0 || view != jh5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = jh5Var.e0;
        canvas.scale(f, f, jh5Var.f0, jh5Var.g0);
        canvas.translate(jh5Var.h0, jh5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // c0d
    public final void e() {
        super.e();
        jh5 jh5Var = this.t0;
        fh5 fh5Var = jh5Var.a;
        ImageView imageView = jh5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        jh5Var.x0.getLayoutParams().width = fh5Var.d.getMeasuredWidth();
        jh5Var.x0.getLayoutParams().height = fh5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        jh5 jh5Var = this.t0;
        jh5Var.Q = true;
        jh5Var.invalidate();
        jh5Var.Q = false;
    }

    @Override // c0d, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        af2 af2Var;
        jh5 jh5Var = this.t0;
        fh5 fh5Var = jh5Var.a;
        boolean z2 = jh5Var.w;
        b0d b0dVar = this.d;
        if (z2 && jh5Var.R && b0dVar.f != 0 && b0dVar.e != 0) {
            if (jh5Var.h) {
                fh5Var.b0 = (byte) 1;
            } else if (jh5Var.b) {
                fh5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                fh5Var.b0 = (byte) 0;
            } else if (jh5Var.x.b) {
                fh5Var.b0 = (byte) 1;
            } else {
                fh5Var.b0 = (byte) 2;
            }
            jh5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = b0dVar.f;
        if (i6 == 0 || (i5 = b0dVar.e) == 0 || (af2Var = jh5Var.x) == null) {
            return;
        }
        af2Var.a(i5, i6, this.i0);
    }

    @Override // c0d, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
