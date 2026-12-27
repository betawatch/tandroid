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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class kvb extends b6b {
    public final bl3 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ lvb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kvb(lvb lvbVar, Activity activity) {
        super(activity, null);
        this.i0 = lvbVar;
        this.e0 = false;
        this.a0 = new bl3(activity, new jvb(this));
        this.b0 = new ScaleGestureDetector(activity, new j78(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        lvb lvbVar = this.i0;
        float width2 = width / lvbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = lvbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = lvbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(lvbVar.l0.getX() + lvbVar.r.getX(), lvbVar.l0.getY() + lvbVar.r.getY());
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
        canvas.translate(lvbVar.r.getX(), lvbVar.r.getY());
        for (int i = 0; i < lvbVar.r.getChildCount(); i++) {
            View childAt = lvbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == lvbVar.l0) {
                    for (int i2 = 0; i2 < lvbVar.l0.getChildCount(); i2++) {
                        View childAt2 = lvbVar.l0.getChildAt(i2);
                        if (childAt2 != lvbVar.b1 && childAt2 != lvbVar.F0 && childAt2.getVisibility() == 0) {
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
        qub qubVar;
        float f;
        float f2;
        hl9 hl9Var;
        Path path;
        Path path2;
        Path path3;
        lvb lvbVar = this.i0;
        RectF rectF = lvbVar.L;
        RectF rectF2 = lvbVar.h0;
        RectF rectF3 = lvbVar.g0;
        Float f3 = lvbVar.P;
        float floatValue = f3 != null ? f3.floatValue() : lvbVar.O;
        if (!lvbVar.N) {
            canvas.drawColor(gr2.p(-16777216, (int) ((1.0f - floatValue) * lvbVar.M * 255.0f)));
        }
        float V1 = an.V1(lvbVar.K, 0.0f, lvbVar.M);
        if (lvbVar.M != 1.0f) {
            boolean z3 = lvbVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    lvbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(lvbVar.r.getTranslationX(), lvbVar.r.getTranslationY());
                an.Z1(lvbVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = lvbVar.i0;
                path.rewind();
                path2 = lvbVar.i0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = lvbVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(lvbVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (lvbVar.r.getTranslationY() * lvbVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                qubVar = lvbVar.z1;
                if (qubVar != null) {
                    kvb kvbVar = qubVar.s1;
                    float[] fArr = qubVar.T1;
                    if (qubVar.J1) {
                        qubVar.J1 = r11;
                        if (qubVar.F1 != null && (hl9Var = qubVar.G1) != null) {
                            fArr[r11] = hl9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = qubVar.G1.getMeasuredHeight() / 2.0f;
                            qubVar.G1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (qubVar.G1.getScaleX() * (qubVar.G1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (qubVar.G1.getScaleX() * (qubVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= an.M(120.0f) || scaleX2 <= kvbVar.getMeasuredHeight() - an.M(200.0f)) {
                                float M = an.M(120.0f);
                                vl9 vl9Var = qubVar.F1;
                                if (scaleX < M) {
                                    vl9Var.setTop(true);
                                    qubVar.F1.setTranslationY((qubVar.G1.getScaleX() * (qubVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    vl9Var.setTop((boolean) r11);
                                    qubVar.F1.setTranslationY((scaleX - r7.getMeasuredHeight()) + an.M(16.0f));
                                }
                            } else {
                                qubVar.F1.setTop((boolean) r11);
                                qubVar.F1.setTranslationY(an.M(16.0f) + (an.M(120.0f) - qubVar.F1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < qubVar.getMeasuredWidth() / 2.0f) {
                                qubVar.F1.setMirrorX(true);
                                float measuredWidth = ((qubVar.F1.getMeasuredWidth() / 2.0f) + qubVar.F1.getX()) - (fArr[r11] - (qubVar.G1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    qubVar.F1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((qubVar.F1.getMeasuredWidth() / 2.0f) + qubVar.F1.getX()) - ((qubVar.G1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    qubVar.F1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                qubVar.F1.setMirrorX(r11);
                            }
                            qubVar.F1.setTranslationX((kvbVar.getMeasuredWidth() - qubVar.F1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (lvbVar.J != null) {
                                    float i = Utilities.i(f - (lvbVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    hvb hvbVar = lvbVar.J;
                                    ImageReceiver imageReceiver = hvbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.j0(rectF3);
                                        ImageReceiver imageReceiver2 = lvbVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.p0((int) V1);
                                        lvbVar.J.e.setAlpha(i);
                                        lvbVar.J.e.g(canvas);
                                        lvbVar.J.e.p0(i2);
                                    } else {
                                        dxa dxaVar = hvbVar.d;
                                        if (dxaVar != null) {
                                            dxaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            dxa dxaVar2 = lvbVar.J.d;
                                            dxaVar2.g = (int) ayb.C(i, 255.0f, i, i);
                                            dxaVar2.draw(canvas);
                                        }
                                    }
                                    lvbVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    lvbVar.J.a(canvas, i);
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
        qubVar = lvbVar.z1;
        if (qubVar != null) {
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
        lvb lvbVar = this.i0;
        np2 np2Var = lvbVar.M0;
        if (np2Var != null && np2Var.e) {
            float y = lvbVar.M0.getY() + lvbVar.m0.getY() + lvbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + lvbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            lvbVar.M0.a(false, true);
            lvbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.P(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (lvbVar.r.getTranslationY() <= 0.0f) {
                k35 k35Var = lvbVar.Q0;
                if (k35Var != null && k35Var.getTranslationY() > 0.0f && !lvbVar.P0) {
                    lvbVar.d(!lvbVar.U1 && lvbVar.Q0.getTranslationY() < ((float) lvbVar.Q0.getPadding()));
                }
            } else if (lvbVar.O > 0.4f) {
                lvbVar.p(true);
            } else {
                lvbVar.c();
            }
            lvbVar.P0 = false;
            lvbVar.a0 = false;
            lvbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // b6b
    public int getBottomPadding() {
        int height = getHeight();
        lvb lvbVar = this.i0;
        return (height - lvbVar.r.getBottom()) + lvbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        lvb lvbVar = this.i0;
        return (height - lvbVar.f0) - lvbVar.r.getBottom();
    }

    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        j94 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        lvb lvbVar = this.i0;
        int i6 = lvbVar.d0;
        int measuredHeight2 = lvbVar.q0.getMeasuredHeight();
        if (lvbVar.Z) {
            i6 = 0;
        }
        int i7 = lvbVar.W;
        int b = x0h.b((measuredWidth - i7) / 2, lvbVar.c0, (measuredWidth - lvbVar.e0) - i7);
        int i8 = lvbVar.W + b;
        if (lvbVar.Z) {
            i5 = lvbVar.X;
        } else {
            int i9 = lvbVar.f0;
            int i10 = lvbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (lvbVar.N) {
                float f = lvbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = lvbVar.X;
                }
            }
            if (i11 - i6 >= an.M(40.0f)) {
                i6 = i11;
            }
            i5 = lvbVar.X;
        }
        lvbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        lvbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        wub wubVar = lvbVar.H2;
        if (wubVar != null) {
            wubVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        k35 k35Var = lvbVar.Q0;
        if (k35Var != null) {
            k35Var.layout((measuredWidth - k35Var.getMeasuredWidth()) / 2, 0, (lvbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        cvb cvbVar = lvbVar.g1;
        if (cvbVar != null && (emojiView = cvbVar.f.getEmojiView()) != null) {
            emojiView.layout(lvbVar.c0, (measuredHeight - lvbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - lvbVar.e0, measuredHeight - lvbVar.f0);
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            j94 j94Var = qubVar.Z1;
            if (j94Var != null) {
                j94Var.layout(lvbVar.c0, (measuredHeight - lvbVar.f0) - j94Var.getMeasuredHeight(), measuredWidth - lvbVar.e0, measuredHeight - lvbVar.f0);
            }
            vl9 vl9Var = lvbVar.z1.F1;
            if (vl9Var != null) {
                int i12 = lvbVar.c0;
                vl9Var.layout(i12, lvbVar.d0, vl9Var.getMeasuredWidth() + i12, lvbVar.z1.F1.getMeasuredHeight() + lvbVar.d0);
                pga pgaVar = lvbVar.z1.F1.getReactionsWindow() != null ? lvbVar.z1.F1.getReactionsWindow().c : null;
                if (pgaVar != null) {
                    int i13 = lvbVar.c0;
                    pgaVar.layout(i13, lvbVar.d0, pgaVar.getMeasuredWidth() + i13, pgaVar.getMeasuredHeight() + lvbVar.d0);
                }
            }
        }
        xub xubVar = lvbVar.v1;
        if (xubVar != null) {
            xubVar.e.setPadding(0, lvbVar.d0, 0, lvbVar.f0);
            lvbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            lvbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        yub yubVar = lvbVar.w1;
        if (yubVar != null) {
            yubVar.f.setPadding(0, lvbVar.d0, 0, lvbVar.f0);
            lvbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            lvbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof vw3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof g41) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        lvb lvbVar = this.i0;
        int i3 = (size - lvbVar.c0) - lvbVar.e0;
        int i4 = lvbVar.d0;
        int i5 = lvbVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = an.M(48.0f);
        lvbVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            lvbVar.W = i3;
            lvbVar.X = ceil;
            lvbVar.Z = i6 > i7 - i4;
        } else {
            lvbVar.Z = false;
            lvbVar.X = ((size2 - M) - i5) - i4;
            lvbVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        lvbVar.Y = Utilities.j((size2 - lvbVar.X) - (lvbVar.Z ? 0 : i4), an.M(68.0f), an.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(lvbVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        lvbVar.r.measure(View.MeasureSpec.makeMeasureSpec(lvbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(lvbVar.X + lvbVar.Y, TLObject.FLAG_30));
        lvbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        wub wubVar = lvbVar.H2;
        if (wubVar != null) {
            wubVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        k35 k35Var = lvbVar.Q0;
        if (k35Var != null) {
            k35Var.measure(View.MeasureSpec.makeMeasureSpec(lvbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        cvb cvbVar = lvbVar.g1;
        if (cvbVar != null) {
            j94 emojiView = cvbVar.f.getEmojiView();
            J();
            an.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            j94 j94Var = qubVar.Z1;
            if (j94Var != null) {
                j94Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(lvbVar.z1.Z1.getLayoutParams().height, TLObject.FLAG_30));
            }
            vl9 vl9Var = lvbVar.z1.F1;
            if (vl9Var != null) {
                measureChild(vl9Var, i, i2);
                if (lvbVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(lvbVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof vw3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof g41) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(340.0f), size2 - (lvbVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        xub xubVar = lvbVar.v1;
        if (xubVar != null) {
            xubVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            lvbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        yub yubVar = lvbVar.w1;
        if (yubVar != null) {
            yubVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            lvbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
