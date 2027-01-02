// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc1 b;

    public /* synthetic */ dc1(kc1 kc1Var, byte b) {
        this.a = b;
        this.b = kc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kc1 kc1Var = this.b;
        switch (b) {
            case 0:
                kc1Var.t();
                break;
            default:
                boolean z = kc1Var.p0;
                FrameLayout frameLayout = kc1Var.N;
                hc1 hc1Var = kc1Var.r;
                fc1 fc1Var = kc1Var.f;
                if (kc1Var.s0 != z) {
                    kc1Var.s0 = z;
                    ValueAnimator valueAnimator = kc1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        kc1Var.t0 = null;
                    }
                    xjf xjfVar = kc1Var.n0;
                    if (xjfVar != null) {
                        xjfVar.a(Boolean.valueOf(z));
                    }
                    kc1Var.d(z);
                    if (z) {
                        gc1 gc1Var = kc1Var.Q;
                        if (gc1Var != null) {
                            gc1Var.setVisibility(0);
                        }
                        hc1Var.setVisibility(0);
                    } else {
                        fc1Var.getEditText().scrollBy(0, -fc1Var.getEditText().getScrollY());
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(kc1Var.r0, z ? 1.0f : 0.0f);
                    kc1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(kc1Var, (byte) 27));
                    if (!z) {
                        fc1Var.getEditText().setAllowDrawCursor(false);
                    }
                    kc1Var.t0.addListener(new a8((Object) kc1Var, z, (byte) 10));
                    ValueAnimator valueAnimator2 = kc1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        kc1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new x84((byte) 1));
                        kc1Var.t0.setDuration(420L);
                    }
                    kc1Var.t0.start();
                    ou3 editText = fc1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = kc1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        fc1Var.setSelection(z ? fc1Var.a.length() : 0);
                        fc1Var.getEditText().setForceCursorEnd(false);
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, z ? editText.getLayout().getLineTop(editText.getLineCount()) - ((editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom()) : 0);
                        kc1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        kc1Var.j0.setInterpolator(q33.h);
                        kc1Var.j0.start();
                    }
                    fc1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        fc1Var.getEditText().j(false, true);
                        break;
                    } else if (yda.o() >= 1 && !a3i.f()) {
                        Bitmap bitmap = kc1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            kc1Var.u0 = bitmap;
                        }
                        kc1Var.B0 = true;
                        kc1Var.i(bitmap);
                        kc1Var.B0 = false;
                        Bitmap bitmap2 = kc1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = kc1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            kc1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = kc1Var.w0;
                            if (matrix == null) {
                                kc1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            kc1Var.v0.setLocalMatrix(kc1Var.w0);
                            if (kc1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                kc1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            kc1Var.x0.setShader(kc1Var.v0);
                            break;
                        } else {
                            kc1Var.u0 = null;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
