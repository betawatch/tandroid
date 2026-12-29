// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qz(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        byte b = this.a;
        int i2 = -1;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    ((xz) ((g0) obj).b).d();
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 1:
                w22 w22Var = ((rz) obj).b;
                DialogInterface.OnDismissListener onDismissListener = w22Var.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(w22Var);
                }
                try {
                    w22Var.d();
                    break;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 2:
                t00 t00Var = (t00) obj;
                t00Var.b2.setTranslationX(t00Var.a2.getAnimatedWidth() + nm.M(28.0f));
                break;
            case 3:
                ((l10) obj).onBackPressed();
                break;
            case 4:
                tm4 tm4Var = (tm4) obj;
                ((Context) tm4Var.c).unregisterReceiver((o10) tm4Var.d);
                break;
            case 5:
                o10 o10Var = (o10) obj;
                if (o10Var.c.b) {
                    o10Var.a.a.y1(3, false);
                    break;
                }
                break;
            case 6:
                ((t10) obj).q();
                break;
            case 7:
                ((i40) obj).n.q1.setVisibility(8);
                break;
            case 8:
                df6 df6Var = (df6) obj;
                df6Var.getClass();
                if (Thread.currentThread() == df6Var.b) {
                    df6Var.e(-1, new jz((byte) 5));
                    break;
                }
                break;
            case 9:
                ((b90) ((c90) obj).d).z();
                break;
            case 10:
                de0 de0Var = (de0) obj;
                if (!de0Var.x) {
                    de0Var.x = true;
                    l4a.d(new d(de0Var, (byte) 13));
                    break;
                }
                break;
            case 11:
                cf0 cf0Var = (cf0) obj;
                cf0Var.b.j3.O(true);
                cf0Var.h0(true);
                break;
            case 12:
                hg0 hg0Var = (hg0) obj;
                new b9b(hg0Var.getContext(), hg0Var.b).show();
                break;
            case 13:
                xm0 xm0Var = (xm0) obj;
                xm0Var.o = true;
                xm0Var.d.invalidate();
                break;
            case 14:
                wm0 wm0Var = (wm0) obj;
                if (!wm0Var.a) {
                    xm0 xm0Var2 = wm0Var.d;
                    Bitmap[] bitmapArr = xm0Var2.g;
                    Canvas[] canvasArr = xm0Var2.h;
                    xm0Var2.g = xm0Var2.f;
                    xm0Var2.h = xm0Var2.i;
                    xm0Var2.f = bitmapArr;
                    xm0Var2.i = canvasArr;
                    xm0Var2.k = false;
                    u91 u91Var = xm0Var2.d;
                    if (u91Var != null) {
                        u91Var.invalidate();
                        break;
                    }
                }
                break;
            case 15:
                tn0 tn0Var = ((yn0) obj).t;
                if (tn0Var != null) {
                    tn0Var.d();
                    break;
                }
                break;
            case 16:
                tn0 tn0Var2 = (tn0) obj;
                tn0Var2.o = (Bitmap) tn0Var2.n.c;
                tn0Var2.d();
                break;
            case 17:
                do0 do0Var = (do0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < do0Var.a.getChildCount()) {
                        View childAt = do0Var.a.getChildAt(i3);
                        do0Var.a.getClass();
                        int U = RecyclerView.U(childAt);
                        if (U < 0) {
                            i3++;
                            i2 = U;
                        } else {
                            i = childAt.getTop();
                            i2 = U;
                        }
                    } else {
                        i = 0;
                    }
                }
                do0Var.a.j3.O(true);
                xa xaVar = do0Var.a;
                if (i2 < 0) {
                    xaVar.i3.g1(0, 0);
                    break;
                } else {
                    xaVar.i3.g1(i2, i);
                    break;
                }
            case 18:
                eb ebVar = ((do0) ((co0) obj).c).f;
                if (ebVar != null) {
                    ebVar.d();
                    break;
                }
                break;
            case 19:
                ((rp0) obj).a(null);
                break;
            case 20:
                ((up0) obj).a(null);
                break;
            case 21:
                ((ca5) obj).a(Collections.EMPTY_LIST);
                break;
            case 22:
                ((er0) obj).invalidateSelf();
                break;
            case 23:
                ((fr0) obj).invalidateSelf();
                break;
            case 24:
                ((hr0) obj).d();
                break;
            case 25:
                ur0 ur0Var = (ur0) obj;
                nm.r(ur0Var.e0);
                ur0Var.Q = false;
                ur0Var.invalidate();
                break;
            case 26:
                ((tr0) obj).invalidateSelf();
                break;
            case 27:
                bt0 bt0Var = (bt0) obj;
                dqa dqaVar = bt0Var.J;
                jfb jfbVar = bt0Var.a;
                dqaVar.a(jfbVar == null ? "" : jfbVar.E);
                break;
            case 28:
                ((lt0) obj).g();
                break;
            default:
                ((mt0) obj).c();
                break;
        }
    }
}
