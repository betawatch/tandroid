// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ugb extends wra {
    public final th4 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final /* synthetic */ vgb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ugb(vgb vgbVar, Activity activity) {
        super(activity, null);
        this.u0 = vgbVar;
        this.q0 = false;
        this.m0 = new th4(activity, new sgb(this));
        this.n0 = new ScaleGestureDetector(activity, new tgb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        vgb vgbVar = this.u0;
        float width2 = width / vgbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = vgbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = vgbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(vgbVar.i0.getX() + vgbVar.r.getX(), vgbVar.i0.getY() + vgbVar.r.getY());
            try {
                Bitmap bitmap2 = textureView.getBitmap((int) (textureView.getWidth() / f), (int) (textureView.getHeight() / f));
                float f2 = 1.0f / width2;
                canvas.scale(f2, f2);
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, new Paint(2));
                bitmap2.recycle();
            } catch (Exception unused) {
            }
            canvas.restore();
        }
        canvas.save();
        canvas.translate(vgbVar.r.getX(), vgbVar.r.getY());
        for (int i = 0; i < vgbVar.r.getChildCount(); i++) {
            View childAt = vgbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == vgbVar.i0) {
                    for (int i2 = 0; i2 < vgbVar.i0.getChildCount(); i2++) {
                        View childAt2 = vgbVar.i0.getChildAt(i2);
                        if (childAt2 != vgbVar.Y0 && childAt2 != vgbVar.C0 && childAt2.getVisibility() == 0) {
                            canvas.save();
                            canvas.translate(childAt2.getX(), childAt2.getY());
                            childAt2.draw(canvas);
                            canvas.restore();
                        }
                    }
                } else {
                    childAt.draw(canvas);
                }
                canvas.restore();
            }
        }
        canvas.restore();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    @Override // wra, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        zfb zfbVar;
        float f;
        float f2;
        k89 k89Var;
        Path path;
        Path path2;
        Path path3;
        vgb vgbVar = this.u0;
        RectF rectF = vgbVar.I;
        RectF rectF2 = vgbVar.e0;
        RectF rectF3 = vgbVar.d0;
        Float f3 = vgbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : vgbVar.L;
        if (!vgbVar.K) {
            canvas.drawColor(yn2.o(-16777216, (int) ((1.0f - floatValue) * vgbVar.J * 255.0f)));
        }
        float S1 = gl.S1(vgbVar.H, 0.0f, vgbVar.J);
        if (vgbVar.J != 1.0f) {
            boolean z3 = vgbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    vgbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(vgbVar.r.getTranslationX(), vgbVar.r.getTranslationY());
                gl.W1(vgbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = vgbVar.f0;
                path.rewind();
                path2 = vgbVar.f0;
                path2.addRoundRect(rectF3, S1, S1, Path.Direction.CW);
                path3 = vgbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(vgbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (vgbVar.r.getTranslationY() * vgbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                zfbVar = vgbVar.w1;
                if (zfbVar != null) {
                    ugb ugbVar = zfbVar.C1;
                    float[] fArr = zfbVar.d2;
                    if (zfbVar.T1) {
                        zfbVar.T1 = r11;
                        if (zfbVar.P1 != null && (k89Var = zfbVar.Q1) != null) {
                            fArr[r11] = k89Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = zfbVar.Q1.getMeasuredHeight() / 2.0f;
                            zfbVar.Q1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (zfbVar.Q1.getScaleX() * (zfbVar.Q1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (zfbVar.Q1.getScaleX() * (zfbVar.Q1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= gl.M(120.0f) || scaleX2 <= ugbVar.getMeasuredHeight() - gl.M(200.0f)) {
                                float M = gl.M(120.0f);
                                a99 a99Var = zfbVar.P1;
                                if (scaleX < M) {
                                    a99Var.setTop(true);
                                    zfbVar.P1.setTranslationY((zfbVar.Q1.getScaleX() * (zfbVar.Q1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    a99Var.setTop((boolean) r11);
                                    zfbVar.P1.setTranslationY((scaleX - r7.getMeasuredHeight()) + gl.M(16.0f));
                                }
                            } else {
                                zfbVar.P1.setTop((boolean) r11);
                                zfbVar.P1.setTranslationY(gl.M(16.0f) + (gl.M(120.0f) - zfbVar.P1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < zfbVar.getMeasuredWidth() / 2.0f) {
                                zfbVar.P1.setMirrorX(true);
                                float measuredWidth = ((zfbVar.P1.getMeasuredWidth() / 2.0f) + zfbVar.P1.getX()) - (fArr[r11] - (zfbVar.Q1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    zfbVar.P1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((zfbVar.P1.getMeasuredWidth() / 2.0f) + zfbVar.P1.getX()) - ((zfbVar.Q1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    zfbVar.P1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                zfbVar.P1.setMirrorX(r11);
                            }
                            zfbVar.P1.setTranslationX((ugbVar.getMeasuredWidth() - zfbVar.P1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (vgbVar.G != null) {
                                    float i = Utilities.i(f - (vgbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    qgb qgbVar = vgbVar.G;
                                    ImageReceiver imageReceiver = qgbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = vgbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) S1);
                                        vgbVar.G.e.setAlpha(i);
                                        vgbVar.G.e.h(canvas, null);
                                        vgbVar.G.e.q0(i2);
                                    } else {
                                        lja ljaVar = qgbVar.d;
                                        if (ljaVar != null) {
                                            ljaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            lja ljaVar2 = vgbVar.G.d;
                                            ljaVar2.g = (int) psb.C(i, 255.0f, i, i);
                                            ljaVar2.draw(canvas);
                                        }
                                    }
                                    vgbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    vgbVar.G.a(canvas, i);
                                    canvas.restore();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                f = 1.0f;
                f2 = 0.0f;
                super.dispatchDraw(canvas);
                if (z2) {
                }
            }
        } else {
            z = false;
        }
        z2 = z ? 1 : 0;
        r11 = z;
        zfbVar = vgbVar.w1;
        if (zfbVar != null) {
        }
        f = 1.0f;
        f2 = 0.0f;
        super.dispatchDraw(canvas);
        if (z2) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
            return super.dispatchKeyEventPreIme(keyEvent);
        }
        this.u0.L();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.o0 = false;
        vgb vgbVar = this.u0;
        hm2 hm2Var = vgbVar.J0;
        if (hm2Var != null && hm2Var.e) {
            float y = vgbVar.J0.getY() + vgbVar.j0.getY() + vgbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + vgbVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            vgbVar.J0.a(false, true);
            vgbVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.W(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (vgbVar.r.getTranslationY() <= 0.0f) {
                fw4 fw4Var = vgbVar.N0;
                if (fw4Var != null && fw4Var.getTranslationY() > 0.0f && !vgbVar.M0) {
                    vgbVar.d(!vgbVar.R1 && vgbVar.N0.getTranslationY() < ((float) vgbVar.N0.getPadding()));
                }
            } else if (vgbVar.L > 0.4f) {
                vgbVar.p(true);
            } else {
                vgbVar.c();
            }
            vgbVar.M0 = false;
            vgbVar.X = false;
            vgbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // wra
    public int getBottomPadding() {
        int height = getHeight();
        vgb vgbVar = this.u0;
        return (height - vgbVar.r.getBottom()) + vgbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        vgb vgbVar = this.u0;
        return (height - vgbVar.c0) - vgbVar.r.getBottom();
    }

    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        w34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        vgb vgbVar = this.u0;
        int i6 = vgbVar.a0;
        int measuredHeight2 = vgbVar.n0.getMeasuredHeight();
        if (vgbVar.W) {
            i6 = 0;
        }
        int i7 = vgbVar.T;
        int b = bze.b((measuredWidth - i7) / 2, vgbVar.Z, (measuredWidth - vgbVar.b0) - i7);
        int i8 = vgbVar.T + b;
        if (vgbVar.W) {
            i5 = vgbVar.U;
        } else {
            int i9 = vgbVar.c0;
            int i10 = vgbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (vgbVar.K) {
                float f = vgbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = vgbVar.U;
                }
            }
            if (i11 - i6 >= gl.M(40.0f)) {
                i6 = i11;
            }
            i5 = vgbVar.U;
        }
        vgbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        vgbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        fgb fgbVar = vgbVar.E2;
        if (fgbVar != null) {
            fgbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        fw4 fw4Var = vgbVar.N0;
        if (fw4Var != null) {
            fw4Var.layout((measuredWidth - fw4Var.getMeasuredWidth()) / 2, 0, (vgbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        lgb lgbVar = vgbVar.d1;
        if (lgbVar != null && (emojiView = lgbVar.f.getEmojiView()) != null) {
            emojiView.layout(vgbVar.Z, (measuredHeight - vgbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - vgbVar.b0, measuredHeight - vgbVar.c0);
        }
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            w34 w34Var = zfbVar.j2;
            if (w34Var != null) {
                w34Var.layout(vgbVar.Z, (measuredHeight - vgbVar.c0) - w34Var.getMeasuredHeight(), measuredWidth - vgbVar.b0, measuredHeight - vgbVar.c0);
            }
            a99 a99Var = vgbVar.w1.P1;
            if (a99Var != null) {
                int i12 = vgbVar.Z;
                a99Var.layout(i12, vgbVar.a0, a99Var.getMeasuredWidth() + i12, vgbVar.w1.P1.getMeasuredHeight() + vgbVar.a0);
                rt rtVar = vgbVar.w1.P1.getReactionsWindow() != null ? vgbVar.w1.P1.getReactionsWindow().c : null;
                if (rtVar != null) {
                    int i13 = vgbVar.Z;
                    rtVar.layout(i13, vgbVar.a0, rtVar.getMeasuredWidth() + i13, rtVar.getMeasuredHeight() + vgbVar.a0);
                }
            }
        }
        ggb ggbVar = vgbVar.s1;
        if (ggbVar != null) {
            ggbVar.e.setPadding(0, vgbVar.a0, 0, vgbVar.c0);
            vgbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            vgbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        hgb hgbVar = vgbVar.t1;
        if (hgbVar != null) {
            hgbVar.f.setPadding(0, vgbVar.a0, 0, vgbVar.c0);
            vgbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            vgbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof lr3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof x11) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        vgb vgbVar = this.u0;
        int i3 = (size - vgbVar.Z) - vgbVar.b0;
        int i4 = vgbVar.a0;
        int i5 = vgbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = gl.M(48.0f);
        vgbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            vgbVar.T = i3;
            vgbVar.U = ceil;
            vgbVar.W = i6 > i7 - i4;
        } else {
            vgbVar.W = false;
            vgbVar.U = nf4.f(size2, M, i5, i4);
            vgbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        vgbVar.V = Utilities.j((size2 - vgbVar.U) - (vgbVar.W ? 0 : i4), gl.M(68.0f), gl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(vgbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        vgbVar.r.measure(View.MeasureSpec.makeMeasureSpec(vgbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vgbVar.U + vgbVar.V, TLObject.FLAG_30));
        vgbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        fgb fgbVar = vgbVar.E2;
        if (fgbVar != null) {
            fgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        fw4 fw4Var = vgbVar.N0;
        if (fw4Var != null) {
            fw4Var.measure(View.MeasureSpec.makeMeasureSpec(vgbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        lgb lgbVar = vgbVar.d1;
        if (lgbVar != null) {
            w34 emojiView = lgbVar.f.getEmojiView();
            Q();
            gl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        zfb zfbVar = vgbVar.w1;
        if (zfbVar != null) {
            w34 w34Var = zfbVar.j2;
            if (w34Var != null) {
                w34Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(vgbVar.w1.j2.getLayoutParams().height, TLObject.FLAG_30));
            }
            a99 a99Var = vgbVar.w1.P1;
            if (a99Var != null) {
                measureChild(a99Var, i, i2);
                if (vgbVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(vgbVar.w1.P1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof lr3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof x11) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(340.0f), size2 - (vgbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        ggb ggbVar = vgbVar.s1;
        if (ggbVar != null) {
            ggbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            vgbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        hgb hgbVar = vgbVar.t1;
        if (hgbVar != null) {
            hgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            vgbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
