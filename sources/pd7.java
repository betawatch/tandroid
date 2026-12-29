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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pd7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ be7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pd7(be7 be7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = be7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        be7 be7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                qd7 qd7Var = be7Var.d0;
                qd7Var.e(canvas);
                ArrayList arrayList = qd7Var.J;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    rz3 rz3Var = (rz3) h50.g(1, arrayList);
                    ImageReceiver imageReceiver = rz3Var.r;
                    au5 au5Var = imageReceiver.j0;
                    if (au5Var == null) {
                        au5Var = imageReceiver.S;
                    }
                    if (au5Var == null) {
                        au5Var = imageReceiver.a0;
                    }
                    if (au5Var != null) {
                        String str = rz3Var.s;
                        if (str == null) {
                            TLRPC.Document document = au5Var.i;
                            if (document != null) {
                                str = pg4.t("tgs", document);
                                rz3Var.s = str;
                            } else {
                                str = pg4.t("tgs", au5Var.f);
                                rz3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = zt5.z().s(rz3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    be7Var.a0.h(f >= 0.0f && f < 1.0f);
                }
                if (!qd7Var.J.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (be7Var.H <= 0.0f || be7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    be7Var.n.reset();
                    float width = getWidth() / be7Var.e.getWidth();
                    be7Var.n.postScale(width, width);
                    be7Var.f.setLocalMatrix(be7Var.n);
                    be7Var.h.setAlpha((int) (be7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), be7Var.h);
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
                be7 be7Var = this.b;
                if (!be7Var.j0 || be7Var.k0) {
                    ArrayList arrayList = be7Var.Q;
                    wd7 wd7Var = be7Var.N;
                    if (be7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        be7Var.b(iArr);
                        be7Var.a0.setScaleX(be7Var.Z.getScaleX());
                        be7Var.a0.setScaleY(be7Var.Z.getScaleY());
                        int[] iArr2 = be7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (wd7Var.getMeasuredHeight() - be7Var.a0.getHeight()) + (be7Var.h0 != null ? nm.M(320.0f) : 0);
                        int M = nm.M(8.0f) + be7Var.d.b;
                        int M2 = nm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = be7Var.c0;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (be7Var.J.getMeasuredHeight() - nm.M(8.0f)) - be7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (be7Var.Z.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - be7Var.Z.getHeight();
                        }
                        be7Var.a0.setX(nm.M(6.0f) + (iArr[0] - (r11.getWidth() - be7Var.a0.l())));
                        be7Var.a0.setY(iArr[1]);
                        if (be7Var.s0) {
                            iArr[0] = iArr[0] - (be7Var.b0 - be7Var.Z.l());
                        }
                        wd7Var.setX((nm.M(7.0f) + iArr[0]) - wd7Var.getMeasuredWidth());
                        if (be7Var.j0) {
                            nu8.u(wd7Var.animate().translationY(((be7Var.a0.getHeight() + iArr[1]) - wd7Var.getMeasuredHeight()) - wd7Var.getTop()), rc2.V, 250L);
                        } else {
                            wd7Var.setY((be7Var.a0.getHeight() + iArr[1]) - wd7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = be7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((nm.M(7.0f) + iArr[0]) - be7Var.c0.getMeasuredWidth());
                            be7Var.c0.setY(iArr[1] + (arrayList.isEmpty() ? -nm.M(6.0f) : be7Var.a0.getHeight()));
                        }
                        FrameLayout frameLayout = be7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(h50.d(6.0f, (be7Var.a0.l() + iArr[0]) - be7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = be7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = be7Var.g0;
                                float max = Math.max(be7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                be7Var.f0 = max;
                                frameLayout2.setY(max);
                                sd7 sd7Var = be7Var.h0;
                                if (sd7Var != null) {
                                    sd7Var.setY(Math.max(be7Var.d.b, (be7Var.o0.top - nm.M(24.0f)) - be7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (be7Var.a0.getHeight() + iArr[1]) - wd7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = be7Var.g0;
                                float max2 = Math.max(be7Var.d.b, height - frameLayout3.getMeasuredHeight()) + nm.M(24.0f);
                                be7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                sd7 sd7Var2 = be7Var.h0;
                                if (sd7Var2 != null) {
                                    sd7Var2.setY(Math.max(0.0f, (height - sd7Var2.getMeasuredHeight()) - be7Var.f0));
                                }
                            }
                        }
                    }
                    be7Var.j0 = true;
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
                be7 be7Var = this.b;
                vm0.d(be7Var.m0, be7Var.I);
                ViewGroup viewGroup = be7Var.c0;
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
