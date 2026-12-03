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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class nhb extends psa {
    public final do4 q0;
    public final ScaleGestureDetector r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public float v0;
    public float w0;
    public float x0;
    public final /* synthetic */ ohb y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nhb(ohb ohbVar, Activity activity) {
        super(activity, null);
        this.y0 = ohbVar;
        this.u0 = false;
        this.q0 = new do4(activity, new lhb(this));
        this.r0 = new ScaleGestureDetector(activity, new mhb(this));
    }

    public final void Z(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        ohb ohbVar = this.y0;
        float width2 = width / ohbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = ohbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = ohbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(ohbVar.i0.getX() + ohbVar.r.getX(), ohbVar.i0.getY() + ohbVar.r.getY());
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
        canvas.translate(ohbVar.r.getX(), ohbVar.r.getY());
        for (int i = 0; i < ohbVar.r.getChildCount(); i++) {
            View childAt = ohbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == ohbVar.i0) {
                    for (int i2 = 0; i2 < ohbVar.i0.getChildCount(); i2++) {
                        View childAt2 = ohbVar.i0.getChildAt(i2);
                        if (childAt2 != ohbVar.Y0 && childAt2 != ohbVar.C0 && childAt2.getVisibility() == 0) {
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
    @Override // psa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        sgb sgbVar;
        float f;
        float f2;
        c99 c99Var;
        Path path;
        Path path2;
        Path path3;
        ohb ohbVar = this.y0;
        RectF rectF = ohbVar.I;
        RectF rectF2 = ohbVar.e0;
        RectF rectF3 = ohbVar.d0;
        Float f3 = ohbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : ohbVar.L;
        if (!ohbVar.K) {
            canvas.drawColor(mo2.o(-16777216, (int) ((1.0f - floatValue) * ohbVar.J * 255.0f)));
        }
        float T1 = pl.T1(ohbVar.H, 0.0f, ohbVar.J);
        if (ohbVar.J != 1.0f) {
            boolean z3 = ohbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    ohbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(ohbVar.r.getTranslationX(), ohbVar.r.getTranslationY());
                pl.X1(ohbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = ohbVar.f0;
                path.rewind();
                path2 = ohbVar.f0;
                path2.addRoundRect(rectF3, T1, T1, Path.Direction.CW);
                path3 = ohbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(ohbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (ohbVar.r.getTranslationY() * ohbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                sgbVar = ohbVar.w1;
                if (sgbVar != null) {
                    nhb nhbVar = sgbVar.G1;
                    float[] fArr = sgbVar.h2;
                    if (sgbVar.X1) {
                        sgbVar.X1 = r11;
                        if (sgbVar.T1 != null && (c99Var = sgbVar.U1) != null) {
                            fArr[r11] = c99Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = sgbVar.U1.getMeasuredHeight() / 2.0f;
                            sgbVar.U1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (sgbVar.U1.getScaleX() * (sgbVar.U1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (sgbVar.U1.getScaleX() * (sgbVar.U1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= pl.M(120.0f) || scaleX2 <= nhbVar.getMeasuredHeight() - pl.M(200.0f)) {
                                float M = pl.M(120.0f);
                                s99 s99Var = sgbVar.T1;
                                if (scaleX < M) {
                                    s99Var.setTop(true);
                                    sgbVar.T1.setTranslationY((sgbVar.U1.getScaleX() * (sgbVar.U1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    s99Var.setTop((boolean) r11);
                                    sgbVar.T1.setTranslationY((scaleX - r7.getMeasuredHeight()) + pl.M(16.0f));
                                }
                            } else {
                                sgbVar.T1.setTop((boolean) r11);
                                sgbVar.T1.setTranslationY(pl.M(16.0f) + (pl.M(120.0f) - sgbVar.T1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < sgbVar.getMeasuredWidth() / 2.0f) {
                                sgbVar.T1.setMirrorX(true);
                                float measuredWidth = ((sgbVar.T1.getMeasuredWidth() / 2.0f) + sgbVar.T1.getX()) - (fArr[r11] - (sgbVar.U1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    sgbVar.T1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((sgbVar.T1.getMeasuredWidth() / 2.0f) + sgbVar.T1.getX()) - ((sgbVar.U1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    sgbVar.T1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                sgbVar.T1.setMirrorX(r11);
                            }
                            sgbVar.T1.setTranslationX((nhbVar.getMeasuredWidth() - sgbVar.T1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (ohbVar.G != null) {
                                    float i = Utilities.i(f - (ohbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    jhb jhbVar = ohbVar.G;
                                    ImageReceiver imageReceiver = jhbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = ohbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) T1);
                                        ohbVar.G.e.setAlpha(i);
                                        ohbVar.G.e.h(canvas, null);
                                        ohbVar.G.e.q0(i2);
                                    } else {
                                        bka bkaVar = jhbVar.d;
                                        if (bkaVar != null) {
                                            bkaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            bka bkaVar2 = ohbVar.G.d;
                                            bkaVar2.g = (int) zzb.B(i, 255.0f, i, i);
                                            bkaVar2.draw(canvas);
                                        }
                                    }
                                    ohbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    ohbVar.G.a(canvas, i);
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
        sgbVar = ohbVar.w1;
        if (sgbVar != null) {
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
        this.y0.L();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.s0 = false;
        ohb ohbVar = this.y0;
        wm2 wm2Var = ohbVar.J0;
        if (wm2Var != null && wm2Var.e) {
            float y = ohbVar.J0.getY() + ohbVar.j0.getY() + ohbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + ohbVar.J0.getHeight()) || this.t0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.t0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            ohbVar.J0.a(false, true);
            ohbVar.m0(true);
        }
        if (this.t0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.t0 = false;
        }
        this.r0.onTouchEvent(motionEvent);
        this.q0.Y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.s0) {
            if (ohbVar.r.getTranslationY() <= 0.0f) {
                bx4 bx4Var = ohbVar.N0;
                if (bx4Var != null && bx4Var.getTranslationY() > 0.0f && !ohbVar.M0) {
                    ohbVar.d(!ohbVar.R1 && ohbVar.N0.getTranslationY() < ((float) ohbVar.N0.getPadding()));
                }
            } else if (ohbVar.L > 0.4f) {
                ohbVar.p(true);
            } else {
                ohbVar.c();
            }
            ohbVar.M0 = false;
            ohbVar.X = false;
            ohbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // psa
    public int getBottomPadding() {
        int height = getHeight();
        ohb ohbVar = this.y0;
        return (height - ohbVar.r.getBottom()) + ohbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.y0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        ohb ohbVar = this.y0;
        return (height - ohbVar.c0) - ohbVar.r.getBottom();
    }

    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        s44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ohb ohbVar = this.y0;
        int i6 = ohbVar.a0;
        int measuredHeight2 = ohbVar.n0.getMeasuredHeight();
        if (ohbVar.W) {
            i6 = 0;
        }
        int i7 = ohbVar.T;
        int b = yze.b((measuredWidth - i7) / 2, ohbVar.Z, (measuredWidth - ohbVar.b0) - i7);
        int i8 = ohbVar.T + b;
        if (ohbVar.W) {
            i5 = ohbVar.U;
        } else {
            int i9 = ohbVar.c0;
            int i10 = ohbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (ohbVar.K) {
                float f = ohbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = ohbVar.U;
                }
            }
            if (i11 - i6 >= pl.M(40.0f)) {
                i6 = i11;
            }
            i5 = ohbVar.U;
        }
        ohbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        ohbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        ygb ygbVar = ohbVar.E2;
        if (ygbVar != null) {
            ygbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        bx4 bx4Var = ohbVar.N0;
        if (bx4Var != null) {
            bx4Var.layout((measuredWidth - bx4Var.getMeasuredWidth()) / 2, 0, (ohbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        ehb ehbVar = ohbVar.d1;
        if (ehbVar != null && (emojiView = ehbVar.f.getEmojiView()) != null) {
            emojiView.layout(ohbVar.Z, (measuredHeight - ohbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - ohbVar.b0, measuredHeight - ohbVar.c0);
        }
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            s44 s44Var = sgbVar.n2;
            if (s44Var != null) {
                s44Var.layout(ohbVar.Z, (measuredHeight - ohbVar.c0) - s44Var.getMeasuredHeight(), measuredWidth - ohbVar.b0, measuredHeight - ohbVar.c0);
            }
            s99 s99Var = ohbVar.w1.T1;
            if (s99Var != null) {
                int i12 = ohbVar.Z;
                s99Var.layout(i12, ohbVar.a0, s99Var.getMeasuredWidth() + i12, ohbVar.w1.T1.getMeasuredHeight() + ohbVar.a0);
                fu fuVar = ohbVar.w1.T1.getReactionsWindow() != null ? ohbVar.w1.T1.getReactionsWindow().c : null;
                if (fuVar != null) {
                    int i13 = ohbVar.Z;
                    fuVar.layout(i13, ohbVar.a0, fuVar.getMeasuredWidth() + i13, fuVar.getMeasuredHeight() + ohbVar.a0);
                }
            }
        }
        zgb zgbVar = ohbVar.s1;
        if (zgbVar != null) {
            zgbVar.e.setPadding(0, ohbVar.a0, 0, ohbVar.c0);
            ohbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            ohbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        ahb ahbVar = ohbVar.t1;
        if (ahbVar != null) {
            ahbVar.f.setPadding(0, ohbVar.a0, 0, ohbVar.c0);
            ohbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            ohbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof gs3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof k21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ohb ohbVar = this.y0;
        int i3 = (size - ohbVar.Z) - ohbVar.b0;
        int i4 = ohbVar.a0;
        int i5 = ohbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = pl.M(48.0f);
        ohbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            ohbVar.T = i3;
            ohbVar.U = ceil;
            ohbVar.W = i6 > i7 - i4;
        } else {
            ohbVar.W = false;
            ohbVar.U = en4.f(size2, M, i5, i4);
            ohbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        ohbVar.V = Utilities.j((size2 - ohbVar.U) - (ohbVar.W ? 0 : i4), pl.M(68.0f), pl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(ohbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        ohbVar.r.measure(View.MeasureSpec.makeMeasureSpec(ohbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ohbVar.U + ohbVar.V, TLObject.FLAG_30));
        ohbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        ygb ygbVar = ohbVar.E2;
        if (ygbVar != null) {
            ygbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        bx4 bx4Var = ohbVar.N0;
        if (bx4Var != null) {
            bx4Var.measure(View.MeasureSpec.makeMeasureSpec(ohbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ehb ehbVar = ohbVar.d1;
        if (ehbVar != null) {
            s44 emojiView = ehbVar.f.getEmojiView();
            R();
            pl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        sgb sgbVar = ohbVar.w1;
        if (sgbVar != null) {
            s44 s44Var = sgbVar.n2;
            if (s44Var != null) {
                s44Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ohbVar.w1.n2.getLayoutParams().height, TLObject.FLAG_30));
            }
            s99 s99Var = ohbVar.w1.T1;
            if (s99Var != null) {
                measureChild(s99Var, i, i2);
                if (ohbVar.w1.T1.getReactionsWindow() != null) {
                    measureChild(ohbVar.w1.T1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof gs3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof k21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(340.0f), size2 - (ohbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        zgb zgbVar = ohbVar.s1;
        if (zgbVar != null) {
            zgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            ohbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ahb ahbVar = ohbVar.t1;
        if (ahbVar != null) {
            ahbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            ohbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
