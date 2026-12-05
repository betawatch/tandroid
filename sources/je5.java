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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class je5 extends ztc {
    public float h0;
    public final /* synthetic */ le2 i0;
    public final /* synthetic */ pf5 j0;
    public final /* synthetic */ TextPaint k0;
    public final /* synthetic */ StaticLayout l0;
    public final /* synthetic */ TextPaint m0;
    public final /* synthetic */ String n0;
    public final /* synthetic */ float o0;
    public final /* synthetic */ StaticLayout p0;
    public final /* synthetic */ nd5 q0;
    public final /* synthetic */ String r0;
    public final /* synthetic */ float s0;
    public final /* synthetic */ ne5 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je5(ne5 ne5Var, Context context, le2 le2Var, pf5 pf5Var, TextPaint textPaint, StaticLayout staticLayout, TextPaint textPaint2, String str, float f, StaticLayout staticLayout2, nd5 nd5Var, String str2, float f2) {
        super(context, false, false, true, true);
        this.t0 = ne5Var;
        this.i0 = le2Var;
        this.j0 = pf5Var;
        this.k0 = textPaint;
        this.l0 = staticLayout;
        this.m0 = textPaint2;
        this.n0 = str;
        this.o0 = f;
        this.p0 = staticLayout2;
        this.q0 = nd5Var;
        this.r0 = str2;
        this.s0 = f2;
    }

    @Override // ztc
    public final void a() {
        super.a();
        this.h0 = this.t0.w0;
    }

    @Override // ztc
    public final void b() {
        int i;
        me2 me2Var;
        invalidate();
        ne5 ne5Var = this.t0;
        boolean z = ne5Var.s0;
        ytc ytcVar = this.d;
        if (!z && ytcVar.getAlpha() != 1.0f) {
            ytcVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
        ImageView imageView = ne5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            float alpha = ne5Var.x0.getAlpha();
            ImageView imageView2 = ne5Var.x0;
            if (alpha == 1.0f) {
                imageView2.animate().alpha(0.0f).setDuration(300L).setListener(new sw4((Object) this, (byte) 4)).start();
            } else if (imageView2.getParent() != null) {
                ne5Var.a.removeView(ne5Var.x0);
            }
        }
        int i2 = ytcVar.f;
        if (i2 == 0 || (i = ytcVar.e) == 0 || (me2Var = ne5Var.x) == null) {
            return;
        }
        me2Var.a(i, i2, this.i0);
    }

    @Override // ztc, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        int h;
        float f4;
        int i;
        float f5;
        float f6;
        float f7;
        ne5 ne5Var = this.t0;
        b63 b63Var = ne5Var.u0;
        Drawable drawable = ne5Var.v0;
        je5 je5Var = ne5Var.a;
        ImageReceiver imageReceiver = ne5Var.l0;
        dy0 dy0Var = ne5Var.O;
        ytc ytcVar = this.d;
        boolean z = ytcVar.c.P;
        TextPaint textPaint = this.k0;
        le2 le2Var = this.i0;
        pf5 pf5Var = this.j0;
        if (!z || (!(ytcVar.getAlpha() == 1.0f || this.e.getAlpha() == 1.0f) || ne5Var.s0)) {
            float f8 = ne5Var.k0;
            if (f8 != 1.0f) {
                float f9 = f8 + 0.10666667f;
                ne5Var.k0 = f9;
                if (f9 > 1.0f) {
                    ne5Var.k0 = 1.0f;
                } else {
                    invalidate();
                }
            }
            if (ne5Var.q0 != null) {
                canvas.save();
                float f10 = this.a0;
                canvas.scale(f10, f10, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
                if (ne5Var.r0 == null) {
                    Paint paint = new Paint(1);
                    ne5Var.r0 = paint;
                    paint.setFilterBitmap(true);
                }
                f = 255.0f;
                canvas.drawBitmap(ne5Var.q0, (getMeasuredWidth() - ne5Var.q0.getWidth()) / 2.0f, (getMeasuredHeight() - ne5Var.q0.getHeight()) / 2.0f, ne5Var.r0);
                canvas.restore();
                f2 = 0.0f;
            } else {
                f = 255.0f;
                f2 = 0.0f;
                imageReceiver.i0(this.P, this.O, getMeasuredWidth() - (this.P * 2.0f), getMeasuredHeight() - (this.O * 2.0f));
                imageReceiver.setAlpha(ne5Var.k0);
                imageReceiver.h(canvas, null);
            }
            me2 me2Var = ne5Var.x;
            if (me2Var == le2Var.z) {
                if (ne5Var.b || !pf5Var.b) {
                    float M = pl.M(48.0f);
                    textPaint.setAlpha(rt7.d4);
                    canvas.save();
                    canvas.translate((M / 2.0f) + (((getMeasuredWidth() - M) / 2.0f) - (pl.M(400.0f) / 2.0f)), ((getMeasuredHeight() / 2) - M) + M + pl.M(10.0f));
                    this.l0.draw(canvas);
                    canvas.restore();
                }
                if (dy0Var.getVisibility() != 4) {
                    dy0Var.setVisibility(4);
                }
            } else if (me2Var.b && me2Var.a.self) {
                if (dy0Var.getVisibility() != 0) {
                    dy0Var.setVisibility(0);
                    dy0Var.setScaleX(1.0f);
                    dy0Var.setScaleY(1.0f);
                }
                float f11 = ne5Var.y0 ? f2 : pf5Var.c;
                int M2 = pl.M(33.0f);
                if (ne5Var.r || ne5Var.b) {
                    f3 = 400.0f;
                    h = (int) zt2.h(pl.M(39.0f), pf5Var.c, pl.M(10.0f), M2);
                } else {
                    f3 = 400.0f;
                    h = (int) ((Math.max(1.0f - pf5Var.c, (ne5Var.h || ne5Var.f) ? pf5Var.n : f2) * pl.M(10.0f)) + M2);
                }
                int measuredWidth = (getMeasuredWidth() - h) / 2;
                boolean z2 = ne5Var.h;
                float f12 = (z2 || ne5Var.f) ? pf5Var.n : f2;
                if (ne5Var.b) {
                    f4 = f11;
                } else {
                    f11 = ne5Var.r ? pf5Var.c : f12;
                    f4 = (z2 || ne5Var.f) ? pf5Var.n : pf5Var.c;
                }
                float f13 = f11;
                int M3 = (int) ((pl.M(17.0f) * f4) + ((((getMeasuredHeight() - h) / 2) - pl.M(28.0f)) - (((((ne5Var.b || ne5Var.r) ? pf5Var.c : f2) * pl.M(74.0f)) + pl.M(17.0f)) * f13)));
                int i2 = M3 + h;
                drawable.setBounds(measuredWidth, M3, measuredWidth + h, i2);
                drawable.draw(canvas);
                float f14 = pf5Var.c;
                if (f14 > f2 || f12 > f2) {
                    float max = Math.max(f14, f12) * f13;
                    TextPaint textPaint2 = this.m0;
                    textPaint2.setAlpha((int) (max * f));
                    if (ne5Var.r || ne5Var.b) {
                        dy0Var.setAlpha((1.0f - f12) * max);
                    } else {
                        dy0Var.setAlpha(0.0f);
                    }
                    i = i2;
                    canvas.drawText(this.n0, (h / 2.0f) + (measuredWidth - (this.o0 / 2.0f)), pl.M(32.0f) + i2, textPaint2);
                } else {
                    dy0Var.setAlpha(f2);
                    i = i2;
                }
                dy0Var.setTranslationY(((pl.M(72.0f) + i) + ne5Var.p0) - this.O);
                dy0Var.setTranslationX(((getMeasuredWidth() - dy0Var.getMeasuredWidth()) / 2.0f) - this.P);
                if (pf5Var.c < 1.0f && f12 < 1.0f) {
                    textPaint.setAlpha((int) ((1.0d - Math.max(r4, f12)) * 255.0d));
                    canvas.save();
                    canvas.translate((h / 2.0f) + (measuredWidth - (pl.M(f3) / 2.0f)), pl.M(10.0f) + i);
                    this.p0.draw(canvas);
                    canvas.restore();
                }
            } else {
                if (dy0Var.getVisibility() != 4) {
                    dy0Var.setVisibility(4);
                }
                gf1 gf1Var = this.q0.f4;
                Paint paint2 = gf1Var.c;
                Matrix matrix = gf1Var.i;
                long currentTimeMillis = System.currentTimeMillis();
                long j = gf1Var.h;
                if (j != 0) {
                    long j2 = currentTimeMillis - j;
                    if (j2 > 10) {
                        float f15 = (j2 / 500.0f) + gf1Var.g;
                        gf1Var.g = f15;
                        if (f15 > 4.0f) {
                            gf1Var.g = 0.0f;
                            vj8 vj8Var = gf1Var.p;
                            if (vj8Var != null) {
                                vj8Var.run();
                            }
                        }
                        gf1Var.h = currentTimeMillis;
                    }
                } else {
                    gf1Var.h = currentTimeMillis;
                }
                float f16 = gf1Var.g;
                if (f16 <= 1.0f) {
                    int i3 = gf1Var.f;
                    matrix.setTranslate((((i3 + (r10 << 1)) * f16) - gf1Var.e) - ne5Var.getX(), 0.0f);
                    gf1Var.b.setLocalMatrix(matrix);
                    gf1Var.d.setLocalMatrix(matrix);
                    RectF rectF = pl.P;
                    rectF.set(je5Var.P, je5Var.O, je5Var.getMeasuredWidth() - je5Var.P, je5Var.getMeasuredHeight() - je5Var.O);
                    canvas.drawRect(rectF, gf1Var.a);
                    if (gf1Var.k) {
                        if (gf1Var.l) {
                            rectF.inset(paint2.getStrokeWidth() / 2.0f, paint2.getStrokeWidth() / 2.0f);
                        }
                        float f17 = je5Var.b;
                        canvas.drawRoundRect(rectF, f17, f17, paint2);
                    }
                }
            }
            invalidate();
        } else {
            f = 255.0f;
        }
        ImageView imageView = ne5Var.x0;
        if (imageView != null && imageView.getParent() != null) {
            ne5Var.x0.setScaleX(je5Var.d.getScaleX());
            ne5Var.x0.setScaleY(je5Var.d.getScaleY());
        }
        super.dispatchDraw(canvas);
        float measuredHeight = (getMeasuredHeight() - this.O) - pl.M(80.0f);
        if (ne5Var.x != le2Var.z) {
            canvas.save();
            if ((ne5Var.b || ne5Var.r) && !nd5.q5 && !nd5.r5) {
                measuredHeight = wx6.B(1.0f, pf5Var.a0, pl.M(90.0f) * pf5Var.c, measuredHeight);
            }
            f5 = 0.0f;
            canvas.translate(0.0f, measuredHeight);
            canvas.drawPaint(ne5Var.E);
            canvas.restore();
        } else {
            f5 = 0.0f;
        }
        boolean z3 = ne5Var.s0;
        float f18 = ne5Var.t0;
        if (z3) {
            f6 = 1.0f;
            if (f18 != 1.0f) {
                float f19 = f18 + 0.064f;
                ne5Var.t0 = f19;
                if (f19 > 1.0f) {
                    ne5Var.t0 = 1.0f;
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
                ne5Var.t0 = f20;
                if (f20 < f5) {
                    ne5Var.t0 = f5;
                } else {
                    invalidate();
                }
            }
            f6 = 1.0f;
        }
        float f21 = ne5Var.t0;
        if (this.c0 != null) {
            float f22 = this.h0;
            float f23 = this.e0;
            f7 = (ne5Var.w0 * f23) + ((f6 - f23) * f22);
        } else {
            f7 = ne5Var.w0;
        }
        float f24 = f21 * f7;
        if (f24 > 0.0f) {
            float M4 = pl.M(48.0f);
            float measuredWidth2 = (getMeasuredWidth() - M4) / 2.0f;
            float measuredHeight2 = (getMeasuredHeight() - M4) / 2.0f;
            if (ne5Var.x == le2Var.z) {
                measuredHeight2 -= M4 / 2.5f;
            }
            RectF rectF2 = pl.P;
            float f25 = measuredHeight2 + M4;
            rectF2.set((int) measuredWidth2, (int) measuredHeight2, (int) (measuredWidth2 + M4), (int) f25);
            if (f24 != 1.0f) {
                canvas.saveLayerAlpha(rectF2, (int) (f24 * f), 31);
            } else {
                canvas.save();
            }
            b63Var.setBounds((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
            b63Var.draw(canvas);
            canvas.restore();
            float f26 = f24 * pf5Var.c;
            if (f26 <= 0.0f || ne5Var.x == le2Var.z) {
                return;
            }
            textPaint.setAlpha((int) (f26 * f));
            canvas.drawText(this.r0, (M4 / 2.0f) + (measuredWidth2 - (this.s0 / 2.0f)), f25 + pl.M(16.0f), textPaint);
        }
    }

    @Override // ztc, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ne5 ne5Var = this.t0;
        if (!ne5Var.j0 || view != ne5Var.a.d) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        float f = ne5Var.e0;
        canvas.scale(f, f, ne5Var.f0, ne5Var.g0);
        canvas.translate(ne5Var.h0, ne5Var.i0);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // ztc
    public final void e() {
        super.e();
        ne5 ne5Var = this.t0;
        je5 je5Var = ne5Var.a;
        ImageView imageView = ne5Var.x0;
        if (imageView == null || imageView.getParent() == null) {
            return;
        }
        ne5Var.x0.getLayoutParams().width = je5Var.d.getMeasuredWidth();
        ne5Var.x0.getLayoutParams().height = je5Var.d.getMeasuredHeight();
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        ne5 ne5Var = this.t0;
        ne5Var.Q = true;
        ne5Var.invalidate();
        ne5Var.Q = false;
    }

    @Override // ztc, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        me2 me2Var;
        ne5 ne5Var = this.t0;
        je5 je5Var = ne5Var.a;
        boolean z2 = ne5Var.w;
        ytc ytcVar = this.d;
        if (z2 && ne5Var.R && ytcVar.f != 0 && ytcVar.e != 0) {
            if (ne5Var.h) {
                je5Var.b0 = (byte) 1;
            } else if (ne5Var.b) {
                je5Var.b0 = (byte) 1;
            } else if (this.j0.b) {
                je5Var.b0 = (byte) 0;
            } else if (ne5Var.x.b) {
                je5Var.b0 = (byte) 1;
            } else {
                je5Var.b0 = (byte) 2;
            }
            ne5Var.R = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        int i6 = ytcVar.f;
        if (i6 == 0 || (i5 = ytcVar.e) == 0 || (me2Var = ne5Var.x) == null) {
            return;
        }
        me2Var.a(i5, i6, this.i0);
    }

    @Override // ztc, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.t0.requestLayout();
        super.requestLayout();
    }
}
