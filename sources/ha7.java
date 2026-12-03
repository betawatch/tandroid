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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ha7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ha7(sa7 sa7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = sa7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ia7 ia7Var = sa7Var.a0;
                ia7Var.e(canvas);
                ArrayList arrayList = ia7Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    vx3 vx3Var = (vx3) z00.g(1, arrayList);
                    ImageReceiver imageReceiver = vx3Var.r;
                    cr5 cr5Var = imageReceiver.g0;
                    if (cr5Var == null) {
                        cr5Var = imageReceiver.P;
                    }
                    if (cr5Var == null) {
                        cr5Var = imageReceiver.X;
                    }
                    if (cr5Var != null) {
                        String str = vx3Var.s;
                        if (str == null) {
                            TLRPC.Document document = cr5Var.i;
                            if (document != null) {
                                str = pe4.s("tgs", document);
                                vx3Var.s = str;
                            } else {
                                str = pe4.s("tgs", cr5Var.f);
                                vx3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = br5.z().s(vx3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    sa7Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!ia7Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (sa7Var.E <= 0.0f || sa7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    sa7Var.n.reset();
                    float width = getWidth() / sa7Var.e.getWidth();
                    sa7Var.n.postScale(width, width);
                    sa7Var.f.setLocalMatrix(sa7Var.n);
                    sa7Var.h.setAlpha((int) (sa7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), sa7Var.h);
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
                sa7 sa7Var = this.b;
                if (!sa7Var.g0 || sa7Var.h0) {
                    ArrayList arrayList = sa7Var.N;
                    oa7 oa7Var = sa7Var.K;
                    if (sa7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        sa7Var.b(iArr);
                        sa7Var.X.setScaleX(sa7Var.W.getScaleX());
                        sa7Var.X.setScaleY(sa7Var.W.getScaleY());
                        int[] iArr2 = sa7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (oa7Var.getMeasuredHeight() - sa7Var.X.getHeight()) + (sa7Var.e0 != null ? ol.M(320.0f) : 0);
                        int M = ol.M(8.0f) + sa7Var.d.b;
                        int M2 = ol.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = sa7Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (sa7Var.G.getMeasuredHeight() - ol.M(8.0f)) - sa7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (sa7Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - sa7Var.W.getHeight();
                        }
                        sa7Var.X.setX(ol.M(6.0f) + (iArr[0] - (r11.getWidth() - sa7Var.X.l())));
                        sa7Var.X.setY(iArr[1]);
                        if (sa7Var.p0) {
                            iArr[0] = iArr[0] - (sa7Var.Y - sa7Var.W.l());
                        }
                        oa7Var.setX((ol.M(7.0f) + iArr[0]) - oa7Var.getMeasuredWidth());
                        if (sa7Var.g0) {
                            np8.t(oa7Var.animate().translationY(((sa7Var.X.getHeight() + iArr[1]) - oa7Var.getMeasuredHeight()) - oa7Var.getTop()), pc2.V, 250L);
                        } else {
                            oa7Var.setY((sa7Var.X.getHeight() + iArr[1]) - oa7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = sa7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((ol.M(7.0f) + iArr[0]) - sa7Var.Z.getMeasuredWidth());
                            sa7Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -ol.M(6.0f) : sa7Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = sa7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(z00.d(6.0f, (sa7Var.X.l() + iArr[0]) - sa7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = sa7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = sa7Var.d0;
                                float max = Math.max(sa7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                sa7Var.c0 = max;
                                frameLayout2.setY(max);
                                ka7 ka7Var = sa7Var.e0;
                                if (ka7Var != null) {
                                    ka7Var.setY(Math.max(sa7Var.d.b, (sa7Var.l0.top - ol.M(24.0f)) - sa7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (sa7Var.X.getHeight() + iArr[1]) - oa7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = sa7Var.d0;
                                float max2 = Math.max(sa7Var.d.b, height - frameLayout3.getMeasuredHeight()) + ol.M(24.0f);
                                sa7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                ka7 ka7Var2 = sa7Var.e0;
                                if (ka7Var2 != null) {
                                    ka7Var2.setY(Math.max(0.0f, (height - ka7Var2.getMeasuredHeight()) - sa7Var.c0));
                                }
                            }
                        }
                    }
                    sa7Var.g0 = true;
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
                sa7 sa7Var = this.b;
                rl0.d(sa7Var.j0, sa7Var.F);
                ViewGroup viewGroup = sa7Var.Z;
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
