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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ieb extends jpa {
    public final ui4 g0;
    public final ScaleGestureDetector h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public float l0;
    public float m0;
    public float n0;
    public final /* synthetic */ jeb o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ieb(jeb jebVar, Activity activity) {
        super(activity, null);
        this.o0 = jebVar;
        this.k0 = false;
        this.g0 = new ui4(activity, new geb(this));
        this.h0 = new ScaleGestureDetector(activity, new heb(this));
    }

    public final void X(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        jeb jebVar = this.o0;
        float width2 = width / jebVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = jebVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = jebVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(jebVar.i0.getX() + jebVar.r.getX(), jebVar.i0.getY() + jebVar.r.getY());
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
        canvas.translate(jebVar.r.getX(), jebVar.r.getY());
        for (int i = 0; i < jebVar.r.getChildCount(); i++) {
            View childAt = jebVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == jebVar.i0) {
                    for (int i2 = 0; i2 < jebVar.i0.getChildCount(); i2++) {
                        View childAt2 = jebVar.i0.getChildAt(i2);
                        if (childAt2 != jebVar.Y0 && childAt2 != jebVar.C0 && childAt2.getVisibility() == 0) {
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
    @Override // jpa, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        ?? r11;
        ndb ndbVar;
        float f;
        float f2;
        a69 a69Var;
        Path path;
        Path path2;
        Path path3;
        jeb jebVar = this.o0;
        RectF rectF = jebVar.I;
        RectF rectF2 = jebVar.e0;
        RectF rectF3 = jebVar.d0;
        Float f3 = jebVar.M;
        float floatValue = f3 != null ? f3.floatValue() : jebVar.L;
        if (!jebVar.K) {
            canvas.drawColor(en2.o(-16777216, (int) ((1.0f - floatValue) * jebVar.J * 255.0f)));
        }
        float S1 = gl.S1(jebVar.H, 0.0f, jebVar.J);
        if (jebVar.J != 1.0f) {
            boolean z3 = jebVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    jebVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(jebVar.r.getTranslationX(), jebVar.r.getTranslationY());
                gl.W1(jebVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = jebVar.f0;
                path.rewind();
                path2 = jebVar.f0;
                path2.addRoundRect(rectF3, S1, S1, Path.Direction.CW);
                path3 = jebVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(jebVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (jebVar.r.getTranslationY() * jebVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                ndbVar = jebVar.w1;
                if (ndbVar != null) {
                    ieb iebVar = ndbVar.w1;
                    float[] fArr = ndbVar.X1;
                    if (ndbVar.N1) {
                        ndbVar.N1 = r11;
                        if (ndbVar.J1 != null && (a69Var = ndbVar.K1) != null) {
                            fArr[r11] = a69Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = ndbVar.K1.getMeasuredHeight() / 2.0f;
                            ndbVar.K1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (ndbVar.K1.getScaleX() * (ndbVar.K1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (ndbVar.K1.getScaleX() * (ndbVar.K1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= gl.M(120.0f) || scaleX2 <= iebVar.getMeasuredHeight() - gl.M(200.0f)) {
                                float M = gl.M(120.0f);
                                q69 q69Var = ndbVar.J1;
                                if (scaleX < M) {
                                    q69Var.setTop(true);
                                    ndbVar.J1.setTranslationY((ndbVar.K1.getScaleX() * (ndbVar.K1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    q69Var.setTop((boolean) r11);
                                    ndbVar.J1.setTranslationY((scaleX - r7.getMeasuredHeight()) + gl.M(16.0f));
                                }
                            } else {
                                ndbVar.J1.setTop((boolean) r11);
                                ndbVar.J1.setTranslationY(gl.M(16.0f) + (gl.M(120.0f) - ndbVar.J1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < ndbVar.getMeasuredWidth() / 2.0f) {
                                ndbVar.J1.setMirrorX(true);
                                float measuredWidth = ((ndbVar.J1.getMeasuredWidth() / 2.0f) + ndbVar.J1.getX()) - (fArr[r11] - (ndbVar.K1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    ndbVar.J1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((ndbVar.J1.getMeasuredWidth() / 2.0f) + ndbVar.J1.getX()) - ((ndbVar.K1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    ndbVar.J1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                ndbVar.J1.setMirrorX(r11);
                            }
                            ndbVar.J1.setTranslationX((iebVar.getMeasuredWidth() - ndbVar.J1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (jebVar.G != null) {
                                    float i = Utilities.i(f - (jebVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    eeb eebVar = jebVar.G;
                                    ImageReceiver imageReceiver = eebVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = jebVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) S1);
                                        jebVar.G.e.setAlpha(i);
                                        jebVar.G.e.h(canvas, null);
                                        jebVar.G.e.q0(i2);
                                    } else {
                                        zga zgaVar = eebVar.d;
                                        if (zgaVar != null) {
                                            zgaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            zga zgaVar2 = jebVar.G.d;
                                            zgaVar2.g = (int) mqb.C(i, 255.0f, i, i);
                                            zgaVar2.draw(canvas);
                                        }
                                    }
                                    jebVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    jebVar.G.a(canvas, i);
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
        ndbVar = jebVar.w1;
        if (ndbVar != null) {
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
        this.o0.L();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z = false;
        this.i0 = false;
        jeb jebVar = this.o0;
        nl2 nl2Var = jebVar.J0;
        if (nl2Var != null && nl2Var.e) {
            float y = jebVar.J0.getY() + jebVar.j0.getY() + jebVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + jebVar.J0.getHeight()) || this.j0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.j0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            jebVar.J0.a(false, true);
            jebVar.m0(true);
        }
        if (this.j0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.j0 = false;
        }
        this.h0.onTouchEvent(motionEvent);
        this.g0.E(motionEvent);
        if (motionEvent.getAction() == 1 && !this.i0) {
            if (jebVar.r.getTranslationY() <= 0.0f) {
                wu4 wu4Var = jebVar.N0;
                if (wu4Var != null && wu4Var.getTranslationY() > 0.0f && !jebVar.M0) {
                    jebVar.d(!jebVar.R1 && jebVar.N0.getTranslationY() < ((float) jebVar.N0.getPadding()));
                }
            } else if (jebVar.L > 0.4f) {
                jebVar.p(true);
            } else {
                jebVar.c();
            }
            jebVar.M0 = false;
            jebVar.X = false;
            jebVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // jpa
    public int getBottomPadding() {
        int height = getHeight();
        jeb jebVar = this.o0;
        return (height - jebVar.r.getBottom()) + jebVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.o0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        jeb jebVar = this.o0;
        return (height - jebVar.c0) - jebVar.r.getBottom();
    }

    @Override // jpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        x24 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        jeb jebVar = this.o0;
        int i6 = jebVar.a0;
        int measuredHeight2 = jebVar.n0.getMeasuredHeight();
        if (jebVar.W) {
            i6 = 0;
        }
        int i7 = jebVar.T;
        int b = bwe.b((measuredWidth - i7) / 2, jebVar.Z, (measuredWidth - jebVar.b0) - i7);
        int i8 = jebVar.T + b;
        if (jebVar.W) {
            i5 = jebVar.U;
        } else {
            int i9 = jebVar.c0;
            int i10 = jebVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (jebVar.K) {
                float f = jebVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = jebVar.U;
                }
            }
            if (i11 - i6 >= gl.M(40.0f)) {
                i6 = i11;
            }
            i5 = jebVar.U;
        }
        jebVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        jebVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        tdb tdbVar = jebVar.D2;
        if (tdbVar != null) {
            tdbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        wu4 wu4Var = jebVar.N0;
        if (wu4Var != null) {
            wu4Var.layout((measuredWidth - wu4Var.getMeasuredWidth()) / 2, 0, (jebVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        zdb zdbVar = jebVar.d1;
        if (zdbVar != null && (emojiView = zdbVar.f.getEmojiView()) != null) {
            emojiView.layout(jebVar.Z, (measuredHeight - jebVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - jebVar.b0, measuredHeight - jebVar.c0);
        }
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            x24 x24Var = ndbVar.d2;
            if (x24Var != null) {
                x24Var.layout(jebVar.Z, (measuredHeight - jebVar.c0) - x24Var.getMeasuredHeight(), measuredWidth - jebVar.b0, measuredHeight - jebVar.c0);
            }
            q69 q69Var = jebVar.w1.J1;
            if (q69Var != null) {
                int i12 = jebVar.Z;
                q69Var.layout(i12, jebVar.a0, q69Var.getMeasuredWidth() + i12, jebVar.w1.J1.getMeasuredHeight() + jebVar.a0);
                st stVar = jebVar.w1.J1.getReactionsWindow() != null ? jebVar.w1.J1.getReactionsWindow().c : null;
                if (stVar != null) {
                    int i13 = jebVar.Z;
                    stVar.layout(i13, jebVar.a0, stVar.getMeasuredWidth() + i13, stVar.getMeasuredHeight() + jebVar.a0);
                }
            }
        }
        udb udbVar = jebVar.s1;
        if (udbVar != null) {
            udbVar.e.setPadding(0, jebVar.a0, 0, jebVar.c0);
            jebVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            jebVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        vdb vdbVar = jebVar.t1;
        if (vdbVar != null) {
            vdbVar.f.setPadding(0, jebVar.a0, 0, jebVar.c0);
            jebVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            jebVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof oq3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof m11) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        jeb jebVar = this.o0;
        int i3 = (size - jebVar.Z) - jebVar.b0;
        int i4 = jebVar.a0;
        int i5 = jebVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = gl.M(48.0f);
        jebVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            jebVar.T = i3;
            jebVar.U = ceil;
            jebVar.W = i6 > i7 - i4;
        } else {
            jebVar.W = false;
            jebVar.U = me4.f(size2, M, i5, i4);
            jebVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        jebVar.V = Utilities.j((size2 - jebVar.U) - (jebVar.W ? 0 : i4), gl.M(68.0f), gl.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(jebVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        jebVar.r.measure(View.MeasureSpec.makeMeasureSpec(jebVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(jebVar.U + jebVar.V, TLObject.FLAG_30));
        jebVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        tdb tdbVar = jebVar.D2;
        if (tdbVar != null) {
            tdbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        wu4 wu4Var = jebVar.N0;
        if (wu4Var != null) {
            wu4Var.measure(View.MeasureSpec.makeMeasureSpec(jebVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        zdb zdbVar = jebVar.d1;
        if (zdbVar != null) {
            x24 emojiView = zdbVar.f.getEmojiView();
            Q();
            gl.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            x24 x24Var = ndbVar.d2;
            if (x24Var != null) {
                x24Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(jebVar.w1.d2.getLayoutParams().height, TLObject.FLAG_30));
            }
            q69 q69Var = jebVar.w1.J1;
            if (q69Var != null) {
                measureChild(q69Var, i, i2);
                if (jebVar.w1.J1.getReactionsWindow() != null) {
                    measureChild(jebVar.w1.J1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof oq3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof m11) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(340.0f), size2 - (jebVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        udb udbVar = jebVar.s1;
        if (udbVar != null) {
            udbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            jebVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        vdb vdbVar = jebVar.t1;
        if (vdbVar != null) {
            vdbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            jebVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
