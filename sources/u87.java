// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u87 extends rqa {
    public final int[] m0;
    public final int[] n0;
    public int o0;
    public final int[] p0;
    public final cn3 q0;
    public final Paint r0;
    public final /* synthetic */ trb s0;
    public final /* synthetic */ z87 t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u87(z87 z87Var, Context context, trb trbVar) {
        super(context, null);
        this.t0 = z87Var;
        this.s0 = trbVar;
        this.m0 = new int[2];
        this.n0 = new int[2];
        this.o0 = 0;
        this.p0 = new int[2];
        this.q0 = new cn3((byte) 8);
        v43 v43Var = v43.f;
        this.r0 = new Paint(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v5 */
    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        final Canvas canvas2;
        ?? r10;
        int[] iArr;
        char c;
        fc2 fc2Var;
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
        z87 z87Var = this.t0;
        int[] iArr2 = z87Var.r0;
        Paint paint = z87Var.T;
        float[] fArr = z87Var.s0;
        Rect rect = z87Var.y0;
        v87 v87Var = z87Var.K;
        if (z87Var.w && (fc2Var = z87Var.Q) != null && fc2Var.getCurrentPosition() == null) {
            if (z87Var.x) {
                wx1 wx1Var = z87Var.S;
                if (wx1Var != null) {
                    wx1Var.setAlpha(0.0f);
                } else {
                    zi4 zi4Var = z87Var.m0;
                    if (zi4Var != null) {
                        zi4Var.I(true);
                    }
                }
                z87Var.x = false;
            }
            if (z87Var.Q.getMessageObject() == null || z87Var.Q.getMessageObject().D != 15) {
                textX = z87Var.Q.getTextX();
                textY = z87Var.Q.getTextY();
            } else {
                textX = z87Var.Q.getPhotoImage().L0;
                textY = z87Var.Q.getPhotoImage().M0;
            }
            float x = z87Var.Q.getX() + v87Var.getX() + textX;
            float y = z87Var.Q.getY() + v87Var.getY() + textY;
            float f7 = textX;
            if (z87Var.Q.getMessageObject() != null) {
                a77 messageObject = z87Var.Q.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.u2()) {
                    int i2 = messageObject.P1;
                    int i3 = messageObject.Q1;
                    boolean z = i2 == i3;
                    switch (Math.max(i2, i3)) {
                        case 0:
                        case 1:
                        case 2:
                            TextPaint[] textPaintArr = xrb.y2;
                            if (!z) {
                                textPaint = textPaintArr[2];
                                break;
                            } else {
                                textPaint = textPaintArr[0];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = xrb.y2;
                            if (!z) {
                                textPaint = textPaintArr2[3];
                                break;
                            } else {
                                textPaint = textPaintArr2[1];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = xrb.y2;
                            if (!z) {
                                textPaint = textPaintArr3[4];
                                break;
                            } else {
                                textPaint = textPaintArr3[2];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = xrb.y2;
                            if (!z) {
                                textPaint = textPaintArr4[5];
                                break;
                            } else {
                                textPaint = textPaintArr4[3];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = xrb.y2;
                            if (!z) {
                                textPaint = textPaintArr5[5];
                                break;
                            } else {
                                textPaint = textPaintArr5[4];
                                break;
                            }
                        default:
                            textPaint = xrb.y2[5];
                            break;
                    }
                } else {
                    textPaint = xrb.o2;
                }
            } else {
                c2 = 3;
                textPaint = xrb.o2;
            }
            float textSize = textPaint.getTextSize();
            wx1 wx1Var2 = z87Var.S;
            if (wx1Var2 != null) {
                int[] iArr3 = this.m0;
                wx1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = z87Var.S.getPaddingLeft() + iArr3[0];
                float paddingTop = (z87Var.S.getPaddingTop() + iArr3[1]) - z87Var.S.getScrollY();
                float textSize2 = z87Var.S.getTextSize();
                int i4 = iArr3[1];
                float f8 = i4;
                height = z87Var.S.getMeasuredHeight() + i4;
                float S1 = hl.S1(paddingLeft, x, z87Var.E);
                float S12 = hl.S1(paddingTop, y, z87Var.E);
                float S13 = hl.S1(textSize2, textSize, z87Var.E);
                f = textY;
                f3 = S12;
                f4 = f8;
                f5 = S13;
                f2 = S1;
            } else {
                zi4 zi4Var2 = z87Var.m0;
                if (zi4Var2 != null) {
                    float[] fArr2 = (float[]) zi4Var2.b;
                    if (((boolean[]) zi4Var2.c)[0] && zi4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        orc orcVar = (orc) ((qx) zi4Var2.d).d;
                        orcVar.getLocationOnScreen(orcVar.I3);
                        int[] iArr4 = orcVar.I3;
                        f = textY;
                        fArr2[0] = iArr4[0] + orcVar.e3;
                        float f9 = iArr4[1];
                        fArr2[1] = orcVar.f3 + f9;
                        RectF rectF = orcVar.j0;
                        fArr2[2] = rectF.top + f9;
                        fArr2[c2] = f9 + rectF.bottom;
                        zi4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((orc) ((qx) z87Var.m0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f10 = fArr[c2];
                    float S14 = hl.S1(fArr[0], x, z87Var.E);
                    float S15 = hl.S1(fArr[1], y, z87Var.E);
                    height = f10;
                    f2 = S14;
                    f3 = S15;
                    f5 = hl.S1(textSize3, textSize, z87Var.E);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f11 = z87Var.E;
            if (z87Var.v0 != null) {
                f4 = z87Var.w0;
            }
            float S16 = hl.S1(f4, ((1.0f - v87Var.getScaleY()) * v87Var.getHeight()) + v87Var.getY(), z87Var.E);
            float S17 = hl.S1(0.0f, v87Var.canScrollVertically(-1) ? 1.0f : 0.0f, z87Var.E);
            if (z87Var.v0 != null) {
                height = z87Var.x0;
            }
            float S18 = hl.S1(height, v87Var.getY() + v87Var.getHeight(), z87Var.E);
            float S19 = hl.S1(0.0f, v87Var.canScrollVertically(1) ? 1.0f : 0.0f, z87Var.E);
            iArr = iArr2;
            float f12 = f;
            canvas.saveLayerAlpha(0.0f, S16 + 1.0f, getWidth(), S18 - 1.0f, lq7.d4, 31);
            if (z87Var.S != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-z87Var.S.getX()) - z87Var.S.getPaddingLeft(), ((-z87Var.S.getY()) - z87Var.S.getPaddingTop()) + z87Var.S.getScrollY());
                float alpha = z87Var.S.getAlpha();
                z87Var.S.setAlpha(1.0f);
                if (z87Var.E >= 0.001f) {
                    f6 = alpha;
                } else if (z87Var.V != null) {
                    canvas2.save();
                    canvas2.translate(0.0f, z87Var.S.getY());
                    f6 = alpha;
                    canvas2.saveLayerAlpha(z87Var.S.getX() + z87Var.S.getPaddingLeft(), 0.0f, ((z87Var.S.getX() + z87Var.S.getPaddingLeft()) + z87Var.S.getWidth()) - z87Var.S.getPaddingRight(), z87Var.S.getHeight(), (int) jl9.e(z87Var.E, 0.1f, 1.0f, 255.0f), 31);
                    z87Var.V.a(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    f6 = alpha;
                    paint.setColor(xrb.v0(xrb.Je, this.s0));
                    paint.setAlpha((int) jl9.e(z87Var.E, 0.1f, 1.0f, paint.getAlpha()));
                    canvas2.drawRect(z87Var.S.getPaddingLeft(), z87Var.S.getY(), ((z87Var.S.getX() + z87Var.S.getPaddingLeft()) + z87Var.S.getWidth()) - z87Var.S.getPaddingRight(), z87Var.S.getY() + z87Var.S.getHeight(), paint);
                }
                c cVar = z87Var.U;
                if (cVar != null) {
                    cVar.a(canvas2, new fgc() { // from class: t87
                        @Override // fgc
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            z87 z87Var2 = u87.this.t0;
                            canvas3.translate(z87Var2.S.getX(), z87Var2.S.getY() - z87Var2.S.getScrollY());
                            float textSize4 = f5 / z87Var2.S.getTextSize();
                            canvas3.scale(textSize4, textSize4, z87Var2.S.getPaddingLeft(), z87Var2.S.getPaddingTop());
                            z87Var2.S.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                z87Var.S.setAlpha(f6);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (z87Var.m0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((orc) ((qx) z87Var.m0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    zi4 zi4Var3 = z87Var.m0;
                    if (!((boolean[]) zi4Var3.c)[0]) {
                        orc orcVar2 = (orc) ((qx) zi4Var3.d).d;
                        StaticLayout staticLayout = orcVar2.Q0;
                        TextPaint textPaint2 = orcVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(lq7.d4);
                            orcVar2.Q0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            z87Var.Q.getTransitionParams().y0 = true;
            fc2 fc2Var2 = z87Var.v0;
            if (fc2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f11 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f7, -f12);
                float S110 = hl.S1(1.0f, v87Var.getScaleX(), z87Var.E);
                canvas2.scale(S110, S110, (-z87Var.Q.getX()) + v87Var.getWidth(), (-z87Var.Q.getY()) + v87Var.getHeight());
                float f13 = f5 / textSize;
                canvas2.scale(f13, f13, f7, f12);
                if (z87Var.Q.L0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, z87Var.Q.getPaddingTop());
                    z87Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                }
                z87Var.Q.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.n0;
                fc2Var2.getLocationInWindow(iArr5);
                int translationY = z87Var.v0.getParent() instanceof View ? (int) ((View) z87Var.v0.getParent()).getTranslationY() : 0;
                int i5 = this.o0;
                int[] iArr6 = this.p0;
                if (i5 <= translationY || iArr6[1] - iArr5[1] <= i5) {
                    c3 = 0;
                    iArr6[0] = iArr5[0];
                    iArr6[1] = iArr5[1];
                } else {
                    c3 = 0;
                }
                this.o0 = translationY;
                float S111 = hl.S1(z87Var.Q.getX() + v87Var.getX(), iArr6[c3], 1.0f - z87Var.E);
                float S112 = hl.S1(z87Var.Q.getY() + v87Var.getY(), iArr6[1], 1.0f - z87Var.E);
                canvas2.save();
                canvas2.translate(S111, S112);
                float S113 = hl.S1(1.0f, v87Var.getScaleX(), z87Var.E);
                canvas2.scale(S113, S113, (-z87Var.Q.getX()) + v87Var.getWidth(), (-z87Var.Q.getY()) + v87Var.getHeight());
                z87Var.Q.getTransitionParams().L1 = 1.0f - z87Var.E;
                z87Var.Q.getTransitionParams().h0 = rect.left * z87Var.E;
                z87Var.Q.getTransitionParams().k0 = rect.top * z87Var.E;
                z87Var.Q.getTransitionParams().i0 = rect.right * z87Var.E;
                mc2 transitionParams = z87Var.Q.getTransitionParams();
                float f14 = rect.bottom;
                float f15 = z87Var.E;
                transitionParams.j0 = f14 * f15;
                z87Var.Q.setTimeAlpha(1.0f - f15);
                if (z87Var.Q.L0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, z87Var.v0.getWidth(), z87Var.v0.getHeight(), (int) (z87Var.E * 255.0f), 31);
                    canvas2.translate(0.0f, z87Var.Q.getPaddingTop());
                    z87Var.Q.M0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, z87Var.v0.getWidth(), z87Var.v0.getHeight(), (int) ((1.0f - z87Var.E) * 255.0f), 31);
                    canvas2.translate(0.0f, z87Var.v0.getPaddingTop());
                    z87Var.v0.M0(canvas2, true, false);
                    canvas2.restore();
                }
                z87Var.Q.draw(canvas2);
                if (z87Var.Q.getTransitionParams().x0) {
                    z87Var.Q.h1(canvas2, 1.0f);
                    z87Var.Q.A1(1.0f - z87Var.E, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = hl.P;
            rectF2.set(0.0f, S16, getWidth(), hl.M(14.0f) + S16);
            cn3 cn3Var = this.q0;
            cn3Var.r(canvas2, rectF2, 1, S17);
            rectF2.set(0.0f, S18 - hl.M(14.0f), getWidth(), S18);
            cn3Var.r(canvas2, rectF2, 3, S19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (z87Var.w) {
            if (z87Var.y) {
                z87Var.o(r10, 1.0f);
                c = 0;
                z87Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i6 = iArr[c];
            int width = z87Var.X.getWidth();
            z87Var.X.getHeight();
            canvas2.translate(hl.S1(hl.M(6.0f) + (i6 - (width - r4.m())), z87Var.X.getX(), z87Var.E), hl.S1(iArr[r10], z87Var.X.getY(), z87Var.E));
            if (z87Var.s && z87Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, z87Var.X.getWidth(), z87Var.X.getHeight(), (int) (z87Var.E * 255.0f), 31);
            }
            z87Var.X.draw(canvas2);
            if (z87Var.s && z87Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (z87Var.l0 != null) {
            if (z87Var.J == null) {
                z87Var.J = new ul(hl.M(24.0f), 23, this, false);
            }
            Rect rect2 = hl.Q;
            rect2.set((int) ((z87Var.l0.right - hl.M(12.0f)) - hl.M(24.0f)), (int) ((z87Var.l0.bottom - hl.M(12.0f)) - hl.M(24.0f)), (int) (z87Var.l0.right - hl.M(12.0f)), (int) (z87Var.l0.bottom - hl.M(12.0f)));
            RectF rectF3 = hl.P;
            rectF3.set(rect2);
            rectF3.inset(-hl.M(12.0f), -hl.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.r0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (z87Var.J.e() * 30.0f * z87Var.E));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            z87Var.J.setBounds(rect2);
            ul ulVar = z87Var.J;
            ulVar.w = (int) (z87Var.E * 255.0f);
            ulVar.draw(canvas2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        z87 z87Var = this.t0;
        if (z87Var.w) {
            if (view == z87Var.X) {
                return false;
            }
            fc2 fc2Var = z87Var.Q;
            if (view == fc2Var && fc2Var != null && fc2Var.getCurrentPosition() == null) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
