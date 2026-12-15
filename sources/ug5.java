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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ug5 extends vwc {
    public float h0;
    public final /* synthetic */ ze2 i0;
    public final /* synthetic */ zh5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ xf5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ yg5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug5(yg5 yg5Var, Context context, ze2 ze2Var, zh5 zh5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, xf5 xf5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = yg5Var;
        this.i0 = ze2Var;
        this.j0 = zh5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = xf5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // vwc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // vwc
    public final void b() {
        int i;
        af2 af2Var;
        invalidate();
        yg5 yg5Var = this.t0;
        boolean z = yg5Var.s0;
        uwc uwcVar = this.d;
        if (!z && uwcVar.getAlpha() != 1.0f) {
            uwcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = yg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = yg5Var.x0.getAlpha();
            ImageView imageView2 = yg5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new sx4((Object) this, (byte) 7)).start();
            } else if (imageView2.getParent() != null) {
                yg5Var.a.removeView(yg5Var.x0);
            }
        }
        int i2 = uwcVar.f;
        if (i2 == 0 || (i = uwcVar.e) == 0 || (af2Var = yg5Var.x) == null) {
            return;
        }
        af2Var.a(i, i2, this.i0);
    }

    @Override // vwc, android.view.ViewGroup, android.view.View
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
        yg5 yg5Var = this.t0;
        x63 x63Var = yg5Var.u0;
        Drawable drawable = yg5Var.v0;
        ug5 ug5Var = yg5Var.a;
        ImageReceiver imageReceiver = yg5Var.l0;
        ny0 ny0Var = yg5Var.O;
        uwc uwcVar = this.d;
        boolean z = uwcVar.c.P;
        TextPaint textPaint = this.k0;
        ze2 ze2Var = this.i0;
        zh5 zh5Var = this.j0;
        if (!z || (!(uwcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || yg5Var.s0)) {
            float f9 = yg5Var.k0;
            if (f9 != 1.0f) {
                float f10 = f9 + 0.10666667f;
                yg5Var.k0 = f10;
                if (f10 > 1.0f) {
                    yg5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (yg5Var.q0 != null) {
                canvas.save();
                float f11 = this.a0;
                canvas.scale(f11, f11, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (yg5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    yg5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(yg5Var.q0, (getMeasuredWidth() - yg5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - yg5Var.q0.getHeight()) / 2.0f, yg5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(yg5Var.k0);
                imageReceiver.h(canvas, null);
            }
            af2 af2Var = yg5Var.x;
            if (af2Var == ze2Var.z) {
                if (yg5Var.b || !zh5Var.b) {
                    float M = bm.M(48.0f);
                    textPaint.setAlpha(uv7.d4);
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
                float f12 = yg5Var.y0 ? f2 : zh5Var.c;
                int M2 = bm.M(33.0f);
                if (yg5Var.r || yg5Var.b) {
                    f3 = 400.0f;
                    f4 = (int) zu2.f(bm.M(39.0f), zh5Var.c, bm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    f4 = (int) ((Math.max(1.0f - zh5Var.c, (yg5Var.h || yg5Var.f) ? zh5Var.n : f2) * bm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - f4) / 2;
                boolean z2 = yg5Var.h;
                float f13 = (z2 || yg5Var.f) ? zh5Var.n : f2;
                if (yg5Var.b) {
                    f5 = f12;
                } else {
                    f12 = yg5Var.r ? zh5Var.c : f13;
                    f5 = (z2 || yg5Var.f) ? zh5Var.n : zh5Var.c;
                }
                float f14 = f12;
                int M3 = (int) ((bm.M(17.0f) * f5) + ((((getMeasuredHeight() - f4) / 2) - bm.M(28.0f)) - (((((yg5Var.b || yg5Var.r) ? zh5Var.c : f2) * bm.M(74.0f)) + bm.M(17.0f)) * f14)));
                int i2 = M3 + f4;
                drawable.setBounds(measuredWidth, M3, measuredWidth + f4, i2);
                drawable.draw(canvas);
                float f15 = zh5Var.c;
                if (f15 > f2 || f13 > f2) {
                    float max = Math.max(f15, f13) * f14;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (yg5Var.r || yg5Var.b) {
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
                ny0Var.setTranslationY(((bm.M(72.0f) + i) + yg5Var.p0) - this.O);
                ny0Var.setTranslationX(((getMeasuredWidth() - ny0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (zh5Var.c < 1.0f && f13 < 1.0f) {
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
                            il8 il8Var = tf1Var.p;
                            if (il8Var != null) {
                                il8Var.run();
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
                    matrix.setTranslate((((i3 + (r10 << 1)) * f17) - tf1Var.e) - yg5Var.getX(), 0.0f);
                    tf1Var.b.setLocalMatrix(matrix);
                    tf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = bm.P;
                    rectF.set(ug5Var.P, ug5Var.O, ug5Var.getMeasuredWidth() - ug5Var.P, ug5Var.getMeasuredHeight() - ug5Var.O);
                    canvas.drawRect(rectF, tf1Var.a);
                    if (tf1Var.k) {
                        if (tf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f18 = ug5Var.b;
                        canvas.drawRoundRect(rectF, f18, f18, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = yg5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            yg5Var.x0.setScaleX(ug5Var.d.getScaleX());
            yg5Var.x0.setScaleY(ug5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - bm.M(80.0f);
        if (yg5Var.x != ze2Var.z) {
            canvas.save();
            if ((yg5Var.b || yg5Var.r) && !xf5.q5 && !xf5.r5) {
                measuredHeight = g37.z(1.0f, zh5Var.a0, bm.M(90.0f) * zh5Var.c, measuredHeight);
            }
            f6 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(yg5Var.E);
            canvas.restore();
        } else {
            f6 = 0.0f;
        }
        boolean z3 = yg5Var.s0;
        float f19 = yg5Var.t0;
        if (z3) {
            f7 = 1.0f;
            if (f19 != 1.0f) {
                float f20 = f19 + 0.064f;
                yg5Var.t0 = f20;
                if (f20 > 1.0f) {
                    yg5Var.t0 = 1.0f;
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
                yg5Var.t0 = f21;
                if (f21 < f6) {
                    yg5Var.t0 = f6;
                } else {
                    invalidate();
                }
            }
            f7 = 1.0f;
        }
        float f22 = yg5Var.t0;
        if (this.c0 != null) {
            float f23 = this.h0;
            float f24 = this.e0;
            f8 = (yg5Var.w0 * f24) + ((f7 - f24) * f23);
        } else {
            f8 = yg5Var.w0;
        }
        float f25 = f22 * f8;
        if (f25 > 0.0f) {
            float M4 = bm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (yg5Var.x == ze2Var.z) {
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
            float f27 = f25 * zh5Var.c;
            if (f27 <= 0.0f || yg5Var.x == ze2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f27 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f26 + bm.M(16.0f), textPaint);
        }
    }

    @Override // vwc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yg5 yg5Var = this.t0;
        if (!yg5Var.j0 || view != yg5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = yg5Var.e0;
        canvas.scale(f, f, yg5Var.f0, yg5Var.g0);
        canvas.translate(yg5Var.h0, yg5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // vwc
    public final void e() {
        super.e();
        yg5 yg5Var = this.t0;
        ug5 ug5Var = yg5Var.a;
        ImageView imageView = yg5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        yg5Var.x0.getLayoutParams().width = ug5Var.d.getMeasuredWidth();
        yg5Var.x0.getLayoutParams().height = ug5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        yg5 yg5Var = this.t0;
        yg5Var.Q = true;
        yg5Var.invalidate();
        yg5Var.Q = false;
    }

    @Override // vwc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        af2 af2Var;
        yg5 yg5Var = this.t0;
        ug5 ug5Var = yg5Var.a;
        boolean z2 = yg5Var.w;
        uwc uwcVar = this.d;
        if (z2 && yg5Var.R && uwcVar.f != 0 && uwcVar.e != 0) {
            if (yg5Var.h) {
                ug5Var.b0 = (byte) 1;
            } else if (yg5Var.b) {
                ug5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                ug5Var.b0 = (byte) 0;
            } else if (yg5Var.x.b) {
                ug5Var.b0 = (byte) 1;
            } else {
                ug5Var.b0 = (byte) 2;
            }
            yg5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = uwcVar.f;
        if (i6 == 0 || (i5 = uwcVar.e) == 0 || (af2Var = yg5Var.x) == null) {
            return;
        }
        af2Var.a(i5, i6, this.i0);
    }

    @Override // vwc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
