// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc1 b;

    public /* synthetic */ jc1(qc1 qc1Var, byte b) {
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
                boolean z = qc1Var.p0;
                FrameLayout frameLayout = qc1Var.N;
                nc1 nc1Var = qc1Var.r;
                lc1 lc1Var = qc1Var.f;
                if (qc1Var.s0 != z) {
                    qc1Var.s0 = z;
                    ValueAnimator valueAnimator = qc1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        qc1Var.t0 = null;
                    }
                    yjf yjfVar = qc1Var.n0;
                    if (yjfVar != null) {
                        yjfVar.a(Boolean.valueOf(z));
                    }
                    qc1Var.d(z);
                    if (z) {
                        mc1 mc1Var = qc1Var.Q;
                        if (mc1Var != null) {
                            mc1Var.setVisibility(0);
                        }
                        nc1Var.setVisibility(0);
                    } else {
                        lc1Var.getEditText().scrollBy(0, -lc1Var.getEditText().getScrollY());
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(qc1Var.r0, z ? 1.0f : 0.0f);
                    qc1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(qc1Var, (byte) 27));
                    if (!z) {
                        lc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    qc1Var.t0.addListener(new a8((Object) qc1Var, z, (byte) 10));
                    ValueAnimator valueAnimator2 = qc1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        qc1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new pa4((byte) 1));
                        qc1Var.t0.setDuration(420L);
                    }
                    qc1Var.t0.start();
                    xv3 editText = lc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = qc1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        lc1Var.setSelection(z ? lc1Var.a.length() : 0);
                        lc1Var.getEditText().setForceCursorEnd(false);
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, z ? editText.getLayout().getLineTop(editText.getLineCount()) - ((editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom()) : 0);
                        qc1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        qc1Var.j0.setInterpolator(t43.h);
                        qc1Var.j0.start();
                    }
                    lc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        lc1Var.getEditText().j(false, true);
                        break;
                    } else if (oia.o() >= 1 && !a3i.f()) {
                        Bitmap bitmap = qc1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            qc1Var.u0 = bitmap;
                        }
                        qc1Var.B0 = true;
                        qc1Var.i(bitmap);
                        qc1Var.B0 = false;
                        Bitmap bitmap2 = qc1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = qc1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            qc1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = qc1Var.w0;
                            if (matrix == null) {
                                qc1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            qc1Var.v0.setLocalMatrix(qc1Var.w0);
                            if (qc1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                qc1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            qc1Var.x0.setShader(qc1Var.v0);
                            break;
                        } else {
                            qc1Var.u0 = null;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
