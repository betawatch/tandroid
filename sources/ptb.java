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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class ptb extends l4b {
    public final kn4 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ qtb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptb(qtb qtbVar, Activity activity) {
        super(activity, null);
        this.i0 = qtbVar;
        this.e0 = false;
        this.a0 = new kn4(activity, new otb(this));
        this.b0 = new ScaleGestureDetector(activity, new z58(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        qtb qtbVar = this.i0;
        float width2 = width / qtbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = qtbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = qtbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(qtbVar.l0.getX() + qtbVar.r.getX(), qtbVar.l0.getY() + qtbVar.r.getY());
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
        canvas.translate(qtbVar.r.getX(), qtbVar.r.getY());
        for (int i = 0; i < qtbVar.r.getChildCount(); i++) {
            View childAt = qtbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == qtbVar.l0) {
                    for (int i2 = 0; i2 < qtbVar.l0.getChildCount(); i2++) {
                        View childAt2 = qtbVar.l0.getChildAt(i2);
                        if (childAt2 != qtbVar.b1 && childAt2 != qtbVar.F0 && childAt2.getVisibility() == 0) {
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
        vsb vsbVar;
        float f;
        float f2;
        tj9 tj9Var;
        Path path;
        Path path2;
        Path path3;
        qtb qtbVar = this.i0;
        RectF rectF = qtbVar.L;
        RectF rectF2 = qtbVar.h0;
        RectF rectF3 = qtbVar.g0;
        Float f3 = qtbVar.P;
        float floatValue = f3 != null ? f3.floatValue() : qtbVar.O;
        if (!qtbVar.N) {
            canvas.drawColor(lq2.o(-16777216, (int) ((1.0f - floatValue) * qtbVar.M * 255.0f)));
        }
        float U1 = cm.U1(qtbVar.K, 0.0f, qtbVar.M);
        if (qtbVar.M != 1.0f) {
            boolean z3 = qtbVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    qtbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(qtbVar.r.getTranslationX(), qtbVar.r.getTranslationY());
                cm.Y1(qtbVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = qtbVar.i0;
                path.rewind();
                path2 = qtbVar.i0;
                path2.addRoundRect(rectF3, U1, U1, Path.Direction.CW);
                path3 = qtbVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(qtbVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (qtbVar.r.getTranslationY() * qtbVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                vsbVar = qtbVar.z1;
                if (vsbVar != null) {
                    ptb ptbVar = vsbVar.q1;
                    float[] fArr = vsbVar.R1;
                    if (vsbVar.H1) {
                        vsbVar.H1 = r11;
                        if (vsbVar.D1 != null && (tj9Var = vsbVar.E1) != null) {
                            fArr[r11] = tj9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = vsbVar.E1.getMeasuredHeight() / 2.0f;
                            vsbVar.E1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (vsbVar.E1.getScaleX() * (vsbVar.E1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (vsbVar.E1.getScaleX() * (vsbVar.E1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= cm.M(120.0f) || scaleX2 <= ptbVar.getMeasuredHeight() - cm.M(200.0f)) {
                                float M = cm.M(120.0f);
                                hk9 hk9Var = vsbVar.D1;
                                if (scaleX < M) {
                                    hk9Var.setTop(true);
                                    vsbVar.D1.setTranslationY((vsbVar.E1.getScaleX() * (vsbVar.E1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    hk9Var.setTop((boolean) r11);
                                    vsbVar.D1.setTranslationY((scaleX - r7.getMeasuredHeight()) + cm.M(16.0f));
                                }
                            } else {
                                vsbVar.D1.setTop((boolean) r11);
                                vsbVar.D1.setTranslationY(cm.M(16.0f) + (cm.M(120.0f) - vsbVar.D1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < vsbVar.getMeasuredWidth() / 2.0f) {
                                vsbVar.D1.setMirrorX(true);
                                float measuredWidth = ((vsbVar.D1.getMeasuredWidth() / 2.0f) + vsbVar.D1.getX()) - (fArr[r11] - (vsbVar.E1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    vsbVar.D1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((vsbVar.D1.getMeasuredWidth() / 2.0f) + vsbVar.D1.getX()) - ((vsbVar.E1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    vsbVar.D1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                vsbVar.D1.setMirrorX(r11);
                            }
                            vsbVar.D1.setTranslationX((ptbVar.getMeasuredWidth() - vsbVar.D1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (qtbVar.J != null) {
                                    float i = Utilities.i(f - (qtbVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    mtb mtbVar = qtbVar.J;
                                    ImageReceiver imageReceiver = mtbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.j0(rectF3);
                                        ImageReceiver imageReceiver2 = qtbVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.p0((int) U1);
                                        qtbVar.J.e.setAlpha(i);
                                        qtbVar.J.e.g(canvas);
                                        qtbVar.J.e.p0(i2);
                                    } else {
                                        wva wvaVar = mtbVar.d;
                                        if (wvaVar != null) {
                                            wvaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            wva wvaVar2 = qtbVar.J.d;
                                            wvaVar2.g = (int) cyb.C(i, 255.0f, i, i);
                                            wvaVar2.draw(canvas);
                                        }
                                    }
                                    qtbVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    qtbVar.J.a(canvas, i);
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
        vsbVar = qtbVar.z1;
        if (vsbVar != null) {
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
        qtb qtbVar = this.i0;
        to2 to2Var = qtbVar.M0;
        if (to2Var != null && to2Var.e) {
            float y = qtbVar.M0.getY() + qtbVar.m0.getY() + qtbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + qtbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            qtbVar.M0.a(false, true);
            qtbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.u(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (qtbVar.r.getTranslationY() <= 0.0f) {
                l25 l25Var = qtbVar.Q0;
                if (l25Var != null && l25Var.getTranslationY() > 0.0f && !qtbVar.P0) {
                    qtbVar.d(!qtbVar.U1 && qtbVar.Q0.getTranslationY() < ((float) qtbVar.Q0.getPadding()));
                }
            } else if (qtbVar.O > 0.4f) {
                qtbVar.p(true);
            } else {
                qtbVar.c();
            }
            qtbVar.P0 = false;
            qtbVar.a0 = false;
            qtbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // l4b
    public int getBottomPadding() {
        int height = getHeight();
        qtb qtbVar = this.i0;
        return (height - qtbVar.r.getBottom()) + qtbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        qtb qtbVar = this.i0;
        return (height - qtbVar.f0) - qtbVar.r.getBottom();
    }

    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        i84 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        qtb qtbVar = this.i0;
        int i6 = qtbVar.d0;
        int measuredHeight2 = qtbVar.q0.getMeasuredHeight();
        if (qtbVar.Z) {
            i6 = 0;
        }
        int i7 = qtbVar.W;
        int b = dff.b((measuredWidth - i7) / 2, qtbVar.c0, (measuredWidth - qtbVar.e0) - i7);
        int i8 = qtbVar.W + b;
        if (qtbVar.Z) {
            i5 = qtbVar.X;
        } else {
            int i9 = qtbVar.f0;
            int i10 = qtbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (qtbVar.N) {
                float f = qtbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = qtbVar.X;
                }
            }
            if (i11 - i6 >= cm.M(40.0f)) {
                i6 = i11;
            }
            i5 = qtbVar.X;
        }
        qtbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        qtbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        btb btbVar = qtbVar.H2;
        if (btbVar != null) {
            btbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        l25 l25Var = qtbVar.Q0;
        if (l25Var != null) {
            l25Var.layout((measuredWidth - l25Var.getMeasuredWidth()) / 2, 0, (qtbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        htb htbVar = qtbVar.g1;
        if (htbVar != null && (emojiView = htbVar.f.getEmojiView()) != null) {
            emojiView.layout(qtbVar.c0, (measuredHeight - qtbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - qtbVar.e0, measuredHeight - qtbVar.f0);
        }
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null) {
            i84 i84Var = vsbVar.X1;
            if (i84Var != null) {
                i84Var.layout(qtbVar.c0, (measuredHeight - qtbVar.f0) - i84Var.getMeasuredHeight(), measuredWidth - qtbVar.e0, measuredHeight - qtbVar.f0);
            }
            hk9 hk9Var = qtbVar.z1.D1;
            if (hk9Var != null) {
                int i12 = qtbVar.c0;
                hk9Var.layout(i12, qtbVar.d0, hk9Var.getMeasuredWidth() + i12, qtbVar.z1.D1.getMeasuredHeight() + qtbVar.d0);
                gfa gfaVar = qtbVar.z1.D1.getReactionsWindow() != null ? qtbVar.z1.D1.getReactionsWindow().c : null;
                if (gfaVar != null) {
                    int i13 = qtbVar.c0;
                    gfaVar.layout(i13, qtbVar.d0, gfaVar.getMeasuredWidth() + i13, gfaVar.getMeasuredHeight() + qtbVar.d0);
                }
            }
        }
        ctb ctbVar = qtbVar.v1;
        if (ctbVar != null) {
            ctbVar.e.setPadding(0, qtbVar.d0, 0, qtbVar.f0);
            qtbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            qtbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        dtb dtbVar = qtbVar.w1;
        if (dtbVar != null) {
            dtbVar.f.setPadding(0, qtbVar.d0, 0, qtbVar.f0);
            qtbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            qtbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof uv3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof m31) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        qtb qtbVar = this.i0;
        int i3 = (size - qtbVar.c0) - qtbVar.e0;
        int i4 = qtbVar.d0;
        int i5 = qtbVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = cm.M(48.0f);
        qtbVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            qtbVar.W = i3;
            qtbVar.X = ceil;
            qtbVar.Z = i6 > i7 - i4;
        } else {
            qtbVar.Z = false;
            qtbVar.X = ((size2 - M) - i5) - i4;
            qtbVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        qtbVar.Y = Utilities.j((size2 - qtbVar.X) - (qtbVar.Z ? 0 : i4), cm.M(68.0f), cm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(qtbVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        qtbVar.r.measure(View.MeasureSpec.makeMeasureSpec(qtbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qtbVar.X + qtbVar.Y, TLObject.FLAG_30));
        qtbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        btb btbVar = qtbVar.H2;
        if (btbVar != null) {
            btbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        l25 l25Var = qtbVar.Q0;
        if (l25Var != null) {
            l25Var.measure(View.MeasureSpec.makeMeasureSpec(qtbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        htb htbVar = qtbVar.g1;
        if (htbVar != null) {
            i84 emojiView = htbVar.f.getEmojiView();
            J();
            cm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null) {
            i84 i84Var = vsbVar.X1;
            if (i84Var != null) {
                i84Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(qtbVar.z1.X1.getLayoutParams().height, TLObject.FLAG_30));
            }
            hk9 hk9Var = qtbVar.z1.D1;
            if (hk9Var != null) {
                measureChild(hk9Var, i, i2);
                if (qtbVar.z1.D1.getReactionsWindow() != null) {
                    measureChild(qtbVar.z1.D1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof uv3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof m31) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(340.0f), size2 - (qtbVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        ctb ctbVar = qtbVar.v1;
        if (ctbVar != null) {
            ctbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            qtbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        dtb dtbVar = qtbVar.w1;
        if (dtbVar != null) {
            dtbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            qtbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
