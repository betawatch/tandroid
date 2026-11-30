// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class s77 extends jpa {
    public final int[] g0;
    public final int[] h0;
    public int i0;
    public final int[] j0;
    public final zm3 k0;
    public final Paint l0;
    public final /* synthetic */ kqb m0;
    public final /* synthetic */ x77 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s77(x77 x77Var, Context context, kqb kqbVar) {
        super(context, null);
        this.n0 = x77Var;
        this.m0 = kqbVar;
        this.g0 = new int[2];
        this.h0 = new int[2];
        this.i0 = 0;
        this.j0 = new int[2];
        this.k0 = new zm3((byte) 7);
        t43 t43Var = t43.f;
        this.l0 = new Paint(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v5 */
    @Override // jpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        ec2 ec2Var;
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
        x77 x77Var = this.n0;
        int[] iArr2 = x77Var.r0;
        Paint paint = x77Var.T;
        float[] fArr = x77Var.s0;
        Rect rect = x77Var.y0;
        t77 t77Var = x77Var.K;
        if (x77Var.w && (ec2Var = x77Var.Q) != null && ec2Var.getCurrentPosition() == null) {
            if (x77Var.x) {
                wx1 wx1Var = x77Var.S;
                if (wx1Var != null) {
                    wx1Var.setAlpha(0.0f);
                } else {
                    si4 si4Var = x77Var.m0;
                    if (si4Var != null) {
                        si4Var.I(true);
                    }
                }
                x77Var.x = false;
            }
            if (x77Var.Q.getMessageObject() == null || x77Var.Q.getMessageObject().D != 15) {
                textX = x77Var.Q.getTextX();
                textY = x77Var.Q.getTextY();
            } else {
                textX = x77Var.Q.getPhotoImage().L0;
                textY = x77Var.Q.getPhotoImage().M0;
            }
            float x = x77Var.Q.getX() + t77Var.getX() + textX;
            float y = x77Var.Q.getY() + t77Var.getY() + textY;
            float f7 = textX;
            if (x77Var.Q.getMessageObject() != null) {
                y57 messageObject = x77Var.Q.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.u2()) {
                    int i2 = messageObject.P1;
                    int i3 = messageObject.Q1;
                    boolean z = i2 == i3;
                    switch (Math.max(i2, i3)) {
                        case 0:
                        case 1:
                        case 2:
                            TextPaint[] textPaintArr = pqb.y2;
                            if (!z) {
                                textPaint = textPaintArr[2];
                                break;
                            } else {
                                textPaint = textPaintArr[0];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = pqb.y2;
                            if (!z) {
                                textPaint = textPaintArr2[3];
                                break;
                            } else {
                                textPaint = textPaintArr2[1];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = pqb.y2;
                            if (!z) {
                                textPaint = textPaintArr3[4];
                                break;
                            } else {
                                textPaint = textPaintArr3[2];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = pqb.y2;
                            if (!z) {
                                textPaint = textPaintArr4[5];
                                break;
                            } else {
                                textPaint = textPaintArr4[3];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = pqb.y2;
                            if (!z) {
                                textPaint = textPaintArr5[5];
                                break;
                            } else {
                                textPaint = textPaintArr5[4];
                                break;
                            }
                        default:
                            textPaint = pqb.y2[5];
                            break;
                    }
                } else {
                    textPaint = pqb.o2;
                }
            } else {
                c2 = 3;
                textPaint = pqb.o2;
            }
            float textSize = textPaint.getTextSize();
            wx1 wx1Var2 = x77Var.S;
            if (wx1Var2 != null) {
                int[] iArr3 = this.g0;
                wx1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = x77Var.S.getPaddingLeft() + iArr3[0];
                float paddingTop = (x77Var.S.getPaddingTop() + iArr3[1]) - x77Var.S.getScrollY();
                float textSize2 = x77Var.S.getTextSize();
                int i4 = iArr3[1];
                float f8 = i4;
                height = x77Var.S.getMeasuredHeight() + i4;
                float S1 = gl.S1(paddingLeft, x, x77Var.E);
                float S12 = gl.S1(paddingTop, y, x77Var.E);
                float S13 = gl.S1(textSize2, textSize, x77Var.E);
                f = textY;
                f3 = S12;
                f4 = f8;
                f5 = S13;
                f2 = S1;
            } else {
                si4 si4Var2 = x77Var.m0;
                if (si4Var2 != null) {
                    float[] fArr2 = (float[]) si4Var2.b;
                    if (((boolean[]) si4Var2.c)[0] && si4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        eqc eqcVar = (eqc) ((qx) si4Var2.d).d;
                        eqcVar.getLocationOnScreen(eqcVar.I3);
                        int[] iArr4 = eqcVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + eqcVar.e3;
                        float f9 = iArr4[1];
                        fArr2[1] = eqcVar.f3 + f9;
                        RectF rectF = eqcVar.j0;
                        fArr2[2] = rectF.top + f9;
                        fArr2[c2] = f9 + rectF.bottom;
                        si4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((eqc) ((qx) x77Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f10 = fArr[c2];
                    float S14 = gl.S1(fArr[0], x, x77Var.E);
                    float S15 = gl.S1(fArr[1], y, x77Var.E);
                    height = f10;
                    f2 = S14;
                    f3 = S15;
                    f5 = gl.S1(textSize3, textSize, x77Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f11 = x77Var.E;
            if (x77Var.v0 != null) {
                f4 = x77Var.w0;
            }
            float S16 = gl.S1(f4, ((1.0f - t77Var.getScaleY()) * t77Var.getHeight()) + t77Var.getY(), x77Var.E);
            float S17 = gl.S1(0.0f, t77Var.canScrollVertically(-1) ? 1.0f : 0.0f, x77Var.E);
            if (x77Var.v0 != null) {
                height = x77Var.x0;
            }
            float S18 = gl.S1(height, t77Var.getY() + t77Var.getHeight(), x77Var.E);
            float S19 = gl.S1(0.0f, t77Var.canScrollVertically(1) ? 1.0f : 0.0f, x77Var.E);
            iArr = iArr2;
            float f12 = f;
            canvas.saveLayerAlpha(0.0f, S16 + 1.0f, getWidth(), S18 - 1.0f, ep7.d4, 31);
            if (x77Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-x77Var.S.getX()) - x77Var.S.getPaddingLeft(), ((-x77Var.S.getY()) - x77Var.S.getPaddingTop()) + x77Var.S.getScrollY());
                float alpha = x77Var.S.getAlpha();
                x77Var.S.setAlpha(1.0f);
                if (x77Var.E >= 0.001f) {
                    f6 = alpha;
                } else if (x77Var.V != null) {
                    canvas2.save();
                    canvas2.translate(0.0f, x77Var.S.getY());
                    f6 = alpha;
                    canvas2.saveLayerAlpha(x77Var.S.getX() + x77Var.S.getPaddingLeft(), 0.0f, ((x77Var.S.getX() + x77Var.S.getPaddingLeft()) + x77Var.S.getWidth()) - x77Var.S.getPaddingRight(), x77Var.S.getHeight(), (int) ck9.e(x77Var.E, 0.1f, 1.0f, 255.0f), 31);
                    x77Var.V.a(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    f6 = alpha;
                    paint.setColor(pqb.v0(pqb.Je, this.m0));
                    paint.setAlpha((int) ck9.e(x77Var.E, 0.1f, 1.0f, paint.getAlpha()));
                    canvas2.drawRect(x77Var.S.getPaddingLeft(), x77Var.S.getY(), ((x77Var.S.getX() + x77Var.S.getPaddingLeft()) + x77Var.S.getWidth()) - x77Var.S.getPaddingRight(), x77Var.S.getY() + x77Var.S.getHeight(), paint);
                }
                c cVar = x77Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new yec() { // from class: r77
                        @Override // yec
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            x77 x77Var2 = s77.this.n0;
                            canvas3.translate(x77Var2.S.getX(), x77Var2.S.getY() - x77Var2.S.getScrollY());
                            float textSize4 = f5 / x77Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, x77Var2.S.getPaddingLeft(), x77Var2.S.getPaddingTop());
                            x77Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                x77Var.S.setAlpha(f6);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (x77Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((eqc) ((qx) x77Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    si4 si4Var3 = x77Var.m0;
                    if (!((boolean[]) si4Var3.c)[0]) {
                        eqc eqcVar2 = (eqc) ((qx) si4Var3.d).d;
                        StaticLayout staticLayout = eqcVar2.Q0;
                        TextPaint textPaint2 = eqcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(ep7.d4);
                            eqcVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            x77Var.Q.getTransitionParams().y0 = true;
            ec2 ec2Var2 = x77Var.v0;
            if (ec2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f11 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f7, -f12);
                float S110 = gl.S1(1.0f, t77Var.getScaleX(), x77Var.E);
                canvas2.scale(S110, S110, (-x77Var.Q.getX()) + t77Var.getWidth(), (-x77Var.Q.getY()) + t77Var.getHeight());
                float f13 = f5 / textSize;
                canvas2.scale(f13, f13, f7, f12);
                if (x77Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, x77Var.Q.getPaddingTop());
                    x77Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                x77Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.h0;
                ec2Var2.getLocationInWindow(iArr5);
                int translationY = x77Var.v0.getParent() instanceof View ? (int) ((View) x77Var.v0.getParent()).getTranslationY() : 0;
                int i5 = this.i0;
                int[] iArr6 = this.j0;
                if (i5 <= translationY || iArr6[1] - iArr5[1] <= i5) {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                } else {
                    c3 = 0;
                }
                this.i0 = translationY;
                float S111 = gl.S1(x77Var.Q.getX() + t77Var.getX(), iArr6[c3], 1.0f - x77Var.E);
                float S112 = gl.S1(x77Var.Q.getY() + t77Var.getY(), iArr6[1], 1.0f - x77Var.E);
                canvas2.save();
                canvas2.translate(S111, S112);
                float S113 = gl.S1(1.0f, t77Var.getScaleX(), x77Var.E);
                canvas2.scale(S113, S113, (-x77Var.Q.getX()) + t77Var.getWidth(), (-x77Var.Q.getY()) + t77Var.getHeight());
                x77Var.Q.getTransitionParams().L1 = 1.0f - x77Var.E;
                x77Var.Q.getTransitionParams().h0 = rect.left * x77Var.E;
                x77Var.Q.getTransitionParams().k0 = rect.top * x77Var.E;
                x77Var.Q.getTransitionParams().i0 = rect.right * x77Var.E;
                lc2 transitionParams = x77Var.Q.getTransitionParams();
                float f14 = rect.bottom;
                float f15 = x77Var.E;
                transitionParams.j0 = f14 * f15;
                x77Var.Q.setTimeAlpha(1.0f - f15);
                if (x77Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, x77Var.v0.getWidth(), x77Var.v0.getHeight(), (int) (x77Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, x77Var.Q.getPaddingTop());
                    x77Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, x77Var.v0.getWidth(), x77Var.v0.getHeight(), (int) ((1.0f - x77Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, x77Var.v0.getPaddingTop());
                    x77Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                x77Var.Q.draw(canvas2);
                if (x77Var.Q.getTransitionParams().x0) {
                    x77Var.Q.h1(canvas2, 1.0f);
                    x77Var.Q.A1(1.0f - x77Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = gl.P;
            rectF2.set(0.0f, S16, getWidth(), gl.M(14.0f) + S16);
            zm3 zm3Var = this.k0;
            zm3Var.r(canvas2, rectF2, 1, S17);
            rectF2.set(0.0f, S18 - gl.M(14.0f), getWidth(), S18);
            zm3Var.r(canvas2, rectF2, 3, S19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (x77Var.w) {
            if (x77Var.y) {
                x77Var.o(r10, 1.0f);
                c = 0;
                x77Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i6 = iArr[c];
            int width = x77Var.X.getWidth();
            x77Var.X.getHeight();
            canvas2.translate(gl.S1(gl.M(6.0f) + (i6 - (width - r4.m())), x77Var.X.getX(), x77Var.E), gl.S1(iArr[r10], x77Var.X.getY(), x77Var.E));
            if (x77Var.s && x77Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, x77Var.X.getWidth(), x77Var.X.getHeight(), (int) (x77Var.E * 255.0f), 31);
            }
            x77Var.X.draw(canvas2);
            if (x77Var.s && x77Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (x77Var.l0 != null) {
            if (x77Var.J == null) {
                x77Var.J = new tl(gl.M(24.0f), 23, this, false);
            }
            Rect rect2 = gl.Q;
            rect2.set((int) ((x77Var.l0.right - gl.M(12.0f)) - gl.M(24.0f)), (int) ((x77Var.l0.bottom - gl.M(12.0f)) - gl.M(24.0f)), (int) (x77Var.l0.right - gl.M(12.0f)), (int) (x77Var.l0.bottom - gl.M(12.0f)));
            RectF rectF3 = gl.P;
            rectF3.set(rect2);
            rectF3.inset(-gl.M(12.0f), -gl.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.l0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (x77Var.J.e() * 30.0f * x77Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            x77Var.J.setBounds(rect2);
            tl tlVar = x77Var.J;
            tlVar.w = (int) (x77Var.E * 255.0f);
            tlVar.draw(canvas2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x77 x77Var = this.n0;
        if (x77Var.w) {
            if (view == x77Var.X) {
                return false;
            }
            ec2 ec2Var = x77Var.Q;
            if (view == ec2Var && ec2Var != null && ec2Var.getCurrentPosition() == null) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
