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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class meb extends cqa {
    public final b93 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ neb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public meb(neb nebVar, Activity activity) {
        super(activity, null);
        this.i0 = nebVar;
        this.e0 = false;
        this.a0 = new b93(activity, new leb(this));
        this.b0 = new ScaleGestureDetector(activity, new cx7(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        neb nebVar = this.i0;
        float width2 = width / nebVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = nebVar.b1.getTextureView();
        if (textureView == null) {
            textureView = nebVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(nebVar.l0.getX() + nebVar.r.getX(), nebVar.l0.getY() + nebVar.r.getY());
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
        canvas.translate(nebVar.r.getX(), nebVar.r.getY());
        for (int i = 0; i < nebVar.r.getChildCount(); i++) {
            View childAt = nebVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == nebVar.l0) {
                    for (int i2 = 0; i2 < nebVar.l0.getChildCount(); i2++) {
                        View childAt2 = nebVar.l0.getChildAt(i2);
                        if (childAt2 != nebVar.b1 && childAt2 != nebVar.F0 && childAt2.getVisibility() == 0) {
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
        sdb sdbVar;
        float f;
        float f2;
        o89 o89Var;
        Path path;
        Path path2;
        Path path3;
        neb nebVar = this.i0;
        RectF rectF = nebVar.L;
        RectF rectF2 = nebVar.h0;
        RectF rectF3 = nebVar.g0;
        Float f3 = nebVar.P;
        float floatValue = f3 != null ? f3.floatValue() : nebVar.O;
        if (!nebVar.N) {
            canvas.drawColor(en2.p(-16777216, (int) ((1.0f - floatValue) * nebVar.M * 255.0f)));
        }
        float V1 = pm.V1(nebVar.K, 0.0f, nebVar.M);
        if (nebVar.M != 1.0f) {
            boolean z3 = nebVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    nebVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(nebVar.r.getTranslationX(), nebVar.r.getTranslationY());
                pm.Z1(nebVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = nebVar.i0;
                path.rewind();
                path2 = nebVar.i0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = nebVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(nebVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (nebVar.r.getTranslationY() * nebVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                sdbVar = nebVar.z1;
                if (sdbVar != null) {
                    meb mebVar = sdbVar.s1;
                    float[] fArr = sdbVar.T1;
                    if (sdbVar.J1) {
                        sdbVar.J1 = r11;
                        if (sdbVar.F1 != null && (o89Var = sdbVar.G1) != null) {
                            fArr[r11] = o89Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = sdbVar.G1.getMeasuredHeight() / 2.0f;
                            sdbVar.G1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (sdbVar.G1.getScaleX() * (sdbVar.G1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (sdbVar.G1.getScaleX() * (sdbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= pm.M(120.0f) || scaleX2 <= mebVar.getMeasuredHeight() - pm.M(200.0f)) {
                                float M = pm.M(120.0f);
                                c99 c99Var = sdbVar.F1;
                                if (scaleX < M) {
                                    c99Var.setTop(true);
                                    sdbVar.F1.setTranslationY((sdbVar.G1.getScaleX() * (sdbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    c99Var.setTop((boolean) r11);
                                    sdbVar.F1.setTranslationY((scaleX - r7.getMeasuredHeight()) + pm.M(16.0f));
                                }
                            } else {
                                sdbVar.F1.setTop((boolean) r11);
                                sdbVar.F1.setTranslationY(pm.M(16.0f) + (pm.M(120.0f) - sdbVar.F1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < sdbVar.getMeasuredWidth() / 2.0f) {
                                sdbVar.F1.setMirrorX(true);
                                float measuredWidth = ((sdbVar.F1.getMeasuredWidth() / 2.0f) + sdbVar.F1.getX()) - (fArr[r11] - (sdbVar.G1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    sdbVar.F1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((sdbVar.F1.getMeasuredWidth() / 2.0f) + sdbVar.F1.getX()) - ((sdbVar.G1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    sdbVar.F1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                sdbVar.F1.setMirrorX(r11);
                            }
                            sdbVar.F1.setTranslationX((mebVar.getMeasuredWidth() - sdbVar.F1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (nebVar.J != null) {
                                    float i = Utilities.i(f - (nebVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    jeb jebVar = nebVar.J;
                                    ImageReceiver imageReceiver = jebVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.i0(rectF3);
                                        ImageReceiver imageReceiver2 = nebVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.o0((int) V1);
                                        nebVar.J.e.setAlpha(i);
                                        nebVar.J.e.g(canvas);
                                        nebVar.J.e.o0(i2);
                                    } else {
                                        dia diaVar = jebVar.d;
                                        if (diaVar != null) {
                                            diaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            dia diaVar2 = nebVar.J.d;
                                            diaVar2.g = (int) loa.C(i, 255.0f, i, i);
                                            diaVar2.draw(canvas);
                                        }
                                    }
                                    nebVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    nebVar.J.a(canvas, i);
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
        sdbVar = nebVar.z1;
        if (sdbVar != null) {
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
        neb nebVar = this.i0;
        ml2 ml2Var = nebVar.M0;
        if (ml2Var != null && ml2Var.e) {
            float y = nebVar.M0.getY() + nebVar.m0.getY() + nebVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + nebVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            nebVar.M0.a(false, true);
            nebVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.B(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (nebVar.r.getTranslationY() <= 0.0f) {
                uw4 uw4Var = nebVar.Q0;
                if (uw4Var != null && uw4Var.getTranslationY() > 0.0f && !nebVar.P0) {
                    nebVar.d(!nebVar.U1 && nebVar.Q0.getTranslationY() < ((float) nebVar.Q0.getPadding()));
                }
            } else if (nebVar.O > 0.4f) {
                nebVar.p(true);
            } else {
                nebVar.c();
            }
            nebVar.P0 = false;
            nebVar.a0 = false;
            nebVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // cqa
    public int getBottomPadding() {
        int height = getHeight();
        neb nebVar = this.i0;
        return (height - nebVar.r.getBottom()) + nebVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        neb nebVar = this.i0;
        return (height - nebVar.f0) - nebVar.r.getBottom();
    }

    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        w34 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        neb nebVar = this.i0;
        int i6 = nebVar.d0;
        int measuredHeight2 = nebVar.q0.getMeasuredHeight();
        if (nebVar.Z) {
            i6 = 0;
        }
        int i7 = nebVar.W;
        int b = o3i.b((measuredWidth - i7) / 2, nebVar.c0, (measuredWidth - nebVar.e0) - i7);
        int i8 = nebVar.W + b;
        if (nebVar.Z) {
            i5 = nebVar.X;
        } else {
            int i9 = nebVar.f0;
            int i10 = nebVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (nebVar.N) {
                float f = nebVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = nebVar.X;
                }
            }
            if (i11 - i6 >= pm.M(40.0f)) {
                i6 = i11;
            }
            i5 = nebVar.X;
        }
        nebVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        nebVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        ydb ydbVar = nebVar.H2;
        if (ydbVar != null) {
            ydbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        uw4 uw4Var = nebVar.Q0;
        if (uw4Var != null) {
            uw4Var.layout((measuredWidth - uw4Var.getMeasuredWidth()) / 2, 0, (nebVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        eeb eebVar = nebVar.g1;
        if (eebVar != null && (emojiView = eebVar.f.getEmojiView()) != null) {
            emojiView.layout(nebVar.c0, (measuredHeight - nebVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - nebVar.e0, measuredHeight - nebVar.f0);
        }
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            w34 w34Var = sdbVar.Z1;
            if (w34Var != null) {
                w34Var.layout(nebVar.c0, (measuredHeight - nebVar.f0) - w34Var.getMeasuredHeight(), measuredWidth - nebVar.e0, measuredHeight - nebVar.f0);
            }
            c99 c99Var = nebVar.z1.F1;
            if (c99Var != null) {
                int i12 = nebVar.c0;
                c99Var.layout(i12, nebVar.d0, c99Var.getMeasuredWidth() + i12, nebVar.z1.F1.getMeasuredHeight() + nebVar.d0);
                o2a o2aVar = nebVar.z1.F1.getReactionsWindow() != null ? nebVar.z1.F1.getReactionsWindow().c : null;
                if (o2aVar != null) {
                    int i13 = nebVar.c0;
                    o2aVar.layout(i13, nebVar.d0, o2aVar.getMeasuredWidth() + i13, o2aVar.getMeasuredHeight() + nebVar.d0);
                }
            }
        }
        zdb zdbVar = nebVar.v1;
        if (zdbVar != null) {
            zdbVar.e.setPadding(0, nebVar.d0, 0, nebVar.f0);
            nebVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            nebVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        aeb aebVar = nebVar.w1;
        if (aebVar != null) {
            aebVar.f.setPadding(0, nebVar.d0, 0, nebVar.f0);
            nebVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            nebVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof es3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof t21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        neb nebVar = this.i0;
        int i3 = (size - nebVar.c0) - nebVar.e0;
        int i4 = nebVar.d0;
        int i5 = nebVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = pm.M(48.0f);
        nebVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            nebVar.W = i3;
            nebVar.X = ceil;
            nebVar.Z = i6 > i7 - i4;
        } else {
            nebVar.Z = false;
            nebVar.X = ((size2 - M) - i5) - i4;
            nebVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        nebVar.Y = Utilities.j((size2 - nebVar.X) - (nebVar.Z ? 0 : i4), pm.M(68.0f), pm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(nebVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        nebVar.r.measure(View.MeasureSpec.makeMeasureSpec(nebVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nebVar.X + nebVar.Y, TLObject.FLAG_30));
        nebVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        ydb ydbVar = nebVar.H2;
        if (ydbVar != null) {
            ydbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        uw4 uw4Var = nebVar.Q0;
        if (uw4Var != null) {
            uw4Var.measure(View.MeasureSpec.makeMeasureSpec(nebVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        eeb eebVar = nebVar.g1;
        if (eebVar != null) {
            w34 emojiView = eebVar.f.getEmojiView();
            J();
            pm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            w34 w34Var = sdbVar.Z1;
            if (w34Var != null) {
                w34Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nebVar.z1.Z1.getLayoutParams().height, TLObject.FLAG_30));
            }
            c99 c99Var = nebVar.z1.F1;
            if (c99Var != null) {
                measureChild(c99Var, i, i2);
                if (nebVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(nebVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof es3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof t21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(340.0f), size2 - (nebVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        zdb zdbVar = nebVar.v1;
        if (zdbVar != null) {
            zdbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            nebVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        aeb aebVar = nebVar.w1;
        if (aebVar != null) {
            aebVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            nebVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
