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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mub extends c5b {
    public final al3 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ nub i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mub(nub nubVar, Activity activity) {
        super(activity, null);
        this.i0 = nubVar;
        this.e0 = false;
        this.a0 = new al3(activity, new kub(this));
        this.b0 = new ScaleGestureDetector(activity, new lub(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        nub nubVar = this.i0;
        float width2 = width / nubVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = nubVar.b1.getTextureView();
        if (textureView == null) {
            textureView = nubVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(nubVar.l0.getX() + nubVar.r.getX(), nubVar.l0.getY() + nubVar.r.getY());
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
        canvas.translate(nubVar.r.getX(), nubVar.r.getY());
        for (int i = 0; i < nubVar.r.getChildCount(); i++) {
            View childAt = nubVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == nubVar.l0) {
                    for (int i2 = 0; i2 < nubVar.l0.getChildCount(); i2++) {
                        View childAt2 = nubVar.l0.getChildAt(i2);
                        if (childAt2 != nubVar.b1 && childAt2 != nubVar.F0 && childAt2.getVisibility() == 0) {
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
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        rtb rtbVar;
        float f;
        float f2;
        ik9 ik9Var;
        Path path;
        Path path2;
        Path path3;
        nub nubVar = this.i0;
        RectF rectF = nubVar.L;
        RectF rectF2 = nubVar.h0;
        RectF rectF3 = nubVar.g0;
        Float f3 = nubVar.P;
        float floatValue = f3 != null ? f3.floatValue() : nubVar.O;
        if (!nubVar.N) {
            canvas.drawColor(fr2.p(-16777216, (int) ((1.0f - floatValue) * nubVar.M * 255.0f)));
        }
        float V1 = an.V1(nubVar.K, 0.0f, nubVar.M);
        if (nubVar.M != 1.0f) {
            boolean z3 = nubVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    nubVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(nubVar.r.getTranslationX(), nubVar.r.getTranslationY());
                an.Z1(nubVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = nubVar.i0;
                path.rewind();
                path2 = nubVar.i0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = nubVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(nubVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (nubVar.r.getTranslationY() * nubVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                rtbVar = nubVar.z1;
                if (rtbVar != null) {
                    mub mubVar = rtbVar.s1;
                    float[] fArr = rtbVar.T1;
                    if (rtbVar.J1) {
                        rtbVar.J1 = r11;
                        if (rtbVar.F1 != null && (ik9Var = rtbVar.G1) != null) {
                            fArr[r11] = ik9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = rtbVar.G1.getMeasuredHeight() / 2.0f;
                            rtbVar.G1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (rtbVar.G1.getScaleX() * (rtbVar.G1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (rtbVar.G1.getScaleX() * (rtbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= an.M(120.0f) || scaleX2 <= mubVar.getMeasuredHeight() - an.M(200.0f)) {
                                float M = an.M(120.0f);
                                wk9 wk9Var = rtbVar.F1;
                                if (scaleX < M) {
                                    wk9Var.setTop(true);
                                    rtbVar.F1.setTranslationY((rtbVar.G1.getScaleX() * (rtbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    wk9Var.setTop((boolean) r11);
                                    rtbVar.F1.setTranslationY((scaleX - r7.getMeasuredHeight()) + an.M(16.0f));
                                }
                            } else {
                                rtbVar.F1.setTop((boolean) r11);
                                rtbVar.F1.setTranslationY(an.M(16.0f) + (an.M(120.0f) - rtbVar.F1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < rtbVar.getMeasuredWidth() / 2.0f) {
                                rtbVar.F1.setMirrorX(true);
                                float measuredWidth = ((rtbVar.F1.getMeasuredWidth() / 2.0f) + rtbVar.F1.getX()) - (fArr[r11] - (rtbVar.G1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    rtbVar.F1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((rtbVar.F1.getMeasuredWidth() / 2.0f) + rtbVar.F1.getX()) - ((rtbVar.G1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    rtbVar.F1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                rtbVar.F1.setMirrorX(r11);
                            }
                            rtbVar.F1.setTranslationX((mubVar.getMeasuredWidth() - rtbVar.F1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (nubVar.J != null) {
                                    float i = Utilities.i(f - (nubVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    iub iubVar = nubVar.J;
                                    ImageReceiver imageReceiver = iubVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.j0(rectF3);
                                        ImageReceiver imageReceiver2 = nubVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.p0((int) V1);
                                        nubVar.J.e.setAlpha(i);
                                        nubVar.J.e.g(canvas);
                                        nubVar.J.e.p0(i2);
                                    } else {
                                        dwa dwaVar = iubVar.d;
                                        if (dwaVar != null) {
                                            dwaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            dwa dwaVar2 = nubVar.J.d;
                                            dwaVar2.g = (int) uwb.C(i, 255.0f, i, i);
                                            dwaVar2.draw(canvas);
                                        }
                                    }
                                    nubVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    nubVar.J.a(canvas, i);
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
        rtbVar = nubVar.z1;
        if (rtbVar != null) {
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
        this.i0.L();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.c0 = false;
        nub nubVar = this.i0;
        mp2 mp2Var = nubVar.M0;
        if (mp2Var != null && mp2Var.e) {
            float y = nubVar.M0.getY() + nubVar.m0.getY() + nubVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + nubVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            nubVar.M0.a(false, true);
            nubVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.P(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (nubVar.r.getTranslationY() <= 0.0f) {
                j35 j35Var = nubVar.Q0;
                if (j35Var != null && j35Var.getTranslationY() > 0.0f && !nubVar.P0) {
                    nubVar.d(!nubVar.U1 && nubVar.Q0.getTranslationY() < ((float) nubVar.Q0.getPadding()));
                }
            } else if (nubVar.O > 0.4f) {
                nubVar.p(true);
            } else {
                nubVar.c();
            }
            nubVar.P0 = false;
            nubVar.a0 = false;
            nubVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // c5b
    public int getBottomPadding() {
        int height = getHeight();
        nub nubVar = this.i0;
        return (height - nubVar.r.getBottom()) + nubVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        nub nubVar = this.i0;
        return (height - nubVar.f0) - nubVar.r.getBottom();
    }

    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        i94 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nub nubVar = this.i0;
        int i6 = nubVar.d0;
        int measuredHeight2 = nubVar.q0.getMeasuredHeight();
        if (nubVar.Z) {
            i6 = 0;
        }
        int i7 = nubVar.W;
        int b = lzg.b((measuredWidth - i7) / 2, nubVar.c0, (measuredWidth - nubVar.e0) - i7);
        int i8 = nubVar.W + b;
        if (nubVar.Z) {
            i5 = nubVar.X;
        } else {
            int i9 = nubVar.f0;
            int i10 = nubVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (nubVar.N) {
                float f = nubVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = nubVar.X;
                }
            }
            if (i11 - i6 >= an.M(40.0f)) {
                i6 = i11;
            }
            i5 = nubVar.X;
        }
        nubVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        nubVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        xtb xtbVar = nubVar.H2;
        if (xtbVar != null) {
            xtbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        j35 j35Var = nubVar.Q0;
        if (j35Var != null) {
            j35Var.layout((measuredWidth - j35Var.getMeasuredWidth()) / 2, 0, (nubVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        dub dubVar = nubVar.g1;
        if (dubVar != null && (emojiView = dubVar.f.getEmojiView()) != null) {
            emojiView.layout(nubVar.c0, (measuredHeight - nubVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - nubVar.e0, measuredHeight - nubVar.f0);
        }
        rtb rtbVar = nubVar.z1;
        if (rtbVar != null) {
            i94 i94Var = rtbVar.Z1;
            if (i94Var != null) {
                i94Var.layout(nubVar.c0, (measuredHeight - nubVar.f0) - i94Var.getMeasuredHeight(), measuredWidth - nubVar.e0, measuredHeight - nubVar.f0);
            }
            wk9 wk9Var = nubVar.z1.F1;
            if (wk9Var != null) {
                int i12 = nubVar.c0;
                wk9Var.layout(i12, nubVar.d0, wk9Var.getMeasuredWidth() + i12, nubVar.z1.F1.getMeasuredHeight() + nubVar.d0);
                qfa qfaVar = nubVar.z1.F1.getReactionsWindow() != null ? nubVar.z1.F1.getReactionsWindow().c : null;
                if (qfaVar != null) {
                    int i13 = nubVar.c0;
                    qfaVar.layout(i13, nubVar.d0, qfaVar.getMeasuredWidth() + i13, qfaVar.getMeasuredHeight() + nubVar.d0);
                }
            }
        }
        ytb ytbVar = nubVar.v1;
        if (ytbVar != null) {
            ytbVar.e.setPadding(0, nubVar.d0, 0, nubVar.f0);
            nubVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            nubVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        ztb ztbVar = nubVar.w1;
        if (ztbVar != null) {
            ztbVar.f.setPadding(0, nubVar.d0, 0, nubVar.f0);
            nubVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            nubVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof uw3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof f41) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        nub nubVar = this.i0;
        int i3 = (size - nubVar.c0) - nubVar.e0;
        int i4 = nubVar.d0;
        int i5 = nubVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = an.M(48.0f);
        nubVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            nubVar.W = i3;
            nubVar.X = ceil;
            nubVar.Z = i6 > i7 - i4;
        } else {
            nubVar.Z = false;
            nubVar.X = ((size2 - M) - i5) - i4;
            nubVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        nubVar.Y = Utilities.j((size2 - nubVar.X) - (nubVar.Z ? 0 : i4), an.M(68.0f), an.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(nubVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        nubVar.r.measure(View.MeasureSpec.makeMeasureSpec(nubVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nubVar.X + nubVar.Y, TLObject.FLAG_30));
        nubVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        xtb xtbVar = nubVar.H2;
        if (xtbVar != null) {
            xtbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        j35 j35Var = nubVar.Q0;
        if (j35Var != null) {
            j35Var.measure(View.MeasureSpec.makeMeasureSpec(nubVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        dub dubVar = nubVar.g1;
        if (dubVar != null) {
            i94 emojiView = dubVar.f.getEmojiView();
            J();
            an.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        rtb rtbVar = nubVar.z1;
        if (rtbVar != null) {
            i94 i94Var = rtbVar.Z1;
            if (i94Var != null) {
                i94Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nubVar.z1.Z1.getLayoutParams().height, TLObject.FLAG_30));
            }
            wk9 wk9Var = nubVar.z1.F1;
            if (wk9Var != null) {
                measureChild(wk9Var, i, i2);
                if (nubVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(nubVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof uw3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof f41) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(340.0f), size2 - (nubVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        ytb ytbVar = nubVar.v1;
        if (ytbVar != null) {
            ytbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            nubVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ztb ztbVar = nubVar.w1;
        if (ztbVar != null) {
            ztbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            nubVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
