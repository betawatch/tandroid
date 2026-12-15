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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class tc7 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed7 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tc7(ed7 ed7Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ed7Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        byte b = this.a;
        ed7 ed7Var = this.b;
        switch (b) {
            case 0:
                super.dispatchDraw(canvas);
                uc7 uc7Var = ed7Var.a0;
                uc7Var.e(canvas);
                ArrayList arrayList = uc7Var.G;
                float f = -1.0f;
                if (!arrayList.isEmpty()) {
                    uy3 uy3Var = (uy3) o40.h(1, arrayList);
                    ImageReceiver imageReceiver = uy3Var.r;
                    vt5 vt5Var = imageReceiver.g0;
                    if (vt5Var == null) {
                        vt5Var = imageReceiver.P;
                    }
                    if (vt5Var == null) {
                        vt5Var = imageReceiver.X;
                    }
                    if (vt5Var != null) {
                        String str = uy3Var.s;
                        if (str == null) {
                            TLRPC.Document document = vt5Var.i;
                            if (document != null) {
                                str = xf4.s("tgs", document);
                                uy3Var.s = str;
                            } else {
                                str = xf4.s("tgs", vt5Var.f);
                                uy3Var.s = str;
                            }
                        }
                        if (str != null) {
                            Float s = ut5.z().s(uy3Var.s);
                            if (s == null) {
                                s = Float.valueOf(1.0f);
                            }
                            f = (s.floatValue() * 0.55f) + 0.15f + (s.floatValue() * 0.3f);
                        }
                    }
                }
                if (f != -2.0f) {
                    ed7Var.X.h(f >= 0.0f && f < 1.0f);
                }
                if (!uc7Var.G.isEmpty()) {
                    invalidate();
                    break;
                }
                break;
            default:
                if (ed7Var.E <= 0.0f || ed7Var.h == null) {
                    canvas2 = canvas;
                } else {
                    ed7Var.n.reset();
                    float width = getWidth() / ed7Var.e.getWidth();
                    ed7Var.n.postScale(width, width);
                    ed7Var.f.setLocalMatrix(ed7Var.n);
                    ed7Var.h.setAlpha((int) (ed7Var.E * 255.0f));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), ed7Var.h);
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
                ed7 ed7Var = this.b;
                if (!ed7Var.g0 || ed7Var.h0) {
                    ArrayList arrayList = ed7Var.N;
                    ad7 ad7Var = ed7Var.K;
                    if (ed7Var.F.getWidth() > 0) {
                        int[] iArr = new int[2];
                        ed7Var.b(iArr);
                        ed7Var.X.setScaleX(ed7Var.W.getScaleX());
                        ed7Var.X.setScaleY(ed7Var.W.getScaleY());
                        int[] iArr2 = ed7Var.r0;
                        iArr2[0] = iArr[0];
                        iArr2[1] = iArr[1];
                        int measuredHeight = (ad7Var.getMeasuredHeight() - ed7Var.X.getHeight()) + (ed7Var.e0 != null ? bm.M(320.0f) : 0);
                        int M = bm.M(8.0f) + ed7Var.d.b;
                        int M2 = bm.M(arrayList.isEmpty() ? -6.0f : 48.0f);
                        ViewGroup viewGroup = ed7Var.Z;
                        int measuredHeight2 = M2 + (viewGroup == null ? 0 : viewGroup.getMeasuredHeight());
                        int measuredHeight3 = (ed7Var.G.getMeasuredHeight() - bm.M(8.0f)) - ed7Var.d.d;
                        if (iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = measuredHeight3 - measuredHeight2;
                        }
                        if (iArr[1] - measuredHeight < M) {
                            iArr[1] = M + measuredHeight;
                        }
                        if (ed7Var.W.getHeight() + iArr[1] + measuredHeight2 > measuredHeight3) {
                            iArr[1] = (measuredHeight3 - measuredHeight2) - ed7Var.W.getHeight();
                        }
                        ed7Var.X.setX(bm.M(6.0f) + (iArr[0] - (r11.getWidth() - ed7Var.X.l())));
                        ed7Var.X.setY(iArr[1]);
                        if (ed7Var.p0) {
                            iArr[0] = iArr[0] - (ed7Var.Y - ed7Var.W.l());
                        }
                        ad7Var.setX((bm.M(7.0f) + iArr[0]) - ad7Var.getMeasuredWidth());
                        if (ed7Var.g0) {
                            ft8.u(ad7Var.animate().translationY(((ed7Var.X.getHeight() + iArr[1]) - ad7Var.getMeasuredHeight()) - ad7Var.getTop()), cd2.V, 250L);
                        } else {
                            ad7Var.setY((ed7Var.X.getHeight() + iArr[1]) - ad7Var.getMeasuredHeight());
                        }
                        ViewGroup viewGroup2 = ed7Var.Z;
                        if (viewGroup2 != null) {
                            viewGroup2.setX((bm.M(7.0f) + iArr[0]) - ed7Var.Z.getMeasuredWidth());
                            ed7Var.Z.setY(iArr[1] + (arrayList.isEmpty() ? -bm.M(6.0f) : ed7Var.X.getHeight()));
                        }
                        FrameLayout frameLayout = ed7Var.d0;
                        if (frameLayout != null) {
                            frameLayout.setX(o40.d(6.0f, (ed7Var.X.l() + iArr[0]) - ed7Var.d0.getMeasuredWidth(), 0));
                            RectF rectF = ed7Var.l0;
                            if (rectF != null) {
                                FrameLayout frameLayout2 = ed7Var.d0;
                                float max = Math.max(ed7Var.d.b, rectF.top - frameLayout2.getMeasuredWidth());
                                ed7Var.c0 = max;
                                frameLayout2.setY(max);
                                wc7 wc7Var = ed7Var.e0;
                                if (wc7Var != null) {
                                    wc7Var.setY(Math.max(ed7Var.d.b, (ed7Var.l0.top - bm.M(24.0f)) - ed7Var.e0.getMeasuredHeight()));
                                }
                            } else {
                                float height = (ed7Var.X.getHeight() + iArr[1]) - ad7Var.getMeasuredHeight();
                                FrameLayout frameLayout3 = ed7Var.d0;
                                float max2 = Math.max(ed7Var.d.b, height - frameLayout3.getMeasuredHeight()) + bm.M(24.0f);
                                ed7Var.c0 = max2;
                                frameLayout3.setY(max2);
                                wc7 wc7Var2 = ed7Var.e0;
                                if (wc7Var2 != null) {
                                    wc7Var2.setY(Math.max(0.0f, (height - wc7Var2.getMeasuredHeight()) - ed7Var.c0));
                                }
                            }
                        }
                    }
                    ed7Var.g0 = true;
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
                ed7 ed7Var = this.b;
                em0.d(ed7Var.j0, ed7Var.F);
                ViewGroup viewGroup = ed7Var.Z;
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
