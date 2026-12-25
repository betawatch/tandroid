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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class tub extends j5b {
    public final mo4 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ uub i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tub(uub uubVar, Activity activity) {
        super(activity, null);
        this.i0 = uubVar;
        this.e0 = false;
        this.a0 = new mo4(activity, new rub(this));
        this.b0 = new ScaleGestureDetector(activity, new sub(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        uub uubVar = this.i0;
        float width2 = width / uubVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = uubVar.b1.getTextureView();
        if (textureView == null) {
            textureView = uubVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(uubVar.l0.getX() + uubVar.r.getX(), uubVar.l0.getY() + uubVar.r.getY());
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
        canvas.translate(uubVar.r.getX(), uubVar.r.getY());
        for (int i = 0; i < uubVar.r.getChildCount(); i++) {
            View childAt = uubVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == uubVar.l0) {
                    for (int i2 = 0; i2 < uubVar.l0.getChildCount(); i2++) {
                        View childAt2 = uubVar.l0.getChildAt(i2);
                        if (childAt2 != uubVar.b1 && childAt2 != uubVar.F0 && childAt2.getVisibility() == 0) {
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
        ytb ytbVar;
        float f;
        float f2;
        nk9 nk9Var;
        Path path;
        Path path2;
        Path path3;
        uub uubVar = this.i0;
        RectF rectF = uubVar.L;
        RectF rectF2 = uubVar.h0;
        RectF rectF3 = uubVar.g0;
        Float f3 = uubVar.P;
        float floatValue = f3 != null ? f3.floatValue() : uubVar.O;
        if (!uubVar.N) {
            canvas.drawColor(mr2.p(-16777216, (int) ((1.0f - floatValue) * uubVar.M * 255.0f)));
        }
        float V1 = cn.V1(uubVar.K, 0.0f, uubVar.M);
        if (uubVar.M != 1.0f) {
            boolean z3 = uubVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    uubVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(uubVar.r.getTranslationX(), uubVar.r.getTranslationY());
                cn.Z1(uubVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = uubVar.i0;
                path.rewind();
                path2 = uubVar.i0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = uubVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(uubVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (uubVar.r.getTranslationY() * uubVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                ytbVar = uubVar.z1;
                if (ytbVar != null) {
                    tub tubVar = ytbVar.s1;
                    float[] fArr = ytbVar.T1;
                    if (ytbVar.J1) {
                        ytbVar.J1 = r11;
                        if (ytbVar.F1 != null && (nk9Var = ytbVar.G1) != null) {
                            fArr[r11] = nk9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = ytbVar.G1.getMeasuredHeight() / 2.0f;
                            ytbVar.G1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (ytbVar.G1.getScaleX() * (ytbVar.G1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (ytbVar.G1.getScaleX() * (ytbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= cn.M(120.0f) || scaleX2 <= tubVar.getMeasuredHeight() - cn.M(200.0f)) {
                                float M = cn.M(120.0f);
                                bl9 bl9Var = ytbVar.F1;
                                if (scaleX < M) {
                                    bl9Var.setTop(true);
                                    ytbVar.F1.setTranslationY((ytbVar.G1.getScaleX() * (ytbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    bl9Var.setTop((boolean) r11);
                                    ytbVar.F1.setTranslationY((scaleX - r7.getMeasuredHeight()) + cn.M(16.0f));
                                }
                            } else {
                                ytbVar.F1.setTop((boolean) r11);
                                ytbVar.F1.setTranslationY(cn.M(16.0f) + (cn.M(120.0f) - ytbVar.F1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < ytbVar.getMeasuredWidth() / 2.0f) {
                                ytbVar.F1.setMirrorX(true);
                                float measuredWidth = ((ytbVar.F1.getMeasuredWidth() / 2.0f) + ytbVar.F1.getX()) - (fArr[r11] - (ytbVar.G1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    ytbVar.F1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((ytbVar.F1.getMeasuredWidth() / 2.0f) + ytbVar.F1.getX()) - ((ytbVar.G1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    ytbVar.F1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                ytbVar.F1.setMirrorX(r11);
                            }
                            ytbVar.F1.setTranslationX((tubVar.getMeasuredWidth() - ytbVar.F1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (uubVar.J != null) {
                                    float i = Utilities.i(f - (uubVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    pub pubVar = uubVar.J;
                                    ImageReceiver imageReceiver = pubVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.j0(rectF3);
                                        ImageReceiver imageReceiver2 = uubVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.p0((int) V1);
                                        uubVar.J.e.setAlpha(i);
                                        uubVar.J.e.g(canvas);
                                        uubVar.J.e.p0(i2);
                                    } else {
                                        lwa lwaVar = pubVar.d;
                                        if (lwaVar != null) {
                                            lwaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            lwa lwaVar2 = uubVar.J.d;
                                            lwaVar2.g = (int) bxb.C(i, 255.0f, i, i);
                                            lwaVar2.draw(canvas);
                                        }
                                    }
                                    uubVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    uubVar.J.a(canvas, i);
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
        ytbVar = uubVar.z1;
        if (ytbVar != null) {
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
        uub uubVar = this.i0;
        tp2 tp2Var = uubVar.M0;
        if (tp2Var != null && tp2Var.e) {
            float y = uubVar.M0.getY() + uubVar.m0.getY() + uubVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + uubVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            uubVar.M0.a(false, true);
            uubVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.u(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (uubVar.r.getTranslationY() <= 0.0f) {
                n35 n35Var = uubVar.Q0;
                if (n35Var != null && n35Var.getTranslationY() > 0.0f && !uubVar.P0) {
                    uubVar.d(!uubVar.U1 && uubVar.Q0.getTranslationY() < ((float) uubVar.Q0.getPadding()));
                }
            } else if (uubVar.O > 0.4f) {
                uubVar.p(true);
            } else {
                uubVar.c();
            }
            uubVar.P0 = false;
            uubVar.a0 = false;
            uubVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // j5b
    public int getBottomPadding() {
        int height = getHeight();
        uub uubVar = this.i0;
        return (height - uubVar.r.getBottom()) + uubVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        uub uubVar = this.i0;
        return (height - uubVar.f0) - uubVar.r.getBottom();
    }

    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        n94 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        uub uubVar = this.i0;
        int i6 = uubVar.d0;
        int measuredHeight2 = uubVar.q0.getMeasuredHeight();
        if (uubVar.Z) {
            i6 = 0;
        }
        int i7 = uubVar.W;
        int b = igf.b((measuredWidth - i7) / 2, uubVar.c0, (measuredWidth - uubVar.e0) - i7);
        int i8 = uubVar.W + b;
        if (uubVar.Z) {
            i5 = uubVar.X;
        } else {
            int i9 = uubVar.f0;
            int i10 = uubVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (uubVar.N) {
                float f = uubVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = uubVar.X;
                }
            }
            if (i11 - i6 >= cn.M(40.0f)) {
                i6 = i11;
            }
            i5 = uubVar.X;
        }
        uubVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        uubVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        eub eubVar = uubVar.H2;
        if (eubVar != null) {
            eubVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        n35 n35Var = uubVar.Q0;
        if (n35Var != null) {
            n35Var.layout((measuredWidth - n35Var.getMeasuredWidth()) / 2, 0, (uubVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        kub kubVar = uubVar.g1;
        if (kubVar != null && (emojiView = kubVar.f.getEmojiView()) != null) {
            emojiView.layout(uubVar.c0, (measuredHeight - uubVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - uubVar.e0, measuredHeight - uubVar.f0);
        }
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null) {
            n94 n94Var = ytbVar.Z1;
            if (n94Var != null) {
                n94Var.layout(uubVar.c0, (measuredHeight - uubVar.f0) - n94Var.getMeasuredHeight(), measuredWidth - uubVar.e0, measuredHeight - uubVar.f0);
            }
            bl9 bl9Var = uubVar.z1.F1;
            if (bl9Var != null) {
                int i12 = uubVar.c0;
                bl9Var.layout(i12, uubVar.d0, bl9Var.getMeasuredWidth() + i12, uubVar.z1.F1.getMeasuredHeight() + uubVar.d0);
                xfa xfaVar = uubVar.z1.F1.getReactionsWindow() != null ? uubVar.z1.F1.getReactionsWindow().c : null;
                if (xfaVar != null) {
                    int i13 = uubVar.c0;
                    xfaVar.layout(i13, uubVar.d0, xfaVar.getMeasuredWidth() + i13, xfaVar.getMeasuredHeight() + uubVar.d0);
                }
            }
        }
        fub fubVar = uubVar.v1;
        if (fubVar != null) {
            fubVar.e.setPadding(0, uubVar.d0, 0, uubVar.f0);
            uubVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            uubVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        gub gubVar = uubVar.w1;
        if (gubVar != null) {
            gubVar.f.setPadding(0, uubVar.d0, 0, uubVar.f0);
            uubVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            uubVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof zw3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof k41) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        uub uubVar = this.i0;
        int i3 = (size - uubVar.c0) - uubVar.e0;
        int i4 = uubVar.d0;
        int i5 = uubVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = cn.M(48.0f);
        uubVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            uubVar.W = i3;
            uubVar.X = ceil;
            uubVar.Z = i6 > i7 - i4;
        } else {
            uubVar.Z = false;
            uubVar.X = ((size2 - M) - i5) - i4;
            uubVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        uubVar.Y = Utilities.j((size2 - uubVar.X) - (uubVar.Z ? 0 : i4), cn.M(68.0f), cn.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(uubVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        uubVar.r.measure(View.MeasureSpec.makeMeasureSpec(uubVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(uubVar.X + uubVar.Y, TLObject.FLAG_30));
        uubVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        eub eubVar = uubVar.H2;
        if (eubVar != null) {
            eubVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        n35 n35Var = uubVar.Q0;
        if (n35Var != null) {
            n35Var.measure(View.MeasureSpec.makeMeasureSpec(uubVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        kub kubVar = uubVar.g1;
        if (kubVar != null) {
            n94 emojiView = kubVar.f.getEmojiView();
            J();
            cn.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null) {
            n94 n94Var = ytbVar.Z1;
            if (n94Var != null) {
                n94Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(uubVar.z1.Z1.getLayoutParams().height, TLObject.FLAG_30));
            }
            bl9 bl9Var = uubVar.z1.F1;
            if (bl9Var != null) {
                measureChild(bl9Var, i, i2);
                if (uubVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(uubVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof zw3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof k41) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(340.0f), size2 - (uubVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        fub fubVar = uubVar.v1;
        if (fubVar != null) {
            fubVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            uubVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        gub gubVar = uubVar.w1;
        if (gubVar != null) {
            gubVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            uubVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
