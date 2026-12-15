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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class tlb extends mwa {
    public final xl4 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final /* synthetic */ ulb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tlb(ulb ulbVar, Activity activity) {
        super(activity, null);
        this.f0 = ulbVar;
        this.b0 = false;
        this.U = new xl4(activity, new rlb(this));
        this.V = new ScaleGestureDetector(activity, new slb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        ulb ulbVar = this.f0;
        float width2 = width / ulbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = ulbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = ulbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(ulbVar.i0.getX() + ulbVar.r.getX(), ulbVar.i0.getY() + ulbVar.r.getY());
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
        canvas.translate(ulbVar.r.getX(), ulbVar.r.getY());
        for (int i = 0; i < ulbVar.r.getChildCount(); i++) {
            View childAt = ulbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == ulbVar.i0) {
                    for (int i2 = 0; i2 < ulbVar.i0.getChildCount(); i2++) {
                        View childAt2 = ulbVar.i0.getChildAt(i2);
                        if (childAt2 != ulbVar.Y0 && childAt2 != ulbVar.C0 && childAt2.getVisibility() == 0) {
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
        ykb ykbVar;
        float f;
        float f2;
        uc9 uc9Var;
        Path path;
        Path path2;
        Path path3;
        ulb ulbVar = this.f0;
        RectF rectF = ulbVar.I;
        RectF rectF2 = ulbVar.e0;
        RectF rectF3 = ulbVar.d0;
        Float f3 = ulbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : ulbVar.L;
        if (!ulbVar.K) {
            canvas.drawColor(hp2.o(-16777216, (int) ((1.0f - floatValue) * ulbVar.J * 255.0f)));
        }
        float U1 = bm.U1(ulbVar.H, 0.0f, ulbVar.J);
        if (ulbVar.J != 1.0f) {
            boolean z3 = ulbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    ulbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(ulbVar.r.getTranslationX(), ulbVar.r.getTranslationY());
                bm.Y1(ulbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = ulbVar.f0;
                path.rewind();
                path2 = ulbVar.f0;
                path2.addRoundRect(rectF3, U1, U1, Path.Direction.CW);
                path3 = ulbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(ulbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (ulbVar.r.getTranslationY() * ulbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                ykbVar = ulbVar.w1;
                if (ykbVar != null) {
                    tlb tlbVar = ykbVar.n1;
                    float[] fArr = ykbVar.O1;
                    if (ykbVar.E1) {
                        ykbVar.E1 = r11;
                        if (ykbVar.A1 != null && (uc9Var = ykbVar.B1) != null) {
                            fArr[r11] = uc9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = ykbVar.B1.getMeasuredHeight() / 2.0f;
                            ykbVar.B1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (ykbVar.B1.getScaleX() * (ykbVar.B1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (ykbVar.B1.getScaleX() * (ykbVar.B1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= bm.M(120.0f) || scaleX2 <= tlbVar.getMeasuredHeight() - bm.M(200.0f)) {
                                float M = bm.M(120.0f);
                                jd9 jd9Var = ykbVar.A1;
                                if (scaleX < M) {
                                    jd9Var.setTop(true);
                                    ykbVar.A1.setTranslationY((ykbVar.B1.getScaleX() * (ykbVar.B1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    jd9Var.setTop((boolean) r11);
                                    ykbVar.A1.setTranslationY((scaleX - r7.getMeasuredHeight()) + bm.M(16.0f));
                                }
                            } else {
                                ykbVar.A1.setTop((boolean) r11);
                                ykbVar.A1.setTranslationY(bm.M(16.0f) + (bm.M(120.0f) - ykbVar.A1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < ykbVar.getMeasuredWidth() / 2.0f) {
                                ykbVar.A1.setMirrorX(true);
                                float measuredWidth = ((ykbVar.A1.getMeasuredWidth() / 2.0f) + ykbVar.A1.getX()) - (fArr[r11] - (ykbVar.B1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    ykbVar.A1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((ykbVar.A1.getMeasuredWidth() / 2.0f) + ykbVar.A1.getX()) - ((ykbVar.B1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    ykbVar.A1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                ykbVar.A1.setMirrorX(r11);
                            }
                            ykbVar.A1.setTranslationX((tlbVar.getMeasuredWidth() - ykbVar.A1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (ulbVar.G != null) {
                                    float i = Utilities.i(f - (ulbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    plb plbVar = ulbVar.G;
                                    ImageReceiver imageReceiver = plbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = ulbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) U1);
                                        ulbVar.G.e.setAlpha(i);
                                        ulbVar.G.e.h(canvas, null);
                                        ulbVar.G.e.q0(i2);
                                    } else {
                                        vna vnaVar = plbVar.d;
                                        if (vnaVar != null) {
                                            vnaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            vna vnaVar2 = ulbVar.G.d;
                                            vnaVar2.g = (int) j4c.B(i, 255.0f, i, i);
                                            vnaVar2.draw(canvas);
                                        }
                                    }
                                    ulbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    ulbVar.G.a(canvas, i);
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
        ykbVar = ulbVar.w1;
        if (ykbVar != null) {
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
        this.f0.L();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.W = false;
        ulb ulbVar = this.f0;
        qn2 qn2Var = ulbVar.J0;
        if (qn2Var != null && qn2Var.e) {
            float y = ulbVar.J0.getY() + ulbVar.j0.getY() + ulbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + ulbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            ulbVar.J0.a(false, true);
            ulbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (ulbVar.r.getTranslationY() <= 0.0f) {
                hy4 hy4Var = ulbVar.N0;
                if (hy4Var != null && hy4Var.getTranslationY() > 0.0f && !ulbVar.M0) {
                    ulbVar.d(!ulbVar.R1 && ulbVar.N0.getTranslationY() < ((float) ulbVar.N0.getPadding()));
                }
            } else if (ulbVar.L > 0.4f) {
                ulbVar.p(true);
            } else {
                ulbVar.c();
            }
            ulbVar.M0 = false;
            ulbVar.X = false;
            ulbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // mwa
    public int getBottomPadding() {
        int height = getHeight();
        ulb ulbVar = this.f0;
        return (height - ulbVar.r.getBottom()) + ulbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        ulb ulbVar = this.f0;
        return (height - ulbVar.c0) - ulbVar.r.getBottom();
    }

    @Override // mwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        o54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ulb ulbVar = this.f0;
        int i6 = ulbVar.a0;
        int measuredHeight2 = ulbVar.n0.getMeasuredHeight();
        if (ulbVar.W) {
            i6 = 0;
        }
        int i7 = ulbVar.T;
        int b = m4f.b((measuredWidth - i7) / 2, ulbVar.Z, (measuredWidth - ulbVar.b0) - i7);
        int i8 = ulbVar.T + b;
        if (ulbVar.W) {
            i5 = ulbVar.U;
        } else {
            int i9 = ulbVar.c0;
            int i10 = ulbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (ulbVar.K) {
                float f = ulbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = ulbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = ulbVar.U;
        }
        ulbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        ulbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        elb elbVar = ulbVar.E2;
        if (elbVar != null) {
            elbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        hy4 hy4Var = ulbVar.N0;
        if (hy4Var != null) {
            hy4Var.layout((measuredWidth - hy4Var.getMeasuredWidth()) / 2, 0, (ulbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        klb klbVar = ulbVar.d1;
        if (klbVar != null && (emojiView = klbVar.f.getEmojiView()) != null) {
            emojiView.layout(ulbVar.Z, (measuredHeight - ulbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - ulbVar.b0, measuredHeight - ulbVar.c0);
        }
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            o54 o54Var = ykbVar.U1;
            if (o54Var != null) {
                o54Var.layout(ulbVar.Z, (measuredHeight - ulbVar.c0) - o54Var.getMeasuredHeight(), measuredWidth - ulbVar.b0, measuredHeight - ulbVar.c0);
            }
            jd9 jd9Var = ulbVar.w1.A1;
            if (jd9Var != null) {
                int i12 = ulbVar.Z;
                jd9Var.layout(i12, ulbVar.a0, jd9Var.getMeasuredWidth() + i12, ulbVar.w1.A1.getMeasuredHeight() + ulbVar.a0);
                m7a m7aVar = ulbVar.w1.A1.getReactionsWindow() != null ? ulbVar.w1.A1.getReactionsWindow().c : null;
                if (m7aVar != null) {
                    int i13 = ulbVar.Z;
                    m7aVar.layout(i13, ulbVar.a0, m7aVar.getMeasuredWidth() + i13, m7aVar.getMeasuredHeight() + ulbVar.a0);
                }
            }
        }
        flb flbVar = ulbVar.s1;
        if (flbVar != null) {
            flbVar.e.setPadding(0, ulbVar.a0, 0, ulbVar.c0);
            ulbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            ulbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        glb glbVar = ulbVar.t1;
        if (glbVar != null) {
            glbVar.f.setPadding(0, ulbVar.a0, 0, ulbVar.c0);
            ulbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            ulbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof dt3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof u21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        ulb ulbVar = this.f0;
        int i3 = (size - ulbVar.Z) - ulbVar.b0;
        int i4 = ulbVar.a0;
        int i5 = ulbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        ulbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            ulbVar.T = i3;
            ulbVar.U = ceil;
            ulbVar.W = i6 > i7 - i4;
        } else {
            ulbVar.W = false;
            ulbVar.U = ((size2 - M) - i5) - i4;
            ulbVar.T = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        ulbVar.V = Utilities.j((size2 - ulbVar.U) - (ulbVar.W ? 0 : i4), bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(ulbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        ulbVar.r.measure(View.MeasureSpec.makeMeasureSpec(ulbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ulbVar.U + ulbVar.V, TLObject.FLAG_30));
        ulbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        elb elbVar = ulbVar.E2;
        if (elbVar != null) {
            elbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        hy4 hy4Var = ulbVar.N0;
        if (hy4Var != null) {
            hy4Var.measure(View.MeasureSpec.makeMeasureSpec(ulbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        klb klbVar = ulbVar.d1;
        if (klbVar != null) {
            o54 emojiView = klbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        ykb ykbVar = ulbVar.w1;
        if (ykbVar != null) {
            o54 o54Var = ykbVar.U1;
            if (o54Var != null) {
                o54Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ulbVar.w1.U1.getLayoutParams().height, TLObject.FLAG_30));
            }
            jd9 jd9Var = ulbVar.w1.A1;
            if (jd9Var != null) {
                measureChild(jd9Var, i, i2);
                if (ulbVar.w1.A1.getReactionsWindow() != null) {
                    measureChild(ulbVar.w1.A1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof dt3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof u21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(340.0f), size2 - (ulbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        flb flbVar = ulbVar.s1;
        if (flbVar != null) {
            flbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            ulbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        glb glbVar = ulbVar.t1;
        if (glbVar != null) {
            glbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            ulbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
