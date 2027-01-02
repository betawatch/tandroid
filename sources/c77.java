// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c77 extends gla {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final qg2 e0;
    public final Paint f0;
    public final /* synthetic */ ave g0;
    public final /* synthetic */ h77 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c77(h77 h77Var, Context context, ave aveVar) {
        super(context, null);
        this.h0 = h77Var;
        this.g0 = aveVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new qg2((byte) 21);
        q33 q33Var = q33.f;
        this.f0 = new Paint(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v5 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        nb2 nb2Var;
        float textX;
        float textY;
        char c2;
        TextPaint textPaint;
        float f;
        float height;
        float f2;
        float f3;
        float f4;
        final float f5;
        int i;
        char c3;
        float f6;
        h77 h77Var = this.h0;
        int[] iArr2 = h77Var.u0;
        Paint paint = h77Var.W;
        float[] fArr = h77Var.v0;
        Rect rect = h77Var.B0;
        d77 d77Var = h77Var.N;
        if (h77Var.w && (nb2Var = h77Var.T) != null && nb2Var.getCurrentPosition() == null) {
            if (h77Var.x) {
                hx1 hx1Var = h77Var.V;
                if (hx1Var != null) {
                    hx1Var.setAlpha(0.0f);
                } else {
                    mi4 mi4Var = h77Var.p0;
                    if (mi4Var != null) {
                        mi4Var.n0(true);
                    }
                }
                h77Var.x = false;
            }
            if (h77Var.T.getMessageObject() == null || h77Var.T.getMessageObject().D != 15) {
                textX = h77Var.T.getTextX();
                textY = h77Var.T.getTextY();
            } else {
                textX = h77Var.T.getPhotoImage().O0;
                textY = h77Var.T.getPhotoImage().P0;
            }
            float x = h77Var.T.getX() + d77Var.getX() + textX;
            float y = h77Var.T.getY() + d77Var.getY() + textY;
            float f7 = textX;
            if (h77Var.T.getMessageObject() != null) {
                n57 messageObject = h77Var.T.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.F2()) {
                    int i2 = messageObject.P1;
                    int i3 = messageObject.Q1;
                    boolean z = i2 == i3;
                    switch (Math.max(i2, i3)) {
                        case 0:
                        case 1:
                        case 2:
                            TextPaint[] textPaintArr = eve.s2;
                            if (!z) {
                                textPaint = textPaintArr[2];
                                break;
                            } else {
                                textPaint = textPaintArr[0];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = eve.s2;
                            if (!z) {
                                textPaint = textPaintArr2[3];
                                break;
                            } else {
                                textPaint = textPaintArr2[1];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = eve.s2;
                            if (!z) {
                                textPaint = textPaintArr3[4];
                                break;
                            } else {
                                textPaint = textPaintArr3[2];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = eve.s2;
                            if (!z) {
                                textPaint = textPaintArr4[5];
                                break;
                            } else {
                                textPaint = textPaintArr4[3];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = eve.s2;
                            if (!z) {
                                textPaint = textPaintArr5[5];
                                break;
                            } else {
                                textPaint = textPaintArr5[4];
                                break;
                            }
                        default:
                            textPaint = eve.s2[5];
                            break;
                    }
                } else {
                    textPaint = eve.i2;
                }
            } else {
                c2 = 3;
                textPaint = eve.i2;
            }
            float textSize = textPaint.getTextSize();
            hx1 hx1Var2 = h77Var.V;
            if (hx1Var2 != null) {
                int[] iArr3 = this.a0;
                hx1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = h77Var.V.getPaddingLeft() + iArr3[0];
                float paddingTop = (h77Var.V.getPaddingTop() + iArr3[1]) - h77Var.V.getScrollY();
                float textSize2 = h77Var.V.getTextSize();
                int i4 = iArr3[1];
                float f8 = i4;
                height = h77Var.V.getMeasuredHeight() + i4;
                float V1 = pm.V1(paddingLeft, x, h77Var.H);
                float V12 = pm.V1(paddingTop, y, h77Var.H);
                float V13 = pm.V1(textSize2, textSize, h77Var.H);
                f = textY;
                f3 = V12;
                f4 = f8;
                f5 = V13;
                f2 = V1;
            } else {
                mi4 mi4Var2 = h77Var.p0;
                if (mi4Var2 != null) {
                    float[] fArr2 = (float[]) mi4Var2.c;
                    if (((boolean[]) mi4Var2.d)[0] && mi4Var2.b) {
                        f = textY;
                        i = 4;
                    } else {
                        jwf jwfVar = (jwf) ((xy) mi4Var2.e).d;
                        jwfVar.getLocationOnScreen(jwfVar.P3);
                        int[] iArr4 = jwfVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + jwfVar.l3;
                        float f9 = iArr4[1];
                        fArr2[1] = jwfVar.m3 + f9;
                        RectF rectF = jwfVar.l0;
                        fArr2[2] = rectF.top + f9;
                        fArr2[c2] = f9 + rectF.bottom;
                        mi4Var2.b = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((jwf) ((xy) h77Var.p0.e).d).d.getTextSize();
                    f4 = fArr[2];
                    float f10 = fArr[c2];
                    float V14 = pm.V1(fArr[0], x, h77Var.H);
                    float V15 = pm.V1(fArr[1], y, h77Var.H);
                    height = f10;
                    f2 = V14;
                    f3 = V15;
                    f5 = pm.V1(textSize3, textSize, h77Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f11 = h77Var.H;
            if (h77Var.y0 != null) {
                f4 = h77Var.z0;
            }
            float V16 = pm.V1(f4, ((1.0f - d77Var.getScaleY()) * d77Var.getHeight()) + d77Var.getY(), h77Var.H);
            float V17 = pm.V1(0.0f, d77Var.canScrollVertically(-1) ? 1.0f : 0.0f, h77Var.H);
            if (h77Var.y0 != null) {
                height = h77Var.A0;
            }
            float V18 = pm.V1(height, d77Var.getY() + d77Var.getHeight(), h77Var.H);
            float V19 = pm.V1(0.0f, d77Var.canScrollVertically(1) ? 1.0f : 0.0f, h77Var.H);
            iArr = iArr2;
            float f12 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, jq7.d4, 31);
            if (h77Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-h77Var.V.getX()) - h77Var.V.getPaddingLeft(), ((-h77Var.V.getY()) - h77Var.V.getPaddingTop()) + h77Var.V.getScrollY());
                float alpha = h77Var.V.getAlpha();
                h77Var.V.setAlpha(1.0f);
                if (h77Var.H >= 0.001f) {
                    f6 = alpha;
                } else if (h77Var.Y != null) {
                    canvas2.save();
                    canvas2.translate(0.0f, h77Var.V.getY());
                    f6 = alpha;
                    canvas2.saveLayerAlpha(h77Var.V.getX() + h77Var.V.getPaddingLeft(), 0.0f, ((h77Var.V.getX() + h77Var.V.getPaddingLeft()) + h77Var.V.getWidth()) - h77Var.V.getPaddingRight(), h77Var.V.getHeight(), (int) dja.e(h77Var.H, 0.1f, 1.0f, 255.0f), 31);
                    h77Var.Y.a(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    f6 = alpha;
                    paint.setColor(eve.u0(eve.De, this.g0));
                    paint.setAlpha((int) dja.e(h77Var.H, 0.1f, 1.0f, paint.getAlpha()));
                    canvas2.drawRect(h77Var.V.getPaddingLeft(), h77Var.V.getY(), ((h77Var.V.getX() + h77Var.V.getPaddingLeft()) + h77Var.V.getWidth()) - h77Var.V.getPaddingRight(), h77Var.V.getY() + h77Var.V.getHeight(), paint);
                }
                d dVar = h77Var.X;
                if (dVar != null) {
                    dVar.a(canvas2, new pjf() { // from class: b77
                        @Override // pjf
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            h77 h77Var2 = c77.this.h0;
                            canvas3.translate(h77Var2.V.getX(), h77Var2.V.getY() - h77Var2.V.getScrollY());
                            float textSize4 = f5 / h77Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, h77Var2.V.getPaddingLeft(), h77Var2.V.getPaddingTop());
                            h77Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                h77Var.V.setAlpha(f6);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (h77Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((jwf) ((xy) h77Var.p0.e).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    mi4 mi4Var3 = h77Var.p0;
                    if (!((boolean[]) mi4Var3.d)[0]) {
                        jwf jwfVar2 = (jwf) ((xy) mi4Var3.e).d;
                        StaticLayout staticLayout = jwfVar2.S0;
                        TextPaint textPaint2 = jwfVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(jq7.d4);
                            jwfVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            h77Var.T.getTransitionParams().y0 = true;
            nb2 nb2Var2 = h77Var.y0;
            if (nb2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f11 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f7, -f12);
                float V110 = pm.V1(1.0f, d77Var.getScaleX(), h77Var.H);
                canvas2.scale(V110, V110, (-h77Var.T.getX()) + d77Var.getWidth(), (-h77Var.T.getY()) + d77Var.getHeight());
                float f13 = f5 / textSize;
                canvas2.scale(f13, f13, f7, f12);
                if (h77Var.T.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, h77Var.T.getPaddingTop());
                    h77Var.T.M0(canvas2, true, false);
                    canvas2.restore();
                }
                h77Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                nb2Var2.getLocationInWindow(iArr5);
                int translationY = h77Var.y0.getParent() instanceof View ? (int) ((View) h77Var.y0.getParent()).getTranslationY() : 0;
                int i5 = this.c0;
                int[] iArr6 = this.d0;
                if (i5 <= translationY || iArr6[1] - iArr5[1] <= i5) {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                } else {
                    c3 = 0;
                }
                this.c0 = translationY;
                float V111 = pm.V1(h77Var.T.getX() + d77Var.getX(), iArr6[c3], 1.0f - h77Var.H);
                float V112 = pm.V1(h77Var.T.getY() + d77Var.getY(), iArr6[1], 1.0f - h77Var.H);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = pm.V1(1.0f, d77Var.getScaleX(), h77Var.H);
                canvas2.scale(V113, V113, (-h77Var.T.getX()) + d77Var.getWidth(), (-h77Var.T.getY()) + d77Var.getHeight());
                h77Var.T.getTransitionParams().N1 = 1.0f - h77Var.H;
                h77Var.T.getTransitionParams().h0 = rect.left * h77Var.H;
                h77Var.T.getTransitionParams().k0 = rect.top * h77Var.H;
                h77Var.T.getTransitionParams().i0 = rect.right * h77Var.H;
                tb2 transitionParams = h77Var.T.getTransitionParams();
                float f14 = rect.bottom;
                float f15 = h77Var.H;
                transitionParams.j0 = f14 * f15;
                h77Var.T.setTimeAlpha(1.0f - f15);
                if (h77Var.T.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, h77Var.y0.getWidth(), h77Var.y0.getHeight(), (int) (h77Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, h77Var.T.getPaddingTop());
                    h77Var.T.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, h77Var.y0.getWidth(), h77Var.y0.getHeight(), (int) ((1.0f - h77Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, h77Var.y0.getPaddingTop());
                    h77Var.y0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                h77Var.T.draw(canvas2);
                if (h77Var.T.getTransitionParams().x0) {
                    h77Var.T.j1(canvas2, 1.0f);
                    h77Var.T.D1(1.0f - h77Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = pm.P;
            rectF2.set(0.0f, V16, getWidth(), pm.M(14.0f) + V16);
            qg2 qg2Var = this.e0;
            qg2Var.l(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - pm.M(14.0f), getWidth(), V18);
            qg2Var.l(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (h77Var.w) {
            if (h77Var.y) {
                h77Var.o(r10, 1.0f);
                c = 0;
                h77Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i6 = iArr[c];
            int width = h77Var.a0.getWidth();
            h77Var.a0.getHeight();
            canvas2.translate(pm.V1(pm.M(6.0f) + (i6 - (width - r4.m())), h77Var.a0.getX(), h77Var.H), pm.V1(iArr[r10], h77Var.a0.getY(), h77Var.H));
            if (h77Var.s && h77Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, h77Var.a0.getWidth(), h77Var.a0.getHeight(), (int) (h77Var.H * 255.0f), 31);
            }
            h77Var.a0.draw(canvas2);
            if (h77Var.s && h77Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (h77Var.o0 != null) {
            if (h77Var.M == null) {
                h77Var.M = new cn(pm.M(24.0f), 23, this, false);
            }
            Rect rect2 = pm.Q;
            rect2.set((int) ((h77Var.o0.right - pm.M(12.0f)) - pm.M(24.0f)), (int) ((h77Var.o0.bottom - pm.M(12.0f)) - pm.M(24.0f)), (int) (h77Var.o0.right - pm.M(12.0f)), (int) (h77Var.o0.bottom - pm.M(12.0f)));
            RectF rectF3 = pm.P;
            rectF3.set(rect2);
            rectF3.inset(-pm.M(12.0f), -pm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (h77Var.M.e() * 30.0f * h77Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            h77Var.M.setBounds(rect2);
            cn cnVar = h77Var.M;
            cnVar.w = (int) (h77Var.H * 255.0f);
            cnVar.draw(canvas2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h77 h77Var = this.h0;
        if (h77Var.w) {
            if (view == h77Var.a0) {
                return false;
            }
            nb2 nb2Var = h77Var.T;
            if (view == nb2Var && nb2Var != null && nb2Var.getCurrentPosition() == null) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
