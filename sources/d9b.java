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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class d9b extends gla {
    public final o53 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ e9b i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d9b(e9b e9bVar, Activity activity) {
        super(activity, null);
        this.i0 = e9bVar;
        this.e0 = false;
        this.a0 = new o53(activity, new c9b(this));
        this.b0 = new ScaleGestureDetector(activity, new mu7(this, (byte) 1));
    }

    public final void Q(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        e9b e9bVar = this.i0;
        float width2 = width / e9bVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = e9bVar.b1.getTextureView();
        if (textureView == null) {
            textureView = e9bVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(e9bVar.l0.getX() + e9bVar.r.getX(), e9bVar.l0.getY() + e9bVar.r.getY());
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
        canvas.translate(e9bVar.r.getX(), e9bVar.r.getY());
        for (int i = 0; i < e9bVar.r.getChildCount(); i++) {
            View childAt = e9bVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == e9bVar.l0) {
                    for (int i2 = 0; i2 < e9bVar.l0.getChildCount(); i2++) {
                        View childAt2 = e9bVar.l0.getChildAt(i2);
                        if (childAt2 != e9bVar.b1 && childAt2 != e9bVar.F0 && childAt2.getVisibility() == 0) {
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
        j8b j8bVar;
        float f;
        float f2;
        a59 a59Var;
        Path path;
        Path path2;
        Path path3;
        e9b e9bVar = this.i0;
        RectF rectF = e9bVar.L;
        RectF rectF2 = e9bVar.h0;
        RectF rectF3 = e9bVar.g0;
        Float f3 = e9bVar.P;
        float floatValue = f3 != null ? f3.floatValue() : e9bVar.O;
        if (!e9bVar.N) {
            canvas.drawColor(im2.p(-16777216, (int) ((1.0f - floatValue) * e9bVar.M * 255.0f)));
        }
        float V1 = pm.V1(e9bVar.K, 0.0f, e9bVar.M);
        if (e9bVar.M != 1.0f) {
            boolean z3 = e9bVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    e9bVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(e9bVar.r.getTranslationX(), e9bVar.r.getTranslationY());
                pm.Z1(e9bVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = e9bVar.i0;
                path.rewind();
                path2 = e9bVar.i0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = e9bVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(e9bVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (e9bVar.r.getTranslationY() * e9bVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                j8bVar = e9bVar.z1;
                if (j8bVar != null) {
                    d9b d9bVar = j8bVar.s1;
                    float[] fArr = j8bVar.T1;
                    if (j8bVar.J1) {
                        j8bVar.J1 = r11;
                        if (j8bVar.F1 != null && (a59Var = j8bVar.G1) != null) {
                            fArr[r11] = a59Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = j8bVar.G1.getMeasuredHeight() / 2.0f;
                            j8bVar.G1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (j8bVar.G1.getScaleX() * (j8bVar.G1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (j8bVar.G1.getScaleX() * (j8bVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= pm.M(120.0f) || scaleX2 <= d9bVar.getMeasuredHeight() - pm.M(200.0f)) {
                                float M = pm.M(120.0f);
                                o59 o59Var = j8bVar.F1;
                                if (scaleX < M) {
                                    o59Var.setTop(true);
                                    j8bVar.F1.setTranslationY((j8bVar.G1.getScaleX() * (j8bVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    o59Var.setTop((boolean) r11);
                                    j8bVar.F1.setTranslationY((scaleX - r7.getMeasuredHeight()) + pm.M(16.0f));
                                }
                            } else {
                                j8bVar.F1.setTop((boolean) r11);
                                j8bVar.F1.setTranslationY(pm.M(16.0f) + (pm.M(120.0f) - j8bVar.F1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < j8bVar.getMeasuredWidth() / 2.0f) {
                                j8bVar.F1.setMirrorX(true);
                                float measuredWidth = ((j8bVar.F1.getMeasuredWidth() / 2.0f) + j8bVar.F1.getX()) - (fArr[r11] - (j8bVar.G1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    j8bVar.F1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((j8bVar.F1.getMeasuredWidth() / 2.0f) + j8bVar.F1.getX()) - ((j8bVar.G1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    j8bVar.F1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                j8bVar.F1.setMirrorX(r11);
                            }
                            j8bVar.F1.setTranslationX((d9bVar.getMeasuredWidth() - j8bVar.F1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (e9bVar.J != null) {
                                    float i = Utilities.i(f - (e9bVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    a9b a9bVar = e9bVar.J;
                                    ImageReceiver imageReceiver = a9bVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.i0(rectF3);
                                        ImageReceiver imageReceiver2 = e9bVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.o0((int) V1);
                                        e9bVar.J.e.setAlpha(i);
                                        e9bVar.J.e.g(canvas);
                                        e9bVar.J.e.o0(i2);
                                    } else {
                                        nda ndaVar = a9bVar.d;
                                        if (ndaVar != null) {
                                            ndaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            nda ndaVar2 = e9bVar.J.d;
                                            ndaVar2.g = (int) dja.B(i, 255.0f, i, i);
                                            ndaVar2.draw(canvas);
                                        }
                                    }
                                    e9bVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    e9bVar.J.a(canvas, i);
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
        j8bVar = e9bVar.z1;
        if (j8bVar != null) {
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
        e9b e9bVar = this.i0;
        qk2 qk2Var = e9bVar.M0;
        if (qk2Var != null && qk2Var.e) {
            float y = e9bVar.M0.getY() + e9bVar.m0.getY() + e9bVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + e9bVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            e9bVar.M0.a(false, true);
            e9bVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.e0(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (e9bVar.r.getTranslationY() <= 0.0f) {
                av4 av4Var = e9bVar.Q0;
                if (av4Var != null && av4Var.getTranslationY() > 0.0f && !e9bVar.P0) {
                    e9bVar.d(!e9bVar.U1 && e9bVar.Q0.getTranslationY() < ((float) e9bVar.Q0.getPadding()));
                }
            } else if (e9bVar.O > 0.4f) {
                e9bVar.p(true);
            } else {
                e9bVar.c();
            }
            e9bVar.P0 = false;
            e9bVar.a0 = false;
            e9bVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // gla
    public int getBottomPadding() {
        int height = getHeight();
        e9b e9bVar = this.i0;
        return (height - e9bVar.r.getBottom()) + e9bVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        e9b e9bVar = this.i0;
        return (height - e9bVar.f0) - e9bVar.r.getBottom();
    }

    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        d24 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        e9b e9bVar = this.i0;
        int i6 = e9bVar.d0;
        int measuredHeight2 = e9bVar.q0.getMeasuredHeight();
        if (e9bVar.Z) {
            i6 = 0;
        }
        int i7 = e9bVar.W;
        int b = s3i.b((measuredWidth - i7) / 2, e9bVar.c0, (measuredWidth - e9bVar.e0) - i7);
        int i8 = e9bVar.W + b;
        if (e9bVar.Z) {
            i5 = e9bVar.X;
        } else {
            int i9 = e9bVar.f0;
            int i10 = e9bVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (e9bVar.N) {
                float f = e9bVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = e9bVar.X;
                }
            }
            if (i11 - i6 >= pm.M(40.0f)) {
                i6 = i11;
            }
            i5 = e9bVar.X;
        }
        e9bVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        e9bVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        p8b p8bVar = e9bVar.H2;
        if (p8bVar != null) {
            p8bVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        av4 av4Var = e9bVar.Q0;
        if (av4Var != null) {
            av4Var.layout((measuredWidth - av4Var.getMeasuredWidth()) / 2, 0, (e9bVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        v8b v8bVar = e9bVar.g1;
        if (v8bVar != null && (emojiView = v8bVar.f.getEmojiView()) != null) {
            emojiView.layout(e9bVar.c0, (measuredHeight - e9bVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - e9bVar.e0, measuredHeight - e9bVar.f0);
        }
        j8b j8bVar = e9bVar.z1;
        if (j8bVar != null) {
            d24 d24Var = j8bVar.Z1;
            if (d24Var != null) {
                d24Var.layout(e9bVar.c0, (measuredHeight - e9bVar.f0) - d24Var.getMeasuredHeight(), measuredWidth - e9bVar.e0, measuredHeight - e9bVar.f0);
            }
            o59 o59Var = e9bVar.z1.F1;
            if (o59Var != null) {
                int i12 = e9bVar.c0;
                o59Var.layout(i12, e9bVar.d0, o59Var.getMeasuredWidth() + i12, e9bVar.z1.F1.getMeasuredHeight() + e9bVar.d0);
                ey9 ey9Var = e9bVar.z1.F1.getReactionsWindow() != null ? e9bVar.z1.F1.getReactionsWindow().c : null;
                if (ey9Var != null) {
                    int i13 = e9bVar.c0;
                    ey9Var.layout(i13, e9bVar.d0, ey9Var.getMeasuredWidth() + i13, ey9Var.getMeasuredHeight() + e9bVar.d0);
                }
            }
        }
        q8b q8bVar = e9bVar.v1;
        if (q8bVar != null) {
            q8bVar.e.setPadding(0, e9bVar.d0, 0, e9bVar.f0);
            e9bVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            e9bVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        r8b r8bVar = e9bVar.w1;
        if (r8bVar != null) {
            r8bVar.f.setPadding(0, e9bVar.d0, 0, e9bVar.f0);
            e9bVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            e9bVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof uq3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof o21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        e9b e9bVar = this.i0;
        int i3 = (size - e9bVar.c0) - e9bVar.e0;
        int i4 = e9bVar.d0;
        int i5 = e9bVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = pm.M(48.0f);
        e9bVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            e9bVar.W = i3;
            e9bVar.X = ceil;
            e9bVar.Z = i6 > i7 - i4;
        } else {
            e9bVar.Z = false;
            e9bVar.X = ((size2 - M) - i5) - i4;
            e9bVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        e9bVar.Y = Utilities.j((size2 - e9bVar.X) - (e9bVar.Z ? 0 : i4), pm.M(68.0f), pm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(e9bVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        e9bVar.r.measure(View.MeasureSpec.makeMeasureSpec(e9bVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(e9bVar.X + e9bVar.Y, TLObject.FLAG_30));
        e9bVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        p8b p8bVar = e9bVar.H2;
        if (p8bVar != null) {
            p8bVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        av4 av4Var = e9bVar.Q0;
        if (av4Var != null) {
            av4Var.measure(View.MeasureSpec.makeMeasureSpec(e9bVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        v8b v8bVar = e9bVar.g1;
        if (v8bVar != null) {
            d24 emojiView = v8bVar.f.getEmojiView();
            J();
            pm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        j8b j8bVar = e9bVar.z1;
        if (j8bVar != null) {
            d24 d24Var = j8bVar.Z1;
            if (d24Var != null) {
                d24Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(e9bVar.z1.Z1.getLayoutParams().height, TLObject.FLAG_30));
            }
            o59 o59Var = e9bVar.z1.F1;
            if (o59Var != null) {
                measureChild(o59Var, i, i2);
                if (e9bVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(e9bVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof uq3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof o21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(340.0f), size2 - (e9bVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        q8b q8bVar = e9bVar.v1;
        if (q8bVar != null) {
            q8bVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            e9bVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        r8b r8bVar = e9bVar.w1;
        if (r8bVar != null) {
            r8bVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            e9bVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
