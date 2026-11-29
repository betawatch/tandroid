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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ac5 extends kpc {
    public float h0;
    public final /* synthetic */ be2 i0;
    public final /* synthetic */ gd5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ db5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ ec5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac5(ec5 ec5Var, Context context, be2 be2Var, gd5 gd5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, db5 db5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = ec5Var;
        this.i0 = be2Var;
        this.j0 = gd5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = db5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // kpc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // kpc
    public final void b() {
        int i;
        ce2 ce2Var;
        invalidate();
        ec5 ec5Var = this.t0;
        boolean z = ec5Var.s0;
        jpc jpcVar = this.d;
        if (!z && jpcVar.getAlpha() != 1.0f) {
            jpcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ec5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = ec5Var.x0.getAlpha();
            ImageView imageView2 = ec5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new zb5(this, (byte) 0)).start();
            } else if (imageView2.getParent() != null) {
                ec5Var.a.removeView(ec5Var.x0);
            }
        }
        int i2 = jpcVar.f;
        if (i2 == 0 || (i = jpcVar.e) == 0 || (ce2Var = ec5Var.x) == null) {
            return;
        }
        ce2Var.a(i, i2, this.i0);
    }

    @Override // kpc, android.view.ViewGroup, android.view.View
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
        ec5 ec5Var = this.t0;
        j53 j53Var = ec5Var.u0;
        Drawable drawable = ec5Var.v0;
        ac5 ac5Var = ec5Var.a;
        ImageReceiver imageReceiver = ec5Var.l0;
        ey0 ey0Var = ec5Var.O;
        jpc jpcVar = this.d;
        boolean z = jpcVar.c.P;
        TextPaint textPaint = this.k0;
        be2 be2Var = this.i0;
        gd5 gd5Var = this.j0;
        if (!z || (!(jpcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || ec5Var.s0)) {
            float f8 = ec5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                ec5Var.k0 = f9;
                if (f9 > 1.0f) {
                    ec5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ec5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ec5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    ec5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ec5Var.q0, (getMeasuredWidth() - ec5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - ec5Var.q0.getHeight()) / 2.0f, ec5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(ec5Var.k0);
                imageReceiver.h(canvas, null);
            }
            ce2 ce2Var = ec5Var.x;
            if (ce2Var == be2Var.z) {
                if (ec5Var.b || !gd5Var.b) {
                    float L = hm.L(48.0f);
                    textPaint.setAlpha(op7.d4);
                    canvas.save();
                    canvas.translate((L / 2.0f) + (((getMeasuredWidth() - L) / 2.0f) - (hm.L(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - L) + L + hm.L(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (ey0Var.getVisibility() != 4) {
                    ey0Var.setVisibility(4);
                }
            } else if (ce2Var.b && ce2Var.a.self) {
                if (ey0Var.getVisibility() != 0) {
                    ey0Var.setVisibility(0);
                    ey0Var.setScaleX(1.0f);
                    ey0Var.setScaleY(1.0f);
                }
                float f11 = ec5Var.y0 ? f2 : gd5Var.c;
                int L2 = hm.L(33.0f);
                if (ec5Var.r || ec5Var.b) {
                    f3 = 400.0f;
                    i = (int) ht2.i(hm.L(39.0f), gd5Var.c, hm.L(10.0f), L2);
                } else {
                    f3 = 400.0f;
                    i = (int) ((Math.max(1.0f - gd5Var.c, (ec5Var.h || ec5Var.f) ? gd5Var.n : f2) * hm.L(10.0f)) + L2);
                }
                int measuredWidth = (getMeasuredWidth() - i) / 2;
                boolean z2 = ec5Var.h;
                float f12 = (z2 || ec5Var.f) ? gd5Var.n : f2;
                if (ec5Var.b) {
                    f4 = f11;
                } else {
                    f11 = ec5Var.r ? gd5Var.c : f12;
                    f4 = (z2 || ec5Var.f) ? gd5Var.n : gd5Var.c;
                }
                float f13 = f11;
                int L3 = (int) ((hm.L(17.0f) * f4) + ((((getMeasuredHeight() - i) / 2) - hm.L(28.0f)) - (((((ec5Var.b || ec5Var.r) ? gd5Var.c : f2) * hm.L(74.0f)) + hm.L(17.0f)) * f13)));
                int i3 = L3 + i;
                drawable.setBounds(measuredWidth, L3, measuredWidth + i, i3);
                drawable.draw(canvas);
                float f14 = gd5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (ec5Var.r || ec5Var.b) {
                        ey0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        ey0Var.setAlpha(0.0f);
                    }
                    i2 = i3;
                    canvas.drawText(this.n0, (i / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), hm.L(32.0f) + i3, textPaint2);
                } else {
                    ey0Var.setAlpha(f2);
                    i2 = i3;
                }
                ey0Var.setTranslationY(((hm.L(72.0f) + i2) + ec5Var.p0) - this.O);
                ey0Var.setTranslationX(((getMeasuredWidth() - ey0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (gd5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((i / 2.0f) + (measuredWidth - (hm.L(f3) / 2.0f)), hm.L(10.0f) + i2);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (ey0Var.getVisibility() != 4) {
                    ey0Var.setVisibility(4);
                }
                ff1 ff1Var = this.q0.j4;
                Paint paint2 = ff1Var.c;
                Matrix matrix = ff1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = ff1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + ff1Var.g;
                        ff1Var.g = f15;
                        if (f15 > 4.0f) {
                            ff1Var.g = 0.0f;
                            aj8 aj8Var = ff1Var.p;
                            if (aj8Var != null) {
                                aj8Var.run();
                            }
                        }
                        ff1Var.h = currentTimeMillis;
                    }
                } else {
                    ff1Var.h = currentTimeMillis;
                }
                float f16 = ff1Var.g;
                if (f16 <= 1.0f) {
                    int i4 = ff1Var.f;
                    matrix.setTranslate((((i4 + (r10 << 1)) * f16) - ff1Var.e) - ec5Var.getX(), 0.0f);
                    ff1Var.b.setLocalMatrix(matrix);
                    ff1Var.d.setLocalMatrix(matrix);
                    RectF rectF = hm.P;
                    rectF.set(ac5Var.P, ac5Var.O, ac5Var.getMeasuredWidth() - ac5Var.P, ac5Var.getMeasuredHeight() - ac5Var.O);
                    canvas.drawRect(rectF, ff1Var.a);
                    if (ff1Var.k) {
                        if (ff1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = ac5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = ec5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ec5Var.x0.setScaleX(ac5Var.d.getScaleX());
            ec5Var.x0.setScaleY(ac5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - hm.L(80.0f);
        if (ec5Var.x != be2Var.z) {
            canvas.save();
            if ((ec5Var.b || ec5Var.r) && !db5.u5 && !db5.v5) {
                measuredHeight = ow6.B(1.0f, gd5Var.a0, hm.L(90.0f) * gd5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(ec5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = ec5Var.s0;
        float f18 = ec5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                ec5Var.t0 = f19;
                if (f19 > 1.0f) {
                    ec5Var.t0 = 1.0f;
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
                ec5Var.t0 = f20;
                if (f20 < f5) {
                    ec5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = ec5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (ec5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = ec5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float L4 = hm.L(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - L4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - L4) / 2.0f;
            if (ec5Var.x == be2Var.z) {
                measuredHeight2 -= L4 / 2.5f;
            }
            RectF rectF2 = hm.P;
            float f25 = measuredHeight2 + L4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + L4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            j53Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            j53Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * gd5Var.c;
            if (f26 <= 0.0f || ec5Var.x == be2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (L4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + hm.L(16.0f), textPaint);
        }
    }

    @Override // kpc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ec5 ec5Var = this.t0;
        if (!ec5Var.j0 || view != ec5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = ec5Var.e0;
        canvas.scale(f, f, ec5Var.f0, ec5Var.g0);
        canvas.translate(ec5Var.h0, ec5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // kpc
    public final void e() {
        super.e();
        ec5 ec5Var = this.t0;
        ac5 ac5Var = ec5Var.a;
        ImageView imageView = ec5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        ec5Var.x0.getLayoutParams().width = ac5Var.d.getMeasuredWidth();
        ec5Var.x0.getLayoutParams().height = ac5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ec5 ec5Var = this.t0;
        ec5Var.Q = true;
        ec5Var.invalidate();
        ec5Var.Q = false;
    }

    @Override // kpc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ce2 ce2Var;
        ec5 ec5Var = this.t0;
        ac5 ac5Var = ec5Var.a;
        boolean z2 = ec5Var.w;
        jpc jpcVar = this.d;
        if (z2 && ec5Var.R && jpcVar.f != 0 && jpcVar.e != 0) {
            if (ec5Var.h) {
                ac5Var.b0 = (byte) 1;
            } else if (ec5Var.b) {
                ac5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                ac5Var.b0 = (byte) 0;
            } else if (ec5Var.x.b) {
                ac5Var.b0 = (byte) 1;
            } else {
                ac5Var.b0 = (byte) 2;
            }
            ec5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = jpcVar.f;
        if (i6 == 0 || (i5 = jpcVar.e) == 0 || (ce2Var = ec5Var.x) == null) {
            return;
        }
        ce2Var.a(i5, i6, this.i0);
    }

    @Override // kpc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
