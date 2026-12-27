// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cj7 extends c5b {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final s63 e0;
    public final Paint f0;
    public final /* synthetic */ bqd g0;
    public final /* synthetic */ hj7 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj7(hj7 hj7Var, Context context, bqd bqdVar) {
        super(context, null);
        this.h0 = hj7Var;
        this.g0 = bqdVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new s63((byte) 13);
        c93 c93Var = c93.f;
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
        vf2 vf2Var;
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
        hj7 hj7Var = this.h0;
        int[] iArr2 = hj7Var.u0;
        Paint paint = hj7Var.W;
        float[] fArr = hj7Var.v0;
        Rect rect = hj7Var.B0;
        dj7 dj7Var = hj7Var.N;
        if (hj7Var.w && (vf2Var = hj7Var.T) != null && vf2Var.getCurrentPosition() == null) {
            if (hj7Var.x) {
                o02 o02Var = hj7Var.V;
                if (o02Var != null) {
                    o02Var.setAlpha(0.0f);
                } else {
                    lq4 lq4Var = hj7Var.p0;
                    if (lq4Var != null) {
                        lq4Var.G(true);
                    }
                }
                hj7Var.x = false;
            }
            if (hj7Var.T.getMessageObject() == null || hj7Var.T.getMessageObject().D != 15) {
                textX = hj7Var.T.getTextX();
                textY = hj7Var.T.getTextY();
            } else {
                textX = hj7Var.T.getPhotoImage().O0;
                textY = hj7Var.T.getPhotoImage().P0;
            }
            float x = hj7Var.T.getX() + dj7Var.getX() + textX;
            float y = hj7Var.T.getY() + dj7Var.getY() + textY;
            float f7 = textX;
            if (hj7Var.T.getMessageObject() != null) {
                hh7 messageObject = hj7Var.T.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.D2()) {
                    int i2 = messageObject.P1;
                    int i3 = messageObject.Q1;
                    boolean z = i2 == i3;
                    switch (Math.max(i2, i3)) {
                        case 0:
                        case 1:
                        case 2:
                            TextPaint[] textPaintArr = fqd.s2;
                            if (!z) {
                                textPaint = textPaintArr[2];
                                break;
                            } else {
                                textPaint = textPaintArr[0];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = fqd.s2;
                            if (!z) {
                                textPaint = textPaintArr2[3];
                                break;
                            } else {
                                textPaint = textPaintArr2[1];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = fqd.s2;
                            if (!z) {
                                textPaint = textPaintArr3[4];
                                break;
                            } else {
                                textPaint = textPaintArr3[2];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = fqd.s2;
                            if (!z) {
                                textPaint = textPaintArr4[5];
                                break;
                            } else {
                                textPaint = textPaintArr4[3];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = fqd.s2;
                            if (!z) {
                                textPaint = textPaintArr5[5];
                                break;
                            } else {
                                textPaint = textPaintArr5[4];
                                break;
                            }
                        default:
                            textPaint = fqd.s2[5];
                            break;
                    }
                } else {
                    textPaint = fqd.i2;
                }
            } else {
                c2 = 3;
                textPaint = fqd.i2;
            }
            float textSize = textPaint.getTextSize();
            o02 o02Var2 = hj7Var.V;
            if (o02Var2 != null) {
                int[] iArr3 = this.a0;
                o02Var2.getLocationOnScreen(iArr3);
                float paddingLeft = hj7Var.V.getPaddingLeft() + iArr3[0];
                float paddingTop = (hj7Var.V.getPaddingTop() + iArr3[1]) - hj7Var.V.getScrollY();
                float textSize2 = hj7Var.V.getTextSize();
                int i4 = iArr3[1];
                float f8 = i4;
                height = hj7Var.V.getMeasuredHeight() + i4;
                float V1 = an.V1(paddingLeft, x, hj7Var.H);
                float V12 = an.V1(paddingTop, y, hj7Var.H);
                float V13 = an.V1(textSize2, textSize, hj7Var.H);
                f = textY;
                f3 = V12;
                f4 = f8;
                f5 = V13;
                f2 = V1;
            } else {
                lq4 lq4Var2 = hj7Var.p0;
                if (lq4Var2 != null) {
                    float[] fArr2 = (float[]) lq4Var2.b;
                    if (((boolean[]) lq4Var2.c)[0] && lq4Var2.a) {
                        f = textY;
                        i = 4;
                    } else {
                        mse mseVar = (mse) ((rz) lq4Var2.d).d;
                        mseVar.getLocationOnScreen(mseVar.P3);
                        int[] iArr4 = mseVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + mseVar.l3;
                        float f9 = iArr4[1];
                        fArr2[1] = mseVar.m3 + f9;
                        RectF rectF = mseVar.l0;
                        fArr2[2] = rectF.top + f9;
                        fArr2[c2] = f9 + rectF.bottom;
                        lq4Var2.a = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((mse) ((rz) hj7Var.p0.d).d).d.getTextSize();
                    f4 = fArr[2];
                    float f10 = fArr[c2];
                    float V14 = an.V1(fArr[0], x, hj7Var.H);
                    float V15 = an.V1(fArr[1], y, hj7Var.H);
                    height = f10;
                    f2 = V14;
                    f3 = V15;
                    f5 = an.V1(textSize3, textSize, hj7Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f11 = hj7Var.H;
            if (hj7Var.y0 != null) {
                f4 = hj7Var.z0;
            }
            float V16 = an.V1(f4, ((1.0f - dj7Var.getScaleY()) * dj7Var.getHeight()) + dj7Var.getY(), hj7Var.H);
            float V17 = an.V1(0.0f, dj7Var.canScrollVertically(-1) ? 1.0f : 0.0f, hj7Var.H);
            if (hj7Var.y0 != null) {
                height = hj7Var.A0;
            }
            float V18 = an.V1(height, dj7Var.getY() + dj7Var.getHeight(), hj7Var.H);
            float V19 = an.V1(0.0f, dj7Var.canScrollVertically(1) ? 1.0f : 0.0f, hj7Var.H);
            iArr = iArr2;
            float f12 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, q28.d4, 31);
            if (hj7Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-hj7Var.V.getX()) - hj7Var.V.getPaddingLeft(), ((-hj7Var.V.getY()) - hj7Var.V.getPaddingTop()) + hj7Var.V.getScrollY());
                float alpha = hj7Var.V.getAlpha();
                hj7Var.V.setAlpha(1.0f);
                if (hj7Var.H >= 0.001f) {
                    f6 = alpha;
                } else if (hj7Var.Y != null) {
                    canvas2.save();
                    canvas2.translate(0.0f, hj7Var.V.getY());
                    f6 = alpha;
                    canvas2.saveLayerAlpha(hj7Var.V.getX() + hj7Var.V.getPaddingLeft(), 0.0f, ((hj7Var.V.getX() + hj7Var.V.getPaddingLeft()) + hj7Var.V.getWidth()) - hj7Var.V.getPaddingRight(), hj7Var.V.getHeight(), (int) dd9.u(hj7Var.H, 0.1f, 1.0f, 255.0f), 31);
                    hj7Var.Y.a(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    f6 = alpha;
                    paint.setColor(fqd.u0(fqd.De, this.g0));
                    paint.setAlpha((int) dd9.u(hj7Var.H, 0.1f, 1.0f, paint.getAlpha()));
                    canvas2.drawRect(hj7Var.V.getPaddingLeft(), hj7Var.V.getY(), ((hj7Var.V.getX() + hj7Var.V.getPaddingLeft()) + hj7Var.V.getWidth()) - hj7Var.V.getPaddingRight(), hj7Var.V.getY() + hj7Var.V.getHeight(), paint);
                }
                d dVar = hj7Var.X;
                if (dVar != null) {
                    dVar.a(canvas2, new wfe() { // from class: bj7
                        @Override // wfe
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            hj7 hj7Var2 = cj7.this.h0;
                            canvas3.translate(hj7Var2.V.getX(), hj7Var2.V.getY() - hj7Var2.V.getScrollY());
                            float textSize4 = f5 / hj7Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, hj7Var2.V.getPaddingLeft(), hj7Var2.V.getPaddingTop());
                            hj7Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                hj7Var.V.setAlpha(f6);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (hj7Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((mse) ((rz) hj7Var.p0.d).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    lq4 lq4Var3 = hj7Var.p0;
                    if (!((boolean[]) lq4Var3.c)[0]) {
                        mse mseVar2 = (mse) ((rz) lq4Var3.d).d;
                        StaticLayout staticLayout = mseVar2.S0;
                        TextPaint textPaint2 = mseVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(q28.d4);
                            mseVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            hj7Var.T.getTransitionParams().y0 = true;
            vf2 vf2Var2 = hj7Var.y0;
            if (vf2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f11 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f7, -f12);
                float V110 = an.V1(1.0f, dj7Var.getScaleX(), hj7Var.H);
                canvas2.scale(V110, V110, (-hj7Var.T.getX()) + dj7Var.getWidth(), (-hj7Var.T.getY()) + dj7Var.getHeight());
                float f13 = f5 / textSize;
                canvas2.scale(f13, f13, f7, f12);
                if (hj7Var.T.M0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, hj7Var.T.getPaddingTop());
                    hj7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                }
                hj7Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                vf2Var2.getLocationInWindow(iArr5);
                int translationY = hj7Var.y0.getParent() instanceof View ? (int) ((View) hj7Var.y0.getParent()).getTranslationY() : 0;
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
                float V111 = an.V1(hj7Var.T.getX() + dj7Var.getX(), iArr6[c3], 1.0f - hj7Var.H);
                float V112 = an.V1(hj7Var.T.getY() + dj7Var.getY(), iArr6[1], 1.0f - hj7Var.H);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = an.V1(1.0f, dj7Var.getScaleX(), hj7Var.H);
                canvas2.scale(V113, V113, (-hj7Var.T.getX()) + dj7Var.getWidth(), (-hj7Var.T.getY()) + dj7Var.getHeight());
                hj7Var.T.getTransitionParams().N1 = 1.0f - hj7Var.H;
                hj7Var.T.getTransitionParams().h0 = rect.left * hj7Var.H;
                hj7Var.T.getTransitionParams().k0 = rect.top * hj7Var.H;
                hj7Var.T.getTransitionParams().i0 = rect.right * hj7Var.H;
                cg2 transitionParams = hj7Var.T.getTransitionParams();
                float f14 = rect.bottom;
                float f15 = hj7Var.H;
                transitionParams.j0 = f14 * f15;
                hj7Var.T.setTimeAlpha(1.0f - f15);
                if (hj7Var.T.M0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, hj7Var.y0.getWidth(), hj7Var.y0.getHeight(), (int) (hj7Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, hj7Var.T.getPaddingTop());
                    hj7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, hj7Var.y0.getWidth(), hj7Var.y0.getHeight(), (int) ((1.0f - hj7Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, hj7Var.y0.getPaddingTop());
                    hj7Var.y0.N0(canvas2, true, false);
                    canvas2.restore();
                }
                hj7Var.T.draw(canvas2);
                if (hj7Var.T.getTransitionParams().x0) {
                    hj7Var.T.j1(canvas2, 1.0f);
                    hj7Var.T.C1(1.0f - hj7Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = an.P;
            rectF2.set(0.0f, V16, getWidth(), an.M(14.0f) + V16);
            s63 s63Var = this.e0;
            s63Var.l(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - an.M(14.0f), getWidth(), V18);
            s63Var.l(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (hj7Var.w) {
            if (hj7Var.y) {
                hj7Var.o(r10, 1.0f);
                c = 0;
                hj7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i6 = iArr[c];
            int width = hj7Var.a0.getWidth();
            hj7Var.a0.getHeight();
            canvas2.translate(an.V1(an.M(6.0f) + (i6 - (width - r4.m())), hj7Var.a0.getX(), hj7Var.H), an.V1(iArr[r10], hj7Var.a0.getY(), hj7Var.H));
            if (hj7Var.s && hj7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, hj7Var.a0.getWidth(), hj7Var.a0.getHeight(), (int) (hj7Var.H * 255.0f), 31);
            }
            hj7Var.a0.draw(canvas2);
            if (hj7Var.s && hj7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (hj7Var.o0 != null) {
            if (hj7Var.M == null) {
                hj7Var.M = new nn(an.M(24.0f), 23, this, false);
            }
            Rect rect2 = an.Q;
            rect2.set((int) ((hj7Var.o0.right - an.M(12.0f)) - an.M(24.0f)), (int) ((hj7Var.o0.bottom - an.M(12.0f)) - an.M(24.0f)), (int) (hj7Var.o0.right - an.M(12.0f)), (int) (hj7Var.o0.bottom - an.M(12.0f)));
            RectF rectF3 = an.P;
            rectF3.set(rect2);
            rectF3.inset(-an.M(12.0f), -an.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (hj7Var.M.e() * 30.0f * hj7Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            hj7Var.M.setBounds(rect2);
            nn nnVar = hj7Var.M;
            nnVar.w = (int) (hj7Var.H * 255.0f);
            nnVar.draw(canvas2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hj7 hj7Var = this.h0;
        if (hj7Var.w) {
            if (view == hj7Var.a0) {
                return false;
            }
            vf2 vf2Var = hj7Var.T;
            if (view == vf2Var && vf2Var != null && vf2Var.getCurrentPosition() == null) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
