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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ja7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ja7(ua7 ua7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ua7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        ua7 ua7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                ka7 ka7Var = ua7Var.a0;
                ka7Var.e(canvas);
                ArrayList arrayList = ka7Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    wx3 wx3Var = (wx3) a10.g(1, arrayList);
                    ImageReceiver imageReceiver = wx3Var.r;
                    er5 er5Var = imageReceiver.g0;
                    if (er5Var == null) {
                        er5Var = imageReceiver.P;
                    }
                    if (er5Var == null) {
                        er5Var = imageReceiver.X;
                    }
                    if (er5Var != null) {
                        String str = wx3Var.s;
                        if (str == null) {
                            TLRPC.Document document = er5Var.i;
                            if (document != null) {
                                str = qe4.s("tgs", document);
                                wx3Var.s = str;
                            } else {
                                str = qe4.s("tgs", er5Var.f);
                                wx3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = dr5.z().s(wx3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    ua7Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!ka7Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (ua7Var.E <= 0.0f || ua7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    ua7Var.n.reset();
                    float width = getWidth() / ua7Var.e.getWidth();
                    ua7Var.n.postScale(width, width);
                    ua7Var.f.setLocalMatrix(ua7Var.n);
                    ua7Var.h.setAlpha((int) (ua7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ua7Var.h);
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
                ua7 ua7Var = this.b;
                if (!ua7Var.g0 || ua7Var.h0) {
                    ArrayList arrayList = ua7Var.N;
                    qa7 qa7Var = ua7Var.K;
                    if (ua7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        ua7Var.b(iArr);
                        ua7Var.X.setScaleX(ua7Var.W.getScaleX());
                        ua7Var.X.setScaleY(ua7Var.W.getScaleY());
                        int[] iArr2 = ua7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (qa7Var.getMeasuredHeight() - ua7Var.X.getHeight()) + (ua7Var.e0 != null ? pl.M(320.0f) : 0);
                        int M = pl.M(8.0f) + ua7Var.d.b;
                        int M2 = pl.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = ua7Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (ua7Var.G.getMeasuredHeight() - pl.M(8.0f)) - ua7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (ua7Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - ua7Var.W.getHeight();
                        }
                        ua7Var.X.setX(pl.M(6.0f) + (iArr[0] - (r11.getWidth() - ua7Var.X.l())));
                        ua7Var.X.setY(iArr[1]);
                        if (ua7Var.p0) {
                            iArr[0] = iArr[0] - (ua7Var.Y - ua7Var.W.l());
                        }
                        qa7Var.setX((pl.M(7.0f) + iArr[0]) - qa7Var.getMeasuredWidth());
                        if (ua7Var.g0) {
                            op8.t(qa7Var.animate().translationY(((ua7Var.X.getHeight() + iArr[1]) - qa7Var.getMeasuredHeight()) - qa7Var.getTop()), qc2.V, 250L);
                        } else {
                            qa7Var.setY((ua7Var.X.getHeight() + iArr[1]) - qa7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = ua7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((pl.M(7.0f) + iArr[0]) - ua7Var.Z.getMeasuredWidth());
                            ua7Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -pl.M(6.0f) : ua7Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = ua7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(a10.d(6.0f, (ua7Var.X.l() + iArr[0]) - ua7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = ua7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = ua7Var.d0;
                                float max = Math.max(ua7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                ua7Var.c0 = max;
                                frameLayout2.setY(max);
                                ma7 ma7Var = ua7Var.e0;
                                if (ma7Var != null) {
                                    ma7Var.setY(Math.max(ua7Var.d.b, (ua7Var.l0.top - pl.M(24.0f)) - ua7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (ua7Var.X.getHeight() + iArr[1]) - qa7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = ua7Var.d0;
                                float max2 = Math.max(ua7Var.d.b, height - frameLayout3.getMeasuredHeight()) + pl.M(24.0f);
                                ua7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                ma7 ma7Var2 = ua7Var.e0;
                                if (ma7Var2 != null) {
                                    ma7Var2.setY(Math.max(0.0f, (height - ma7Var2.getMeasuredHeight()) - ua7Var.c0));
                                }
                            }
                        }
                    }
                    ua7Var.g0 = true;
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
                ua7 ua7Var = this.b;
                sl0.d(ua7Var.j0, ua7Var.F);
                ViewGroup viewGroup = ua7Var.Z;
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
