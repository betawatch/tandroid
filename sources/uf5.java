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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uf5 extends yuc {
    public float h0;
    public final /* synthetic */ ue2 i0;
    public final /* synthetic */ zg5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ xe5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ yf5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf5(yf5 yf5Var, Context context, ue2 ue2Var, zg5 zg5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, xe5 xe5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = yf5Var;
        this.i0 = ue2Var;
        this.j0 = zg5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = xe5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // yuc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // yuc
    public final void b() {
        int i;
        ve2 ve2Var;
        invalidate();
        yf5 yf5Var = this.t0;
        boolean z = yf5Var.s0;
        xuc xucVar = this.d;
        if (!z && xucVar.getAlpha() != 1.0f) {
            xucVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = yf5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = yf5Var.x0.getAlpha();
            ImageView imageView2 = yf5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new cx4((Object) this, (byte) 6)).start();
            } else if (imageView2.getParent() != null) {
                yf5Var.a.removeView(yf5Var.x0);
            }
        }
        int i2 = xucVar.f;
        if (i2 == 0 || (i = xucVar.e) == 0 || (ve2Var = yf5Var.x) == null) {
            return;
        }
        ve2Var.a(i, i2, this.i0);
    }

    @Override // yuc, android.view.ViewGroup, android.view.View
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
        yf5 yf5Var = this.t0;
        l63 l63Var = yf5Var.u0;
        Drawable drawable = yf5Var.v0;
        uf5 uf5Var = yf5Var.a;
        ImageReceiver imageReceiver = yf5Var.l0;
        ny0 ny0Var = yf5Var.O;
        xuc xucVar = this.d;
        boolean z = xucVar.c.P;
        TextPaint textPaint = this.k0;
        ue2 ue2Var = this.i0;
        zg5 zg5Var = this.j0;
        if (!z || (!(xucVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || yf5Var.s0)) {
            float f8 = yf5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                yf5Var.k0 = f9;
                if (f9 > 1.0f) {
                    yf5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (yf5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (yf5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    yf5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(yf5Var.q0, (getMeasuredWidth() - yf5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - yf5Var.q0.getHeight()) / 2.0f, yf5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(yf5Var.k0);
                imageReceiver.h(canvas, null);
            }
            ve2 ve2Var = yf5Var.x;
            if (ve2Var == ue2Var.z) {
                if (yf5Var.b || !zg5Var.b) {
                    float M = bm.M(48.0f);
                    textPaint.setAlpha(dv7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (bm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + bm.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
            } else if (ve2Var.b && ve2Var.a.self) {
                if (ny0Var.getVisibility() != 0) {
                    ny0Var.setVisibility(0);
                    ny0Var.setScaleX(1.0f);
                    ny0Var.setScaleY(1.0f);
                }
                float f11 = yf5Var.y0 ? f2 : zg5Var.c;
                int M2 = bm.M(33.0f);
                if (yf5Var.r || yf5Var.b) {
                    f3 = 400.0f;
                    g = (int) lu2.g(bm.M(39.0f), zg5Var.c, bm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    g = (int) ((Math.max(1.0f - zg5Var.c, (yf5Var.h || yf5Var.f) ? zg5Var.n : f2) * bm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - g) / 2;
                boolean z2 = yf5Var.h;
                float f12 = (z2 || yf5Var.f) ? zg5Var.n : f2;
                if (yf5Var.b) {
                    f4 = f11;
                } else {
                    f11 = yf5Var.r ? zg5Var.c : f12;
                    f4 = (z2 || yf5Var.f) ? zg5Var.n : zg5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((bm.M(17.0f) * f4) + ((((getMeasuredHeight() - g) / 2) - bm.M(28.0f)) - (((((yf5Var.b || yf5Var.r) ? zg5Var.c : f2) * bm.M(74.0f)) + bm.M(17.0f)) * f13)));
                int i2 = M3 + g;
                drawable.setBounds(measuredWidth, M3, measuredWidth + g, i2);
                drawable.draw(canvas);
                float f14 = zg5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (yf5Var.r || yf5Var.b) {
                        ny0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        ny0Var.setAlpha(0.0f);
                    }
                    i = i2;
                    canvas.drawText(this.n0, (g / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), bm.M(32.0f) + i2, textPaint2);
                } else {
                    ny0Var.setAlpha(f2);
                    i = i2;
                }
                ny0Var.setTranslationY(((bm.M(72.0f) + i) + yf5Var.p0) - this.O);
                ny0Var.setTranslationX(((getMeasuredWidth() - ny0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (zg5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((g / 2.0f) + (measuredWidth - (bm.M(f3) / 2.0f)), bm.M(10.0f) + i);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ny0Var.getVisibility() != 4) {
                    ny0Var.setVisibility(4);
                }
                qf1 qf1Var = this.q0.f4;
                Paint paint2 = qf1Var.c;
                Matrix matrix = qf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = qf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + qf1Var.g;
                        qf1Var.g = f15;
                        if (f15 > 4.0f) {
                            qf1Var.g = 0.0f;
                            mk8 mk8Var = qf1Var.p;
                            if (mk8Var != null) {
                                mk8Var.run();
                            }
                        }
                        qf1Var.h = currentTimeMillis;
                    }
                } else {
                    qf1Var.h = currentTimeMillis;
                }
                float f16 = qf1Var.g;
                if (f16 <= 1.0f) {
                    int i3 = qf1Var.f;
                    matrix.setTranslate((((i3 + (r10 << 1)) * f16) - qf1Var.e) - yf5Var.getX(), 0.0f);
                    qf1Var.b.setLocalMatrix(matrix);
                    qf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = bm.P;
                    rectF.set(uf5Var.P, uf5Var.O, uf5Var.getMeasuredWidth() - uf5Var.P, uf5Var.getMeasuredHeight() - uf5Var.O);
                    canvas.drawRect(rectF, qf1Var.a);
                    if (qf1Var.k) {
                        if (qf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = uf5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = yf5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            yf5Var.x0.setScaleX(uf5Var.d.getScaleX());
            yf5Var.x0.setScaleY(uf5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - bm.M(80.0f);
        if (yf5Var.x != ue2Var.z) {
            canvas.save();
            if ((yf5Var.b || yf5Var.r) && !xe5.q5 && !xe5.r5) {
                measuredHeight = j07.B(1.0f, zg5Var.a0, bm.M(90.0f) * zg5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(yf5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = yf5Var.s0;
        float f18 = yf5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                yf5Var.t0 = f19;
                if (f19 > 1.0f) {
                    yf5Var.t0 = 1.0f;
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
                yf5Var.t0 = f20;
                if (f20 < f5) {
                    yf5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = yf5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (yf5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = yf5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = bm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (yf5Var.x == ue2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = bm.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            l63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            l63Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * zg5Var.c;
            if (f26 <= 0.0f || yf5Var.x == ue2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + bm.M(16.0f), textPaint);
        }
    }

    @Override // yuc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yf5 yf5Var = this.t0;
        if (!yf5Var.j0 || view != yf5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = yf5Var.e0;
        canvas.scale(f, f, yf5Var.f0, yf5Var.g0);
        canvas.translate(yf5Var.h0, yf5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // yuc
    public final void e() {
        super.e();
        yf5 yf5Var = this.t0;
        uf5 uf5Var = yf5Var.a;
        ImageView imageView = yf5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        yf5Var.x0.getLayoutParams().width = uf5Var.d.getMeasuredWidth();
        yf5Var.x0.getLayoutParams().height = uf5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        yf5 yf5Var = this.t0;
        yf5Var.Q = true;
        yf5Var.invalidate();
        yf5Var.Q = false;
    }

    @Override // yuc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ve2 ve2Var;
        yf5 yf5Var = this.t0;
        uf5 uf5Var = yf5Var.a;
        boolean z2 = yf5Var.w;
        xuc xucVar = this.d;
        if (z2 && yf5Var.R && xucVar.f != 0 && xucVar.e != 0) {
            if (yf5Var.h) {
                uf5Var.b0 = (byte) 1;
            } else if (yf5Var.b) {
                uf5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                uf5Var.b0 = (byte) 0;
            } else if (yf5Var.x.b) {
                uf5Var.b0 = (byte) 1;
            } else {
                uf5Var.b0 = (byte) 2;
            }
            yf5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = xucVar.f;
        if (i6 == 0 || (i5 = xucVar.e) == 0 || (ve2Var = yf5Var.x) == null) {
            return;
        }
        ve2Var.a(i5, i6, this.i0);
    }

    @Override // yuc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
