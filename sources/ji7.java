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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ji7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ji7(ui7 ui7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ui7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        ui7 ui7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ki7 ki7Var = ui7Var.d0;
                ki7Var.e(canvas);
                ArrayList arrayList = ki7Var.J;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    p14 p14Var = (p14) y40.g(1, arrayList);
                    ImageReceiver imageReceiver = p14Var.r;
                    qy5 qy5Var = imageReceiver.j0;
                    if (qy5Var == null) {
                        qy5Var = imageReceiver.S;
                    }
                    if (qy5Var == null) {
                        qy5Var = imageReceiver.a0;
                    }
                    if (qy5Var != null) {
                        String str = p14Var.s;
                        if (str == null) {
                            TLRPC.Document document = qy5Var.i;
                            if (document != null) {
                                str = kj4.s("tgs", document);
                                p14Var.s = str;
                            } else {
                                str = kj4.s("tgs", qy5Var.f);
                                p14Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = py5.z().s(p14Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    ui7Var.a0.h(f >= 0.0f && f < 1.0f);
                }
                if (!ki7Var.J.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (ui7Var.H <= 0.0f || ui7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    ui7Var.n.reset();
                    float width = getWidth() / ui7Var.e.getWidth();
                    ui7Var.n.postScale(width, width);
                    ui7Var.f.setLocalMatrix(ui7Var.n);
                    ui7Var.h.setAlpha((int) (ui7Var.H * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ui7Var.h);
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
                ui7 ui7Var = this.b;
                if (!ui7Var.j0 || ui7Var.k0) {
                    ArrayList arrayList = ui7Var.Q;
                    qi7 qi7Var = ui7Var.N;
                    if (ui7Var.I.getWidth() > 0) {
                        int[] iArr = new int[2];
                        ui7Var.b(iArr);
                        ui7Var.a0.setScaleX(ui7Var.Z.getScaleX());
                        ui7Var.a0.setScaleY(ui7Var.Z.getScaleY());
                        int[] iArr2 = ui7Var.u0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (qi7Var.getMeasuredHeight() - ui7Var.a0.getHeight()) + (ui7Var.h0 != null ? cm.M(320.0f) : 0);
                        int M = cm.M(8.0f) + ui7Var.d.b;
                        int M2 = cm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = ui7Var.c0;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (ui7Var.J.getMeasuredHeight() - cm.M(8.0f)) - ui7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (ui7Var.Z.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - ui7Var.Z.getHeight();
                        }
                        ui7Var.a0.setX(cm.M(6.0f) + (iArr[0] - (r11.getWidth() - ui7Var.a0.l())));
                        ui7Var.a0.setY(iArr[1]);
                        if (ui7Var.s0) {
                            iArr[0] = iArr[0] - (ui7Var.b0 - ui7Var.Z.l());
                        }
                        qi7Var.setX((cm.M(7.0f) + iArr[0]) - qi7Var.getMeasuredWidth());
                        if (ui7Var.j0) {
                            wz8.u(qi7Var.animate().translationY(((ui7Var.a0.getHeight() + iArr[1]) - qi7Var.getMeasuredHeight()) - qi7Var.getTop()), fe2.V, 250L);
                        } else {
                            qi7Var.setY((ui7Var.a0.getHeight() + iArr[1]) - qi7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = ui7Var.c0;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((cm.M(7.0f) + iArr[0]) - ui7Var.c0.getMeasuredWidth());
                            ui7Var.c0.setY(iArr[1] + (arrayList.isEmpty() ? -cm.M(6.0f) : ui7Var.a0.getHeight()));
                        }
                        FrameLayout frameLayout = ui7Var.g0;
                        if (frameLayout != null) {
                            frameLayout.setX(y40.d(6.0f, (ui7Var.a0.l() + iArr[0]) - ui7Var.g0.getMeasuredWidth(), 0));
                            RectF rectF = ui7Var.o0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = ui7Var.g0;
                                float max = Math.max(ui7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                ui7Var.f0 = max;
                                frameLayout2.setY(max);
                                mi7 mi7Var = ui7Var.h0;
                                if (mi7Var != null) {
                                    mi7Var.setY(Math.max(ui7Var.d.b, (ui7Var.o0.top - cm.M(24.0f)) - ui7Var.h0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (ui7Var.a0.getHeight() + iArr[1]) - qi7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = ui7Var.g0;
                                float max2 = Math.max(ui7Var.d.b, height - frameLayout3.getMeasuredHeight()) + cm.M(24.0f);
                                ui7Var.f0 = max2;
                                frameLayout3.setY(max2);
                                mi7 mi7Var2 = ui7Var.h0;
                                if (mi7Var2 != null) {
                                    mi7Var2.setY(Math.max(0.0f, (height - mi7Var2.getMeasuredHeight()) - ui7Var.f0));
                                }
                            }
                        }
                    }
                    ui7Var.j0 = true;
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
                ui7 ui7Var = this.b;
                um0.d(ui7Var.m0, ui7Var.I);
                ViewGroup viewGroup = ui7Var.c0;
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
