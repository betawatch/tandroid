// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc1 b;

    public /* synthetic */ ic1(qc1 qc1Var, byte b) {
        this.a = b;
        this.b = qc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qc1 qc1Var = this.b;
        switch (b) {
            case 0:
                qc1Var.t();
                break;
            default:
                boolean z = qc1Var.m0;
                FrameLayout frameLayout = qc1Var.K;
                nc1 nc1Var = qc1Var.r;
                kc1 kc1Var = qc1Var.f;
                if (qc1Var.p0 != z) {
                    qc1Var.p0 = z;
                    ValueAnimator valueAnimator = qc1Var.q0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        qc1Var.q0 = null;
                    }
                    fkc fkcVar = qc1Var.k0;
                    if (fkcVar != null) {
                        fkcVar.a(Boolean.valueOf(z));
                    }
                    qc1Var.d(z);
                    if (z) {
                        mc1 mc1Var = qc1Var.N;
                        if (mc1Var != null) {
                            mc1Var.setVisibility(0);
                        }
                        nc1Var.setVisibility(0);
                    } else {
                        kc1Var.getEditText().scrollBy(0, -kc1Var.getEditText().getScrollY());
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(qc1Var.o0, z ? 1.0f : 0.0f);
                    qc1Var.q0 = ofFloat;
                    ofFloat.addUpdateListener(new g0(qc1Var, (byte) 26));
                    if (!z) {
                        kc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    qc1Var.q0.addListener(new z7((byte) 11, (Object) qc1Var, z));
                    ValueAnimator valueAnimator2 = qc1Var.q0;
                    if (z) {
                        valueAnimator2.setInterpolator(hb.w);
                        qc1Var.q0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new xa4((byte) 1));
                        qc1Var.q0.setDuration(420L);
                    }
                    qc1Var.q0.start();
                    bw3 editText = kc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = qc1Var.g0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        kc1Var.setSelection(z ? kc1Var.a.length() : 0);
                        kc1Var.getEditText().setForceCursorEnd(false);
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, z ? editText.getLayout().getLineTop(editText.getLineCount()) - ((editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom()) : 0);
                        qc1Var.g0 = ofInt;
                        ofInt.setDuration(360L);
                        qc1Var.g0.setInterpolator(j63.h);
                        qc1Var.g0.start();
                    }
                    kc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        kc1Var.getEditText().j(false, true);
                        break;
                    } else if (tla.o() >= 1 && !rc6.f()) {
                        Bitmap bitmap = qc1Var.r0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            qc1Var.r0 = bitmap;
                        }
                        qc1Var.y0 = true;
                        qc1Var.i(bitmap);
                        qc1Var.y0 = false;
                        Bitmap bitmap2 = qc1Var.r0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = qc1Var.r0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            qc1Var.s0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = qc1Var.t0;
                            if (matrix == null) {
                                qc1Var.t0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            qc1Var.s0.setLocalMatrix(qc1Var.t0);
                            if (qc1Var.u0 == null) {
                                Paint paint = new Paint(3);
                                qc1Var.u0 = paint;
                                paint.setColor(-1);
                            }
                            qc1Var.u0.setShader(qc1Var.s0);
                            break;
                        } else {
                            qc1Var.r0 = null;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
