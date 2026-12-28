// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pc7 extends zua {
    public final int[] a0;
    public final int[] b0;
    public int c0;
    public final int[] d0;
    public final bl2 e0;
    public final Paint f0;
    public final /* synthetic */ wie g0;
    public final /* synthetic */ vc7 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc7(vc7 vc7Var, Context context, wie wieVar) {
        super(context, null);
        this.h0 = vc7Var;
        this.g0 = wieVar;
        this.a0 = new int[2];
        this.b0 = new int[2];
        this.c0 = 0;
        this.d0 = new int[2];
        this.e0 = new bl2((byte) 17);
        h63 h63Var = h63.f;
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
        od2 od2Var;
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
        vc7 vc7Var = this.h0;
        int[] iArr2 = vc7Var.u0;
        Paint paint = vc7Var.W;
        float[] fArr = vc7Var.v0;
        Rect rect = vc7Var.B0;
        qc7 qc7Var = vc7Var.N;
        if (vc7Var.w && (od2Var = vc7Var.T) != null && od2Var.getCurrentPosition() == null) {
            if (vc7Var.x) {
                uy1 uy1Var = vc7Var.V;
                if (uy1Var != null) {
                    uy1Var.setAlpha(0.0f);
                } else {
                    sm4 sm4Var = vc7Var.p0;
                    if (sm4Var != null) {
                        sm4Var.O(true);
                    }
                }
                vc7Var.x = false;
            }
            if (vc7Var.T.getMessageObject() == null || vc7Var.T.getMessageObject().D != 15) {
                textX = vc7Var.T.getTextX();
                textY = vc7Var.T.getTextY();
            } else {
                textX = vc7Var.T.getPhotoImage().O0;
                textY = vc7Var.T.getPhotoImage().P0;
            }
            float x = vc7Var.T.getX() + qc7Var.getX() + textX;
            float y = vc7Var.T.getY() + qc7Var.getY() + textY;
            float f7 = textX;
            if (vc7Var.T.getMessageObject() != null) {
                xa7 messageObject = vc7Var.T.getMessageObject();
                c2 = 3;
                if (messageObject.P1 >= 1 && messageObject.k != null && !messageObject.E2()) {
                    int i2 = messageObject.P1;
                    int i3 = messageObject.Q1;
                    boolean z = i2 == i3;
                    switch (Math.max(i2, i3)) {
                        case 0:
                        case 1:
                        case 2:
                            TextPaint[] textPaintArr = aje.s2;
                            if (!z) {
                                textPaint = textPaintArr[2];
                                break;
                            } else {
                                textPaint = textPaintArr[0];
                                break;
                            }
                        case 3:
                            TextPaint[] textPaintArr2 = aje.s2;
                            if (!z) {
                                textPaint = textPaintArr2[3];
                                break;
                            } else {
                                textPaint = textPaintArr2[1];
                                break;
                            }
                        case 4:
                            TextPaint[] textPaintArr3 = aje.s2;
                            if (!z) {
                                textPaint = textPaintArr3[4];
                                break;
                            } else {
                                textPaint = textPaintArr3[2];
                                break;
                            }
                        case 5:
                            TextPaint[] textPaintArr4 = aje.s2;
                            if (!z) {
                                textPaint = textPaintArr4[5];
                                break;
                            } else {
                                textPaint = textPaintArr4[3];
                                break;
                            }
                        case 6:
                            TextPaint[] textPaintArr5 = aje.s2;
                            if (!z) {
                                textPaint = textPaintArr5[5];
                                break;
                            } else {
                                textPaint = textPaintArr5[4];
                                break;
                            }
                        default:
                            textPaint = aje.s2[5];
                            break;
                    }
                } else {
                    textPaint = aje.i2;
                }
            } else {
                c2 = 3;
                textPaint = aje.i2;
            }
            float textSize = textPaint.getTextSize();
            uy1 uy1Var2 = vc7Var.V;
            if (uy1Var2 != null) {
                int[] iArr3 = this.a0;
                uy1Var2.getLocationOnScreen(iArr3);
                float paddingLeft = vc7Var.V.getPaddingLeft() + iArr3[0];
                float paddingTop = (vc7Var.V.getPaddingTop() + iArr3[1]) - vc7Var.V.getScrollY();
                float textSize2 = vc7Var.V.getTextSize();
                int i4 = iArr3[1];
                float f8 = i4;
                height = vc7Var.V.getMeasuredHeight() + i4;
                float V1 = nm.V1(paddingLeft, x, vc7Var.H);
                float V12 = nm.V1(paddingTop, y, vc7Var.H);
                float V13 = nm.V1(textSize2, textSize, vc7Var.H);
                f = textY;
                f3 = V12;
                f4 = f8;
                f5 = V13;
                f2 = V1;
            } else {
                sm4 sm4Var2 = vc7Var.p0;
                if (sm4Var2 != null) {
                    float[] fArr2 = (float[]) sm4Var2.c;
                    if (((boolean[]) sm4Var2.d)[0] && sm4Var2.b) {
                        f = textY;
                        i = 4;
                    } else {
                        nkf nkfVar = (nkf) ((cz) sm4Var2.e).d;
                        nkfVar.getLocationOnScreen(nkfVar.P3);
                        int[] iArr4 = nkfVar.P3;
                        f = textY;
                        fArr2[0] = iArr4[0] + nkfVar.l3;
                        float f9 = iArr4[1];
                        fArr2[1] = nkfVar.m3 + f9;
                        RectF rectF = nkfVar.l0;
                        fArr2[2] = rectF.top + f9;
                        fArr2[c2] = f9 + rectF.bottom;
                        sm4Var2.b = true;
                        i = 4;
                    }
                    System.arraycopy(fArr2, 0, fArr, 0, i);
                    float textSize3 = ((nkf) ((cz) vc7Var.p0.e).d).d.getTextSize();
                    f4 = fArr[2];
                    float f10 = fArr[c2];
                    float V14 = nm.V1(fArr[0], x, vc7Var.H);
                    float V15 = nm.V1(fArr[1], y, vc7Var.H);
                    height = f10;
                    f2 = V14;
                    f3 = V15;
                    f5 = nm.V1(textSize3, textSize, vc7Var.H);
                } else {
                    f = textY;
                    height = getHeight();
                    f2 = x;
                    f3 = y;
                    f4 = 0.0f;
                    f5 = textSize;
                }
            }
            float f11 = vc7Var.H;
            if (vc7Var.y0 != null) {
                f4 = vc7Var.z0;
            }
            float V16 = nm.V1(f4, ((1.0f - qc7Var.getScaleY()) * qc7Var.getHeight()) + qc7Var.getY(), vc7Var.H);
            float V17 = nm.V1(0.0f, qc7Var.canScrollVertically(-1) ? 1.0f : 0.0f, vc7Var.H);
            if (vc7Var.y0 != null) {
                height = vc7Var.A0;
            }
            float V18 = nm.V1(height, qc7Var.getY() + qc7Var.getHeight(), vc7Var.H);
            float V19 = nm.V1(0.0f, qc7Var.canScrollVertically(1) ? 1.0f : 0.0f, vc7Var.H);
            iArr = iArr2;
            float f12 = f;
            canvas.saveLayerAlpha(0.0f, V16 + 1.0f, getWidth(), V18 - 1.0f, yv7.d4, 31);
            if (vc7Var.V != null) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate((-vc7Var.V.getX()) - vc7Var.V.getPaddingLeft(), ((-vc7Var.V.getY()) - vc7Var.V.getPaddingTop()) + vc7Var.V.getScrollY());
                float alpha = vc7Var.V.getAlpha();
                vc7Var.V.setAlpha(1.0f);
                if (vc7Var.H >= 0.001f) {
                    f6 = alpha;
                } else if (vc7Var.Y != null) {
                    canvas2.save();
                    canvas2.translate(0.0f, vc7Var.V.getY());
                    f6 = alpha;
                    canvas2.saveLayerAlpha(vc7Var.V.getX() + vc7Var.V.getPaddingLeft(), 0.0f, ((vc7Var.V.getX() + vc7Var.V.getPaddingLeft()) + vc7Var.V.getWidth()) - vc7Var.V.getPaddingRight(), vc7Var.V.getHeight(), (int) g59.u(vc7Var.H, 0.1f, 1.0f, 255.0f), 31);
                    vc7Var.Y.a(canvas2);
                    canvas2.restore();
                    canvas2.restore();
                } else {
                    f6 = alpha;
                    paint.setColor(aje.u0(aje.De, this.g0));
                    paint.setAlpha((int) g59.u(vc7Var.H, 0.1f, 1.0f, paint.getAlpha()));
                    canvas2.drawRect(vc7Var.V.getPaddingLeft(), vc7Var.V.getY(), ((vc7Var.V.getX() + vc7Var.V.getPaddingLeft()) + vc7Var.V.getWidth()) - vc7Var.V.getPaddingRight(), vc7Var.V.getY() + vc7Var.V.getHeight(), paint);
                }
                d dVar = vc7Var.X;
                if (dVar != null) {
                    dVar.a(canvas2, new v7f() { // from class: oc7
                        @Override // v7f
                        public final Object run() {
                            Canvas canvas3 = canvas2;
                            canvas3.save();
                            vc7 vc7Var2 = pc7.this.h0;
                            canvas3.translate(vc7Var2.V.getX(), vc7Var2.V.getY() - vc7Var2.V.getScrollY());
                            float textSize4 = f5 / vc7Var2.V.getTextSize();
                            canvas3.scale(textSize4, textSize4, vc7Var2.V.getPaddingLeft(), vc7Var2.V.getPaddingTop());
                            vc7Var2.V.draw(canvas3);
                            canvas3.restore();
                            return Boolean.TRUE;
                        }
                    });
                }
                vc7Var.V.setAlpha(f6);
                canvas2.restore();
            } else {
                canvas2 = canvas;
                if (vc7Var.p0 != null) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - f11) * 255.0f), 31);
                    canvas2.translate(f2, f3);
                    float textSize4 = f5 / ((nkf) ((cz) vc7Var.p0.e).d).d.getTextSize();
                    canvas2.scale(textSize4, textSize4);
                    sm4 sm4Var3 = vc7Var.p0;
                    if (!((boolean[]) sm4Var3.d)[0]) {
                        nkf nkfVar2 = (nkf) ((cz) sm4Var3.e).d;
                        StaticLayout staticLayout = nkfVar2.S0;
                        TextPaint textPaint2 = nkfVar2.d;
                        if (staticLayout != null) {
                            int alpha2 = textPaint2.getAlpha();
                            textPaint2.setAlpha(yv7.d4);
                            nkfVar2.S0.draw(canvas2);
                            textPaint2.setAlpha(alpha2);
                        }
                    }
                    canvas2.restore();
                }
            }
            r10 = 1;
            vc7Var.T.getTransitionParams().y0 = true;
            od2 od2Var2 = vc7Var.y0;
            if (od2Var2 == null) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f11 * 255.0f), 31);
                canvas2.translate(f2, f3);
                canvas2.translate(-f7, -f12);
                float V110 = nm.V1(1.0f, qc7Var.getScaleX(), vc7Var.H);
                canvas2.scale(V110, V110, (-vc7Var.T.getX()) + qc7Var.getWidth(), (-vc7Var.T.getY()) + qc7Var.getHeight());
                float f13 = f5 / textSize;
                canvas2.scale(f13, f13, f7, f12);
                if (vc7Var.T.M0()) {
                    canvas2.save();
                    canvas2.translate(0.0f, vc7Var.T.getPaddingTop());
                    vc7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                }
                vc7Var.T.draw(canvas2);
                canvas2.restore();
            } else {
                int[] iArr5 = this.b0;
                od2Var2.getLocationInWindow(iArr5);
                int translationY = vc7Var.y0.getParent() instanceof View ? (int) ((View) vc7Var.y0.getParent()).getTranslationY() : 0;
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
                float V111 = nm.V1(vc7Var.T.getX() + qc7Var.getX(), iArr6[c3], 1.0f - vc7Var.H);
                float V112 = nm.V1(vc7Var.T.getY() + qc7Var.getY(), iArr6[1], 1.0f - vc7Var.H);
                canvas2.save();
                canvas2.translate(V111, V112);
                float V113 = nm.V1(1.0f, qc7Var.getScaleX(), vc7Var.H);
                canvas2.scale(V113, V113, (-vc7Var.T.getX()) + qc7Var.getWidth(), (-vc7Var.T.getY()) + qc7Var.getHeight());
                vc7Var.T.getTransitionParams().N1 = 1.0f - vc7Var.H;
                vc7Var.T.getTransitionParams().h0 = rect.left * vc7Var.H;
                vc7Var.T.getTransitionParams().k0 = rect.top * vc7Var.H;
                vc7Var.T.getTransitionParams().i0 = rect.right * vc7Var.H;
                vd2 transitionParams = vc7Var.T.getTransitionParams();
                float f14 = rect.bottom;
                float f15 = vc7Var.H;
                transitionParams.j0 = f14 * f15;
                vc7Var.T.setTimeAlpha(1.0f - f15);
                if (vc7Var.T.M0()) {
                    canvas2.saveLayerAlpha(0.0f, 0.0f, vc7Var.y0.getWidth(), vc7Var.y0.getHeight(), (int) (vc7Var.H * 255.0f), 31);
                    canvas2.translate(0.0f, vc7Var.T.getPaddingTop());
                    vc7Var.T.N0(canvas2, true, false);
                    canvas2.restore();
                    canvas2.saveLayerAlpha(0.0f, 0.0f, vc7Var.y0.getWidth(), vc7Var.y0.getHeight(), (int) ((1.0f - vc7Var.H) * 255.0f), 31);
                    canvas2.translate(0.0f, vc7Var.y0.getPaddingTop());
                    vc7Var.y0.N0(canvas2, true, false);
                    canvas2.restore();
                }
                vc7Var.T.draw(canvas2);
                if (vc7Var.T.getTransitionParams().x0) {
                    vc7Var.T.j1(canvas2, 1.0f);
                    vc7Var.T.C1(1.0f - vc7Var.H, canvas2, true);
                }
                canvas2.restore();
            }
            canvas2.save();
            RectF rectF2 = nm.P;
            rectF2.set(0.0f, V16, getWidth(), nm.M(14.0f) + V16);
            bl2 bl2Var = this.e0;
            bl2Var.l(canvas2, rectF2, 1, V17);
            rectF2.set(0.0f, V18 - nm.M(14.0f), getWidth(), V18);
            bl2Var.l(canvas2, rectF2, 3, V19);
            canvas2.restore();
            canvas2.restore();
        } else {
            canvas2 = canvas;
            r10 = 1;
            iArr = iArr2;
        }
        if (vc7Var.w) {
            if (vc7Var.y) {
                vc7Var.o(r10, 1.0f);
                c = 0;
                vc7Var.y = false;
            } else {
                c = 0;
            }
            canvas2.save();
            int i6 = iArr[c];
            int width = vc7Var.a0.getWidth();
            vc7Var.a0.getHeight();
            canvas2.translate(nm.V1(nm.M(6.0f) + (i6 - (width - r4.m())), vc7Var.a0.getX(), vc7Var.H), nm.V1(iArr[r10], vc7Var.a0.getY(), vc7Var.H));
            if (vc7Var.s && vc7Var.r) {
                canvas2.saveLayerAlpha(0.0f, 0.0f, vc7Var.a0.getWidth(), vc7Var.a0.getHeight(), (int) (vc7Var.H * 255.0f), 31);
            }
            vc7Var.a0.draw(canvas2);
            if (vc7Var.s && vc7Var.r) {
                canvas2.restore();
            }
            canvas2.restore();
        }
        super.dispatchDraw(canvas);
        if (vc7Var.o0 != null) {
            if (vc7Var.M == null) {
                vc7Var.M = new an(nm.M(24.0f), 23, this, false);
            }
            Rect rect2 = nm.Q;
            rect2.set((int) ((vc7Var.o0.right - nm.M(12.0f)) - nm.M(24.0f)), (int) ((vc7Var.o0.bottom - nm.M(12.0f)) - nm.M(24.0f)), (int) (vc7Var.o0.right - nm.M(12.0f)), (int) (vc7Var.o0.bottom - nm.M(12.0f)));
            RectF rectF3 = nm.P;
            rectF3.set(rect2);
            rectF3.inset(-nm.M(12.0f), -nm.M(6.0f));
            float height2 = rectF3.height() / 2.0f;
            Paint paint2 = this.f0;
            paint2.setColor(503316480);
            paint2.setAlpha((int) (vc7Var.M.e() * 30.0f * vc7Var.H));
            canvas2.drawRoundRect(rectF3, height2, height2, paint2);
            vc7Var.M.setBounds(rect2);
            an anVar = vc7Var.M;
            anVar.w = (int) (vc7Var.H * 255.0f);
            anVar.draw(canvas2);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vc7 vc7Var = this.h0;
        if (vc7Var.w) {
            if (view == vc7Var.a0) {
                return false;
            }
            od2 od2Var = vc7Var.T;
            if (view == od2Var && od2Var != null && od2Var.getCurrentPosition() == null) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }
}
