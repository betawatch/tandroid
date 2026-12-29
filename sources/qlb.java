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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class qlb extends uwa {
    public final zd3 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ rlb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qlb(rlb rlbVar, Activity activity) {
        super(activity, null);
        this.i0 = rlbVar;
        this.e0 = false;
        this.a0 = new zd3(activity, new plb(this));
        this.b0 = new ScaleGestureDetector(activity, new k18(this, (byte) 1));
    }

    public final void Q(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        rlb rlbVar = this.i0;
        float width2 = width / rlbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = rlbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = rlbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(rlbVar.l0.getX() + rlbVar.r.getX(), rlbVar.l0.getY() + rlbVar.r.getY());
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
        canvas.translate(rlbVar.r.getX(), rlbVar.r.getY());
        for (int i = 0; i < rlbVar.r.getChildCount(); i++) {
            View childAt = rlbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == rlbVar.l0) {
                    for (int i2 = 0; i2 < rlbVar.l0.getChildCount(); i2++) {
                        View childAt2 = rlbVar.l0.getChildAt(i2);
                        if (childAt2 != rlbVar.b1 && childAt2 != rlbVar.F0 && childAt2.getVisibility() == 0) {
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
        wkb wkbVar;
        float f;
        float f2;
        zd9 zd9Var;
        Path path;
        Path path2;
        Path path3;
        rlb rlbVar = this.i0;
        RectF rectF = rlbVar.L;
        RectF rectF2 = rlbVar.h0;
        RectF rectF3 = rlbVar.g0;
        Float f3 = rlbVar.P;
        float floatValue = f3 != null ? f3.floatValue() : rlbVar.O;
        if (!rlbVar.N) {
            canvas.drawColor(so2.p(-16777216, (int) ((1.0f - floatValue) * rlbVar.M * 255.0f)));
        }
        float V1 = nm.V1(rlbVar.K, 0.0f, rlbVar.M);
        if (rlbVar.M != 1.0f) {
            boolean z3 = rlbVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    rlbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(rlbVar.r.getTranslationX(), rlbVar.r.getTranslationY());
                nm.Z1(rlbVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = rlbVar.i0;
                path.rewind();
                path2 = rlbVar.i0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = rlbVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(rlbVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (rlbVar.r.getTranslationY() * rlbVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                wkbVar = rlbVar.z1;
                if (wkbVar != null) {
                    qlb qlbVar = wkbVar.s1;
                    float[] fArr = wkbVar.T1;
                    if (wkbVar.J1) {
                        wkbVar.J1 = r11;
                        if (wkbVar.F1 != null && (zd9Var = wkbVar.G1) != null) {
                            fArr[r11] = zd9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = wkbVar.G1.getMeasuredHeight() / 2.0f;
                            wkbVar.G1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (wkbVar.G1.getScaleX() * (wkbVar.G1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (wkbVar.G1.getScaleX() * (wkbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= nm.M(120.0f) || scaleX2 <= qlbVar.getMeasuredHeight() - nm.M(200.0f)) {
                                float M = nm.M(120.0f);
                                ne9 ne9Var = wkbVar.F1;
                                if (scaleX < M) {
                                    ne9Var.setTop(true);
                                    wkbVar.F1.setTranslationY((wkbVar.G1.getScaleX() * (wkbVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    ne9Var.setTop((boolean) r11);
                                    wkbVar.F1.setTranslationY((scaleX - r7.getMeasuredHeight()) + nm.M(16.0f));
                                }
                            } else {
                                wkbVar.F1.setTop((boolean) r11);
                                wkbVar.F1.setTranslationY(nm.M(16.0f) + (nm.M(120.0f) - wkbVar.F1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < wkbVar.getMeasuredWidth() / 2.0f) {
                                wkbVar.F1.setMirrorX(true);
                                float measuredWidth = ((wkbVar.F1.getMeasuredWidth() / 2.0f) + wkbVar.F1.getX()) - (fArr[r11] - (wkbVar.G1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    wkbVar.F1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((wkbVar.F1.getMeasuredWidth() / 2.0f) + wkbVar.F1.getX()) - ((wkbVar.G1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    wkbVar.F1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                wkbVar.F1.setMirrorX(r11);
                            }
                            wkbVar.F1.setTranslationX((qlbVar.getMeasuredWidth() - wkbVar.F1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (rlbVar.J != null) {
                                    float i = Utilities.i(f - (rlbVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    nlb nlbVar = rlbVar.J;
                                    ImageReceiver imageReceiver = nlbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.i0(rectF3);
                                        ImageReceiver imageReceiver2 = rlbVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.o0((int) V1);
                                        rlbVar.J.e.setAlpha(i);
                                        rlbVar.J.e.g(canvas);
                                        rlbVar.J.e.o0(i2);
                                    } else {
                                        poa poaVar = nlbVar.d;
                                        if (poaVar != null) {
                                            poaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            poa poaVar2 = rlbVar.J.d;
                                            poaVar2.g = (int) mob.C(i, 255.0f, i, i);
                                            poaVar2.draw(canvas);
                                        }
                                    }
                                    rlbVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    rlbVar.J.a(canvas, i);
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
        wkbVar = rlbVar.z1;
        if (wkbVar != null) {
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
        rlb rlbVar = this.i0;
        zm2 zm2Var = rlbVar.M0;
        if (zm2Var != null && zm2Var.e) {
            float y = rlbVar.M0.getY() + rlbVar.m0.getY() + rlbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + rlbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            rlbVar.M0.a(false, true);
            rlbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.w0(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (rlbVar.r.getTranslationY() <= 0.0f) {
                kz4 kz4Var = rlbVar.Q0;
                if (kz4Var != null && kz4Var.getTranslationY() > 0.0f && !rlbVar.P0) {
                    rlbVar.d(!rlbVar.U1 && rlbVar.Q0.getTranslationY() < ((float) rlbVar.Q0.getPadding()));
                }
            } else if (rlbVar.O > 0.4f) {
                rlbVar.p(true);
            } else {
                rlbVar.c();
            }
            rlbVar.P0 = false;
            rlbVar.a0 = false;
            rlbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // uwa
    public int getBottomPadding() {
        int height = getHeight();
        rlb rlbVar = this.i0;
        return (height - rlbVar.r.getBottom()) + rlbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        rlb rlbVar = this.i0;
        return (height - rlbVar.f0) - rlbVar.r.getBottom();
    }

    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        u54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        rlb rlbVar = this.i0;
        int i6 = rlbVar.d0;
        int measuredHeight2 = rlbVar.q0.getMeasuredHeight();
        if (rlbVar.Z) {
            i6 = 0;
        }
        int i7 = rlbVar.W;
        int b = mvh.b((measuredWidth - i7) / 2, rlbVar.c0, (measuredWidth - rlbVar.e0) - i7);
        int i8 = rlbVar.W + b;
        if (rlbVar.Z) {
            i5 = rlbVar.X;
        } else {
            int i9 = rlbVar.f0;
            int i10 = rlbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (rlbVar.N) {
                float f = rlbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = rlbVar.X;
                }
            }
            if (i11 - i6 >= nm.M(40.0f)) {
                i6 = i11;
            }
            i5 = rlbVar.X;
        }
        rlbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        rlbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        clb clbVar = rlbVar.H2;
        if (clbVar != null) {
            clbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        kz4 kz4Var = rlbVar.Q0;
        if (kz4Var != null) {
            kz4Var.layout((measuredWidth - kz4Var.getMeasuredWidth()) / 2, 0, (rlbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        ilb ilbVar = rlbVar.g1;
        if (ilbVar != null && (emojiView = ilbVar.f.getEmojiView()) != null) {
            emojiView.layout(rlbVar.c0, (measuredHeight - rlbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - rlbVar.e0, measuredHeight - rlbVar.f0);
        }
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null) {
            u54 u54Var = wkbVar.Z1;
            if (u54Var != null) {
                u54Var.layout(rlbVar.c0, (measuredHeight - rlbVar.f0) - u54Var.getMeasuredHeight(), measuredWidth - rlbVar.e0, measuredHeight - rlbVar.f0);
            }
            ne9 ne9Var = rlbVar.z1.F1;
            if (ne9Var != null) {
                int i12 = rlbVar.c0;
                ne9Var.layout(i12, rlbVar.d0, ne9Var.getMeasuredWidth() + i12, rlbVar.z1.F1.getMeasuredHeight() + rlbVar.d0);
                p8a p8aVar = rlbVar.z1.F1.getReactionsWindow() != null ? rlbVar.z1.F1.getReactionsWindow().c : null;
                if (p8aVar != null) {
                    int i13 = rlbVar.c0;
                    p8aVar.layout(i13, rlbVar.d0, p8aVar.getMeasuredWidth() + i13, p8aVar.getMeasuredHeight() + rlbVar.d0);
                }
            }
        }
        dlb dlbVar = rlbVar.v1;
        if (dlbVar != null) {
            dlbVar.e.setPadding(0, rlbVar.d0, 0, rlbVar.f0);
            rlbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            rlbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        elb elbVar = rlbVar.w1;
        if (elbVar != null) {
            elbVar.f.setPadding(0, rlbVar.d0, 0, rlbVar.f0);
            rlbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            rlbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ut3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof f31) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        rlb rlbVar = this.i0;
        int i3 = (size - rlbVar.c0) - rlbVar.e0;
        int i4 = rlbVar.d0;
        int i5 = rlbVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = nm.M(48.0f);
        rlbVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            rlbVar.W = i3;
            rlbVar.X = ceil;
            rlbVar.Z = i6 > i7 - i4;
        } else {
            rlbVar.Z = false;
            rlbVar.X = ((size2 - M) - i5) - i4;
            rlbVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        rlbVar.Y = Utilities.j((size2 - rlbVar.X) - (rlbVar.Z ? 0 : i4), nm.M(68.0f), nm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(rlbVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        rlbVar.r.measure(View.MeasureSpec.makeMeasureSpec(rlbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rlbVar.X + rlbVar.Y, TLObject.FLAG_30));
        rlbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        clb clbVar = rlbVar.H2;
        if (clbVar != null) {
            clbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        kz4 kz4Var = rlbVar.Q0;
        if (kz4Var != null) {
            kz4Var.measure(View.MeasureSpec.makeMeasureSpec(rlbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ilb ilbVar = rlbVar.g1;
        if (ilbVar != null) {
            u54 emojiView = ilbVar.f.getEmojiView();
            J();
            nm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null) {
            u54 u54Var = wkbVar.Z1;
            if (u54Var != null) {
                u54Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rlbVar.z1.Z1.getLayoutParams().height, TLObject.FLAG_30));
            }
            ne9 ne9Var = rlbVar.z1.F1;
            if (ne9Var != null) {
                measureChild(ne9Var, i, i2);
                if (rlbVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(rlbVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof ut3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof f31) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(340.0f), size2 - (rlbVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        dlb dlbVar = rlbVar.v1;
        if (dlbVar != null) {
            dlbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            rlbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        elb elbVar = rlbVar.w1;
        if (elbVar != null) {
            elbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            rlbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
