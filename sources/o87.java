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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class o87 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z87 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o87(z87 z87Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = z87Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        z87 z87Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                p87 p87Var = z87Var.a0;
                p87Var.e(canvas);
                ArrayList arrayList = p87Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    ew3 ew3Var = (ew3) b00.g(1, arrayList);
                    ImageReceiver imageReceiver = ew3Var.r;
                    mp5 mp5Var = imageReceiver.g0;
                    if (mp5Var == null) {
                        mp5Var = imageReceiver.P;
                    }
                    if (mp5Var == null) {
                        mp5Var = imageReceiver.X;
                    }
                    if (mp5Var != null) {
                        String str = ew3Var.s;
                        if (str == null) {
                            TLRPC.Document document = mp5Var.i;
                            if (document != null) {
                                str = zc4.s("tgs", document);
                                ew3Var.s = str;
                            } else {
                                str = zc4.s("tgs", mp5Var.f);
                                ew3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = lp5.z().s(ew3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    z87Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!p87Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (z87Var.E <= 0.0f || z87Var.h == null) {
                    canvas2 = canvas;
                } else {
                    z87Var.n.reset();
                    float width = getWidth() / z87Var.e.getWidth();
                    z87Var.n.postScale(width, width);
                    z87Var.f.setLocalMatrix(z87Var.n);
                    z87Var.h.setAlpha((int) (z87Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), z87Var.h);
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
                z87 z87Var = this.b;
                if (!z87Var.g0 || z87Var.h0) {
                    ArrayList arrayList = z87Var.N;
                    v87 v87Var = z87Var.K;
                    if (z87Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        z87Var.b(iArr);
                        z87Var.X.setScaleX(z87Var.W.getScaleX());
                        z87Var.X.setScaleY(z87Var.W.getScaleY());
                        int[] iArr2 = z87Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (v87Var.getMeasuredHeight() - z87Var.X.getHeight()) + (z87Var.e0 != null ? hl.M(320.0f) : 0);
                        int M = hl.M(8.0f) + z87Var.d.b;
                        int M2 = hl.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = z87Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (z87Var.G.getMeasuredHeight() - hl.M(8.0f)) - z87Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (z87Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - z87Var.W.getHeight();
                        }
                        z87Var.X.setX(hl.M(6.0f) + (iArr[0] - (r11.getWidth() - z87Var.X.l())));
                        z87Var.X.setY(iArr[1]);
                        if (z87Var.p0) {
                            iArr[0] = iArr[0] - (z87Var.Y - z87Var.W.l());
                        }
                        v87Var.setX((hl.M(7.0f) + iArr[0]) - v87Var.getMeasuredWidth());
                        if (z87Var.g0) {
                            tn8.t(v87Var.animate().translationY(((z87Var.X.getHeight() + iArr[1]) - v87Var.getMeasuredHeight()) - v87Var.getTop()), jb2.V, 250L);
                        } else {
                            v87Var.setY((z87Var.X.getHeight() + iArr[1]) - v87Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = z87Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((hl.M(7.0f) + iArr[0]) - z87Var.Z.getMeasuredWidth());
                            z87Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -hl.M(6.0f) : z87Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = z87Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(b00.d(6.0f, (z87Var.X.l() + iArr[0]) - z87Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = z87Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = z87Var.d0;
                                float max = Math.max(z87Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                z87Var.c0 = max;
                                frameLayout2.setY(max);
                                r87 r87Var = z87Var.e0;
                                if (r87Var != null) {
                                    r87Var.setY(Math.max(z87Var.d.b, (z87Var.l0.top - hl.M(24.0f)) - z87Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (z87Var.X.getHeight() + iArr[1]) - v87Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = z87Var.d0;
                                float max2 = Math.max(z87Var.d.b, height - frameLayout3.getMeasuredHeight()) + hl.M(24.0f);
                                z87Var.c0 = max2;
                                frameLayout3.setY(max2);
                                r87 r87Var2 = z87Var.e0;
                                if (r87Var2 != null) {
                                    r87Var2.setY(Math.max(0.0f, (height - r87Var2.getMeasuredHeight()) - z87Var.c0));
                                }
                            }
                        }
                    }
                    z87Var.g0 = true;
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
                z87 z87Var = this.b;
                uk0.c(z87Var.j0, z87Var.F);
                ViewGroup viewGroup = z87Var.Z;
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
