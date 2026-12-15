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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pg5 extends iwc {
    public float h0;
    public final /* synthetic */ ze2 i0;
    public final /* synthetic */ uh5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ sf5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ tg5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg5(tg5 tg5Var, Context context, ze2 ze2Var, uh5 uh5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, sf5 sf5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = tg5Var;
        this.i0 = ze2Var;
        this.j0 = uh5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = sf5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // iwc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // iwc
    public final void b() {
        int i;
        af2 af2Var;
        invalidate();
        tg5 tg5Var = this.t0;
        boolean z = tg5Var.s0;
        hwc hwcVar = this.d;
        if (!z && hwcVar.getAlpha() != 1.0f) {
            hwcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = tg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = tg5Var.x0.getAlpha();
            ImageView imageView2 = tg5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new nx4((Object) this, (byte) 7)).start();
            } else if (imageView2.getParent() != null) {
                tg5Var.a.removeView(tg5Var.x0);
            }
        }
        int i2 = hwcVar.f;
        if (i2 == 0 || (i = hwcVar.e) == 0 || (af2Var = tg5Var.x) == null) {
            return;
        }
        af2Var.a(i, i2, this.i0);
    }

    @Override // iwc, android.view.ViewGroup, android.view.View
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
        tg5 tg5Var = this.t0;
        x63 x63Var = tg5Var.u0;
        Drawable drawable = tg5Var.v0;
        pg5 pg5Var = tg5Var.a;
        ImageReceiver imageReceiver = tg5Var.l0;
        ny0 ny0Var = tg5Var.O;
        hwc hwcVar = this.d;
        boolean z = hwcVar.c.P;
        TextPaint textPaint = this.k0;
        ze2 ze2Var = this.i0;
        uh5 uh5Var = this.j0;
        if (!z || (!(hwcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || tg5Var.s0)) {
            float f9 = tg5Var.k0;
            if (f9 != 1.0f) {
                float f10 = f9 + 0.10666667f;
                tg5Var.k0 = f10;
                if (f10 > 1.0f) {
                    tg5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (tg5Var.q0 != null) {
                canvas.save();
                float f11 = this.a0;
                canvas.scale(f11, f11, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (tg5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    tg5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(tg5Var.q0, (getMeasuredWidth() - tg5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - tg5Var.q0.getHeight()) / 2.0f, tg5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(tg5Var.k0);
                imageReceiver.h(canvas, null);
            }
            af2 af2Var = tg5Var.x;
            if (af2Var == ze2Var.z) {
                if (tg5Var.b || !uh5Var.b) {
                    float M = bm.M(48.0f);
                    textPaint.setAlpha(ov7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (bm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + bm.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
            } else if (af2Var.b && af2Var.a.self) {
                if (ny0Var.getVisibility() != 0) {
                    ny0Var.setVisibility(0);
                    ny0Var.setScaleX(1.0f);
                    ny0Var.setScaleY(1.0f);
                }
                float f12 = tg5Var.y0 ? f2 : uh5Var.c;
                int M2 = bm.M(33.0f);
                if (tg5Var.r || tg5Var.b) {
                    f3 = 400.0f;
                    f4 = (int) zu2.f(bm.M(39.0f), uh5Var.c, bm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    f4 = (int) ((Math.max(1.0f - uh5Var.c, (tg5Var.h || tg5Var.f) ? uh5Var.n : f2) * bm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - f4) / 2;
                boolean z2 = tg5Var.h;
                float f13 = (z2 || tg5Var.f) ? uh5Var.n : f2;
                if (tg5Var.b) {
                    f5 = f12;
                } else {
                    f12 = tg5Var.r ? uh5Var.c : f13;
                    f5 = (z2 || tg5Var.f) ? uh5Var.n : uh5Var.c;
                }
                float f14 = f12;
                int M3 = (int) ((bm.M(17.0f) * f5) + ((((getMeasuredHeight() - f4) / 2) - bm.M(28.0f)) - (((((tg5Var.b || tg5Var.r) ? uh5Var.c : f2) * bm.M(74.0f)) + bm.M(17.0f)) * f14)));
                int i2 = M3 + f4;
                drawable.setBounds(measuredWidth, M3, measuredWidth + f4, i2);
                drawable.draw(canvas);
                float f15 = uh5Var.c;
                if (f15 > f2 || f13 > f2) {
                    float max = Math.max(f15, f13) * f14;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (tg5Var.r || tg5Var.b) {
                        ny0Var.setAlpha((1.0f - f13) * max);
                    } else {
                        ny0Var.setAlpha(0.0f);
                    }
                    i = i2;
                    canvas.drawText(this.n0, (f4 / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), bm.M(32.0f) + i2, textPaint2);
                } else {
                    ny0Var.setAlpha(f2);
                    i = i2;
                }
                ny0Var.setTranslationY(((bm.M(72.0f) + i) + tg5Var.p0) - this.O);
                ny0Var.setTranslationX(((getMeasuredWidth() - ny0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (uh5Var.c < 1.0f && f13 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f13)) * 255.0d));
                    canvas.save();
                    canvas.translate((f4 / 2.0f) + (measuredWidth - (bm.M(f3) / 2.0f)), bm.M(10.0f) + i);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
                tf1 tf1Var = this.q0.f4;
                Paint paint2 = tf1Var.c;
                Matrix matrix = tf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = tf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f16 = (j2 / 500.0f) + tf1Var.g;
                        tf1Var.g = f16;
                        if (f16 > 4.0f) {
                            tf1Var.g = 0.0f;
                            dl8 dl8Var = tf1Var.p;
                            if (dl8Var != null) {
                                dl8Var.run();
                            }
                        }
                        tf1Var.h = currentTimeMillis;
                    }
                } else {
                    tf1Var.h = currentTimeMillis;
                }
                float f17 = tf1Var.g;
                if (f17 <= 1.0f) {
                    int i3 = tf1Var.f;
                    matrix.setTranslate((((i3 + (r10 << 1)) * f17) - tf1Var.e) - tg5Var.getX(), 0.0f);
                    tf1Var.b.setLocalMatrix(matrix);
                    tf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = bm.P;
                    rectF.set(pg5Var.P, pg5Var.O, pg5Var.getMeasuredWidth() - pg5Var.P, pg5Var.getMeasuredHeight() - pg5Var.O);
                    canvas.drawRect(rectF, tf1Var.a);
                    if (tf1Var.k) {
                        if (tf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f18 = pg5Var.b;
                        canvas.drawRoundRect(rectF, f18, f18, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = tg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            tg5Var.x0.setScaleX(pg5Var.d.getScaleX());
            tg5Var.x0.setScaleY(pg5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - bm.M(80.0f);
        if (tg5Var.x != ze2Var.z) {
            canvas.save();
            if ((tg5Var.b || tg5Var.r) && !sf5.q5 && !sf5.r5) {
                measuredHeight = a37.z(1.0f, uh5Var.a0, bm.M(90.0f) * uh5Var.c, measuredHeight);
            }
            f6 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(tg5Var.E);
            canvas.restore();
        } else {
            f6 = 0.0f;
        }
        boolean z3 = tg5Var.s0;
        float f19 = tg5Var.t0;
        if (z3) {
            f7 = 1.0f;
            if (f19 != 1.0f) {
                float f20 = f19 + 0.064f;
                tg5Var.t0 = f20;
                if (f20 > 1.0f) {
                    tg5Var.t0 = 1.0f;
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
                tg5Var.t0 = f21;
                if (f21 < f6) {
                    tg5Var.t0 = f6;
                } else {
                    invalidate();
                }
            }
            f7 = 1.0f;
        }
        float f22 = tg5Var.t0;
        if (this.c0 != null) {
            float f23 = this.h0;
            float f24 = this.e0;
            f8 = (tg5Var.w0 * f24) + ((f7 - f24) * f23);
        } else {
            f8 = tg5Var.w0;
        }
        float f25 = f22 * f8;
        if (f25 > 0.0f) {
            float M4 = bm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (tg5Var.x == ze2Var.z) {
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
            x63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            x63Var.draw(canvas);
            canvas.restore();
            float f27 = f25 * uh5Var.c;
            if (f27 <= 0.0f || tg5Var.x == ze2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f27 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f26 + bm.M(16.0f), textPaint);
        }
    }

    @Override // iwc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        tg5 tg5Var = this.t0;
        if (!tg5Var.j0 || view != tg5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = tg5Var.e0;
        canvas.scale(f, f, tg5Var.f0, tg5Var.g0);
        canvas.translate(tg5Var.h0, tg5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // iwc
    public final void e() {
        super.e();
        tg5 tg5Var = this.t0;
        pg5 pg5Var = tg5Var.a;
        ImageView imageView = tg5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        tg5Var.x0.getLayoutParams().width = pg5Var.d.getMeasuredWidth();
        tg5Var.x0.getLayoutParams().height = pg5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        tg5 tg5Var = this.t0;
        tg5Var.Q = true;
        tg5Var.invalidate();
        tg5Var.Q = false;
    }

    @Override // iwc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        af2 af2Var;
        tg5 tg5Var = this.t0;
        pg5 pg5Var = tg5Var.a;
        boolean z2 = tg5Var.w;
        hwc hwcVar = this.d;
        if (z2 && tg5Var.R && hwcVar.f != 0 && hwcVar.e != 0) {
            if (tg5Var.h) {
                pg5Var.b0 = (byte) 1;
            } else if (tg5Var.b) {
                pg5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                pg5Var.b0 = (byte) 0;
            } else if (tg5Var.x.b) {
                pg5Var.b0 = (byte) 1;
            } else {
                pg5Var.b0 = (byte) 2;
            }
            tg5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = hwcVar.f;
        if (i6 == 0 || (i5 = hwcVar.e) == 0 || (af2Var = tg5Var.x) == null) {
            return;
        }
        af2Var.a(i5, i6, this.i0);
    }

    @Override // iwc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
