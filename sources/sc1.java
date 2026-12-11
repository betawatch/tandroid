// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad1 b;

    public /* synthetic */ sc1(ad1 ad1Var, byte b) {
        this.a = b;
        this.b = ad1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ad1 ad1Var = this.b;
        switch (b) {
            case 0:
                ad1Var.t();
                break;
            default:
                boolean z = ad1Var.m0;
                FrameLayout frameLayout = ad1Var.K;
                xc1 xc1Var = ad1Var.r;
                uc1 uc1Var = ad1Var.f;
                if (ad1Var.p0 != z) {
                    ad1Var.p0 = z;
                    ValueAnimator valueAnimator = ad1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ad1Var.q0 = null;
                    }
                    xkc xkcVar = ad1Var.k0;
                    if (xkcVar != null) {
                        xkcVar.a(Boolean.valueOf(z));
                    }
                    ad1Var.d(z);
                    if (z) {
                        wc1 wc1Var = ad1Var.N;
                        if (wc1Var != null) {
                            wc1Var.setVisibility(0);
                        }
                        xc1Var.setVisibility(0);
                    } else {
                        uc1Var.getEditText().scrollBy(0, -uc1Var.getEditText().getScrollY());
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ad1Var.o0, z ? 1.0f : 0.0f);
                    ad1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(ad1Var, (byte) 26));
                    if (!z) {
                        uc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    ad1Var.q0.addListener(new a8((byte) 11, (Object) ad1Var, z));
                    ValueAnimator valueAnimator2 = ad1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(jb.w);
                        ad1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new eb4((byte) 1));
                        ad1Var.q0.setDuration(420L);
                    }
                    ad1Var.q0.start();
                    hw3 editText = uc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = ad1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        uc1Var.setSelection(z ? uc1Var.a.length() : 0);
                        uc1Var.getEditText().setForceCursorEnd(false);
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, z ? editText.getLayout().getLineTop(editText.getLineCount()) - ((editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom()) : 0);
                        ad1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        ad1Var.g0.setInterpolator(r63.h);
                        ad1Var.g0.start();
                    }
                    uc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        uc1Var.getEditText().j(false, true);
                        break;
                    } else if (uma.o() >= 1 && !ae6.f()) {
                        Bitmap bitmap = ad1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            ad1Var.r0 = bitmap;
                        }
                        ad1Var.y0 = true;
                        ad1Var.i(bitmap);
                        ad1Var.y0 = false;
                        Bitmap bitmap2 = ad1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = ad1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            ad1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = ad1Var.t0;
                            if (matrix == null) {
                                ad1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            ad1Var.s0.setLocalMatrix(ad1Var.t0);
                            if (ad1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                ad1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            ad1Var.u0.setShader(ad1Var.s0);
                            break;
                        } else {
                            ad1Var.r0 = null;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
