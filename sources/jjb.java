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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class jjb extends kua {
    public final kt4 T;
    public final ScaleGestureDetector U;
    public boolean V;
    public boolean W;
    public boolean a0;
    public float b0;
    public float c0;
    public float d0;
    public final /* synthetic */ kjb e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jjb(kjb kjbVar, Activity activity) {
        super(activity, null);
        this.e0 = kjbVar;
        this.a0 = false;
        this.T = new kt4(activity, new hjb(this));
        this.U = new ScaleGestureDetector(activity, new ijb(this));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        kjb kjbVar = this.e0;
        float width2 = width / kjbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = kjbVar.Y0.getTextureView();
        if (textureView == null) {
            textureView = kjbVar.Y0.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(kjbVar.i0.getX() + kjbVar.r.getX(), kjbVar.i0.getY() + kjbVar.r.getY());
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
        canvas.translate(kjbVar.r.getX(), kjbVar.r.getY());
        for (int i = 0; i < kjbVar.r.getChildCount(); i++) {
            View childAt = kjbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == kjbVar.i0) {
                    for (int i2 = 0; i2 < kjbVar.i0.getChildCount(); i2++) {
                        View childAt2 = kjbVar.i0.getChildAt(i2);
                        if (childAt2 != kjbVar.Y0 && childAt2 != kjbVar.C0 && childAt2.getVisibility() == 0) {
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
        oib oibVar;
        float f;
        float f2;
        ta9 ta9Var;
        Path path;
        Path path2;
        Path path3;
        kjb kjbVar = this.e0;
        RectF rectF = kjbVar.I;
        RectF rectF2 = kjbVar.e0;
        RectF rectF3 = kjbVar.d0;
        Float f3 = kjbVar.M;
        float floatValue = f3 != null ? f3.floatValue() : kjbVar.L;
        if (!kjbVar.K) {
            canvas.drawColor(qo2.o(-16777216, (int) ((1.0f - floatValue) * kjbVar.J * 255.0f)));
        }
        float T1 = ul.T1(kjbVar.H, 0.0f, kjbVar.J);
        if (kjbVar.J != 1.0f) {
            boolean z3 = kjbVar.K;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    kjbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(kjbVar.r.getTranslationX(), kjbVar.r.getTranslationY());
                ul.X1(kjbVar.J, rectF, rectF2, rectF3);
                canvas.save();
                path = kjbVar.f0;
                path.rewind();
                path2 = kjbVar.f0;
                path2.addRoundRect(rectF3, T1, T1, Path.Direction.CW);
                path3 = kjbVar.f0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(kjbVar.J * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (kjbVar.r.getTranslationY() * kjbVar.J));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                oibVar = kjbVar.w1;
                if (oibVar != null) {
                    jjb jjbVar = oibVar.m1;
                    float[] fArr = oibVar.N1;
                    if (oibVar.D1) {
                        oibVar.D1 = r11;
                        if (oibVar.z1 != null && (ta9Var = oibVar.A1) != null) {
                            fArr[r11] = ta9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = oibVar.A1.getMeasuredHeight() / 2.0f;
                            oibVar.A1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (oibVar.A1.getScaleX() * (oibVar.A1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (oibVar.A1.getScaleX() * (oibVar.A1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= ul.M(120.0f) || scaleX2 <= jjbVar.getMeasuredHeight() - ul.M(200.0f)) {
                                float M = ul.M(120.0f);
                                ib9 ib9Var = oibVar.z1;
                                if (scaleX < M) {
                                    ib9Var.setTop(true);
                                    oibVar.z1.setTranslationY((oibVar.A1.getScaleX() * (oibVar.A1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    ib9Var.setTop((boolean) r11);
                                    oibVar.z1.setTranslationY((scaleX - r7.getMeasuredHeight()) + ul.M(16.0f));
                                }
                            } else {
                                oibVar.z1.setTop((boolean) r11);
                                oibVar.z1.setTranslationY(ul.M(16.0f) + (ul.M(120.0f) - oibVar.z1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < oibVar.getMeasuredWidth() / 2.0f) {
                                oibVar.z1.setMirrorX(true);
                                float measuredWidth = ((oibVar.z1.getMeasuredWidth() / 2.0f) + oibVar.z1.getX()) - (fArr[r11] - (oibVar.A1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    oibVar.z1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((oibVar.z1.getMeasuredWidth() / 2.0f) + oibVar.z1.getX()) - ((oibVar.A1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    oibVar.z1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                oibVar.z1.setMirrorX(r11);
                            }
                            oibVar.z1.setTranslationX((jjbVar.getMeasuredWidth() - oibVar.z1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (kjbVar.G != null) {
                                    float i = Utilities.i(f - (kjbVar.J * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    fjb fjbVar = kjbVar.G;
                                    ImageReceiver imageReceiver = fjbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.k0(rectF3);
                                        ImageReceiver imageReceiver2 = kjbVar.G.e;
                                        int i2 = imageReceiver2.X0[r11];
                                        imageReceiver2.q0((int) T1);
                                        kjbVar.G.e.setAlpha(i);
                                        kjbVar.G.e.h(canvas, null);
                                        kjbVar.G.e.q0(i2);
                                    } else {
                                        sla slaVar = fjbVar.d;
                                        if (slaVar != null) {
                                            slaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            sla slaVar2 = kjbVar.G.d;
                                            slaVar2.g = (int) pvb.C(i, 255.0f, i, i);
                                            slaVar2.draw(canvas);
                                        }
                                    }
                                    kjbVar.G.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    kjbVar.G.a(canvas, i);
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
        oibVar = kjbVar.w1;
        if (oibVar != null) {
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
        kjb kjbVar = this.e0;
        zm2 zm2Var = kjbVar.J0;
        if (zm2Var != null && zm2Var.e) {
            float y = kjbVar.J0.getY() + kjbVar.j0.getY() + kjbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + kjbVar.J0.getHeight()) || this.W) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.W = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            kjbVar.J0.a(false, true);
            kjbVar.m0(true);
        }
        if (this.W && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.W = false;
        }
        this.U.onTouchEvent(motionEvent);
        this.T.G(motionEvent);
        if (motionEvent.getAction() == 1 && !this.V) {
            if (kjbVar.r.getTranslationY() <= 0.0f) {
                px4 px4Var = kjbVar.N0;
                if (px4Var != null && px4Var.getTranslationY() > 0.0f && !kjbVar.M0) {
                    kjbVar.d(!kjbVar.R1 && kjbVar.N0.getTranslationY() < ((float) kjbVar.N0.getPadding()));
                }
            } else if (kjbVar.L > 0.4f) {
                kjbVar.p(true);
            } else {
                kjbVar.c();
            }
            kjbVar.M0 = false;
            kjbVar.X = false;
            kjbVar.Y = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // kua
    public int getBottomPadding() {
        int height = getHeight();
        kjb kjbVar = this.e0;
        return (height - kjbVar.r.getBottom()) + kjbVar.V;
    }

    public int getBottomPadding2() {
        return getHeight() - this.e0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        kjb kjbVar = this.e0;
        return (height - kjbVar.c0) - kjbVar.r.getBottom();
    }

    @Override // kua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        w44 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        kjb kjbVar = this.e0;
        int i6 = kjbVar.a0;
        int measuredHeight2 = kjbVar.n0.getMeasuredHeight();
        if (kjbVar.W) {
            i6 = 0;
        }
        int i7 = kjbVar.T;
        int b = t1f.b((measuredWidth - i7) / 2, kjbVar.Z, (measuredWidth - kjbVar.b0) - i7);
        int i8 = kjbVar.T + b;
        if (kjbVar.W) {
            i5 = kjbVar.U;
        } else {
            int i9 = kjbVar.c0;
            int i10 = kjbVar.U;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (kjbVar.K) {
                float f = kjbVar.I.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = kjbVar.U;
                }
            }
            if (i11 - i6 >= ul.M(40.0f)) {
                i6 = i11;
            }
            i5 = kjbVar.U;
        }
        kjbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        kjbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        uib uibVar = kjbVar.E2;
        if (uibVar != null) {
            uibVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        px4 px4Var = kjbVar.N0;
        if (px4Var != null) {
            px4Var.layout((measuredWidth - px4Var.getMeasuredWidth()) / 2, 0, (kjbVar.N0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null && (emojiView = ajbVar.f.getEmojiView()) != null) {
            emojiView.layout(kjbVar.Z, (measuredHeight - kjbVar.c0) - emojiView.getMeasuredHeight(), measuredWidth - kjbVar.b0, measuredHeight - kjbVar.c0);
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            w44 w44Var = oibVar.T1;
            if (w44Var != null) {
                w44Var.layout(kjbVar.Z, (measuredHeight - kjbVar.c0) - w44Var.getMeasuredHeight(), measuredWidth - kjbVar.b0, measuredHeight - kjbVar.c0);
            }
            ib9 ib9Var = kjbVar.w1.z1;
            if (ib9Var != null) {
                int i12 = kjbVar.Z;
                ib9Var.layout(i12, kjbVar.a0, ib9Var.getMeasuredWidth() + i12, kjbVar.w1.z1.getMeasuredHeight() + kjbVar.a0);
                ku kuVar = kjbVar.w1.z1.getReactionsWindow() != null ? kjbVar.w1.z1.getReactionsWindow().c : null;
                if (kuVar != null) {
                    int i13 = kjbVar.Z;
                    kuVar.layout(i13, kjbVar.a0, kuVar.getMeasuredWidth() + i13, kuVar.getMeasuredHeight() + kjbVar.a0);
                }
            }
        }
        vib vibVar = kjbVar.s1;
        if (vibVar != null) {
            vibVar.e.setPadding(0, kjbVar.a0, 0, kjbVar.c0);
            kjbVar.s1.layout(0, 0, measuredWidth, measuredHeight);
            kjbVar.s1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        wib wibVar = kjbVar.t1;
        if (wibVar != null) {
            wibVar.f.setPadding(0, kjbVar.a0, 0, kjbVar.c0);
            kjbVar.t1.layout(0, 0, measuredWidth, measuredHeight);
            kjbVar.t1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof ls3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof p21) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        kjb kjbVar = this.e0;
        int i3 = (size - kjbVar.Z) - kjbVar.b0;
        int i4 = kjbVar.a0;
        int i5 = kjbVar.c0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = ul.M(48.0f);
        kjbVar.V = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            kjbVar.T = i3;
            kjbVar.U = ceil;
            kjbVar.W = i6 > i7 - i4;
        } else {
            kjbVar.W = false;
            kjbVar.U = xg4.f(size2, M, i5, i4);
            kjbVar.T = (int) Math.ceil((r8 * 9.0f) / 16.0f);
        }
        kjbVar.V = Utilities.j((size2 - kjbVar.U) - (kjbVar.W ? 0 : i4), ul.M(68.0f), ul.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(kjbVar.W ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        kjbVar.r.measure(View.MeasureSpec.makeMeasureSpec(kjbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(kjbVar.U + kjbVar.V, TLObject.FLAG_30));
        kjbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        uib uibVar = kjbVar.E2;
        if (uibVar != null) {
            uibVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        px4 px4Var = kjbVar.N0;
        if (px4Var != null) {
            px4Var.measure(View.MeasureSpec.makeMeasureSpec(kjbVar.T, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        ajb ajbVar = kjbVar.d1;
        if (ajbVar != null) {
            w44 emojiView = ajbVar.f.getEmojiView();
            J();
            ul.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        oib oibVar = kjbVar.w1;
        if (oibVar != null) {
            w44 w44Var = oibVar.T1;
            if (w44Var != null) {
                w44Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(kjbVar.w1.T1.getLayoutParams().height, TLObject.FLAG_30));
            }
            ib9 ib9Var = kjbVar.w1.z1;
            if (ib9Var != null) {
                measureChild(ib9Var, i, i2);
                if (kjbVar.w1.z1.getReactionsWindow() != null) {
                    measureChild(kjbVar.w1.z1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof ls3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof p21) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ul.M(340.0f), size2 - (kjbVar.W ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        vib vibVar = kjbVar.s1;
        if (vibVar != null) {
            vibVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            kjbVar.s1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        wib wibVar = kjbVar.t1;
        if (wibVar != null) {
            wibVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            kjbVar.t1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
