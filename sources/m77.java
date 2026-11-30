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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m77 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x77 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m77(x77 x77Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = x77Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        x77 x77Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                n77 n77Var = x77Var.a0;
                n77Var.e(canvas);
                ArrayList arrayList = n77Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    bw3 bw3Var = (bw3) b00.g(1, arrayList);
                    ImageReceiver imageReceiver = bw3Var.r;
                    io5 io5Var = imageReceiver.g0;
                    if (io5Var == null) {
                        io5Var = imageReceiver.P;
                    }
                    if (io5Var == null) {
                        io5Var = imageReceiver.X;
                    }
                    if (io5Var != null) {
                        String str = bw3Var.s;
                        if (str == null) {
                            TLRPC.Document document = io5Var.i;
                            if (document != null) {
                                str = tc4.s("tgs", document);
                                bw3Var.s = str;
                            } else {
                                str = tc4.s("tgs", io5Var.f);
                                bw3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = ho5.z().s(bw3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    x77Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!n77Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (x77Var.E <= 0.0f || x77Var.h == null) {
                    canvas2 = canvas;
                } else {
                    x77Var.n.reset();
                    float width = getWidth() / x77Var.e.getWidth();
                    x77Var.n.postScale(width, width);
                    x77Var.f.setLocalMatrix(x77Var.n);
                    x77Var.h.setAlpha((int) (x77Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), x77Var.h);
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
                x77 x77Var = this.b;
                if (!x77Var.g0 || x77Var.h0) {
                    ArrayList arrayList = x77Var.N;
                    t77 t77Var = x77Var.K;
                    if (x77Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        x77Var.b(iArr);
                        x77Var.X.setScaleX(x77Var.W.getScaleX());
                        x77Var.X.setScaleY(x77Var.W.getScaleY());
                        int[] iArr2 = x77Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (t77Var.getMeasuredHeight() - x77Var.X.getHeight()) + (x77Var.e0 != null ? gl.M(320.0f) : 0);
                        int M = gl.M(8.0f) + x77Var.d.b;
                        int M2 = gl.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = x77Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (x77Var.G.getMeasuredHeight() - gl.M(8.0f)) - x77Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (x77Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - x77Var.W.getHeight();
                        }
                        x77Var.X.setX(gl.M(6.0f) + (iArr[0] - (r11.getWidth() - x77Var.X.l())));
                        x77Var.X.setY(iArr[1]);
                        if (x77Var.p0) {
                            iArr[0] = iArr[0] - (x77Var.Y - x77Var.W.l());
                        }
                        t77Var.setX((gl.M(7.0f) + iArr[0]) - t77Var.getMeasuredWidth());
                        if (x77Var.g0) {
                            km8.t(t77Var.animate().translationY(((x77Var.X.getHeight() + iArr[1]) - t77Var.getMeasuredHeight()) - t77Var.getTop()), ib2.V, 250L);
                        } else {
                            t77Var.setY((x77Var.X.getHeight() + iArr[1]) - t77Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = x77Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((gl.M(7.0f) + iArr[0]) - x77Var.Z.getMeasuredWidth());
                            x77Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -gl.M(6.0f) : x77Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = x77Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(b00.d(6.0f, (x77Var.X.l() + iArr[0]) - x77Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = x77Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = x77Var.d0;
                                float max = Math.max(x77Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                x77Var.c0 = max;
                                frameLayout2.setY(max);
                                p77 p77Var = x77Var.e0;
                                if (p77Var != null) {
                                    p77Var.setY(Math.max(x77Var.d.b, (x77Var.l0.top - gl.M(24.0f)) - x77Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (x77Var.X.getHeight() + iArr[1]) - t77Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = x77Var.d0;
                                float max2 = Math.max(x77Var.d.b, height - frameLayout3.getMeasuredHeight()) + gl.M(24.0f);
                                x77Var.c0 = max2;
                                frameLayout3.setY(max2);
                                p77 p77Var2 = x77Var.e0;
                                if (p77Var2 != null) {
                                    p77Var2.setY(Math.max(0.0f, (height - p77Var2.getMeasuredHeight()) - x77Var.c0));
                                }
                            }
                        }
                    }
                    x77Var.g0 = true;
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
                x77 x77Var = this.b;
                uk0.c(x77Var.j0, x77Var.F);
                ViewGroup viewGroup = x77Var.Z;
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
