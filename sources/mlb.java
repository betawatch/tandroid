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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class mlb extends jwa {
    public final vl4 U;
    public final ScaleGestureDetector V;
    public boolean W;
    public boolean a0;
    public boolean b0;
    public float c0;
    public float d0;
    public float e0;
    public final /* synthetic */ nlb f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mlb(nlb nlbVar, Activity activity) {
        super(activity, null);
        this.f0 = nlbVar;
        this.b0 = false;
        this.U = new vl4(activity, new klb(this));
        this.V = new ScaleGestureDetector(activity, new llb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        nlb nlbVar = this.f0;
        float width2 = width / nlbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = nlbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = nlbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(nlbVar.i0.getX() + nlbVar.r.getX(), nlbVar.i0.getY() + nlbVar.r.getY());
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
        canvas.translate(nlbVar.r.getX(), nlbVar.r.getY());
        for (int i = 0; i < nlbVar.r.getChildCount(); i++) {
            View childAt = nlbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == nlbVar.i0) {
                    for (int i2 = 0; i2 < nlbVar.i0.getChildCount(); i2++) {
                        View childAt2 = nlbVar.i0.getChildAt(i2);
                        if (childAt2 != nlbVar.Y0 && childAt2 != nlbVar.C0 && childAt2.getVisibility() == 0) {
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
        rkb rkbVar;
        float f;
        float f2;
        rc9 rc9Var;
        Path path;
        Path path2;
        Path path3;
        nlb nlbVar = this.f0;
        RectF rectF = nlbVar.I;
        RectF rectF2 = nlbVar.e0;
        RectF rectF3 = nlbVar.d0;
        Float f3 = nlbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : nlbVar.L;
        if (!nlbVar.K) {
            canvas.drawColor(hp2.o(-16777216, (int) ((1.0f - floatValue) * nlbVar.J * 255.0f)));
        }
        float U1 = bm.U1(nlbVar.H, 0.0f, nlbVar.J);
        if (nlbVar.J != 1.0f) {
            boolean z3 = nlbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    nlbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(nlbVar.r.getTranslationX(), nlbVar.r.getTranslationY());
                bm.Y1(nlbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = nlbVar.f0;
                path.rewind();
                path2 = nlbVar.f0;
                path2.addRoundRect(rectF3, U1, U1, Path.Direction.CW);
                path3 = nlbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(nlbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (nlbVar.r.getTranslationY() * nlbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                rkbVar = nlbVar.w1;
                if (rkbVar != null) {
                    mlb mlbVar = rkbVar.n1;
                    float[] fArr = rkbVar.O1;
                    if (rkbVar.E1) {
                        rkbVar.E1 = r11;
                        if (rkbVar.A1 != null && (rc9Var = rkbVar.B1) != null) {
                            fArr[r11] = rc9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = rkbVar.B1.getMeasuredHeight() / 2.0f;
                            rkbVar.B1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (rkbVar.B1.getScaleX() * (rkbVar.B1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (rkbVar.B1.getScaleX() * (rkbVar.B1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= bm.M(120.0f) || scaleX2 <= mlbVar.getMeasuredHeight() - bm.M(200.0f)) {
                                float M = bm.M(120.0f);
                                gd9 gd9Var = rkbVar.A1;
                                if (scaleX < M) {
                                    gd9Var.setTop(true);
                                    rkbVar.A1.setTranslationY((rkbVar.B1.getScaleX() * (rkbVar.B1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    gd9Var.setTop((boolean) r11);
                                    rkbVar.A1.setTranslationY((scaleX - r7.getMeasuredHeight()) + bm.M(16.0f));
                                }
                            } else {
                                rkbVar.A1.setTop((boolean) r11);
                                rkbVar.A1.setTranslationY(bm.M(16.0f) + (bm.M(120.0f) - rkbVar.A1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < rkbVar.getMeasuredWidth() / 2.0f) {
                                rkbVar.A1.setMirrorX(true);
                                float measuredWidth = ((rkbVar.A1.getMeasuredWidth() / 2.0f) + rkbVar.A1.getX()) - (fArr[r11] - (rkbVar.B1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    rkbVar.A1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((rkbVar.A1.getMeasuredWidth() / 2.0f) + rkbVar.A1.getX()) - ((rkbVar.B1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    rkbVar.A1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                rkbVar.A1.setMirrorX(r11);
                            }
                            rkbVar.A1.setTranslationX((mlbVar.getMeasuredWidth() - rkbVar.A1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (nlbVar.G != null) {
                                    float i = Utilities.i(f - (nlbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    ilb ilbVar = nlbVar.G;
                                    ImageReceiver imageReceiver = ilbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = nlbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) U1);
                                        nlbVar.G.e.setAlpha(i);
                                        nlbVar.G.e.h(canvas, null);
                                        nlbVar.G.e.q0(i2);
                                    } else {
                                        sna snaVar = ilbVar.d;
                                        if (snaVar != null) {
                                            snaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            sna snaVar2 = nlbVar.G.d;
                                            snaVar2.g = (int) c4c.B(i, 255.0f, i, i);
                                            snaVar2.draw(canvas);
                                        }
                                    }
                                    nlbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    nlbVar.G.a(canvas, i);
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
        rkbVar = nlbVar.w1;
        if (rkbVar != null) {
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
        nlb nlbVar = this.f0;
        qn2 qn2Var = nlbVar.J0;
        if (qn2Var != null && qn2Var.e) {
            float y = nlbVar.J0.getY() + nlbVar.j0.getY() + nlbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + nlbVar.J0.getHeight()) || this.a0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.a0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            nlbVar.J0.a(false, true);
            nlbVar.m0(true);
        }
        if (this.a0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.a0 = false;
        }
        this.V.onTouchEvent(motionEvent);
        this.U.y(motionEvent);
        if (motionEvent.getAction() == 1 && !this.W) {
            if (nlbVar.r.getTranslationY() <= 0.0f) {
                fy4 fy4Var = nlbVar.N0;
                if (fy4Var != null && fy4Var.getTranslationY() > 0.0f && !nlbVar.M0) {
                    nlbVar.d(!nlbVar.R1 && nlbVar.N0.getTranslationY() < ((float) nlbVar.N0.getPadding()));
                }
            } else if (nlbVar.L > 0.4f) {
                nlbVar.p(true);
            } else {
                nlbVar.c();
            }
            nlbVar.M0 = false;
            nlbVar.X = false;
            nlbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // jwa
    public int getBottomPadding() {
        int height = getHeight();
        nlb nlbVar = this.f0;
        return (height - nlbVar.r.getBottom()) + nlbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.f0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        nlb nlbVar = this.f0;
        return (height - nlbVar.c0) - nlbVar.r.getBottom();
    }

    @Override // jwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        m54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nlb nlbVar = this.f0;
        int i6 = nlbVar.a0;
        int measuredHeight2 = nlbVar.n0.getMeasuredHeight();
        if (nlbVar.W) {
            i6 = 0;
        }
        int i7 = nlbVar.T;
        int b = c4f.b((measuredWidth - i7) / 2, nlbVar.Z, (measuredWidth - nlbVar.b0) - i7);
        int i8 = nlbVar.T + b;
        if (nlbVar.W) {
            i5 = nlbVar.U;
        } else {
            int i9 = nlbVar.c0;
            int i10 = nlbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (nlbVar.K) {
                float f = nlbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = nlbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = nlbVar.U;
        }
        nlbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        nlbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        xkb xkbVar = nlbVar.E2;
        if (xkbVar != null) {
            xkbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        fy4 fy4Var = nlbVar.N0;
        if (fy4Var != null) {
            fy4Var.layout((measuredWidth - fy4Var.getMeasuredWidth()) / 2, 0, (nlbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        dlb dlbVar = nlbVar.d1;
        if (dlbVar != null && (emojiView = dlbVar.f.getEmojiView()) != null) {
            emojiView.layout(nlbVar.Z, (measuredHeight - nlbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - nlbVar.b0, measuredHeight - nlbVar.c0);
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            m54 m54Var = rkbVar.U1;
            if (m54Var != null) {
                m54Var.layout(nlbVar.Z, (measuredHeight - nlbVar.c0) - m54Var.getMeasuredHeight(), measuredWidth - nlbVar.b0, measuredHeight - nlbVar.c0);
            }
            gd9 gd9Var = nlbVar.w1.A1;
            if (gd9Var != null) {
                int i12 = nlbVar.Z;
                gd9Var.layout(i12, nlbVar.a0, gd9Var.getMeasuredWidth() + i12, nlbVar.w1.A1.getMeasuredHeight() + nlbVar.a0);
                j7a j7aVar = nlbVar.w1.A1.getReactionsWindow() != null ? nlbVar.w1.A1.getReactionsWindow().c : null;
                if (j7aVar != null) {
                    int i13 = nlbVar.Z;
                    j7aVar.layout(i13, nlbVar.a0, j7aVar.getMeasuredWidth() + i13, j7aVar.getMeasuredHeight() + nlbVar.a0);
                }
            }
        }
        ykb ykbVar = nlbVar.s1;
        if (ykbVar != null) {
            ykbVar.e.setPadding(0, nlbVar.a0, 0, nlbVar.c0);
            nlbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            nlbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        zkb zkbVar = nlbVar.t1;
        if (zkbVar != null) {
            zkbVar.f.setPadding(0, nlbVar.a0, 0, nlbVar.c0);
            nlbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            nlbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof bt3) {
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
        nlb nlbVar = this.f0;
        int i3 = (size - nlbVar.Z) - nlbVar.b0;
        int i4 = nlbVar.a0;
        int i5 = nlbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        nlbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            nlbVar.T = i3;
            nlbVar.U = ceil;
            nlbVar.W = i6 > i7 - i4;
        } else {
            nlbVar.W = false;
            nlbVar.U = ((size2 - M) - i5) - i4;
            nlbVar.T = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        nlbVar.V = Utilities.j((size2 - nlbVar.U) - (nlbVar.W ? 0 : i4), bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(nlbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        nlbVar.r.measure(View.MeasureSpec.makeMeasureSpec(nlbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nlbVar.U + nlbVar.V, TLObject.FLAG_30));
        nlbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        xkb xkbVar = nlbVar.E2;
        if (xkbVar != null) {
            xkbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        fy4 fy4Var = nlbVar.N0;
        if (fy4Var != null) {
            fy4Var.measure(View.MeasureSpec.makeMeasureSpec(nlbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        dlb dlbVar = nlbVar.d1;
        if (dlbVar != null) {
            m54 emojiView = dlbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            m54 m54Var = rkbVar.U1;
            if (m54Var != null) {
                m54Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nlbVar.w1.U1.getLayoutParams().height, TLObject.FLAG_30));
            }
            gd9 gd9Var = nlbVar.w1.A1;
            if (gd9Var != null) {
                measureChild(gd9Var, i, i2);
                if (nlbVar.w1.A1.getReactionsWindow() != null) {
                    measureChild(nlbVar.w1.A1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof bt3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof u21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(340.0f), size2 - (nlbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        ykb ykbVar = nlbVar.s1;
        if (ykbVar != null) {
            ykbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            nlbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        zkb zkbVar = nlbVar.t1;
        if (zkbVar != null) {
            zkbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            nlbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
