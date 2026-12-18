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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nl5 extends e7d {
    public float k0;
    public final /* synthetic */ bg2 l0;
    public final /* synthetic */ sm5 m0;
    public final /* synthetic */ TextPaint n0;
    public final /* synthetic */ StaticLayout o0;
    public final /* synthetic */ TextPaint p0;
    public final /* synthetic */ String q0;
    public final /* synthetic */ float r0;
    public final /* synthetic */ StaticLayout s0;
    public final /* synthetic */ rk5 t0;
    public final /* synthetic */ String u0;
    public final /* synthetic */ float v0;
    public final /* synthetic */ rl5 w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nl5(rl5 rl5Var, Context context, bg2 bg2Var, sm5 sm5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, rk5 rk5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.w0 = rl5Var;
        this.l0 = bg2Var;
        this.m0 = sm5Var;
        this.n0 = textPaint;
        this.o0 = staticLayout;
        this.p0 = textPaint2;
        this.q0 = str;
        this.r0 = f;
        this.s0 = staticLayout2;
        this.t0 = rk5Var;
        this.u0 = str2;
        this.v0 = f2;
    }

    @Override // e7d
    public final void a() {
        super.a();
        this.k0 = this.w0.z0;
    }

    @Override // e7d
    public final void b() {
        int i;
        cg2 cg2Var;
        invalidate();
        rl5 rl5Var = this.w0;
        boolean z = rl5Var.v0;
        d7d d7dVar = this.d;
        if (!z && d7dVar.getAlpha() != 1.0f) {
            d7dVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = rl5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = rl5Var.A0.getAlpha();
            ImageView imageView2 = rl5Var.A0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new g15((Object) this, (byte) 8)).start();
            } else if (imageView2.getParent() != null) {
                rl5Var.a.removeView(rl5Var.A0);
            }
        }
        int i2 = d7dVar.f;
        if (i2 == 0 || (i = d7dVar.e) == 0 || (cg2Var = rl5Var.x) == null) {
            return;
        }
        cg2Var.a(i, i2, this.l0);
    }

    @Override // e7d, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int i;
        float f4;
        int i2;
        float f5;
        float f6;
        float f7;
        rl5 rl5Var = this.w0;
        a83 a83Var = rl5Var.x0;
        Drawable drawable = rl5Var.y0;
        nl5 nl5Var = rl5Var.a;
        ImageReceiver imageReceiver = rl5Var.o0;
        bz0 bz0Var = rl5Var.R;
        d7d d7dVar = this.d;
        boolean z = d7dVar.c.S;
        TextPaint textPaint = this.n0;
        bg2 bg2Var = this.l0;
        sm5 sm5Var = this.m0;
        if (!z || (!(d7dVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || rl5Var.v0)) {
            float f8 = rl5Var.n0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                rl5Var.n0 = f9;
                if (f9 > 1.0f) {
                    rl5Var.n0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (rl5Var.t0 != null) {
                canvas.save();
                float f10 = this.d0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (rl5Var.u0 == null) {
                    Paint paint = new Paint(1);
                    rl5Var.u0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(rl5Var.t0, (getMeasuredWidth() - rl5Var.t0.getWidth()) / 2.0f, (getMeasuredHeight() - rl5Var.t0.getHeight()) / 2.0f, rl5Var.u0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.h0(this.S, this.R, getMeasuredWidth() - (this.S * 2.0f), getMeasuredHeight() - (this.R * 2.0f));
                imageReceiver.setAlpha(rl5Var.n0);
                imageReceiver.g(canvas);
            }
            cg2 cg2Var = rl5Var.x;
            if (cg2Var == bg2Var.z) {
                if (rl5Var.b || !sm5Var.b) {
                    float M = cm.M(48.0f);
                    textPaint.setAlpha(v18.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (cm.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + cm.M(10.0f));
                    this.o0.draw(canvas);
                    canvas.restore();
                }
                if (bz0Var.getVisibility() != 4) {
                    bz0Var.setVisibility(4);
                }
            } else if (cg2Var.b && cg2Var.a.self) {
                if (bz0Var.getVisibility() != 0) {
                    bz0Var.setVisibility(0);
                    bz0Var.setScaleX(1.0f);
                    bz0Var.setScaleY(1.0f);
                }
                float f11 = rl5Var.B0 ? f2 : sm5Var.c;
                int M2 = cm.M(33.0f);
                if (rl5Var.r || rl5Var.b) {
                    f3 = 400.0f;
                    i = (int) xv2.i(cm.M(39.0f), sm5Var.c, cm.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - sm5Var.c, (rl5Var.h || rl5Var.f) ? sm5Var.n : f2) * cm.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = rl5Var.h;
                float f12 = (z2 || rl5Var.f) ? sm5Var.n : f2;
                if (rl5Var.b) {
                    f4 = f11;
                } else {
                    f11 = rl5Var.r ? sm5Var.c : f12;
                    f4 = (z2 || rl5Var.f) ? sm5Var.n : sm5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((cm.M(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - cm.M(28.0f)) - (((((rl5Var.b || rl5Var.r) ? sm5Var.c : f2) * cm.M(74.0f)) + cm.M(17.0f)) * f13)));
                int i3 = M3 + i;
                drawable.setBounds(measuredWidth, M3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = sm5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.p0;
                    textPaint2.setAlpha((int) (max * f));
                    if (rl5Var.r || rl5Var.b) {
                        bz0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        bz0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.q0, (i / 2.0f) + (measuredWidth - (this.r0 / 2.0f)), cm.M(32.0f) + i3, textPaint2);
                } else {
                    bz0Var.setAlpha(f2);
                    i2 = i3;
                }
                bz0Var.setTranslationY(((cm.M(72.0f) + i2) + rl5Var.s0) - this.R);
                bz0Var.setTranslationX(((getMeasuredWidth() - bz0Var.getMeasuredWidth()) / 2.0f) - this.S);
                if (sm5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (cm.M(f3) / 2.0f)), cm.M(10.0f) + i2);
                    this.s0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (bz0Var.getVisibility() != 4) {
                    bz0Var.setVisibility(4);
                }
                lg1 lg1Var = this.t0.i4;
                Paint paint2 = lg1Var.c;
                Matrix matrix = lg1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = lg1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + lg1Var.g;
                        lg1Var.g = f15;
                        if (f15 > 4.0f) {
                            lg1Var.g = 0.0f;
                            a09 a09Var = lg1Var.p;
                            if (a09Var != null) {
                                a09Var.run();
                            }
                        }
                        lg1Var.h = currentTimeMillis;
                    }
                } else {
                    lg1Var.h = currentTimeMillis;
                }
                float f16 = lg1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = lg1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - lg1Var.e) - rl5Var.getX(), 0.0f);
                    lg1Var.b.setLocalMatrix(matrix);
                    lg1Var.d.setLocalMatrix(matrix);
                    RectF rectF = cm.P;
                    rectF.set(nl5Var.S, nl5Var.R, nl5Var.getMeasuredWidth() - nl5Var.S, nl5Var.getMeasuredHeight() - nl5Var.R);
                    canvas.drawRect(rectF, lg1Var.a);
                    if (lg1Var.k) {
                        if (lg1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = nl5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = rl5Var.A0;
        if (imageView != null && imageView.getParent() != null) {
            rl5Var.A0.setScaleX(nl5Var.d.getScaleX());
            rl5Var.A0.setScaleY(nl5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.R) - cm.M(80.0f);
        if (rl5Var.x != bg2Var.z) {
            canvas.save();
            if ((rl5Var.b || rl5Var.r) && !rk5.t5 && !rk5.u5) {
                measuredHeight = le9.e(1.0f, sm5Var.d0, cm.M(90.0f) * sm5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(rl5Var.H);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = rl5Var.v0;
        float f18 = rl5Var.w0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                rl5Var.w0 = f19;
                if (f19 > 1.0f) {
                    rl5Var.w0 = 1.0f;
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
                rl5Var.w0 = f20;
                if (f20 < f5) {
                    rl5Var.w0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = rl5Var.w0;
        if (this.f0 != null) {
            float f22 = this.k0;
            float f23 = this.h0;
            f7 = (rl5Var.z0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = rl5Var.z0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = cm.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (rl5Var.x == bg2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = cm.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            a83Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            a83Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * sm5Var.c;
            if (f26 <= 0.0f || rl5Var.x == bg2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.u0, (M4 / 2.0f) + (measuredWidth2 - (this.v0 / 2.0f)), f25 + cm.M(16.0f), textPaint);
        }
    }

    @Override // e7d, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rl5 rl5Var = this.w0;
        if (!rl5Var.m0 || view != rl5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = rl5Var.h0;
        canvas.scale(f, f, rl5Var.i0, rl5Var.j0);
        canvas.translate(rl5Var.k0, rl5Var.l0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // e7d
    public final void e() {
        super.e();
        rl5 rl5Var = this.w0;
        nl5 nl5Var = rl5Var.a;
        ImageView imageView = rl5Var.A0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        rl5Var.A0.getLayoutParams().width = nl5Var.d.getMeasuredWidth();
        rl5Var.A0.getLayoutParams().height = nl5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        rl5 rl5Var = this.w0;
        rl5Var.T = true;
        rl5Var.invalidate();
        rl5Var.T = false;
    }

    @Override // e7d, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        cg2 cg2Var;
        rl5 rl5Var = this.w0;
        nl5 nl5Var = rl5Var.a;
        boolean z2 = rl5Var.w;
        d7d d7dVar = this.d;
        if (z2 && rl5Var.U && d7dVar.f != 0 && d7dVar.e != 0) {
            if (rl5Var.h) {
                nl5Var.e0 = (byte) 1;
            } else if (rl5Var.b) {
                nl5Var.e0 = (byte) 1;
            } else if (this.m0.b) {
                nl5Var.e0 = (byte) 0;
            } else if (rl5Var.x.b) {
                nl5Var.e0 = (byte) 1;
            } else {
                nl5Var.e0 = (byte) 2;
            }
            rl5Var.U = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = d7dVar.f;
        if (i6 == 0 || (i5 = d7dVar.e) == 0 || (cg2Var = rl5Var.x) == null) {
            return;
        }
        cg2Var.a(i5, i6, this.l0);
    }

    @Override // e7d, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.w0.requestLayout();
        super.requestLayout();
    }
}
