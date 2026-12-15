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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nc7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nc7(yc7 yc7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = yc7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        yc7 yc7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                oc7 oc7Var = yc7Var.a0;
                oc7Var.e(canvas);
                ArrayList arrayList = oc7Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    ry3 ry3Var = (ry3) o40.h(1, arrayList);
                    ImageReceiver imageReceiver = ry3Var.r;
                    qt5 qt5Var = imageReceiver.g0;
                    if (qt5Var == null) {
                        qt5Var = imageReceiver.P;
                    }
                    if (qt5Var == null) {
                        qt5Var = imageReceiver.X;
                    }
                    if (qt5Var != null) {
                        String str = ry3Var.s;
                        if (str == null) {
                            TLRPC.Document document = qt5Var.i;
                            if (document != null) {
                                str = uf4.s("tgs", document);
                                ry3Var.s = str;
                            } else {
                                str = uf4.s("tgs", qt5Var.f);
                                ry3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = pt5.z().s(ry3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    yc7Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!oc7Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (yc7Var.E <= 0.0f || yc7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    yc7Var.n.reset();
                    float width = getWidth() / yc7Var.e.getWidth();
                    yc7Var.n.postScale(width, width);
                    yc7Var.f.setLocalMatrix(yc7Var.n);
                    yc7Var.h.setAlpha((int) (yc7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), yc7Var.h);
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
                yc7 yc7Var = this.b;
                if (!yc7Var.g0 || yc7Var.h0) {
                    ArrayList arrayList = yc7Var.N;
                    uc7 uc7Var = yc7Var.K;
                    if (yc7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        yc7Var.b(iArr);
                        yc7Var.X.setScaleX(yc7Var.W.getScaleX());
                        yc7Var.X.setScaleY(yc7Var.W.getScaleY());
                        int[] iArr2 = yc7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (uc7Var.getMeasuredHeight() - yc7Var.X.getHeight()) + (yc7Var.e0 != null ? bm.M(320.0f) : 0);
                        int M = bm.M(8.0f) + yc7Var.d.b;
                        int M2 = bm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = yc7Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (yc7Var.G.getMeasuredHeight() - bm.M(8.0f)) - yc7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (yc7Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - yc7Var.W.getHeight();
                        }
                        yc7Var.X.setX(bm.M(6.0f) + (iArr[0] - (r11.getWidth() - yc7Var.X.l())));
                        yc7Var.X.setY(iArr[1]);
                        if (yc7Var.p0) {
                            iArr[0] = iArr[0] - (yc7Var.Y - yc7Var.W.l());
                        }
                        uc7Var.setX((bm.M(7.0f) + iArr[0]) - uc7Var.getMeasuredWidth());
                        if (yc7Var.g0) {
                            zs8.u(uc7Var.animate().translationY(((yc7Var.X.getHeight() + iArr[1]) - uc7Var.getMeasuredHeight()) - uc7Var.getTop()), cd2.V, 250L);
                        } else {
                            uc7Var.setY((yc7Var.X.getHeight() + iArr[1]) - uc7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = yc7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((bm.M(7.0f) + iArr[0]) - yc7Var.Z.getMeasuredWidth());
                            yc7Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -bm.M(6.0f) : yc7Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = yc7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(o40.d(6.0f, (yc7Var.X.l() + iArr[0]) - yc7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = yc7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = yc7Var.d0;
                                float max = Math.max(yc7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                yc7Var.c0 = max;
                                frameLayout2.setY(max);
                                qc7 qc7Var = yc7Var.e0;
                                if (qc7Var != null) {
                                    qc7Var.setY(Math.max(yc7Var.d.b, (yc7Var.l0.top - bm.M(24.0f)) - yc7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (yc7Var.X.getHeight() + iArr[1]) - uc7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = yc7Var.d0;
                                float max2 = Math.max(yc7Var.d.b, height - frameLayout3.getMeasuredHeight()) + bm.M(24.0f);
                                yc7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                qc7 qc7Var2 = yc7Var.e0;
                                if (qc7Var2 != null) {
                                    qc7Var2.setY(Math.max(0.0f, (height - qc7Var2.getMeasuredHeight()) - yc7Var.c0));
                                }
                            }
                        }
                    }
                    yc7Var.g0 = true;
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
                yc7 yc7Var = this.b;
                em0.d(yc7Var.j0, yc7Var.F);
                ViewGroup viewGroup = yc7Var.Z;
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
