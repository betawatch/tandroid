// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class uj7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uj7(fk7 fk7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = fk7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        fk7 fk7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                vj7 vj7Var = fk7Var.d0;
                vj7Var.e(canvas);
                ArrayList arrayList = vj7Var.J;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    x24 x24Var = (x24) y50.g(1, arrayList);
                    ImageReceiver imageReceiver = x24Var.r;
                    xz5 xz5Var = imageReceiver.j0;
                    if (xz5Var == null) {
                        xz5Var = imageReceiver.S;
                    }
                    if (xz5Var == null) {
                        xz5Var = imageReceiver.a0;
                    }
                    if (xz5Var != null) {
                        String str = x24Var.s;
                        if (str == null) {
                            TLRPC.Document document = xz5Var.i;
                            if (document != null) {
                                str = ok4.t("tgs", document);
                                x24Var.s = str;
                            } else {
                                str = ok4.t("tgs", xz5Var.f);
                                x24Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = wz5.z().s(x24Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    fk7Var.a0.h(f >= 0.0f && f < 1.0f);
                }
                if (!vj7Var.J.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (fk7Var.H <= 0.0f || fk7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    fk7Var.n.reset();
                    float width = getWidth() / fk7Var.e.getWidth();
                    fk7Var.n.postScale(width, width);
                    fk7Var.f.setLocalMatrix(fk7Var.n);
                    fk7Var.h.setAlpha((int) (fk7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fk7Var.h);
                }
                super.dispatchDraw(canvas2);
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        switch (this.a) {
            case 1:
                if (keyEvent == null || keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 1) {
                    return super.dispatchKeyEventPreIme(keyEvent);
                }
                this.b.onBackPressed();
                return true;
            default:
                return super.dispatchKeyEventPreIme(keyEvent);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onLayout(z, i, i2, i3, i4);
                fk7 fk7Var = this.b;
                if (!fk7Var.j0 || fk7Var.k0) {
                    ArrayList arrayList = fk7Var.Q;
                    bk7 bk7Var = fk7Var.N;
                    if (fk7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        fk7Var.b(iArr);
                        fk7Var.a0.setScaleX(fk7Var.Z.getScaleX());
                        fk7Var.a0.setScaleY(fk7Var.Z.getScaleY());
                        int[] iArr2 = fk7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (bk7Var.getMeasuredHeight() - fk7Var.a0.getHeight()) + (fk7Var.h0 != null ? cn.M(320.0f) : 0);
                        int M = cn.M(8.0f) + fk7Var.d.b;
                        int M2 = cn.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = fk7Var.c0;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (fk7Var.J.getMeasuredHeight() - cn.M(8.0f)) - fk7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (fk7Var.Z.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - fk7Var.Z.getHeight();
                        }
                        fk7Var.a0.setX(cn.M(6.0f) + (iArr[0] - (r11.getWidth() - fk7Var.a0.l())));
                        fk7Var.a0.setY(iArr[1]);
                        if (fk7Var.s0) {
                            iArr[0] = iArr[0] - (fk7Var.b0 - fk7Var.Z.l());
                        }
                        bk7Var.setX((cn.M(7.0f) + iArr[0]) - bk7Var.getMeasuredWidth());
                        if (fk7Var.j0) {
                            j19.u(bk7Var.animate().translationY(((fk7Var.a0.getHeight() + iArr[1]) - bk7Var.getMeasuredHeight()) - bk7Var.getTop()), gf2.V, 250L);
                        } else {
                            bk7Var.setY((fk7Var.a0.getHeight() + iArr[1]) - bk7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = fk7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((cn.M(7.0f) + iArr[0]) - fk7Var.c0.getMeasuredWidth());
                            fk7Var.c0.setY(iArr[1] + (arrayList.isEmpty() ? -cn.M(6.0f) : fk7Var.a0.getHeight()));
                        }
                        FrameLayout frameLayout = fk7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(y50.d(6.0f, (fk7Var.a0.l() + iArr[0]) - fk7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = fk7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = fk7Var.g0;
                                float max = Math.max(fk7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                fk7Var.f0 = max;
                                frameLayout2.setY(max);
                                xj7 xj7Var = fk7Var.h0;
                                if (xj7Var != null) {
                                    xj7Var.setY(Math.max(fk7Var.d.b, (fk7Var.o0.top - cn.M(24.0f)) - fk7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (fk7Var.a0.getHeight() + iArr[1]) - bk7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = fk7Var.g0;
                                float max2 = Math.max(fk7Var.d.b, height - frameLayout3.getMeasuredHeight()) + cn.M(24.0f);
                                fk7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                xj7 xj7Var2 = fk7Var.h0;
                                if (xj7Var2 != null) {
                                    xj7Var2.setY(Math.max(0.0f, (height - xj7Var2.getMeasuredHeight()) - fk7Var.f0));
                                }
                            }
                        }
                    }
                    fk7Var.j0 = true;
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 1:
                super.onSizeChanged(i, i2, i3, i4);
                fk7 fk7Var = this.b;
                vn0.d(fk7Var.m0, fk7Var.I);
                ViewGroup viewGroup = fk7Var.c0;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }
}
