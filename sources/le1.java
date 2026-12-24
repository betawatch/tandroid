// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class le1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te1 b;

    public /* synthetic */ le1(te1 te1Var, byte b) {
        this.a = b;
        this.b = te1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        te1 te1Var = this.b;
        switch (b) {
            case 0:
                te1Var.t();
                break;
            default:
                boolean z = te1Var.p0;
                FrameLayout frameLayout = te1Var.N;
                qe1 qe1Var = te1Var.r;
                ne1 ne1Var = te1Var.f;
                if (te1Var.s0 != z) {
                    te1Var.s0 = z;
                    ValueAnimator valueAnimator = te1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        te1Var.t0 = null;
                    }
                    kyc kycVar = te1Var.n0;
                    if (kycVar != null) {
                        kycVar.a(Boolean.valueOf(z));
                    }
                    te1Var.d(z);
                    if (z) {
                        pe1 pe1Var = te1Var.Q;
                        if (pe1Var != null) {
                            pe1Var.setVisibility(0);
                        }
                        qe1Var.setVisibility(0);
                    } else {
                        ne1Var.getEditText().scrollBy(0, -ne1Var.getEditText().getScrollY());
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(te1Var.r0, z ? 1.0f : 0.0f);
                    te1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(te1Var, (byte) 27));
                    if (!z) {
                        ne1Var.getEditText().setAllowDrawCursor(false);
                    }
                    te1Var.t0.addListener(new a8((byte) 10, (Object) te1Var, z));
                    ValueAnimator valueAnimator2 = te1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        te1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new mg4((byte) 1));
                        te1Var.t0.setDuration(420L);
                    }
                    te1Var.t0.start();
                    t04 editText = ne1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = te1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        ne1Var.setSelection(z ? ne1Var.a.length() : 0);
                        ne1Var.getEditText().setForceCursorEnd(false);
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, z ? editText.getLayout().getLineTop(editText.getLineCount()) - ((editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom()) : 0);
                        te1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        te1Var.j0.setInterpolator(m93.h);
                        te1Var.j0.start();
                    }
                    ne1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        ne1Var.getEditText().j(false, true);
                        break;
                    } else if (yxa.o() >= 1 && !ol6.f()) {
                        Bitmap bitmap = te1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            te1Var.u0 = bitmap;
                        }
                        te1Var.B0 = true;
                        te1Var.i(bitmap);
                        te1Var.B0 = false;
                        Bitmap bitmap2 = te1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = te1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            te1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = te1Var.w0;
                            if (matrix == null) {
                                te1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            te1Var.v0.setLocalMatrix(te1Var.w0);
                            if (te1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                te1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            te1Var.x0.setShader(te1Var.v0);
                            break;
                        } else {
                            te1Var.u0 = null;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
