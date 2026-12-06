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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class pe5 extends guc {
    public float h0;
    public final /* synthetic */ qe2 i0;
    public final /* synthetic */ vf5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ td5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ te5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe5(te5 te5Var, Context context, qe2 qe2Var, vf5 vf5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, td5 td5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = te5Var;
        this.i0 = qe2Var;
        this.j0 = vf5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = td5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // guc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // guc
    public final void b() {
        int i;
        re2 re2Var;
        invalidate();
        te5 te5Var = this.t0;
        boolean z = te5Var.s0;
        fuc fucVar = this.d;
        if (!z && fucVar.getAlpha() != 1.0f) {
            fucVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = te5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = te5Var.x0.getAlpha();
            ImageView imageView2 = te5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new xw4((Object) this, (byte) 4)).start();
            } else if (imageView2.getParent() != null) {
                te5Var.a.removeView(te5Var.x0);
            }
        }
        int i2 = fucVar.f;
        if (i2 == 0 || (i = fucVar.e) == 0 || (re2Var = te5Var.x) == null) {
            return;
        }
        re2Var.a(i, i2, this.i0);
    }

    @Override // guc, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int g;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        te5 te5Var = this.t0;
        f63 f63Var = te5Var.u0;
        Drawable drawable = te5Var.v0;
        pe5 pe5Var = te5Var.a;
        ImageReceiver imageReceiver = te5Var.l0;
        iy0 iy0Var = te5Var.O;
        fuc fucVar = this.d;
        boolean z = fucVar.c.P;
        TextPaint textPaint = this.k0;
        qe2 qe2Var = this.i0;
        vf5 vf5Var = this.j0;
        if (!z || (!(fucVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || te5Var.s0)) {
            float f8 = te5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                te5Var.k0 = f9;
                if (f9 > 1.0f) {
                    te5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (te5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (te5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    te5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(te5Var.q0, (getMeasuredWidth() - te5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - te5Var.q0.getHeight()) / 2.0f, te5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(te5Var.k0);
                imageReceiver.h(canvas, null);
            }
            re2 re2Var = te5Var.x;
            if (re2Var == qe2Var.z) {
                if (te5Var.b || !vf5Var.b) {
                    float M = ul.M(48.0f);
                    textPaint.setAlpha(yt7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (ul.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + ul.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (iy0Var.getVisibility() != 4) {
                    iy0Var.setVisibility(4);
                }
            } else if (re2Var.b && re2Var.a.self) {
                if (iy0Var.getVisibility() != 0) {
                    iy0Var.setVisibility(0);
                    iy0Var.setScaleX(1.0f);
                    iy0Var.setScaleY(1.0f);
                }
                float f11 = te5Var.y0 ? f2 : vf5Var.c;
                int M2 = ul.M(33.0f);
                if (te5Var.r || te5Var.b) {
                    f3 = 400.0f;
                    g = (int) gu2.g(ul.M(39.0f), vf5Var.c, ul.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    g = (int) ((Math.max(1.0f - vf5Var.c, (te5Var.h || te5Var.f) ? vf5Var.n : f2) * ul.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - g) / 2;
                boolean z2 = te5Var.h;
                float f12 = (z2 || te5Var.f) ? vf5Var.n : f2;
                if (te5Var.b) {
                    f4 = f11;
                } else {
                    f11 = te5Var.r ? vf5Var.c : f12;
                    f4 = (z2 || te5Var.f) ? vf5Var.n : vf5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((ul.M(17.0f) * f4) + ((((getMeasuredHeight() - g) / 2) - ul.M(28.0f)) - (((((te5Var.b || te5Var.r) ? vf5Var.c : f2) * ul.M(74.0f)) + ul.M(17.0f)) * f13)));
                int i2 = M3 + g;
                drawable.setBounds(measuredWidth, M3, measuredWidth + g, i2);
                drawable.draw(canvas);
                float f14 = vf5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (te5Var.r || te5Var.b) {
                        iy0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        iy0Var.setAlpha(0.0f);
                    }
                    i = i2;
                    canvas.drawText(this.n0, (g / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), ul.M(32.0f) + i2, textPaint2);
                } else {
                    iy0Var.setAlpha(f2);
                    i = i2;
                }
                iy0Var.setTranslationY(((ul.M(72.0f) + i) + te5Var.p0) - this.O);
                iy0Var.setTranslationX(((getMeasuredWidth() - iy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (vf5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((g / 2.0f) + (measuredWidth - (ul.M(f3) / 2.0f)), ul.M(10.0f) + i);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (iy0Var.getVisibility() != 4) {
                    iy0Var.setVisibility(4);
                }
                mf1 mf1Var = this.q0.f4;
                Paint paint2 = mf1Var.c;
                Matrix matrix = mf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = mf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + mf1Var.g;
                        mf1Var.g = f15;
                        if (f15 > 4.0f) {
                            mf1Var.g = 0.0f;
                            dk8 dk8Var = mf1Var.p;
                            if (dk8Var != null) {
                                dk8Var.run();
                            }
                        }
                        mf1Var.h = currentTimeMillis;
                    }
                } else {
                    mf1Var.h = currentTimeMillis;
                }
                float f16 = mf1Var.g;
                if (f16 <= 1.0f) {
                    int i3 = mf1Var.f;
                    matrix.setTranslate((((i3 + (r10 << 1)) * f16) - mf1Var.e) - te5Var.getX(), 0.0f);
                    mf1Var.b.setLocalMatrix(matrix);
                    mf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = ul.P;
                    rectF.set(pe5Var.P, pe5Var.O, pe5Var.getMeasuredWidth() - pe5Var.P, pe5Var.getMeasuredHeight() - pe5Var.O);
                    canvas.drawRect(rectF, mf1Var.a);
                    if (mf1Var.k) {
                        if (mf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = pe5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = te5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            te5Var.x0.setScaleX(pe5Var.d.getScaleX());
            te5Var.x0.setScaleY(pe5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - ul.M(80.0f);
        if (te5Var.x != qe2Var.z) {
            canvas.save();
            if ((te5Var.b || te5Var.r) && !td5.q5 && !td5.r5) {
                measuredHeight = ez6.B(1.0f, vf5Var.a0, ul.M(90.0f) * vf5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(te5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = te5Var.s0;
        float f18 = te5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                te5Var.t0 = f19;
                if (f19 > 1.0f) {
                    te5Var.t0 = 1.0f;
                } else {
                    invalidate();
                }
            }
        } else {
            if (f18 == f5) {
                return;
            }
            if (f18 != f5) {
                float f20 = f18 - 0.064f;
                te5Var.t0 = f20;
                if (f20 < f5) {
                    te5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = te5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (te5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = te5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = ul.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (te5Var.x == qe2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = ul.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            f63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            f63Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * vf5Var.c;
            if (f26 <= 0.0f || te5Var.x == qe2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + ul.M(16.0f), textPaint);
        }
    }

    @Override // guc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        te5 te5Var = this.t0;
        if (!te5Var.j0 || view != te5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = te5Var.e0;
        canvas.scale(f, f, te5Var.f0, te5Var.g0);
        canvas.translate(te5Var.h0, te5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // guc
    public final void e() {
        super.e();
        te5 te5Var = this.t0;
        pe5 pe5Var = te5Var.a;
        ImageView imageView = te5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        te5Var.x0.getLayoutParams().width = pe5Var.d.getMeasuredWidth();
        te5Var.x0.getLayoutParams().height = pe5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        te5 te5Var = this.t0;
        te5Var.Q = true;
        te5Var.invalidate();
        te5Var.Q = false;
    }

    @Override // guc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        re2 re2Var;
        te5 te5Var = this.t0;
        pe5 pe5Var = te5Var.a;
        boolean z2 = te5Var.w;
        fuc fucVar = this.d;
        if (z2 && te5Var.R && fucVar.f != 0 && fucVar.e != 0) {
            if (te5Var.h) {
                pe5Var.b0 = (byte) 1;
            } else if (te5Var.b) {
                pe5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                pe5Var.b0 = (byte) 0;
            } else if (te5Var.x.b) {
                pe5Var.b0 = (byte) 1;
            } else {
                pe5Var.b0 = (byte) 2;
            }
            te5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = fucVar.f;
        if (i6 == 0 || (i5 = fucVar.e) == 0 || (re2Var = te5Var.x) == null) {
            return;
        }
        re2Var.a(i5, i6, this.i0);
    }

    @Override // guc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
