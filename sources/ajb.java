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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ajb extends bua {
    public final yi4 q0;
    public final ScaleGestureDetector r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public float v0;
    public float w0;
    public float x0;
    public final /* synthetic */ bjb y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajb(bjb bjbVar, Activity activity) {
        super(activity, null);
        this.y0 = bjbVar;
        this.u0 = false;
        this.q0 = new yi4(activity, new yib(this));
        this.r0 = new ScaleGestureDetector(activity, new zib(this));
    }

    public final void Z(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        bjb bjbVar = this.y0;
        float width2 = width / bjbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = bjbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = bjbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(bjbVar.i0.getX() + bjbVar.r.getX(), bjbVar.i0.getY() + bjbVar.r.getY());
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
        canvas.translate(bjbVar.r.getX(), bjbVar.r.getY());
        for (int i = 0; i < bjbVar.r.getChildCount(); i++) {
            View childAt = bjbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == bjbVar.i0) {
                    for (int i2 = 0; i2 < bjbVar.i0.getChildCount(); i2++) {
                        View childAt2 = bjbVar.i0.getChildAt(i2);
                        if (childAt2 != bjbVar.Y0 && childAt2 != bjbVar.C0 && childAt2.getVisibility() == 0) {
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
    @Override // bua, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        fib fibVar;
        float f;
        float f2;
        ka9 ka9Var;
        Path path;
        Path path2;
        Path path3;
        bjb bjbVar = this.y0;
        RectF rectF = bjbVar.I;
        RectF rectF2 = bjbVar.e0;
        RectF rectF3 = bjbVar.d0;
        Float f3 = bjbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : bjbVar.L;
        if (!bjbVar.K) {
            canvas.drawColor(mo2.o(-16777216, (int) ((1.0f - floatValue) * bjbVar.J * 255.0f)));
        }
        float T1 = pl.T1(bjbVar.H, 0.0f, bjbVar.J);
        if (bjbVar.J != 1.0f) {
            boolean z3 = bjbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    bjbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(bjbVar.r.getTranslationX(), bjbVar.r.getTranslationY());
                pl.X1(bjbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = bjbVar.f0;
                path.rewind();
                path2 = bjbVar.f0;
                path2.addRoundRect(rectF3, T1, T1, Path.Direction.CW);
                path3 = bjbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(bjbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (bjbVar.r.getTranslationY() * bjbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                fibVar = bjbVar.w1;
                if (fibVar != null) {
                    ajb ajbVar = fibVar.G1;
                    float[] fArr = fibVar.h2;
                    if (fibVar.X1) {
                        fibVar.X1 = r11;
                        if (fibVar.T1 != null && (ka9Var = fibVar.U1) != null) {
                            fArr[r11] = ka9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = fibVar.U1.getMeasuredHeight() / 2.0f;
                            fibVar.U1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (fibVar.U1.getScaleX() * (fibVar.U1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (fibVar.U1.getScaleX() * (fibVar.U1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= pl.M(120.0f) || scaleX2 <= ajbVar.getMeasuredHeight() - pl.M(200.0f)) {
                                float M = pl.M(120.0f);
                                za9 za9Var = fibVar.T1;
                                if (scaleX < M) {
                                    za9Var.setTop(true);
                                    fibVar.T1.setTranslationY((fibVar.U1.getScaleX() * (fibVar.U1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    za9Var.setTop((boolean) r11);
                                    fibVar.T1.setTranslationY((scaleX - r7.getMeasuredHeight()) + pl.M(16.0f));
                                }
                            } else {
                                fibVar.T1.setTop((boolean) r11);
                                fibVar.T1.setTranslationY(pl.M(16.0f) + (pl.M(120.0f) - fibVar.T1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < fibVar.getMeasuredWidth() / 2.0f) {
                                fibVar.T1.setMirrorX(true);
                                float measuredWidth = ((fibVar.T1.getMeasuredWidth() / 2.0f) + fibVar.T1.getX()) - (fArr[r11] - (fibVar.U1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    fibVar.T1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((fibVar.T1.getMeasuredWidth() / 2.0f) + fibVar.T1.getX()) - ((fibVar.U1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    fibVar.T1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                fibVar.T1.setMirrorX(r11);
                            }
                            fibVar.T1.setTranslationX((ajbVar.getMeasuredWidth() - fibVar.T1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (bjbVar.G != null) {
                                    float i = Utilities.i(f - (bjbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    wib wibVar = bjbVar.G;
                                    ImageReceiver imageReceiver = wibVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = bjbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) T1);
                                        bjbVar.G.e.setAlpha(i);
                                        bjbVar.G.e.h(canvas, null);
                                        bjbVar.G.e.q0(i2);
                                    } else {
                                        hla hlaVar = wibVar.d;
                                        if (hlaVar != null) {
                                            hlaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            hla hlaVar2 = bjbVar.G.d;
                                            hlaVar2.g = (int) wub.C(i, 255.0f, i, i);
                                            hlaVar2.draw(canvas);
                                        }
                                    }
                                    bjbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    bjbVar.G.a(canvas, i);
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
        fibVar = bjbVar.w1;
        if (fibVar != null) {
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
        bjb bjbVar = this.y0;
        vm2 vm2Var = bjbVar.J0;
        if (vm2Var != null && vm2Var.e) {
            float y = bjbVar.J0.getY() + bjbVar.j0.getY() + bjbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + bjbVar.J0.getHeight()) || this.t0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.t0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            bjbVar.J0.a(false, true);
            bjbVar.m0(true);
        }
        if (this.t0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.t0 = false;
        }
        this.r0.onTouchEvent(motionEvent);
        this.q0.E(motionEvent);
        if (motionEvent.getAction() == 1 && !this.s0) {
            if (bjbVar.r.getTranslationY() <= 0.0f) {
                jx4 jx4Var = bjbVar.N0;
                if (jx4Var != null && jx4Var.getTranslationY() > 0.0f && !bjbVar.M0) {
                    bjbVar.d(!bjbVar.R1 && bjbVar.N0.getTranslationY() < ((float) bjbVar.N0.getPadding()));
                }
            } else if (bjbVar.L > 0.4f) {
                bjbVar.p(true);
            } else {
                bjbVar.c();
            }
            bjbVar.M0 = false;
            bjbVar.X = false;
            bjbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bua
    public int getBottomPadding() {
        int height = getHeight();
        bjb bjbVar = this.y0;
        return (height - bjbVar.r.getBottom()) + bjbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.y0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        bjb bjbVar = this.y0;
        return (height - bjbVar.c0) - bjbVar.r.getBottom();
    }

    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        s44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        bjb bjbVar = this.y0;
        int i6 = bjbVar.a0;
        int measuredHeight2 = bjbVar.n0.getMeasuredHeight();
        if (bjbVar.W) {
            i6 = 0;
        }
        int i7 = bjbVar.T;
        int b = p1f.b((measuredWidth - i7) / 2, bjbVar.Z, (measuredWidth - bjbVar.b0) - i7);
        int i8 = bjbVar.T + b;
        if (bjbVar.W) {
            i5 = bjbVar.U;
        } else {
            int i9 = bjbVar.c0;
            int i10 = bjbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (bjbVar.K) {
                float f = bjbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = bjbVar.U;
                }
            }
            if (i11 - i6 >= pl.M(40.0f)) {
                i6 = i11;
            }
            i5 = bjbVar.U;
        }
        bjbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        bjbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        lib libVar = bjbVar.E2;
        if (libVar != null) {
            libVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        jx4 jx4Var = bjbVar.N0;
        if (jx4Var != null) {
            jx4Var.layout((measuredWidth - jx4Var.getMeasuredWidth()) / 2, 0, (bjbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        rib ribVar = bjbVar.d1;
        if (ribVar != null && (emojiView = ribVar.f.getEmojiView()) != null) {
            emojiView.layout(bjbVar.Z, (measuredHeight - bjbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - bjbVar.b0, measuredHeight - bjbVar.c0);
        }
        fib fibVar = bjbVar.w1;
        if (fibVar != null) {
            s44 s44Var = fibVar.n2;
            if (s44Var != null) {
                s44Var.layout(bjbVar.Z, (measuredHeight - bjbVar.c0) - s44Var.getMeasuredHeight(), measuredWidth - bjbVar.b0, measuredHeight - bjbVar.c0);
            }
            za9 za9Var = bjbVar.w1.T1;
            if (za9Var != null) {
                int i12 = bjbVar.Z;
                za9Var.layout(i12, bjbVar.a0, za9Var.getMeasuredWidth() + i12, bjbVar.w1.T1.getMeasuredHeight() + bjbVar.a0);
                fu fuVar = bjbVar.w1.T1.getReactionsWindow() != null ? bjbVar.w1.T1.getReactionsWindow().c : null;
                if (fuVar != null) {
                    int i13 = bjbVar.Z;
                    fuVar.layout(i13, bjbVar.a0, fuVar.getMeasuredWidth() + i13, fuVar.getMeasuredHeight() + bjbVar.a0);
                }
            }
        }
        mib mibVar = bjbVar.s1;
        if (mibVar != null) {
            mibVar.e.setPadding(0, bjbVar.a0, 0, bjbVar.c0);
            bjbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            bjbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        nib nibVar = bjbVar.t1;
        if (nibVar != null) {
            nibVar.f.setPadding(0, bjbVar.a0, 0, bjbVar.c0);
            bjbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            bjbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof hs3) {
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
        bjb bjbVar = this.y0;
        int i3 = (size - bjbVar.Z) - bjbVar.b0;
        int i4 = bjbVar.a0;
        int i5 = bjbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = pl.M(48.0f);
        bjbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            bjbVar.T = i3;
            bjbVar.U = ceil;
            bjbVar.W = i6 > i7 - i4;
        } else {
            bjbVar.W = false;
            bjbVar.U = tg4.f(size2, M, i5, i4);
            bjbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        bjbVar.V = Utilities.j((size2 - bjbVar.U) - (bjbVar.W ? 0 : i4), pl.M(68.0f), pl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(bjbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        bjbVar.r.measure(View.MeasureSpec.makeMeasureSpec(bjbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bjbVar.U + bjbVar.V, TLObject.FLAG_30));
        bjbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        lib libVar = bjbVar.E2;
        if (libVar != null) {
            libVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        jx4 jx4Var = bjbVar.N0;
        if (jx4Var != null) {
            jx4Var.measure(View.MeasureSpec.makeMeasureSpec(bjbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        rib ribVar = bjbVar.d1;
        if (ribVar != null) {
            s44 emojiView = ribVar.f.getEmojiView();
            R();
            pl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        fib fibVar = bjbVar.w1;
        if (fibVar != null) {
            s44 s44Var = fibVar.n2;
            if (s44Var != null) {
                s44Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bjbVar.w1.n2.getLayoutParams().height, TLObject.FLAG_30));
            }
            za9 za9Var = bjbVar.w1.T1;
            if (za9Var != null) {
                measureChild(za9Var, i, i2);
                if (bjbVar.w1.T1.getReactionsWindow() != null) {
                    measureChild(bjbVar.w1.T1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof hs3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof k21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(340.0f), size2 - (bjbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        mib mibVar = bjbVar.s1;
        if (mibVar != null) {
            mibVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            bjbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        nib nibVar = bjbVar.t1;
        if (nibVar != null) {
            nibVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            bjbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
