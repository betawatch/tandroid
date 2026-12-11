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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class akb extends bva {
    public final fj4 T;
    public final ScaleGestureDetector U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public float b0;
    public float c0;
    public float d0;
    public final /* synthetic */ bkb e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akb(bkb bkbVar, Activity activity) {
        super(activity, null);
        this.e0 = bkbVar;
        this.a0 = false;
        this.T = new fj4(activity, new yjb(this));
        this.U = new ScaleGestureDetector(activity, new zjb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        bkb bkbVar = this.e0;
        float width2 = width / bkbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = bkbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = bkbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(bkbVar.i0.getX() + bkbVar.r.getX(), bkbVar.i0.getY() + bkbVar.r.getY());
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
        canvas.translate(bkbVar.r.getX(), bkbVar.r.getY());
        for (int i = 0; i < bkbVar.r.getChildCount(); i++) {
            View childAt = bkbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == bkbVar.i0) {
                    for (int i2 = 0; i2 < bkbVar.i0.getChildCount(); i2++) {
                        View childAt2 = bkbVar.i0.getChildAt(i2);
                        if (childAt2 != bkbVar.Y0 && childAt2 != bkbVar.C0 && childAt2.getVisibility() == 0) {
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
        fjb fjbVar;
        float f;
        float f2;
        qb9 qb9Var;
        Path path;
        Path path2;
        Path path3;
        bkb bkbVar = this.e0;
        RectF rectF = bkbVar.I;
        RectF rectF2 = bkbVar.e0;
        RectF rectF3 = bkbVar.d0;
        Float f3 = bkbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : bkbVar.L;
        if (!bkbVar.K) {
            canvas.drawColor(vo2.o(-16777216, (int) ((1.0f - floatValue) * bkbVar.J * 255.0f)));
        }
        float U1 = am.U1(bkbVar.H, 0.0f, bkbVar.J);
        if (bkbVar.J != 1.0f) {
            boolean z3 = bkbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    bkbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(bkbVar.r.getTranslationX(), bkbVar.r.getTranslationY());
                am.Y1(bkbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = bkbVar.f0;
                path.rewind();
                path2 = bkbVar.f0;
                path2.addRoundRect(rectF3, U1, U1, Path.Direction.CW);
                path3 = bkbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(bkbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (bkbVar.r.getTranslationY() * bkbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                fjbVar = bkbVar.w1;
                if (fjbVar != null) {
                    akb akbVar = fjbVar.m1;
                    float[] fArr = fjbVar.N1;
                    if (fjbVar.D1) {
                        fjbVar.D1 = r11;
                        if (fjbVar.z1 != null && (qb9Var = fjbVar.A1) != null) {
                            fArr[r11] = qb9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = fjbVar.A1.getMeasuredHeight() / 2.0f;
                            fjbVar.A1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (fjbVar.A1.getScaleX() * (fjbVar.A1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (fjbVar.A1.getScaleX() * (fjbVar.A1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= am.M(120.0f) || scaleX2 <= akbVar.getMeasuredHeight() - am.M(200.0f)) {
                                float M = am.M(120.0f);
                                ec9 ec9Var = fjbVar.z1;
                                if (scaleX < M) {
                                    ec9Var.setTop(true);
                                    fjbVar.z1.setTranslationY((fjbVar.A1.getScaleX() * (fjbVar.A1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    ec9Var.setTop((boolean) r11);
                                    fjbVar.z1.setTranslationY((scaleX - r7.getMeasuredHeight()) + am.M(16.0f));
                                }
                            } else {
                                fjbVar.z1.setTop((boolean) r11);
                                fjbVar.z1.setTranslationY(am.M(16.0f) + (am.M(120.0f) - fjbVar.z1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < fjbVar.getMeasuredWidth() / 2.0f) {
                                fjbVar.z1.setMirrorX(true);
                                float measuredWidth = ((fjbVar.z1.getMeasuredWidth() / 2.0f) + fjbVar.z1.getX()) - (fArr[r11] - (fjbVar.A1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    fjbVar.z1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((fjbVar.z1.getMeasuredWidth() / 2.0f) + fjbVar.z1.getX()) - ((fjbVar.A1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    fjbVar.z1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                fjbVar.z1.setMirrorX(r11);
                            }
                            fjbVar.z1.setTranslationX((akbVar.getMeasuredWidth() - fjbVar.z1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (bkbVar.G != null) {
                                    float i = Utilities.i(f - (bkbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    wjb wjbVar = bkbVar.G;
                                    ImageReceiver imageReceiver = wjbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = bkbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) U1);
                                        bkbVar.G.e.setAlpha(i);
                                        bkbVar.G.e.h(canvas, null);
                                        bkbVar.G.e.q0(i2);
                                    } else {
                                        ima imaVar = wjbVar.d;
                                        if (imaVar != null) {
                                            imaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            ima imaVar2 = bkbVar.G.d;
                                            imaVar2.g = (int) gwb.C(i, 255.0f, i, i);
                                            imaVar2.draw(canvas);
                                        }
                                    }
                                    bkbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    bkbVar.G.a(canvas, i);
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
        fjbVar = bkbVar.w1;
        if (fjbVar != null) {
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
        bkb bkbVar = this.e0;
        en2 en2Var = bkbVar.J0;
        if (en2Var != null && en2Var.e) {
            float y = bkbVar.J0.getY() + bkbVar.j0.getY() + bkbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + bkbVar.J0.getHeight()) || this.W) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.W = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            bkbVar.J0.a(false, true);
            bkbVar.m0(true);
        }
        if (this.W && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.W = false;
        }
        this.U.onTouchEvent(motionEvent);
        this.T.U(motionEvent);
        if (motionEvent.getAction() == 1 && !this.V) {
            if (bkbVar.r.getTranslationY() <= 0.0f) {
                rx4 rx4Var = bkbVar.N0;
                if (rx4Var != null && rx4Var.getTranslationY() > 0.0f && !bkbVar.M0) {
                    bkbVar.d(!bkbVar.R1 && bkbVar.N0.getTranslationY() < ((float) bkbVar.N0.getPadding()));
                }
            } else if (bkbVar.L > 0.4f) {
                bkbVar.p(true);
            } else {
                bkbVar.c();
            }
            bkbVar.M0 = false;
            bkbVar.X = false;
            bkbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // bva
    public int getBottomPadding() {
        int height = getHeight();
        bkb bkbVar = this.e0;
        return (height - bkbVar.r.getBottom()) + bkbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.e0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        bkb bkbVar = this.e0;
        return (height - bkbVar.c0) - bkbVar.r.getBottom();
    }

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        y44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        bkb bkbVar = this.e0;
        int i6 = bkbVar.a0;
        int measuredHeight2 = bkbVar.n0.getMeasuredHeight();
        if (bkbVar.W) {
            i6 = 0;
        }
        int i7 = bkbVar.T;
        int b = i2f.b((measuredWidth - i7) / 2, bkbVar.Z, (measuredWidth - bkbVar.b0) - i7);
        int i8 = bkbVar.T + b;
        if (bkbVar.W) {
            i5 = bkbVar.U;
        } else {
            int i9 = bkbVar.c0;
            int i10 = bkbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (bkbVar.K) {
                float f = bkbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = bkbVar.U;
                }
            }
            if (i11 - i6 >= am.M(40.0f)) {
                i6 = i11;
            }
            i5 = bkbVar.U;
        }
        bkbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        bkbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        ljb ljbVar = bkbVar.E2;
        if (ljbVar != null) {
            ljbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        rx4 rx4Var = bkbVar.N0;
        if (rx4Var != null) {
            rx4Var.layout((measuredWidth - rx4Var.getMeasuredWidth()) / 2, 0, (bkbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        rjb rjbVar = bkbVar.d1;
        if (rjbVar != null && (emojiView = rjbVar.f.getEmojiView()) != null) {
            emojiView.layout(bkbVar.Z, (measuredHeight - bkbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - bkbVar.b0, measuredHeight - bkbVar.c0);
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            y44 y44Var = fjbVar.T1;
            if (y44Var != null) {
                y44Var.layout(bkbVar.Z, (measuredHeight - bkbVar.c0) - y44Var.getMeasuredHeight(), measuredWidth - bkbVar.b0, measuredHeight - bkbVar.c0);
            }
            ec9 ec9Var = bkbVar.w1.z1;
            if (ec9Var != null) {
                int i12 = bkbVar.Z;
                ec9Var.layout(i12, bkbVar.a0, ec9Var.getMeasuredWidth() + i12, bkbVar.w1.z1.getMeasuredHeight() + bkbVar.a0);
                f6a f6aVar = bkbVar.w1.z1.getReactionsWindow() != null ? bkbVar.w1.z1.getReactionsWindow().c : null;
                if (f6aVar != null) {
                    int i13 = bkbVar.Z;
                    f6aVar.layout(i13, bkbVar.a0, f6aVar.getMeasuredWidth() + i13, f6aVar.getMeasuredHeight() + bkbVar.a0);
                }
            }
        }
        mjb mjbVar = bkbVar.s1;
        if (mjbVar != null) {
            mjbVar.e.setPadding(0, bkbVar.a0, 0, bkbVar.c0);
            bkbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            bkbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        njb njbVar = bkbVar.t1;
        if (njbVar != null) {
            njbVar.f.setPadding(0, bkbVar.a0, 0, bkbVar.c0);
            bkbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            bkbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ns3) {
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
        bkb bkbVar = this.e0;
        int i3 = (size - bkbVar.Z) - bkbVar.b0;
        int i4 = bkbVar.a0;
        int i5 = bkbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = am.M(48.0f);
        bkbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            bkbVar.T = i3;
            bkbVar.U = ceil;
            bkbVar.W = i6 > i7 - i4;
        } else {
            bkbVar.W = false;
            bkbVar.U = ah4.f(size2, M, i5, i4);
            bkbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        bkbVar.V = Utilities.j((size2 - bkbVar.U) - (bkbVar.W ? 0 : i4), am.M(68.0f), am.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(bkbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        bkbVar.r.measure(View.MeasureSpec.makeMeasureSpec(bkbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bkbVar.U + bkbVar.V, TLObject.FLAG_30));
        bkbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        ljb ljbVar = bkbVar.E2;
        if (ljbVar != null) {
            ljbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        rx4 rx4Var = bkbVar.N0;
        if (rx4Var != null) {
            rx4Var.measure(View.MeasureSpec.makeMeasureSpec(bkbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        rjb rjbVar = bkbVar.d1;
        if (rjbVar != null) {
            y44 emojiView = rjbVar.f.getEmojiView();
            J();
            am.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        fjb fjbVar = bkbVar.w1;
        if (fjbVar != null) {
            y44 y44Var = fjbVar.T1;
            if (y44Var != null) {
                y44Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bkbVar.w1.T1.getLayoutParams().height, TLObject.FLAG_30));
            }
            ec9 ec9Var = bkbVar.w1.z1;
            if (ec9Var != null) {
                measureChild(ec9Var, i, i2);
                if (bkbVar.w1.z1.getReactionsWindow() != null) {
                    measureChild(bkbVar.w1.z1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof ns3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof u21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(am.M(340.0f), size2 - (bkbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        mjb mjbVar = bkbVar.s1;
        if (mjbVar != null) {
            mjbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            bkbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        njb njbVar = bkbVar.t1;
        if (njbVar != null) {
            njbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            bkbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
