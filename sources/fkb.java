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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class fkb extends hva {
    public final so4 T;
    public final ScaleGestureDetector U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public float b0;
    public float c0;
    public float d0;
    public final /* synthetic */ gkb e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fkb(gkb gkbVar, Activity activity) {
        super(activity, null);
        this.e0 = gkbVar;
        this.a0 = false;
        this.T = new so4(activity, new dkb(this));
        this.U = new ScaleGestureDetector(activity, new ekb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        gkb gkbVar = this.e0;
        float width2 = width / gkbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = gkbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = gkbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(gkbVar.i0.getX() + gkbVar.r.getX(), gkbVar.i0.getY() + gkbVar.r.getY());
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
        canvas.translate(gkbVar.r.getX(), gkbVar.r.getY());
        for (int i = 0; i < gkbVar.r.getChildCount(); i++) {
            View childAt = gkbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == gkbVar.i0) {
                    for (int i2 = 0; i2 < gkbVar.i0.getChildCount(); i2++) {
                        View childAt2 = gkbVar.i0.getChildAt(i2);
                        if (childAt2 != gkbVar.Y0 && childAt2 != gkbVar.C0 && childAt2.getVisibility() == 0) {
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
        kjb kjbVar;
        float f;
        float f2;
        zb9 zb9Var;
        Path path;
        Path path2;
        Path path3;
        gkb gkbVar = this.e0;
        RectF rectF = gkbVar.I;
        RectF rectF2 = gkbVar.e0;
        RectF rectF3 = gkbVar.d0;
        Float f3 = gkbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : gkbVar.L;
        if (!gkbVar.K) {
            canvas.drawColor(vo2.o(-16777216, (int) ((1.0f - floatValue) * gkbVar.J * 255.0f)));
        }
        float U1 = bm.U1(gkbVar.H, 0.0f, gkbVar.J);
        if (gkbVar.J != 1.0f) {
            boolean z3 = gkbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    gkbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(gkbVar.r.getTranslationX(), gkbVar.r.getTranslationY());
                bm.Y1(gkbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = gkbVar.f0;
                path.rewind();
                path2 = gkbVar.f0;
                path2.addRoundRect(rectF3, U1, U1, Path.Direction.CW);
                path3 = gkbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(gkbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (gkbVar.r.getTranslationY() * gkbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                kjbVar = gkbVar.w1;
                if (kjbVar != null) {
                    fkb fkbVar = kjbVar.m1;
                    float[] fArr = kjbVar.N1;
                    if (kjbVar.D1) {
                        kjbVar.D1 = r11;
                        if (kjbVar.z1 != null && (zb9Var = kjbVar.A1) != null) {
                            fArr[r11] = zb9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = kjbVar.A1.getMeasuredHeight() / 2.0f;
                            kjbVar.A1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (kjbVar.A1.getScaleX() * (kjbVar.A1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (kjbVar.A1.getScaleX() * (kjbVar.A1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= bm.M(120.0f) || scaleX2 <= fkbVar.getMeasuredHeight() - bm.M(200.0f)) {
                                float M = bm.M(120.0f);
                                nc9 nc9Var = kjbVar.z1;
                                if (scaleX < M) {
                                    nc9Var.setTop(true);
                                    kjbVar.z1.setTranslationY((kjbVar.A1.getScaleX() * (kjbVar.A1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    nc9Var.setTop((boolean) r11);
                                    kjbVar.z1.setTranslationY((scaleX - r7.getMeasuredHeight()) + bm.M(16.0f));
                                }
                            } else {
                                kjbVar.z1.setTop((boolean) r11);
                                kjbVar.z1.setTranslationY(bm.M(16.0f) + (bm.M(120.0f) - kjbVar.z1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < kjbVar.getMeasuredWidth() / 2.0f) {
                                kjbVar.z1.setMirrorX(true);
                                float measuredWidth = ((kjbVar.z1.getMeasuredWidth() / 2.0f) + kjbVar.z1.getX()) - (fArr[r11] - (kjbVar.A1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    kjbVar.z1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((kjbVar.z1.getMeasuredWidth() / 2.0f) + kjbVar.z1.getX()) - ((kjbVar.A1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    kjbVar.z1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                kjbVar.z1.setMirrorX(r11);
                            }
                            kjbVar.z1.setTranslationX((fkbVar.getMeasuredWidth() - kjbVar.z1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (gkbVar.G != null) {
                                    float i = Utilities.i(f - (gkbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    bkb bkbVar = gkbVar.G;
                                    ImageReceiver imageReceiver = bkbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = gkbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) U1);
                                        gkbVar.G.e.setAlpha(i);
                                        gkbVar.G.e.h(canvas, null);
                                        gkbVar.G.e.q0(i2);
                                    } else {
                                        pma pmaVar = bkbVar.d;
                                        if (pmaVar != null) {
                                            pmaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            pma pmaVar2 = gkbVar.G.d;
                                            pmaVar2.g = (int) kwb.C(i, 255.0f, i, i);
                                            pmaVar2.draw(canvas);
                                        }
                                    }
                                    gkbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    gkbVar.G.a(canvas, i);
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
        kjbVar = gkbVar.w1;
        if (kjbVar != null) {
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
        this.e0.L();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.V = false;
        gkb gkbVar = this.e0;
        en2 en2Var = gkbVar.J0;
        if (en2Var != null && en2Var.e) {
            float y = gkbVar.J0.getY() + gkbVar.j0.getY() + gkbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + gkbVar.J0.getHeight()) || this.W) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.W = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            gkbVar.J0.a(false, true);
            gkbVar.m0(true);
        }
        if (this.W && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.W = false;
        }
        this.U.onTouchEvent(motionEvent);
        this.T.I(motionEvent);
        if (motionEvent.getAction() == 1 && !this.V) {
            if (gkbVar.r.getTranslationY() <= 0.0f) {
                tx4 tx4Var = gkbVar.N0;
                if (tx4Var != null && tx4Var.getTranslationY() > 0.0f && !gkbVar.M0) {
                    gkbVar.d(!gkbVar.R1 && gkbVar.N0.getTranslationY() < ((float) gkbVar.N0.getPadding()));
                }
            } else if (gkbVar.L > 0.4f) {
                gkbVar.p(true);
            } else {
                gkbVar.c();
            }
            gkbVar.M0 = false;
            gkbVar.X = false;
            gkbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // hva
    public int getBottomPadding() {
        int height = getHeight();
        gkb gkbVar = this.e0;
        return (height - gkbVar.r.getBottom()) + gkbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.e0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        gkb gkbVar = this.e0;
        return (height - gkbVar.c0) - gkbVar.r.getBottom();
    }

    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        a54 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        gkb gkbVar = this.e0;
        int i6 = gkbVar.a0;
        int measuredHeight2 = gkbVar.n0.getMeasuredHeight();
        if (gkbVar.W) {
            i6 = 0;
        }
        int i7 = gkbVar.T;
        int b = r2f.b((measuredWidth - i7) / 2, gkbVar.Z, (measuredWidth - gkbVar.b0) - i7);
        int i8 = gkbVar.T + b;
        if (gkbVar.W) {
            i5 = gkbVar.U;
        } else {
            int i9 = gkbVar.c0;
            int i10 = gkbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (gkbVar.K) {
                float f = gkbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = gkbVar.U;
                }
            }
            if (i11 - i6 >= bm.M(40.0f)) {
                i6 = i11;
            }
            i5 = gkbVar.U;
        }
        gkbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        gkbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        qjb qjbVar = gkbVar.E2;
        if (qjbVar != null) {
            qjbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        tx4 tx4Var = gkbVar.N0;
        if (tx4Var != null) {
            tx4Var.layout((measuredWidth - tx4Var.getMeasuredWidth()) / 2, 0, (gkbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        wjb wjbVar = gkbVar.d1;
        if (wjbVar != null && (emojiView = wjbVar.f.getEmojiView()) != null) {
            emojiView.layout(gkbVar.Z, (measuredHeight - gkbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - gkbVar.b0, measuredHeight - gkbVar.c0);
        }
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            a54 a54Var = kjbVar.T1;
            if (a54Var != null) {
                a54Var.layout(gkbVar.Z, (measuredHeight - gkbVar.c0) - a54Var.getMeasuredHeight(), measuredWidth - gkbVar.b0, measuredHeight - gkbVar.c0);
            }
            nc9 nc9Var = gkbVar.w1.z1;
            if (nc9Var != null) {
                int i12 = gkbVar.Z;
                nc9Var.layout(i12, gkbVar.a0, nc9Var.getMeasuredWidth() + i12, gkbVar.w1.z1.getMeasuredHeight() + gkbVar.a0);
                pu puVar = gkbVar.w1.z1.getReactionsWindow() != null ? gkbVar.w1.z1.getReactionsWindow().c : null;
                if (puVar != null) {
                    int i13 = gkbVar.Z;
                    puVar.layout(i13, gkbVar.a0, puVar.getMeasuredWidth() + i13, puVar.getMeasuredHeight() + gkbVar.a0);
                }
            }
        }
        rjb rjbVar = gkbVar.s1;
        if (rjbVar != null) {
            rjbVar.e.setPadding(0, gkbVar.a0, 0, gkbVar.c0);
            gkbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            gkbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        sjb sjbVar = gkbVar.t1;
        if (sjbVar != null) {
            sjbVar.f.setPadding(0, gkbVar.a0, 0, gkbVar.c0);
            gkbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            gkbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ps3) {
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
        gkb gkbVar = this.e0;
        int i3 = (size - gkbVar.Z) - gkbVar.b0;
        int i4 = gkbVar.a0;
        int i5 = gkbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = bm.M(48.0f);
        gkbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            gkbVar.T = i3;
            gkbVar.U = ceil;
            gkbVar.W = i6 > i7 - i4;
        } else {
            gkbVar.W = false;
            gkbVar.U = bh4.f(size2, M, i5, i4);
            gkbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        gkbVar.V = Utilities.j((size2 - gkbVar.U) - (gkbVar.W ? 0 : i4), bm.M(68.0f), bm.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(gkbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        gkbVar.r.measure(View.MeasureSpec.makeMeasureSpec(gkbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gkbVar.U + gkbVar.V, TLObject.FLAG_30));
        gkbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        qjb qjbVar = gkbVar.E2;
        if (qjbVar != null) {
            qjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        tx4 tx4Var = gkbVar.N0;
        if (tx4Var != null) {
            tx4Var.measure(View.MeasureSpec.makeMeasureSpec(gkbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        wjb wjbVar = gkbVar.d1;
        if (wjbVar != null) {
            a54 emojiView = wjbVar.f.getEmojiView();
            J();
            bm.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        kjb kjbVar = gkbVar.w1;
        if (kjbVar != null) {
            a54 a54Var = kjbVar.T1;
            if (a54Var != null) {
                a54Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gkbVar.w1.T1.getLayoutParams().height, TLObject.FLAG_30));
            }
            nc9 nc9Var = gkbVar.w1.z1;
            if (nc9Var != null) {
                measureChild(nc9Var, i, i2);
                if (gkbVar.w1.z1.getReactionsWindow() != null) {
                    measureChild(gkbVar.w1.z1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof ps3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof u21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(340.0f), size2 - (gkbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        rjb rjbVar = gkbVar.s1;
        if (rjbVar != null) {
            rjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            gkbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        sjb sjbVar = gkbVar.t1;
        if (sjbVar != null) {
            sjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            gkbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
