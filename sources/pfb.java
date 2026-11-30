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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class pfb extends rqa {
    public final yj3 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final /* synthetic */ qfb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pfb(qfb qfbVar, Activity activity) {
        super(activity, null);
        this.u0 = qfbVar;
        this.q0 = false;
        this.m0 = new yj3(activity, new nfb(this));
        this.n0 = new ScaleGestureDetector(activity, new ofb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        qfb qfbVar = this.u0;
        float width2 = width / qfbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = qfbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = qfbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(qfbVar.i0.getX() + qfbVar.r.getX(), qfbVar.i0.getY() + qfbVar.r.getY());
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
        canvas.translate(qfbVar.r.getX(), qfbVar.r.getY());
        for (int i = 0; i < qfbVar.r.getChildCount(); i++) {
            View childAt = qfbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == qfbVar.i0) {
                    for (int i2 = 0; i2 < qfbVar.i0.getChildCount(); i2++) {
                        View childAt2 = qfbVar.i0.getChildAt(i2);
                        if (childAt2 != qfbVar.Y0 && childAt2 != qfbVar.C0 && childAt2.getVisibility() == 0) {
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
    @Override // rqa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        ueb uebVar;
        float f;
        float f2;
        g79 g79Var;
        Path path;
        Path path2;
        Path path3;
        qfb qfbVar = this.u0;
        RectF rectF = qfbVar.I;
        RectF rectF2 = qfbVar.e0;
        RectF rectF3 = qfbVar.d0;
        Float f3 = qfbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : qfbVar.L;
        if (!qfbVar.K) {
            canvas.drawColor(fn2.o(-16777216, (int) ((1.0f - floatValue) * qfbVar.J * 255.0f)));
        }
        float S1 = hl.S1(qfbVar.H, 0.0f, qfbVar.J);
        if (qfbVar.J != 1.0f) {
            boolean z3 = qfbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    qfbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(qfbVar.r.getTranslationX(), qfbVar.r.getTranslationY());
                hl.W1(qfbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = qfbVar.f0;
                path.rewind();
                path2 = qfbVar.f0;
                path2.addRoundRect(rectF3, S1, S1, Path.Direction.CW);
                path3 = qfbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(qfbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (qfbVar.r.getTranslationY() * qfbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                uebVar = qfbVar.w1;
                if (uebVar != null) {
                    pfb pfbVar = uebVar.C1;
                    float[] fArr = uebVar.d2;
                    if (uebVar.T1) {
                        uebVar.T1 = r11;
                        if (uebVar.P1 != null && (g79Var = uebVar.Q1) != null) {
                            fArr[r11] = g79Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = uebVar.Q1.getMeasuredHeight() / 2.0f;
                            uebVar.Q1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (uebVar.Q1.getScaleX() * (uebVar.Q1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (uebVar.Q1.getScaleX() * (uebVar.Q1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= hl.M(120.0f) || scaleX2 <= pfbVar.getMeasuredHeight() - hl.M(200.0f)) {
                                float M = hl.M(120.0f);
                                w79 w79Var = uebVar.P1;
                                if (scaleX < M) {
                                    w79Var.setTop(true);
                                    uebVar.P1.setTranslationY((uebVar.Q1.getScaleX() * (uebVar.Q1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    w79Var.setTop((boolean) r11);
                                    uebVar.P1.setTranslationY((scaleX - r7.getMeasuredHeight()) + hl.M(16.0f));
                                }
                            } else {
                                uebVar.P1.setTop((boolean) r11);
                                uebVar.P1.setTranslationY(hl.M(16.0f) + (hl.M(120.0f) - uebVar.P1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < uebVar.getMeasuredWidth() / 2.0f) {
                                uebVar.P1.setMirrorX(true);
                                float measuredWidth = ((uebVar.P1.getMeasuredWidth() / 2.0f) + uebVar.P1.getX()) - (fArr[r11] - (uebVar.Q1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    uebVar.P1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((uebVar.P1.getMeasuredWidth() / 2.0f) + uebVar.P1.getX()) - ((uebVar.Q1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    uebVar.P1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                uebVar.P1.setMirrorX(r11);
                            }
                            uebVar.P1.setTranslationX((pfbVar.getMeasuredWidth() - uebVar.P1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (qfbVar.G != null) {
                                    float i = Utilities.i(f - (qfbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    lfb lfbVar = qfbVar.G;
                                    ImageReceiver imageReceiver = lfbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = qfbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) S1);
                                        qfbVar.G.e.setAlpha(i);
                                        qfbVar.G.e.h(canvas, null);
                                        qfbVar.G.e.q0(i2);
                                    } else {
                                        fia fiaVar = lfbVar.d;
                                        if (fiaVar != null) {
                                            fiaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            fia fiaVar2 = qfbVar.G.d;
                                            fiaVar2.g = (int) irb.C(i, 255.0f, i, i);
                                            fiaVar2.draw(canvas);
                                        }
                                    }
                                    qfbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    qfbVar.G.a(canvas, i);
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
        uebVar = qfbVar.w1;
        if (uebVar != null) {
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
        qfb qfbVar = this.u0;
        ol2 ol2Var = qfbVar.J0;
        if (ol2Var != null && ol2Var.e) {
            float y = qfbVar.J0.getY() + qfbVar.j0.getY() + qfbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + qfbVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            qfbVar.J0.a(false, true);
            qfbVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.F(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (qfbVar.r.getTranslationY() <= 0.0f) {
                jv4 jv4Var = qfbVar.N0;
                if (jv4Var != null && jv4Var.getTranslationY() > 0.0f && !qfbVar.M0) {
                    qfbVar.d(!qfbVar.R1 && qfbVar.N0.getTranslationY() < ((float) qfbVar.N0.getPadding()));
                }
            } else if (qfbVar.L > 0.4f) {
                qfbVar.p(true);
            } else {
                qfbVar.c();
            }
            qfbVar.M0 = false;
            qfbVar.X = false;
            qfbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // rqa
    public int getBottomPadding() {
        int height = getHeight();
        qfb qfbVar = this.u0;
        return (height - qfbVar.r.getBottom()) + qfbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        qfb qfbVar = this.u0;
        return (height - qfbVar.c0) - qfbVar.r.getBottom();
    }

    @Override // rqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        a34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        qfb qfbVar = this.u0;
        int i6 = qfbVar.a0;
        int measuredHeight2 = qfbVar.n0.getMeasuredHeight();
        if (qfbVar.W) {
            i6 = 0;
        }
        int i7 = qfbVar.T;
        int b = xxe.b((measuredWidth - i7) / 2, qfbVar.Z, (measuredWidth - qfbVar.b0) - i7);
        int i8 = qfbVar.T + b;
        if (qfbVar.W) {
            i5 = qfbVar.U;
        } else {
            int i9 = qfbVar.c0;
            int i10 = qfbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (qfbVar.K) {
                float f = qfbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = qfbVar.U;
                }
            }
            if (i11 - i6 >= hl.M(40.0f)) {
                i6 = i11;
            }
            i5 = qfbVar.U;
        }
        qfbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        qfbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        afb afbVar = qfbVar.E2;
        if (afbVar != null) {
            afbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        jv4 jv4Var = qfbVar.N0;
        if (jv4Var != null) {
            jv4Var.layout((measuredWidth - jv4Var.getMeasuredWidth()) / 2, 0, (qfbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        gfb gfbVar = qfbVar.d1;
        if (gfbVar != null && (emojiView = gfbVar.f.getEmojiView()) != null) {
            emojiView.layout(qfbVar.Z, (measuredHeight - qfbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - qfbVar.b0, measuredHeight - qfbVar.c0);
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            a34 a34Var = uebVar.j2;
            if (a34Var != null) {
                a34Var.layout(qfbVar.Z, (measuredHeight - qfbVar.c0) - a34Var.getMeasuredHeight(), measuredWidth - qfbVar.b0, measuredHeight - qfbVar.c0);
            }
            w79 w79Var = qfbVar.w1.P1;
            if (w79Var != null) {
                int i12 = qfbVar.Z;
                w79Var.layout(i12, qfbVar.a0, w79Var.getMeasuredWidth() + i12, qfbVar.w1.P1.getMeasuredHeight() + qfbVar.a0);
                st stVar = qfbVar.w1.P1.getReactionsWindow() != null ? qfbVar.w1.P1.getReactionsWindow().c : null;
                if (stVar != null) {
                    int i13 = qfbVar.Z;
                    stVar.layout(i13, qfbVar.a0, stVar.getMeasuredWidth() + i13, stVar.getMeasuredHeight() + qfbVar.a0);
                }
            }
        }
        bfb bfbVar = qfbVar.s1;
        if (bfbVar != null) {
            bfbVar.e.setPadding(0, qfbVar.a0, 0, qfbVar.c0);
            qfbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            qfbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        cfb cfbVar = qfbVar.t1;
        if (cfbVar != null) {
            cfbVar.f.setPadding(0, qfbVar.a0, 0, qfbVar.c0);
            qfbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            qfbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof rq3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof m11) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        qfb qfbVar = this.u0;
        int i3 = (size - qfbVar.Z) - qfbVar.b0;
        int i4 = qfbVar.a0;
        int i5 = qfbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = hl.M(48.0f);
        qfbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            qfbVar.T = i3;
            qfbVar.U = ceil;
            qfbVar.W = i6 > i7 - i4;
        } else {
            qfbVar.W = false;
            qfbVar.U = se4.f(size2, M, i5, i4);
            qfbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        qfbVar.V = Utilities.j((size2 - qfbVar.U) - (qfbVar.W ? 0 : i4), hl.M(68.0f), hl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(qfbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        qfbVar.r.measure(View.MeasureSpec.makeMeasureSpec(qfbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qfbVar.U + qfbVar.V, TLObject.FLAG_30));
        qfbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        afb afbVar = qfbVar.E2;
        if (afbVar != null) {
            afbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        jv4 jv4Var = qfbVar.N0;
        if (jv4Var != null) {
            jv4Var.measure(View.MeasureSpec.makeMeasureSpec(qfbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        gfb gfbVar = qfbVar.d1;
        if (gfbVar != null) {
            a34 emojiView = gfbVar.f.getEmojiView();
            Q();
            hl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            a34 a34Var = uebVar.j2;
            if (a34Var != null) {
                a34Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qfbVar.w1.j2.getLayoutParams().height, TLObject.FLAG_30));
            }
            w79 w79Var = qfbVar.w1.P1;
            if (w79Var != null) {
                measureChild(w79Var, i, i2);
                if (qfbVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(qfbVar.w1.P1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof rq3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof m11) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hl.M(340.0f), size2 - (qfbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        bfb bfbVar = qfbVar.s1;
        if (bfbVar != null) {
            bfbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            qfbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        cfb cfbVar = qfbVar.t1;
        if (cfbVar != null) {
            cfbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            qfbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
