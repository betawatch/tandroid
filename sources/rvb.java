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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class rvb extends i6b {
    public final oo4 a0;
    public final ScaleGestureDetector b0;
    public boolean c0;
    public boolean d0;
    public boolean e0;
    public float f0;
    public float g0;
    public float h0;
    public final /* synthetic */ svb i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rvb(svb svbVar, Activity activity) {
        super(activity, null);
        this.i0 = svbVar;
        this.e0 = false;
        this.a0 = new oo4(activity, new qvb(this));
        this.b0 = new ScaleGestureDetector(activity, new o78(this, (byte) 1));
    }

    public final void R(float f, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(-16777216);
        float width = bitmap.getWidth();
        svb svbVar = this.i0;
        float width2 = width / svbVar.n.getWidth();
        canvas.scale(width2, width2);
        TextureView textureView = svbVar.b1.getTextureView();
        if (textureView == null) {
            textureView = svbVar.b1.r;
        }
        if (textureView != null) {
            canvas.save();
            canvas.translate(svbVar.l0.getX() + svbVar.r.getX(), svbVar.l0.getY() + svbVar.r.getY());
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
        canvas.translate(svbVar.r.getX(), svbVar.r.getY());
        for (int i = 0; i < svbVar.r.getChildCount(); i++) {
            View childAt = svbVar.r.getChildAt(i);
            canvas.save();
            canvas.translate(childAt.getX(), childAt.getY());
            if (childAt.getVisibility() == 0) {
                if (childAt == svbVar.l0) {
                    for (int i2 = 0; i2 < svbVar.l0.getChildCount(); i2++) {
                        View childAt2 = svbVar.l0.getChildAt(i2);
                        if (childAt2 != svbVar.b1 && childAt2 != svbVar.F0 && childAt2.getVisibility() == 0) {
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
        xub xubVar;
        float f;
        float f2;
        nl9 nl9Var;
        Path path;
        Path path2;
        Path path3;
        svb svbVar = this.i0;
        RectF rectF = svbVar.L;
        RectF rectF2 = svbVar.h0;
        RectF rectF3 = svbVar.g0;
        Float f3 = svbVar.P;
        float floatValue = f3 != null ? f3.floatValue() : svbVar.O;
        if (!svbVar.N) {
            canvas.drawColor(or2.p(-16777216, (int) ((1.0f - floatValue) * svbVar.M * 255.0f)));
        }
        float V1 = cn.V1(svbVar.K, 0.0f, svbVar.M);
        if (svbVar.M != 1.0f) {
            boolean z3 = svbVar.N;
            if (z3) {
                boolean z4 = false;
                z = z4;
                if (z3) {
                    svbVar.i();
                    z = z4;
                }
            } else {
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                rectF2.offset(svbVar.r.getTranslationX(), svbVar.r.getTranslationY());
                cn.Z1(svbVar.M, rectF, rectF2, rectF3);
                canvas.save();
                path = svbVar.i0;
                path.rewind();
                path2 = svbVar.i0;
                path2.addRoundRect(rectF3, V1, V1, Path.Direction.CW);
                path3 = svbVar.i0;
                canvas.clipPath(path3);
                r11 = 0;
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (Utilities.i(svbVar.M * 3.0f, 1.0f, 0.0f) * 255.0f), 31);
                canvas.translate(rectF3.left, rectF3.top - (svbVar.r.getTranslationY() * svbVar.M));
                float max = Math.max(rectF3.width() / getWidth(), rectF3.height() / getHeight());
                canvas.scale(max, max);
                z2 = true;
                xubVar = svbVar.z1;
                if (xubVar != null) {
                    rvb rvbVar = xubVar.s1;
                    float[] fArr = xubVar.T1;
                    if (xubVar.J1) {
                        xubVar.J1 = r11;
                        if (xubVar.F1 != null && (nl9Var = xubVar.G1) != null) {
                            fArr[r11] = nl9Var.getMeasuredWidth() / 2.0f;
                            fArr[1] = xubVar.G1.getMeasuredHeight() / 2.0f;
                            xubVar.G1.getMatrix().mapPoints(fArr);
                            f = 1.0f;
                            float scaleX = fArr[1] - (xubVar.G1.getScaleX() * (xubVar.G1.getMeasuredHeight() / 2.0f));
                            f2 = 0.0f;
                            float scaleX2 = (xubVar.G1.getScaleX() * (xubVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1];
                            if (scaleX >= cn.M(120.0f) || scaleX2 <= rvbVar.getMeasuredHeight() - cn.M(200.0f)) {
                                float M = cn.M(120.0f);
                                bm9 bm9Var = xubVar.F1;
                                if (scaleX < M) {
                                    bm9Var.setTop(true);
                                    xubVar.F1.setTranslationY((xubVar.G1.getScaleX() * (xubVar.G1.getMeasuredHeight() / 2.0f)) + fArr[1]);
                                } else {
                                    bm9Var.setTop((boolean) r11);
                                    xubVar.F1.setTranslationY((scaleX - r7.getMeasuredHeight()) + cn.M(16.0f));
                                }
                            } else {
                                xubVar.F1.setTop((boolean) r11);
                                xubVar.F1.setTranslationY(cn.M(16.0f) + (cn.M(120.0f) - xubVar.F1.getMeasuredHeight()));
                            }
                            if (fArr[r11] < xubVar.getMeasuredWidth() / 2.0f) {
                                xubVar.F1.setMirrorX(true);
                                float measuredWidth = ((xubVar.F1.getMeasuredWidth() / 2.0f) + xubVar.F1.getX()) - (fArr[r11] - (xubVar.G1.getMeasuredHeight() / 2.0f));
                                if (measuredWidth > 0.0f) {
                                    xubVar.F1.setBubbleOffset(((r5.getMeasuredWidth() / 2.0f) - measuredWidth) / 2.0f);
                                }
                            } else {
                                float measuredWidth2 = ((xubVar.F1.getMeasuredWidth() / 2.0f) + xubVar.F1.getX()) - ((xubVar.G1.getMeasuredHeight() / 2.0f) + fArr[r11]);
                                if (measuredWidth2 < 0.0f) {
                                    xubVar.F1.setBubbleOffset((-((r5.getMeasuredWidth() / 2.0f) + measuredWidth2)) / 2.0f);
                                }
                                xubVar.F1.setMirrorX(r11);
                            }
                            xubVar.F1.setTranslationX((rvbVar.getMeasuredWidth() - xubVar.F1.getMeasuredWidth()) / 2.0f);
                            super.dispatchDraw(canvas);
                            if (z2) {
                                canvas.restore();
                                canvas.restore();
                                if (svbVar.J != null) {
                                    float i = Utilities.i(f - (svbVar.M * 1.5f), f, f2);
                                    rectF3.centerX();
                                    rectF3.centerY();
                                    rectF3.width();
                                    rectF3.height();
                                    ovb ovbVar = svbVar.J;
                                    ImageReceiver imageReceiver = ovbVar.e;
                                    if (imageReceiver != null) {
                                        imageReceiver.j0(rectF3);
                                        ImageReceiver imageReceiver2 = svbVar.J.e;
                                        int i2 = imageReceiver2.a1[r11];
                                        imageReceiver2.p0((int) V1);
                                        svbVar.J.e.setAlpha(i);
                                        svbVar.J.e.g(canvas);
                                        svbVar.J.e.p0(i2);
                                    } else {
                                        lxa lxaVar = ovbVar.d;
                                        if (lxaVar != null) {
                                            lxaVar.setBounds((int) rectF3.left, (int) rectF3.top, (int) rectF3.right, (int) rectF3.bottom);
                                            lxa lxaVar2 = svbVar.J.d;
                                            lxaVar2.g = (int) xyb.C(i, 255.0f, i, i);
                                            lxaVar2.draw(canvas);
                                        }
                                    }
                                    svbVar.J.getClass();
                                    canvas.save();
                                    canvas.translate(rectF.left, rectF.top);
                                    svbVar.J.a(canvas, i);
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
        xubVar = svbVar.z1;
        if (xubVar != null) {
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
        svb svbVar = this.i0;
        vp2 vp2Var = svbVar.M0;
        if (vp2Var != null && vp2Var.e) {
            float y = svbVar.M0.getY() + svbVar.m0.getY() + svbVar.r.getY();
            if ((motionEvent.getY() >= y && motionEvent.getY() <= y + svbVar.M0.getHeight()) || this.d0) {
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    z = true;
                }
                this.d0 = z;
                return super.dispatchTouchEvent(motionEvent);
            }
            svbVar.M0.a(false, true);
            svbVar.m0(true);
        }
        if (this.d0 && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            this.d0 = false;
        }
        this.b0.onTouchEvent(motionEvent);
        this.a0.u(motionEvent);
        if (motionEvent.getAction() == 1 && !this.c0) {
            if (svbVar.r.getTranslationY() <= 0.0f) {
                p35 p35Var = svbVar.Q0;
                if (p35Var != null && p35Var.getTranslationY() > 0.0f && !svbVar.P0) {
                    svbVar.d(!svbVar.U1 && svbVar.Q0.getTranslationY() < ((float) svbVar.Q0.getPadding()));
                }
            } else if (svbVar.O > 0.4f) {
                svbVar.p(true);
            } else {
                svbVar.c();
            }
            svbVar.P0 = false;
            svbVar.a0 = false;
            svbVar.b0 = false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // i6b
    public int getBottomPadding() {
        int height = getHeight();
        svb svbVar = this.i0;
        return (height - svbVar.r.getBottom()) + svbVar.Y;
    }

    public int getBottomPadding2() {
        return getHeight() - this.i0.r.getBottom();
    }

    public int getPaddingUnderContainer() {
        int height = getHeight();
        svb svbVar = this.i0;
        return (height - svbVar.f0) - svbVar.r.getBottom();
    }

    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        p94 emojiView;
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        svb svbVar = this.i0;
        int i6 = svbVar.d0;
        int measuredHeight2 = svbVar.q0.getMeasuredHeight();
        if (svbVar.Z) {
            i6 = 0;
        }
        int i7 = svbVar.W;
        int b = qhf.b((measuredWidth - i7) / 2, svbVar.c0, (measuredWidth - svbVar.e0) - i7);
        int i8 = svbVar.W + b;
        if (svbVar.Z) {
            i5 = svbVar.X;
        } else {
            int i9 = svbVar.f0;
            int i10 = svbVar.X;
            int i11 = (((((measuredHeight - i6) - i9) - i10) - measuredHeight2) / 2) + i6;
            if (svbVar.N) {
                float f = svbVar.L.top;
                if (i10 + f + measuredHeight2 < measuredHeight - i9) {
                    i6 = (int) f;
                    i5 = svbVar.X;
                }
            }
            if (i11 - i6 >= cn.M(40.0f)) {
                i6 = i11;
            }
            i5 = svbVar.X;
        }
        svbVar.r.layout(b, i6, i8, i5 + i6 + measuredHeight2);
        svbVar.s.b.layout(0, 0, measuredWidth, measuredHeight);
        dvb dvbVar = svbVar.H2;
        if (dvbVar != null) {
            dvbVar.layout(0, 0, measuredWidth, measuredHeight);
        }
        p35 p35Var = svbVar.Q0;
        if (p35Var != null) {
            p35Var.layout((measuredWidth - p35Var.getMeasuredWidth()) / 2, 0, (svbVar.Q0.getMeasuredWidth() + measuredWidth) / 2, measuredHeight);
        }
        jvb jvbVar = svbVar.g1;
        if (jvbVar != null && (emojiView = jvbVar.f.getEmojiView()) != null) {
            emojiView.layout(svbVar.c0, (measuredHeight - svbVar.f0) - emojiView.getMeasuredHeight(), measuredWidth - svbVar.e0, measuredHeight - svbVar.f0);
        }
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            p94 p94Var = xubVar.Z1;
            if (p94Var != null) {
                p94Var.layout(svbVar.c0, (measuredHeight - svbVar.f0) - p94Var.getMeasuredHeight(), measuredWidth - svbVar.e0, measuredHeight - svbVar.f0);
            }
            bm9 bm9Var = svbVar.z1.F1;
            if (bm9Var != null) {
                int i12 = svbVar.c0;
                bm9Var.layout(i12, svbVar.d0, bm9Var.getMeasuredWidth() + i12, svbVar.z1.F1.getMeasuredHeight() + svbVar.d0);
                wga wgaVar = svbVar.z1.F1.getReactionsWindow() != null ? svbVar.z1.F1.getReactionsWindow().c : null;
                if (wgaVar != null) {
                    int i13 = svbVar.c0;
                    wgaVar.layout(i13, svbVar.d0, wgaVar.getMeasuredWidth() + i13, wgaVar.getMeasuredHeight() + svbVar.d0);
                }
            }
        }
        evb evbVar = svbVar.v1;
        if (evbVar != null) {
            evbVar.e.setPadding(0, svbVar.d0, 0, svbVar.f0);
            svbVar.v1.layout(0, 0, measuredWidth, measuredHeight);
            svbVar.v1.d.layout(0, 0, measuredWidth, measuredHeight);
        }
        fvb fvbVar = svbVar.w1;
        if (fvbVar != null) {
            fvbVar.f.setPadding(0, svbVar.d0, 0, svbVar.f0);
            svbVar.w1.layout(0, 0, measuredWidth, measuredHeight);
            svbVar.w1.e.layout(0, 0, measuredWidth, measuredHeight);
        }
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            View childAt = getChildAt(i14);
            if (childAt instanceof bx3) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            } else if (childAt instanceof m41) {
                childAt.layout(0, i6, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + i6);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        svb svbVar = this.i0;
        int i3 = (size - svbVar.c0) - svbVar.e0;
        int i4 = svbVar.d0;
        int i5 = svbVar.f0;
        int ceil = (int) Math.ceil((i3 / 9.0f) * 16.0f);
        int M = cn.M(48.0f);
        svbVar.Y = M;
        int i6 = ceil + M;
        int i7 = size2 - i5;
        if (i6 <= i7) {
            svbVar.W = i3;
            svbVar.X = ceil;
            svbVar.Z = i6 > i7 - i4;
        } else {
            svbVar.Z = false;
            svbVar.X = ((size2 - M) - i5) - i4;
            svbVar.W = (int) Math.ceil((r9 * 9.0f) / 16.0f);
        }
        svbVar.Y = Utilities.j((size2 - svbVar.X) - (svbVar.Z ? 0 : i4), cn.M(68.0f), cn.M(48.0f));
        int systemUiVisibility = getSystemUiVisibility();
        setSystemUiVisibility(svbVar.Z ? systemUiVisibility | 4 : systemUiVisibility & (-5));
        svbVar.r.measure(View.MeasureSpec.makeMeasureSpec(svbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(svbVar.X + svbVar.Y, TLObject.FLAG_30));
        svbVar.s.b.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        dvb dvbVar = svbVar.H2;
        if (dvbVar != null) {
            dvbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        p35 p35Var = svbVar.Q0;
        if (p35Var != null) {
            p35Var.measure(View.MeasureSpec.makeMeasureSpec(svbVar.W, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        jvb jvbVar = svbVar.g1;
        if (jvbVar != null) {
            p94 emojiView = jvbVar.f.getEmojiView();
            J();
            cn.M(20.0f);
            if (emojiView != null) {
                emojiView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(emojiView.getLayoutParams().height, TLObject.FLAG_30));
            }
        }
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            p94 p94Var = xubVar.Z1;
            if (p94Var != null) {
                p94Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(svbVar.z1.Z1.getLayoutParams().height, TLObject.FLAG_30));
            }
            bm9 bm9Var = svbVar.z1.F1;
            if (bm9Var != null) {
                measureChild(bm9Var, i, i2);
                if (svbVar.z1.F1.getReactionsWindow() != null) {
                    measureChild(svbVar.z1.F1.getReactionsWindow().c, i, i2);
                }
            }
        }
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if (childAt instanceof bx3) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            } else if (childAt instanceof m41) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(340.0f), size2 - (svbVar.Z ? 0 : i4)), TLObject.FLAG_30));
            }
        }
        evb evbVar = svbVar.v1;
        if (evbVar != null) {
            evbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            svbVar.v1.d.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        fvb fvbVar = svbVar.w1;
        if (fvbVar != null) {
            fvbVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
            svbVar.w1.e.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
        }
        setMeasuredDimension(size, size2);
    }
}
