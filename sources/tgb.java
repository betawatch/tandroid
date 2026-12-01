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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class tgb extends vra {
    public final uh4 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final /* synthetic */ ugb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tgb(ugb ugbVar, Activity activity) {
        super(activity, null);
        this.u0 = ugbVar;
        this.q0 = false;
        this.m0 = new uh4(activity, new rgb(this));
        this.n0 = new ScaleGestureDetector(activity, new sgb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        ugb ugbVar = this.u0;
        float width2 = width / ugbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = ugbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = ugbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(ugbVar.i0.getX() + ugbVar.r.getX(), ugbVar.i0.getY() + ugbVar.r.getY());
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
        canvas.translate(ugbVar.r.getX(), ugbVar.r.getY());
        for (int i = 0; i < ugbVar.r.getChildCount(); i++) {
            View childAt = ugbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == ugbVar.i0) {
                    for (int i2 = 0; i2 < ugbVar.i0.getChildCount(); i2++) {
                        View childAt2 = ugbVar.i0.getChildAt(i2);
                        if (childAt2 != ugbVar.Y0 && childAt2 != ugbVar.C0 && childAt2.getVisibility() == 0) {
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
    @Override // vra, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        yfb yfbVar;
        float f;
        float f2;
        j89 j89Var;
        Path path;
        Path path2;
        Path path3;
        ugb ugbVar = this.u0;
        RectF rectF = ugbVar.I;
        RectF rectF2 = ugbVar.e0;
        RectF rectF3 = ugbVar.d0;
        Float f3 = ugbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : ugbVar.L;
        if (!ugbVar.K) {
            canvas.drawColor(yn2.o(-16777216, (int) ((1.0f - floatValue) * ugbVar.J * 255.0f)));
        }
        float S1 = gl.S1(ugbVar.H, 0.0f, ugbVar.J);
        if (ugbVar.J != 1.0f) {
            boolean z3 = ugbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    ugbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(ugbVar.r.getTranslationX(), ugbVar.r.getTranslationY());
                gl.W1(ugbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = ugbVar.f0;
                path.rewind();
                path2 = ugbVar.f0;
                path2.addRoundRect(rectF3, S1, S1, Path.Direction.CW);
                path3 = ugbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(ugbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (ugbVar.r.getTranslationY() * ugbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                yfbVar = ugbVar.w1;
                if (yfbVar != null) {
                    tgb tgbVar = yfbVar.C1;
                    float[] fArr = yfbVar.d2;
                    if (yfbVar.T1) {
                        yfbVar.T1 = r11;
                        if (yfbVar.P1 != null && (j89Var = yfbVar.Q1) != null) {
                            fArr[r11] = j89Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = yfbVar.Q1.getMeasuredHeight() / 2.0f;
                            yfbVar.Q1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (yfbVar.Q1.getScaleX() * (yfbVar.Q1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (yfbVar.Q1.getScaleX() * (yfbVar.Q1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= gl.M(120.0f) || scaleX2 <= tgbVar.getMeasuredHeight() - gl.M(200.0f)) {
                                float M = gl.M(120.0f);
                                y89 y89Var = yfbVar.P1;
                                if (scaleX < M) {
                                    y89Var.setTop(true);
                                    yfbVar.P1.setTranslationY((yfbVar.Q1.getScaleX() * (yfbVar.Q1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    y89Var.setTop((boolean) r11);
                                    yfbVar.P1.setTranslationY((scaleX - r7.getMeasuredHeight()) + gl.M(16.0f));
                                }
                            } else {
                                yfbVar.P1.setTop((boolean) r11);
                                yfbVar.P1.setTranslationY(gl.M(16.0f) + (gl.M(120.0f) - yfbVar.P1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < yfbVar.getMeasuredWidth() / 2.0f) {
                                yfbVar.P1.setMirrorX(true);
                                float measuredWidth = ((yfbVar.P1.getMeasuredWidth() / 2.0f) + yfbVar.P1.getX()) - (fArr[r11] - (yfbVar.Q1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    yfbVar.P1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((yfbVar.P1.getMeasuredWidth() / 2.0f) + yfbVar.P1.getX()) - ((yfbVar.Q1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    yfbVar.P1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                yfbVar.P1.setMirrorX(r11);
                            }
                            yfbVar.P1.setTranslationX((tgbVar.getMeasuredWidth() - yfbVar.P1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (ugbVar.G != null) {
                                    float i = Utilities.i(f - (ugbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    pgb pgbVar = ugbVar.G;
                                    ImageReceiver imageReceiver = pgbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = ugbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) S1);
                                        ugbVar.G.e.setAlpha(i);
                                        ugbVar.G.e.h(canvas, null);
                                        ugbVar.G.e.q0(i2);
                                    } else {
                                        kja kjaVar = pgbVar.d;
                                        if (kjaVar != null) {
                                            kjaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            kja kjaVar2 = ugbVar.G.d;
                                            kjaVar2.g = (int) nsb.C(i, 255.0f, i, i);
                                            kjaVar2.draw(canvas);
                                        }
                                    }
                                    ugbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    ugbVar.G.a(canvas, i);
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
        yfbVar = ugbVar.w1;
        if (yfbVar != null) {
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
        ugb ugbVar = this.u0;
        hm2 hm2Var = ugbVar.J0;
        if (hm2Var != null && hm2Var.e) {
            float y = ugbVar.J0.getY() + ugbVar.j0.getY() + ugbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + ugbVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            ugbVar.J0.a(false, true);
            ugbVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.W(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (ugbVar.r.getTranslationY() <= 0.0f) {
                gw4 gw4Var = ugbVar.N0;
                if (gw4Var != null && gw4Var.getTranslationY() > 0.0f && !ugbVar.M0) {
                    ugbVar.d(!ugbVar.R1 && ugbVar.N0.getTranslationY() < ((float) ugbVar.N0.getPadding()));
                }
            } else if (ugbVar.L > 0.4f) {
                ugbVar.p(true);
            } else {
                ugbVar.c();
            }
            ugbVar.M0 = false;
            ugbVar.X = false;
            ugbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // vra
    public int getBottomPadding() {
        int height = getHeight();
        ugb ugbVar = this.u0;
        return (height - ugbVar.r.getBottom()) + ugbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        ugb ugbVar = this.u0;
        return (height - ugbVar.c0) - ugbVar.r.getBottom();
    }

    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        x34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ugb ugbVar = this.u0;
        int i6 = ugbVar.a0;
        int measuredHeight2 = ugbVar.n0.getMeasuredHeight();
        if (ugbVar.W) {
            i6 = 0;
        }
        int i7 = ugbVar.T;
        int b = aze.b((measuredWidth - i7) / 2, ugbVar.Z, (measuredWidth - ugbVar.b0) - i7);
        int i8 = ugbVar.T + b;
        if (ugbVar.W) {
            i5 = ugbVar.U;
        } else {
            int i9 = ugbVar.c0;
            int i10 = ugbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (ugbVar.K) {
                float f = ugbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = ugbVar.U;
                }
            }
            if (i11 - i6 >= gl.M(40.0f)) {
                i6 = i11;
            }
            i5 = ugbVar.U;
        }
        ugbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        ugbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        egb egbVar = ugbVar.E2;
        if (egbVar != null) {
            egbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        gw4 gw4Var = ugbVar.N0;
        if (gw4Var != null) {
            gw4Var.layout((measuredWidth - gw4Var.getMeasuredWidth()) / 2, 0, (ugbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        kgb kgbVar = ugbVar.d1;
        if (kgbVar != null && (emojiView = kgbVar.f.getEmojiView()) != null) {
            emojiView.layout(ugbVar.Z, (measuredHeight - ugbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - ugbVar.b0, measuredHeight - ugbVar.c0);
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            x34 x34Var = yfbVar.j2;
            if (x34Var != null) {
                x34Var.layout(ugbVar.Z, (measuredHeight - ugbVar.c0) - x34Var.getMeasuredHeight(), measuredWidth - ugbVar.b0, measuredHeight - ugbVar.c0);
            }
            y89 y89Var = ugbVar.w1.P1;
            if (y89Var != null) {
                int i12 = ugbVar.Z;
                y89Var.layout(i12, ugbVar.a0, y89Var.getMeasuredWidth() + i12, ugbVar.w1.P1.getMeasuredHeight() + ugbVar.a0);
                rt rtVar = ugbVar.w1.P1.getReactionsWindow() != null ? ugbVar.w1.P1.getReactionsWindow().c : null;
                if (rtVar != null) {
                    int i13 = ugbVar.Z;
                    rtVar.layout(i13, ugbVar.a0, rtVar.getMeasuredWidth() + i13, rtVar.getMeasuredHeight() + ugbVar.a0);
                }
            }
        }
        fgb fgbVar = ugbVar.s1;
        if (fgbVar != null) {
            fgbVar.e.setPadding(0, ugbVar.a0, 0, ugbVar.c0);
            ugbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            ugbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        ggb ggbVar = ugbVar.t1;
        if (ggbVar != null) {
            ggbVar.f.setPadding(0, ugbVar.a0, 0, ugbVar.c0);
            ugbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            ugbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof mr3) {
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
        ugb ugbVar = this.u0;
        int i3 = (size - ugbVar.Z) - ugbVar.b0;
        int i4 = ugbVar.a0;
        int i5 = ugbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = gl.M(48.0f);
        ugbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            ugbVar.T = i3;
            ugbVar.U = ceil;
            ugbVar.W = i6 > i7 - i4;
        } else {
            ugbVar.W = false;
            ugbVar.U = of4.f(size2, M, i5, i4);
            ugbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        ugbVar.V = Utilities.j((size2 - ugbVar.U) - (ugbVar.W ? 0 : i4), gl.M(68.0f), gl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(ugbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        ugbVar.r.measure(View.MeasureSpec.makeMeasureSpec(ugbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ugbVar.U + ugbVar.V, TLObject.FLAG_30));
        ugbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        egb egbVar = ugbVar.E2;
        if (egbVar != null) {
            egbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        gw4 gw4Var = ugbVar.N0;
        if (gw4Var != null) {
            gw4Var.measure(View.MeasureSpec.makeMeasureSpec(ugbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        kgb kgbVar = ugbVar.d1;
        if (kgbVar != null) {
            x34 emojiView = kgbVar.f.getEmojiView();
            Q();
            gl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            x34 x34Var = yfbVar.j2;
            if (x34Var != null) {
                x34Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ugbVar.w1.j2.getLayoutParams().height, TLObject.FLAG_30));
            }
            y89 y89Var = ugbVar.w1.P1;
            if (y89Var != null) {
                measureChild(y89Var, i, i2);
                if (ugbVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(ugbVar.w1.P1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof mr3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof x11) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(340.0f), size2 - (ugbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        fgb fgbVar = ugbVar.s1;
        if (fgbVar != null) {
            fgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            ugbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ggb ggbVar = ugbVar.t1;
        if (ggbVar != null) {
            ggbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            ugbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
