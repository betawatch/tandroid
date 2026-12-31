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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class l97 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w97 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l97(w97 w97Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = w97Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                m97 m97Var = w97Var.d0;
                m97Var.e(canvas);
                ArrayList arrayList = m97Var.J;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    ay3 ay3Var = (ay3) c50.g(1, arrayList);
                    ImageReceiver imageReceiver = ay3Var.r;
                    tq5 tq5Var = imageReceiver.j0;
                    if (tq5Var == null) {
                        tq5Var = imageReceiver.S;
                    }
                    if (tq5Var == null) {
                        tq5Var = imageReceiver.a0;
                    }
                    if (tq5Var != null) {
                        String str = ay3Var.s;
                        if (str == null) {
                            TLRPC.Document document = tq5Var.i;
                            if (document != null) {
                                str = le4.t("tgs", document);
                                ay3Var.s = str;
                            } else {
                                str = le4.t("tgs", tq5Var.f);
                                ay3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = sq5.z().s(ay3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    w97Var.a0.h(f >= 0.0f && f < 1.0f);
                }
                if (!m97Var.J.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (w97Var.H <= 0.0f || w97Var.h == null) {
                    canvas2 = canvas;
                } else {
                    w97Var.n.reset();
                    float width = getWidth() / w97Var.e.getWidth();
                    w97Var.n.postScale(width, width);
                    w97Var.f.setLocalMatrix(w97Var.n);
                    w97Var.h.setAlpha((int) (w97Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), w97Var.h);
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
                w97 w97Var = this.b;
                if (!w97Var.j0 || w97Var.k0) {
                    ArrayList arrayList = w97Var.Q;
                    s97 s97Var = w97Var.N;
                    if (w97Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        w97Var.b(iArr);
                        w97Var.a0.setScaleX(w97Var.Z.getScaleX());
                        w97Var.a0.setScaleY(w97Var.Z.getScaleY());
                        int[] iArr2 = w97Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (s97Var.getMeasuredHeight() - w97Var.a0.getHeight()) + (w97Var.h0 != null ? pm.M(320.0f) : 0);
                        int M = pm.M(8.0f) + w97Var.d.b;
                        int M2 = pm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = w97Var.c0;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (w97Var.J.getMeasuredHeight() - pm.M(8.0f)) - w97Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (w97Var.Z.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - w97Var.Z.getHeight();
                        }
                        w97Var.a0.setX(pm.M(6.0f) + (iArr[0] - (r11.getWidth() - w97Var.a0.l())));
                        w97Var.a0.setY(iArr[1]);
                        if (w97Var.s0) {
                            iArr[0] = iArr[0] - (w97Var.b0 - w97Var.Z.l());
                        }
                        s97Var.setX((pm.M(7.0f) + iArr[0]) - s97Var.getMeasuredWidth());
                        if (w97Var.j0) {
                            qp8.u(s97Var.animate().translationY(((w97Var.a0.getHeight() + iArr[1]) - s97Var.getMeasuredHeight()) - s97Var.getTop()), jb2.V, 250L);
                        } else {
                            s97Var.setY((w97Var.a0.getHeight() + iArr[1]) - s97Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = w97Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((pm.M(7.0f) + iArr[0]) - w97Var.c0.getMeasuredWidth());
                            w97Var.c0.setY(iArr[1] + (arrayList.isEmpty() ? -pm.M(6.0f) : w97Var.a0.getHeight()));
                        }
                        FrameLayout frameLayout = w97Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(c50.d(6.0f, (w97Var.a0.l() + iArr[0]) - w97Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = w97Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = w97Var.g0;
                                float max = Math.max(w97Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                w97Var.f0 = max;
                                frameLayout2.setY(max);
                                o97 o97Var = w97Var.h0;
                                if (o97Var != null) {
                                    o97Var.setY(Math.max(w97Var.d.b, (w97Var.o0.top - pm.M(24.0f)) - w97Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (w97Var.a0.getHeight() + iArr[1]) - s97Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = w97Var.g0;
                                float max2 = Math.max(w97Var.d.b, height - frameLayout3.getMeasuredHeight()) + pm.M(24.0f);
                                w97Var.f0 = max2;
                                frameLayout3.setY(max2);
                                o97 o97Var2 = w97Var.h0;
                                if (o97Var2 != null) {
                                    o97Var2.setY(Math.max(0.0f, (height - o97Var2.getMeasuredHeight()) - w97Var.f0));
                                }
                            }
                        }
                    }
                    w97Var.j0 = true;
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
                w97 w97Var = this.b;
                pm0.d(w97Var.m0, w97Var.I);
                ViewGroup viewGroup = w97Var.c0;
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
