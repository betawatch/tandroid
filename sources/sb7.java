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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sb7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sb7(dc7 dc7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = dc7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                tb7 tb7Var = dc7Var.a0;
                tb7Var.e(canvas);
                ArrayList arrayList = tb7Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    dy3 dy3Var = (dy3) j10.g(1, arrayList);
                    ImageReceiver imageReceiver = dy3Var.r;
                    vs5 vs5Var = imageReceiver.g0;
                    if (vs5Var == null) {
                        vs5Var = imageReceiver.P;
                    }
                    if (vs5Var == null) {
                        vs5Var = imageReceiver.X;
                    }
                    if (vs5Var != null) {
                        String str = dy3Var.s;
                        if (str == null) {
                            TLRPC.Document document = vs5Var.i;
                            if (document != null) {
                                str = gf4.s("tgs", document);
                                dy3Var.s = str;
                            } else {
                                str = gf4.s("tgs", vs5Var.f);
                                dy3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = us5.z().s(dy3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    dc7Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!tb7Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (dc7Var.E <= 0.0f || dc7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    dc7Var.n.reset();
                    float width = getWidth() / dc7Var.e.getWidth();
                    dc7Var.n.postScale(width, width);
                    dc7Var.f.setLocalMatrix(dc7Var.n);
                    dc7Var.h.setAlpha((int) (dc7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), dc7Var.h);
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
                dc7 dc7Var = this.b;
                if (!dc7Var.g0 || dc7Var.h0) {
                    ArrayList arrayList = dc7Var.N;
                    zb7 zb7Var = dc7Var.K;
                    if (dc7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        dc7Var.b(iArr);
                        dc7Var.X.setScaleX(dc7Var.W.getScaleX());
                        dc7Var.X.setScaleY(dc7Var.W.getScaleY());
                        int[] iArr2 = dc7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (zb7Var.getMeasuredHeight() - dc7Var.X.getHeight()) + (dc7Var.e0 != null ? am.M(320.0f) : 0);
                        int M = am.M(8.0f) + dc7Var.d.b;
                        int M2 = am.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = dc7Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (dc7Var.G.getMeasuredHeight() - am.M(8.0f)) - dc7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (dc7Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - dc7Var.W.getHeight();
                        }
                        dc7Var.X.setX(am.M(6.0f) + (iArr[0] - (r11.getWidth() - dc7Var.X.l())));
                        dc7Var.X.setY(iArr[1]);
                        if (dc7Var.p0) {
                            iArr[0] = iArr[0] - (dc7Var.Y - dc7Var.W.l());
                        }
                        zb7Var.setX((am.M(7.0f) + iArr[0]) - zb7Var.getMeasuredWidth());
                        if (dc7Var.g0) {
                            zr8.t(zb7Var.animate().translationY(((dc7Var.X.getHeight() + iArr[1]) - zb7Var.getMeasuredHeight()) - zb7Var.getTop()), xc2.V, 250L);
                        } else {
                            zb7Var.setY((dc7Var.X.getHeight() + iArr[1]) - zb7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = dc7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((am.M(7.0f) + iArr[0]) - dc7Var.Z.getMeasuredWidth());
                            dc7Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -am.M(6.0f) : dc7Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = dc7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(j10.d(6.0f, (dc7Var.X.l() + iArr[0]) - dc7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = dc7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = dc7Var.d0;
                                float max = Math.max(dc7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                dc7Var.c0 = max;
                                frameLayout2.setY(max);
                                vb7 vb7Var = dc7Var.e0;
                                if (vb7Var != null) {
                                    vb7Var.setY(Math.max(dc7Var.d.b, (dc7Var.l0.top - am.M(24.0f)) - dc7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (dc7Var.X.getHeight() + iArr[1]) - zb7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = dc7Var.d0;
                                float max2 = Math.max(dc7Var.d.b, height - frameLayout3.getMeasuredHeight()) + am.M(24.0f);
                                dc7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                vb7 vb7Var2 = dc7Var.e0;
                                if (vb7Var2 != null) {
                                    vb7Var2.setY(Math.max(0.0f, (height - vb7Var2.getMeasuredHeight()) - dc7Var.c0));
                                }
                            }
                        }
                    }
                    dc7Var.g0 = true;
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
                dc7 dc7Var = this.b;
                em0.d(dc7Var.j0, dc7Var.F);
                ViewGroup viewGroup = dc7Var.Z;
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
