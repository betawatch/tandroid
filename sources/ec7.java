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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ec7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pc7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ec7(pc7 pc7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = pc7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        pc7 pc7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                fc7 fc7Var = pc7Var.a0;
                fc7Var.e(canvas);
                ArrayList arrayList = fc7Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    gy3 gy3Var = (gy3) k10.g(1, arrayList);
                    ImageReceiver imageReceiver = gy3Var.r;
                    ws5 ws5Var = imageReceiver.g0;
                    if (ws5Var == null) {
                        ws5Var = imageReceiver.P;
                    }
                    if (ws5Var == null) {
                        ws5Var = imageReceiver.X;
                    }
                    if (ws5Var != null) {
                        String str = gy3Var.s;
                        if (str == null) {
                            TLRPC.Document document = ws5Var.i;
                            if (document != null) {
                                str = hf4.s("tgs", document);
                                gy3Var.s = str;
                            } else {
                                str = hf4.s("tgs", ws5Var.f);
                                gy3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = vs5.z().s(gy3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    pc7Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!fc7Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (pc7Var.E <= 0.0f || pc7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    pc7Var.n.reset();
                    float width = getWidth() / pc7Var.e.getWidth();
                    pc7Var.n.postScale(width, width);
                    pc7Var.f.setLocalMatrix(pc7Var.n);
                    pc7Var.h.setAlpha((int) (pc7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), pc7Var.h);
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
                pc7 pc7Var = this.b;
                if (!pc7Var.g0 || pc7Var.h0) {
                    ArrayList arrayList = pc7Var.N;
                    lc7 lc7Var = pc7Var.K;
                    if (pc7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        pc7Var.b(iArr);
                        pc7Var.X.setScaleX(pc7Var.W.getScaleX());
                        pc7Var.X.setScaleY(pc7Var.W.getScaleY());
                        int[] iArr2 = pc7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (lc7Var.getMeasuredHeight() - pc7Var.X.getHeight()) + (pc7Var.e0 != null ? bm.M(320.0f) : 0);
                        int M = bm.M(8.0f) + pc7Var.d.b;
                        int M2 = bm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = pc7Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (pc7Var.G.getMeasuredHeight() - bm.M(8.0f)) - pc7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (pc7Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - pc7Var.W.getHeight();
                        }
                        pc7Var.X.setX(bm.M(6.0f) + (iArr[0] - (r11.getWidth() - pc7Var.X.l())));
                        pc7Var.X.setY(iArr[1]);
                        if (pc7Var.p0) {
                            iArr[0] = iArr[0] - (pc7Var.Y - pc7Var.W.l());
                        }
                        lc7Var.setX((bm.M(7.0f) + iArr[0]) - lc7Var.getMeasuredWidth());
                        if (pc7Var.g0) {
                            js8.t(lc7Var.animate().translationY(((pc7Var.X.getHeight() + iArr[1]) - lc7Var.getMeasuredHeight()) - lc7Var.getTop()), zc2.V, 250L);
                        } else {
                            lc7Var.setY((pc7Var.X.getHeight() + iArr[1]) - lc7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = pc7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((bm.M(7.0f) + iArr[0]) - pc7Var.Z.getMeasuredWidth());
                            pc7Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -bm.M(6.0f) : pc7Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = pc7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(k10.d(6.0f, (pc7Var.X.l() + iArr[0]) - pc7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = pc7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = pc7Var.d0;
                                float max = Math.max(pc7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                pc7Var.c0 = max;
                                frameLayout2.setY(max);
                                hc7 hc7Var = pc7Var.e0;
                                if (hc7Var != null) {
                                    hc7Var.setY(Math.max(pc7Var.d.b, (pc7Var.l0.top - bm.M(24.0f)) - pc7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (pc7Var.X.getHeight() + iArr[1]) - lc7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = pc7Var.d0;
                                float max2 = Math.max(pc7Var.d.b, height - frameLayout3.getMeasuredHeight()) + bm.M(24.0f);
                                pc7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                hc7 hc7Var2 = pc7Var.e0;
                                if (hc7Var2 != null) {
                                    hc7Var2.setY(Math.max(0.0f, (height - hc7Var2.getMeasuredHeight()) - pc7Var.c0));
                                }
                            }
                        }
                    }
                    pc7Var.g0 = true;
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
                pc7 pc7Var = this.b;
                dm0.d(pc7Var.j0, pc7Var.F);
                ViewGroup viewGroup = pc7Var.Z;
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
