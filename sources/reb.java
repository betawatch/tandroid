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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class reb extends rpa {
    public final tk3 m0;
    public final ScaleGestureDetector n0;
    public boolean o0;
    public boolean p0;
    public boolean q0;
    public float r0;
    public float s0;
    public float t0;
    public final /* synthetic */ seb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public reb(seb sebVar, Activity activity) {
        super(activity, null);
        this.u0 = sebVar;
        this.q0 = false;
        this.m0 = new tk3(activity, new peb(this));
        this.n0 = new ScaleGestureDetector(activity, new qeb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        seb sebVar = this.u0;
        float width2 = width / sebVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = sebVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = sebVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(sebVar.i0.getX() + sebVar.r.getX(), sebVar.i0.getY() + sebVar.r.getY());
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
        canvas.translate(sebVar.r.getX(), sebVar.r.getY());
        for (int i = 0; i < sebVar.r.getChildCount(); i++) {
            View childAt = sebVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == sebVar.i0) {
                    for (int i2 = 0; i2 < sebVar.i0.getChildCount(); i2++) {
                        View childAt2 = sebVar.i0.getChildAt(i2);
                        if (childAt2 != sebVar.Y0 && childAt2 != sebVar.C0 && childAt2.getVisibility() == 0) {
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
    @Override // rpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        wdb wdbVar;
        float f;
        float f2;
        i69 i69Var;
        Path path;
        Path path2;
        Path path3;
        seb sebVar = this.u0;
        RectF rectF = sebVar.I;
        RectF rectF2 = sebVar.e0;
        RectF rectF3 = sebVar.d0;
        Float f3 = sebVar.M;
        float floatValue = f3 != null ? f3.floatValue() : sebVar.L;
        if (!sebVar.K) {
            canvas.drawColor(co2.p(-16777216, (int) ((1.0f - floatValue) * sebVar.J * 255.0f)));
        }
        float R1 = hm.R1(sebVar.H, 0.0f, sebVar.J);
        if (sebVar.J != 1.0f) {
            boolean z3 = sebVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    sebVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(sebVar.r.getTranslationX(), sebVar.r.getTranslationY());
                hm.X1(rectF, rectF2, sebVar.J, rectF3);
                canvas.save();
                path = sebVar.f0;
                path.rewind();
                path2 = sebVar.f0;
                path2.addRoundRect(rectF3, R1, R1, Path.Direction.CW);
                path3 = sebVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(sebVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (sebVar.r.getTranslationY() * sebVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                wdbVar = sebVar.w1;
                if (wdbVar != null) {
                    reb rebVar = wdbVar.C1;
                    float[] fArr = wdbVar.d2;
                    if (wdbVar.T1) {
                        wdbVar.T1 = r11;
                        if (wdbVar.P1 != null && (i69Var = wdbVar.Q1) != null) {
                            fArr[r11] = i69Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = wdbVar.Q1.getMeasuredHeight() / 2.0f;
                            wdbVar.Q1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (wdbVar.Q1.getScaleX() * (wdbVar.Q1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (wdbVar.Q1.getScaleX() * (wdbVar.Q1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= hm.L(120.0f) || scaleX2 <= rebVar.getMeasuredHeight() - hm.L(200.0f)) {
                                float L = hm.L(120.0f);
                                x69 x69Var = wdbVar.P1;
                                if (scaleX < L) {
                                    x69Var.setTop(true);
                                    wdbVar.P1.setTranslationY((wdbVar.Q1.getScaleX() * (wdbVar.Q1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    x69Var.setTop((boolean) r11);
                                    wdbVar.P1.setTranslationY((scaleX - r7.getMeasuredHeight()) + hm.L(16.0f));
                                }
                            } else {
                                wdbVar.P1.setTop((boolean) r11);
                                wdbVar.P1.setTranslationY(hm.L(16.0f) + (hm.L(120.0f) - wdbVar.P1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < wdbVar.getMeasuredWidth() / 2.0f) {
                                wdbVar.P1.setMirrorX(true);
                                float measuredWidth = ((wdbVar.P1.getMeasuredWidth() / 2.0f) + wdbVar.P1.getX()) - (fArr[r11] - (wdbVar.Q1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    wdbVar.P1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((wdbVar.P1.getMeasuredWidth() / 2.0f) + wdbVar.P1.getX()) - ((wdbVar.Q1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    wdbVar.P1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                wdbVar.P1.setMirrorX(r11);
                            }
                            wdbVar.P1.setTranslationX((rebVar.getMeasuredWidth() - wdbVar.P1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (sebVar.G != null) {
                                    float i = Utilities.i(f - (sebVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    neb nebVar = sebVar.G;
                                    ImageReceiver imageReceiver = nebVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = sebVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) R1);
                                        sebVar.G.e.setAlpha(i);
                                        sebVar.G.e.h(canvas, null);
                                        sebVar.G.e.q0(i2);
                                    } else {
                                        gha ghaVar = nebVar.d;
                                        if (ghaVar != null) {
                                            ghaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            gha ghaVar2 = sebVar.G.d;
                                            ghaVar2.g = (int) yqb.C(i, 255.0f, i, i);
                                            ghaVar2.draw(canvas);
                                        }
                                    }
                                    sebVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    sebVar.G.a(canvas, i);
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
        wdbVar = sebVar.w1;
        if (wdbVar != null) {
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
        seb sebVar = this.u0;
        lm2 lm2Var = sebVar.J0;
        if (lm2Var != null && lm2Var.e) {
            float y = sebVar.J0.getY() + sebVar.j0.getY() + sebVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + sebVar.J0.getHeight()) || this.p0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.p0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            sebVar.J0.a(false, true);
            sebVar.m0(true);
        }
        if (this.p0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.p0 = false;
        }
        this.n0.onTouchEvent(motionEvent);
        this.m0.F(motionEvent);
        if (motionEvent.getAction() == 1 && !this.o0) {
            if (sebVar.r.getTranslationY() <= 0.0f) {
                jv4 jv4Var = sebVar.N0;
                if (jv4Var != null && jv4Var.getTranslationY() > 0.0f && !sebVar.M0) {
                    sebVar.d(!sebVar.R1 && sebVar.N0.getTranslationY() < ((float) sebVar.N0.getPadding()));
                }
            } else if (sebVar.L > 0.4f) {
                sebVar.p(true);
            } else {
                sebVar.c();
            }
            sebVar.M0 = false;
            sebVar.X = false;
            sebVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // rpa
    public int getBottomPadding() {
        int height = getHeight();
        seb sebVar = this.u0;
        return (height - sebVar.r.getBottom()) + sebVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.u0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        seb sebVar = this.u0;
        return (height - sebVar.c0) - sebVar.r.getBottom();
    }

    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        t34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        seb sebVar = this.u0;
        int i6 = sebVar.a0;
        int measuredHeight2 = sebVar.n0.getMeasuredHeight();
        if (sebVar.W) {
            i6 = 0;
        }
        int i7 = sebVar.T;
        int b = owe.b((measuredWidth - i7) / 2, sebVar.Z, (measuredWidth - sebVar.b0) - i7);
        int i8 = sebVar.T + b;
        if (sebVar.W) {
            i5 = sebVar.U;
        } else {
            int i9 = sebVar.c0;
            int i10 = sebVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (sebVar.K) {
                float f = sebVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = sebVar.U;
                }
            }
            if (i11 - i6 >= hm.L(40.0f)) {
                i6 = i11;
            }
            i5 = sebVar.U;
        }
        sebVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        sebVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        ceb cebVar = sebVar.E2;
        if (cebVar != null) {
            cebVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        jv4 jv4Var = sebVar.N0;
        if (jv4Var != null) {
            jv4Var.layout((measuredWidth - jv4Var.getMeasuredWidth()) / 2, 0, (sebVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        ieb iebVar = sebVar.d1;
        if (iebVar != null && (emojiView = iebVar.f.getEmojiView()) != null) {
            emojiView.layout(sebVar.Z, (measuredHeight - sebVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - sebVar.b0, measuredHeight - sebVar.c0);
        }
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            t34 t34Var = wdbVar.j2;
            if (t34Var != null) {
                t34Var.layout(sebVar.Z, (measuredHeight - sebVar.c0) - t34Var.getMeasuredHeight(), measuredWidth - sebVar.b0, measuredHeight - sebVar.c0);
            }
            x69 x69Var = sebVar.w1.P1;
            if (x69Var != null) {
                int i12 = sebVar.Z;
                x69Var.layout(i12, sebVar.a0, x69Var.getMeasuredWidth() + i12, sebVar.w1.P1.getMeasuredHeight() + sebVar.a0);
                su suVar = sebVar.w1.P1.getReactionsWindow() != null ? sebVar.w1.P1.getReactionsWindow().c : null;
                if (suVar != null) {
                    int i13 = sebVar.Z;
                    suVar.layout(i13, sebVar.a0, suVar.getMeasuredWidth() + i13, suVar.getMeasuredHeight() + sebVar.a0);
                }
            }
        }
        deb debVar = sebVar.s1;
        if (debVar != null) {
            debVar.e.setPadding(0, sebVar.a0, 0, sebVar.c0);
            sebVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            sebVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        eeb eebVar = sebVar.t1;
        if (eebVar != null) {
            eebVar.f.setPadding(0, sebVar.a0, 0, sebVar.c0);
            sebVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            sebVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof lr3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof l21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        seb sebVar = this.u0;
        int i3 = (size - sebVar.Z) - sebVar.b0;
        int i4 = sebVar.a0;
        int i5 = sebVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int L = hm.L(48.0f);
        sebVar.V = L;
        int i6 = ceil + L;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            sebVar.T = i3;
            sebVar.U = ceil;
            sebVar.W = i6 > i7 - i4;
        } else {
            sebVar.W = false;
            sebVar.U = te4.f(size2, L, i5, i4);
            sebVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        sebVar.V = Utilities.j((size2 - sebVar.U) - (sebVar.W ? 0 : i4), hm.L(68.0f), hm.L(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(sebVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        sebVar.r.measure(View.MeasureSpec.makeMeasureSpec(sebVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(sebVar.U + sebVar.V, TLObject.FLAG_30));
        sebVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        ceb cebVar = sebVar.E2;
        if (cebVar != null) {
            cebVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        jv4 jv4Var = sebVar.N0;
        if (jv4Var != null) {
            jv4Var.measure(View.MeasureSpec.makeMeasureSpec(sebVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ieb iebVar = sebVar.d1;
        if (iebVar != null) {
            t34 emojiView = iebVar.f.getEmojiView();
            Q();
            hm.L(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            t34 t34Var = wdbVar.j2;
            if (t34Var != null) {
                t34Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(sebVar.w1.j2.getLayoutParams().height, TLObject.FLAG_30));
            }
            x69 x69Var = sebVar.w1.P1;
            if (x69Var != null) {
                measureChild(x69Var, i, i2);
                if (sebVar.w1.P1.getReactionsWindow() != null) {
                    measureChild(sebVar.w1.P1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof lr3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof l21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(340.0f), size2 - (sebVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        deb debVar = sebVar.s1;
        if (debVar != null) {
            debVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            sebVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        eeb eebVar = sebVar.t1;
        if (eebVar != null) {
            eebVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            sebVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
