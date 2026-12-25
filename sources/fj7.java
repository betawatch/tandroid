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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fj7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qj7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj7(qj7 qj7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qj7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        qj7 qj7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                gj7 gj7Var = qj7Var.d0;
                gj7Var.e(canvas);
                ArrayList arrayList = gj7Var.J;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    v24 v24Var = (v24) y50.g(1, arrayList);
                    ImageReceiver imageReceiver = v24Var.r;
                    tz5 tz5Var = imageReceiver.j0;
                    if (tz5Var == null) {
                        tz5Var = imageReceiver.S;
                    }
                    if (tz5Var == null) {
                        tz5Var = imageReceiver.a0;
                    }
                    if (tz5Var != null) {
                        String str = v24Var.s;
                        if (str == null) {
                            TLRPC.Document document = tz5Var.i;
                            if (document != null) {
                                str = mk4.t("tgs", document);
                                v24Var.s = str;
                            } else {
                                str = mk4.t("tgs", tz5Var.f);
                                v24Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = sz5.z().s(v24Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    qj7Var.a0.h(f >= 0.0f && f < 1.0f);
                }
                if (!gj7Var.J.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (qj7Var.H <= 0.0f || qj7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    qj7Var.n.reset();
                    float width = getWidth() / qj7Var.e.getWidth();
                    qj7Var.n.postScale(width, width);
                    qj7Var.f.setLocalMatrix(qj7Var.n);
                    qj7Var.h.setAlpha((int) (qj7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), qj7Var.h);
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
                qj7 qj7Var = this.b;
                if (!qj7Var.j0 || qj7Var.k0) {
                    ArrayList arrayList = qj7Var.Q;
                    mj7 mj7Var = qj7Var.N;
                    if (qj7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        qj7Var.b(iArr);
                        qj7Var.a0.setScaleX(qj7Var.Z.getScaleX());
                        qj7Var.a0.setScaleY(qj7Var.Z.getScaleY());
                        int[] iArr2 = qj7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (mj7Var.getMeasuredHeight() - qj7Var.a0.getHeight()) + (qj7Var.h0 != null ? cn.M(320.0f) : 0);
                        int M = cn.M(8.0f) + qj7Var.d.b;
                        int M2 = cn.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = qj7Var.c0;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (qj7Var.J.getMeasuredHeight() - cn.M(8.0f)) - qj7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (qj7Var.Z.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - qj7Var.Z.getHeight();
                        }
                        qj7Var.a0.setX(cn.M(6.0f) + (iArr[0] - (r11.getWidth() - qj7Var.a0.l())));
                        qj7Var.a0.setY(iArr[1]);
                        if (qj7Var.s0) {
                            iArr[0] = iArr[0] - (qj7Var.b0 - qj7Var.Z.l());
                        }
                        mj7Var.setX((cn.M(7.0f) + iArr[0]) - mj7Var.getMeasuredWidth());
                        if (qj7Var.j0) {
                            k09.u(mj7Var.animate().translationY(((qj7Var.a0.getHeight() + iArr[1]) - mj7Var.getMeasuredHeight()) - mj7Var.getTop()), ff2.V, 250L);
                        } else {
                            mj7Var.setY((qj7Var.a0.getHeight() + iArr[1]) - mj7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = qj7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((cn.M(7.0f) + iArr[0]) - qj7Var.c0.getMeasuredWidth());
                            qj7Var.c0.setY(iArr[1] + (arrayList.isEmpty() ? -cn.M(6.0f) : qj7Var.a0.getHeight()));
                        }
                        FrameLayout frameLayout = qj7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(y50.d(6.0f, (qj7Var.a0.l() + iArr[0]) - qj7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = qj7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = qj7Var.g0;
                                float max = Math.max(qj7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                qj7Var.f0 = max;
                                frameLayout2.setY(max);
                                ij7 ij7Var = qj7Var.h0;
                                if (ij7Var != null) {
                                    ij7Var.setY(Math.max(qj7Var.d.b, (qj7Var.o0.top - cn.M(24.0f)) - qj7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (qj7Var.a0.getHeight() + iArr[1]) - mj7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = qj7Var.g0;
                                float max2 = Math.max(qj7Var.d.b, height - frameLayout3.getMeasuredHeight()) + cn.M(24.0f);
                                qj7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                ij7 ij7Var2 = qj7Var.h0;
                                if (ij7Var2 != null) {
                                    ij7Var2.setY(Math.max(0.0f, (height - ij7Var2.getMeasuredHeight()) - qj7Var.f0));
                                }
                            }
                        }
                    }
                    qj7Var.j0 = true;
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
                qj7 qj7Var = this.b;
                un0.d(qj7Var.m0, qj7Var.I);
                ViewGroup viewGroup = qj7Var.c0;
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
