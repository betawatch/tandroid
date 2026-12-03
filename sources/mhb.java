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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class mhb extends osa {
    public final bo4 q0;
    public final ScaleGestureDetector r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public float v0;
    public float w0;
    public float x0;
    public final /* synthetic */ nhb y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mhb(nhb nhbVar, Activity activity) {
        super(activity, null);
        this.y0 = nhbVar;
        this.u0 = false;
        this.q0 = new bo4(activity, new khb(this));
        this.r0 = new ScaleGestureDetector(activity, new lhb(this));
    }

    public final void Z(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        nhb nhbVar = this.y0;
        float width2 = width / nhbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = nhbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = nhbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(nhbVar.i0.getX() + nhbVar.r.getX(), nhbVar.i0.getY() + nhbVar.r.getY());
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
        canvas.translate(nhbVar.r.getX(), nhbVar.r.getY());
        for (int i = 0; i < nhbVar.r.getChildCount(); i++) {
            View childAt = nhbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == nhbVar.i0) {
                    for (int i2 = 0; i2 < nhbVar.i0.getChildCount(); i2++) {
                        View childAt2 = nhbVar.i0.getChildAt(i2);
                        if (childAt2 != nhbVar.Y0 && childAt2 != nhbVar.C0 && childAt2.getVisibility() == 0) {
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
    @Override // osa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        rgb rgbVar;
        float f;
        float f2;
        b99 b99Var;
        Path path;
        Path path2;
        Path path3;
        nhb nhbVar = this.y0;
        RectF rectF = nhbVar.I;
        RectF rectF2 = nhbVar.e0;
        RectF rectF3 = nhbVar.d0;
        Float f3 = nhbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : nhbVar.L;
        if (!nhbVar.K) {
            canvas.drawColor(lo2.o(-16777216, (int) ((1.0f - floatValue) * nhbVar.J * 255.0f)));
        }
        float S1 = ol.S1(nhbVar.H, 0.0f, nhbVar.J);
        if (nhbVar.J != 1.0f) {
            boolean z3 = nhbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    nhbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(nhbVar.r.getTranslationX(), nhbVar.r.getTranslationY());
                ol.W1(nhbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = nhbVar.f0;
                path.rewind();
                path2 = nhbVar.f0;
                path2.addRoundRect(rectF3, S1, S1, Path.Direction.CW);
                path3 = nhbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(nhbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (nhbVar.r.getTranslationY() * nhbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                rgbVar = nhbVar.w1;
                if (rgbVar != null) {
                    mhb mhbVar = rgbVar.G1;
                    float[] fArr = rgbVar.h2;
                    if (rgbVar.X1) {
                        rgbVar.X1 = r11;
                        if (rgbVar.T1 != null && (b99Var = rgbVar.U1) != null) {
                            fArr[r11] = b99Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = rgbVar.U1.getMeasuredHeight() / 2.0f;
                            rgbVar.U1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (rgbVar.U1.getScaleX() * (rgbVar.U1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (rgbVar.U1.getScaleX() * (rgbVar.U1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= ol.M(120.0f) || scaleX2 <= mhbVar.getMeasuredHeight() - ol.M(200.0f)) {
                                float M = ol.M(120.0f);
                                q99 q99Var = rgbVar.T1;
                                if (scaleX < M) {
                                    q99Var.setTop(true);
                                    rgbVar.T1.setTranslationY((rgbVar.U1.getScaleX() * (rgbVar.U1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    q99Var.setTop((boolean) r11);
                                    rgbVar.T1.setTranslationY((scaleX - r7.getMeasuredHeight()) + ol.M(16.0f));
                                }
                            } else {
                                rgbVar.T1.setTop((boolean) r11);
                                rgbVar.T1.setTranslationY(ol.M(16.0f) + (ol.M(120.0f) - rgbVar.T1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < rgbVar.getMeasuredWidth() / 2.0f) {
                                rgbVar.T1.setMirrorX(true);
                                float measuredWidth = ((rgbVar.T1.getMeasuredWidth() / 2.0f) + rgbVar.T1.getX()) - (fArr[r11] - (rgbVar.U1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    rgbVar.T1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((rgbVar.T1.getMeasuredWidth() / 2.0f) + rgbVar.T1.getX()) - ((rgbVar.U1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    rgbVar.T1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                rgbVar.T1.setMirrorX(r11);
                            }
                            rgbVar.T1.setTranslationX((mhbVar.getMeasuredWidth() - rgbVar.T1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (nhbVar.G != null) {
                                    float i = Utilities.i(f - (nhbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    ihb ihbVar = nhbVar.G;
                                    ImageReceiver imageReceiver = ihbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = nhbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) S1);
                                        nhbVar.G.e.setAlpha(i);
                                        nhbVar.G.e.h(canvas, null);
                                        nhbVar.G.e.q0(i2);
                                    } else {
                                        aka akaVar = ihbVar.d;
                                        if (akaVar != null) {
                                            akaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            aka akaVar2 = nhbVar.G.d;
                                            akaVar2.g = (int) ttb.C(i, 255.0f, i, i);
                                            akaVar2.draw(canvas);
                                        }
                                    }
                                    nhbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    nhbVar.G.a(canvas, i);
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
        rgbVar = nhbVar.w1;
        if (rgbVar != null) {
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
        nhb nhbVar = this.y0;
        vm2 vm2Var = nhbVar.J0;
        if (vm2Var != null && vm2Var.e) {
            float y = nhbVar.J0.getY() + nhbVar.j0.getY() + nhbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + nhbVar.J0.getHeight()) || this.t0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.t0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            nhbVar.J0.a(false, true);
            nhbVar.m0(true);
        }
        if (this.t0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.t0 = false;
        }
        this.r0.onTouchEvent(motionEvent);
        this.q0.Y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.s0) {
            if (nhbVar.r.getTranslationY() <= 0.0f) {
                zw4 zw4Var = nhbVar.N0;
                if (zw4Var != null && zw4Var.getTranslationY() > 0.0f && !nhbVar.M0) {
                    nhbVar.d(!nhbVar.R1 && nhbVar.N0.getTranslationY() < ((float) nhbVar.N0.getPadding()));
                }
            } else if (nhbVar.L > 0.4f) {
                nhbVar.p(true);
            } else {
                nhbVar.c();
            }
            nhbVar.M0 = false;
            nhbVar.X = false;
            nhbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // osa
    public int getBottomPadding() {
        int height = getHeight();
        nhb nhbVar = this.y0;
        return (height - nhbVar.r.getBottom()) + nhbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.y0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        nhb nhbVar = this.y0;
        return (height - nhbVar.c0) - nhbVar.r.getBottom();
    }

    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        r44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nhb nhbVar = this.y0;
        int i6 = nhbVar.a0;
        int measuredHeight2 = nhbVar.n0.getMeasuredHeight();
        if (nhbVar.W) {
            i6 = 0;
        }
        int i7 = nhbVar.T;
        int b = yze.b((measuredWidth - i7) / 2, nhbVar.Z, (measuredWidth - nhbVar.b0) - i7);
        int i8 = nhbVar.T + b;
        if (nhbVar.W) {
            i5 = nhbVar.U;
        } else {
            int i9 = nhbVar.c0;
            int i10 = nhbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (nhbVar.K) {
                float f = nhbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = nhbVar.U;
                }
            }
            if (i11 - i6 >= ol.M(40.0f)) {
                i6 = i11;
            }
            i5 = nhbVar.U;
        }
        nhbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        nhbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        xgb xgbVar = nhbVar.E2;
        if (xgbVar != null) {
            xgbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        zw4 zw4Var = nhbVar.N0;
        if (zw4Var != null) {
            zw4Var.layout((measuredWidth - zw4Var.getMeasuredWidth()) / 2, 0, (nhbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        dhb dhbVar = nhbVar.d1;
        if (dhbVar != null && (emojiView = dhbVar.f.getEmojiView()) != null) {
            emojiView.layout(nhbVar.Z, (measuredHeight - nhbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - nhbVar.b0, measuredHeight - nhbVar.c0);
        }
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null) {
            r44 r44Var = rgbVar.n2;
            if (r44Var != null) {
                r44Var.layout(nhbVar.Z, (measuredHeight - nhbVar.c0) - r44Var.getMeasuredHeight(), measuredWidth - nhbVar.b0, measuredHeight - nhbVar.c0);
            }
            q99 q99Var = nhbVar.w1.T1;
            if (q99Var != null) {
                int i12 = nhbVar.Z;
                q99Var.layout(i12, nhbVar.a0, q99Var.getMeasuredWidth() + i12, nhbVar.w1.T1.getMeasuredHeight() + nhbVar.a0);
                eu euVar = nhbVar.w1.T1.getReactionsWindow() != null ? nhbVar.w1.T1.getReactionsWindow().c : null;
                if (euVar != null) {
                    int i13 = nhbVar.Z;
                    euVar.layout(i13, nhbVar.a0, euVar.getMeasuredWidth() + i13, euVar.getMeasuredHeight() + nhbVar.a0);
                }
            }
        }
        ygb ygbVar = nhbVar.s1;
        if (ygbVar != null) {
            ygbVar.e.setPadding(0, nhbVar.a0, 0, nhbVar.c0);
            nhbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            nhbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        zgb zgbVar = nhbVar.t1;
        if (zgbVar != null) {
            zgbVar.f.setPadding(0, nhbVar.a0, 0, nhbVar.c0);
            nhbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            nhbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof fs3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof j21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        nhb nhbVar = this.y0;
        int i3 = (size - nhbVar.Z) - nhbVar.b0;
        int i4 = nhbVar.a0;
        int i5 = nhbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = ol.M(48.0f);
        nhbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            nhbVar.T = i3;
            nhbVar.U = ceil;
            nhbVar.W = i6 > i7 - i4;
        } else {
            nhbVar.W = false;
            nhbVar.U = ig4.f(size2, M, i5, i4);
            nhbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        nhbVar.V = Utilities.j((size2 - nhbVar.U) - (nhbVar.W ? 0 : i4), ol.M(68.0f), ol.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(nhbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        nhbVar.r.measure(View.MeasureSpec.makeMeasureSpec(nhbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nhbVar.U + nhbVar.V, TLObject.FLAG_30));
        nhbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        xgb xgbVar = nhbVar.E2;
        if (xgbVar != null) {
            xgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        zw4 zw4Var = nhbVar.N0;
        if (zw4Var != null) {
            zw4Var.measure(View.MeasureSpec.makeMeasureSpec(nhbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        dhb dhbVar = nhbVar.d1;
        if (dhbVar != null) {
            r44 emojiView = dhbVar.f.getEmojiView();
            R();
            ol.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null) {
            r44 r44Var = rgbVar.n2;
            if (r44Var != null) {
                r44Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nhbVar.w1.n2.getLayoutParams().height, TLObject.FLAG_30));
            }
            q99 q99Var = nhbVar.w1.T1;
            if (q99Var != null) {
                measureChild(q99Var, i, i2);
                if (nhbVar.w1.T1.getReactionsWindow() != null) {
                    measureChild(nhbVar.w1.T1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof fs3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof j21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(340.0f), size2 - (nhbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        ygb ygbVar = nhbVar.s1;
        if (ygbVar != null) {
            ygbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            nhbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        zgb zgbVar = nhbVar.t1;
        if (zgbVar != null) {
            zgbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            nhbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
