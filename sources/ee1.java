// default package

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me1 b;

    public /* synthetic */ ee1(me1 me1Var, byte b) {
        this.a = b;
        this.b = me1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        me1 me1Var = this.b;
        switch (b) {
            case 0:
                me1Var.t();
                break;
            default:
                boolean z = me1Var.p0;
                FrameLayout frameLayout = me1Var.N;
                je1 je1Var = me1Var.r;
                ge1 ge1Var = me1Var.f;
                if (me1Var.s0 != z) {
                    me1Var.s0 = z;
                    ValueAnimator valueAnimator = me1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        me1Var.t0 = null;
                    }
                    ege egeVar = me1Var.n0;
                    if (egeVar != null) {
                        egeVar.a(Boolean.valueOf(z));
                    }
                    me1Var.d(z);
                    if (z) {
                        ie1 ie1Var = me1Var.Q;
                        if (ie1Var != null) {
                            ie1Var.setVisibility(0);
                        }
                        je1Var.setVisibility(0);
                    } else {
                        ge1Var.getEditText().scrollBy(0, -ge1Var.getEditText().getScrollY());
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(me1Var.r0, z ? 1.0f : 0.0f);
                    me1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(me1Var, (byte) 27));
                    if (!z) {
                        ge1Var.getEditText().setAllowDrawCursor(false);
                    }
                    me1Var.t0.addListener(new a8((byte) 10, (Object) me1Var, z));
                    ValueAnimator valueAnimator2 = me1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(kb.w);
                        me1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new eg4((byte) 1));
                        me1Var.t0.setDuration(420L);
                    }
                    me1Var.t0.start();
                    n04 editText = ge1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = me1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        ge1Var.setSelection(z ? ge1Var.a.length() : 0);
                        ge1Var.getEditText().setForceCursorEnd(false);
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, z ? editText.getLayout().getLineTop(editText.getLineCount()) - ((editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom()) : 0);
                        me1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        me1Var.j0.setInterpolator(c93.h);
                        me1Var.j0.start();
                    }
                    ge1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        ge1Var.getEditText().j(false, true);
                        break;
                    } else if (pwa.o() >= 1 && !gl6.f()) {
                        Bitmap bitmap = me1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            me1Var.u0 = bitmap;
                        }
                        me1Var.B0 = true;
                        me1Var.i(bitmap);
                        me1Var.B0 = false;
                        Bitmap bitmap2 = me1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = me1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            me1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = me1Var.w0;
                            if (matrix == null) {
                                me1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            me1Var.v0.setLocalMatrix(me1Var.w0);
                            if (me1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                me1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            me1Var.x0.setShader(me1Var.v0);
                            break;
                        } else {
                            me1Var.u0 = null;
                            break;
                        }
                    }
                }
                break;
        }
    }
}
