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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ud7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ud7(fe7 fe7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = fe7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        fe7 fe7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                vd7 vd7Var = fe7Var.a0;
                vd7Var.e(canvas);
                ArrayList arrayList = vd7Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    vy3 vy3Var = (vy3) o40.h(1, arrayList);
                    ImageReceiver imageReceiver = vy3Var.r;
                    gu5 gu5Var = imageReceiver.g0;
                    if (gu5Var == null) {
                        gu5Var = imageReceiver.P;
                    }
                    if (gu5Var == null) {
                        gu5Var = imageReceiver.X;
                    }
                    if (gu5Var != null) {
                        String str = vy3Var.s;
                        if (str == null) {
                            TLRPC.Document document = gu5Var.i;
                            if (document != null) {
                                str = uf4.t("tgs", document);
                                vy3Var.s = str;
                            } else {
                                str = uf4.t("tgs", gu5Var.f);
                                vy3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = fu5.z().s(vy3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    fe7Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!vd7Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (fe7Var.E <= 0.0f || fe7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    fe7Var.n.reset();
                    float width = getWidth() / fe7Var.e.getWidth();
                    fe7Var.n.postScale(width, width);
                    fe7Var.f.setLocalMatrix(fe7Var.n);
                    fe7Var.h.setAlpha((int) (fe7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), fe7Var.h);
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
                fe7 fe7Var = this.b;
                if (!fe7Var.g0 || fe7Var.h0) {
                    ArrayList arrayList = fe7Var.N;
                    be7 be7Var = fe7Var.K;
                    if (fe7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        fe7Var.b(iArr);
                        fe7Var.X.setScaleX(fe7Var.W.getScaleX());
                        fe7Var.X.setScaleY(fe7Var.W.getScaleY());
                        int[] iArr2 = fe7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (be7Var.getMeasuredHeight() - fe7Var.X.getHeight()) + (fe7Var.e0 != null ? bm.M(320.0f) : 0);
                        int M = bm.M(8.0f) + fe7Var.d.b;
                        int M2 = bm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = fe7Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (fe7Var.G.getMeasuredHeight() - bm.M(8.0f)) - fe7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (fe7Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - fe7Var.W.getHeight();
                        }
                        fe7Var.X.setX(bm.M(6.0f) + (iArr[0] - (r11.getWidth() - fe7Var.X.l())));
                        fe7Var.X.setY(iArr[1]);
                        if (fe7Var.p0) {
                            iArr[0] = iArr[0] - (fe7Var.Y - fe7Var.W.l());
                        }
                        be7Var.setX((bm.M(7.0f) + iArr[0]) - be7Var.getMeasuredWidth());
                        if (fe7Var.g0) {
                            vu8.u(be7Var.animate().translationY(((fe7Var.X.getHeight() + iArr[1]) - be7Var.getMeasuredHeight()) - be7Var.getTop()), bd2.V, 250L);
                        } else {
                            be7Var.setY((fe7Var.X.getHeight() + iArr[1]) - be7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = fe7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((bm.M(7.0f) + iArr[0]) - fe7Var.Z.getMeasuredWidth());
                            fe7Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -bm.M(6.0f) : fe7Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = fe7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(o40.d(6.0f, (fe7Var.X.l() + iArr[0]) - fe7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = fe7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = fe7Var.d0;
                                float max = Math.max(fe7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                fe7Var.c0 = max;
                                frameLayout2.setY(max);
                                xd7 xd7Var = fe7Var.e0;
                                if (xd7Var != null) {
                                    xd7Var.setY(Math.max(fe7Var.d.b, (fe7Var.l0.top - bm.M(24.0f)) - fe7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (fe7Var.X.getHeight() + iArr[1]) - be7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = fe7Var.d0;
                                float max2 = Math.max(fe7Var.d.b, height - frameLayout3.getMeasuredHeight()) + bm.M(24.0f);
                                fe7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                xd7 xd7Var2 = fe7Var.e0;
                                if (xd7Var2 != null) {
                                    xd7Var2.setY(Math.max(0.0f, (height - xd7Var2.getMeasuredHeight()) - fe7Var.c0));
                                }
                            }
                        }
                    }
                    fe7Var.g0 = true;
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
                fe7 fe7Var = this.b;
                dm0.d(fe7Var.j0, fe7Var.F);
                ViewGroup viewGroup = fe7Var.Z;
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
