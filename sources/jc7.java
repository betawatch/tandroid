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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class jc7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jc7(vc7 vc7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = vc7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        vc7 vc7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                kc7 kc7Var = vc7Var.d0;
                kc7Var.e(canvas);
                ArrayList arrayList = kc7Var.J;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    qz3 qz3Var = (qz3) h50.g(1, arrayList);
                    ImageReceiver imageReceiver = qz3Var.r;
                    yt5 yt5Var = imageReceiver.j0;
                    if (yt5Var == null) {
                        yt5Var = imageReceiver.S;
                    }
                    if (yt5Var == null) {
                        yt5Var = imageReceiver.a0;
                    }
                    if (yt5Var != null) {
                        String str = qz3Var.s;
                        if (str == null) {
                            TLRPC.Document document = yt5Var.i;
                            if (document != null) {
                                str = og4.t("tgs", document);
                                qz3Var.s = str;
                            } else {
                                str = og4.t("tgs", yt5Var.f);
                                qz3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = xt5.z().s(qz3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    vc7Var.a0.h(f >= 0.0f && f < 1.0f);
                }
                if (!kc7Var.J.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (vc7Var.H <= 0.0f || vc7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    vc7Var.n.reset();
                    float width = getWidth() / vc7Var.e.getWidth();
                    vc7Var.n.postScale(width, width);
                    vc7Var.f.setLocalMatrix(vc7Var.n);
                    vc7Var.h.setAlpha((int) (vc7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), vc7Var.h);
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
                vc7 vc7Var = this.b;
                if (!vc7Var.j0 || vc7Var.k0) {
                    ArrayList arrayList = vc7Var.Q;
                    qc7 qc7Var = vc7Var.N;
                    if (vc7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        vc7Var.b(iArr);
                        vc7Var.a0.setScaleX(vc7Var.Z.getScaleX());
                        vc7Var.a0.setScaleY(vc7Var.Z.getScaleY());
                        int[] iArr2 = vc7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (qc7Var.getMeasuredHeight() - vc7Var.a0.getHeight()) + (vc7Var.h0 != null ? nm.M(320.0f) : 0);
                        int M = nm.M(8.0f) + vc7Var.d.b;
                        int M2 = nm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = vc7Var.c0;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (vc7Var.J.getMeasuredHeight() - nm.M(8.0f)) - vc7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (vc7Var.Z.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - vc7Var.Z.getHeight();
                        }
                        vc7Var.a0.setX(nm.M(6.0f) + (iArr[0] - (r11.getWidth() - vc7Var.a0.l())));
                        vc7Var.a0.setY(iArr[1]);
                        if (vc7Var.s0) {
                            iArr[0] = iArr[0] - (vc7Var.b0 - vc7Var.Z.l());
                        }
                        qc7Var.setX((nm.M(7.0f) + iArr[0]) - qc7Var.getMeasuredWidth());
                        if (vc7Var.j0) {
                            vs8.u(qc7Var.animate().translationY(((vc7Var.a0.getHeight() + iArr[1]) - qc7Var.getMeasuredHeight()) - qc7Var.getTop()), qc2.V, 250L);
                        } else {
                            qc7Var.setY((vc7Var.a0.getHeight() + iArr[1]) - qc7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = vc7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((nm.M(7.0f) + iArr[0]) - vc7Var.c0.getMeasuredWidth());
                            vc7Var.c0.setY(iArr[1] + (arrayList.isEmpty() ? -nm.M(6.0f) : vc7Var.a0.getHeight()));
                        }
                        FrameLayout frameLayout = vc7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(h50.d(6.0f, (vc7Var.a0.l() + iArr[0]) - vc7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = vc7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = vc7Var.g0;
                                float max = Math.max(vc7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                vc7Var.f0 = max;
                                frameLayout2.setY(max);
                                mc7 mc7Var = vc7Var.h0;
                                if (mc7Var != null) {
                                    mc7Var.setY(Math.max(vc7Var.d.b, (vc7Var.o0.top - nm.M(24.0f)) - vc7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (vc7Var.a0.getHeight() + iArr[1]) - qc7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = vc7Var.g0;
                                float max2 = Math.max(vc7Var.d.b, height - frameLayout3.getMeasuredHeight()) + nm.M(24.0f);
                                vc7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                mc7 mc7Var2 = vc7Var.h0;
                                if (mc7Var2 != null) {
                                    mc7Var2.setY(Math.max(0.0f, (height - mc7Var2.getMeasuredHeight()) - vc7Var.f0));
                                }
                            }
                        }
                    }
                    vc7Var.j0 = true;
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
                vc7 vc7Var = this.b;
                vm0.d(vc7Var.m0, vc7Var.I);
                ViewGroup viewGroup = vc7Var.c0;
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
