// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a00(Object obj, byte b) {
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
                k00 k00Var = (k00) obj;
                k00Var.b2.setTranslationX(k00Var.a2.getAnimatedWidth() + cm.M(28.0f));
                break;
            case 1:
                ((c10) obj).onBackPressed();
                break;
            case 2:
                pp4 pp4Var = (pp4) obj;
                ((Context) pp4Var.b).unregisterReceiver((f10) pp4Var.c);
                break;
            case 3:
                f10 f10Var = (f10) obj;
                if (f10Var.c.a) {
                    f10Var.a.a.y1(3, false);
                    break;
                }
                break;
            case 4:
                ((k10) obj).o();
                break;
            case 5:
                ((y30) obj).n.q1.setVisibility(8);
                break;
            case 6:
                bk6 bk6Var = (bk6) obj;
                bk6Var.getClass();
                if (Thread.currentThread() == bk6Var.b) {
                    bk6Var.e(-1, new xz((byte) 4));
                    break;
                }
                break;
            case 7:
                ((t80) ((u80) obj).d).j();
                break;
            case 8:
                xd0 xd0Var = (xd0) obj;
                if (!xd0Var.x) {
                    xd0Var.x = true;
                    cba.d(new c(xd0Var, (byte) 13));
                    break;
                }
                break;
            case 9:
                xe0 xe0Var = (xe0) obj;
                xe0Var.b.k3.O(true);
                xe0Var.g0(true);
                break;
            case 10:
                cg0 cg0Var = (cg0) obj;
                new vgb(cg0Var.getContext(), cg0Var.b).show();
                break;
            case 11:
                wm0 wm0Var = (wm0) obj;
                wm0Var.o = true;
                wm0Var.d.invalidate();
                break;
            case 12:
                vm0 vm0Var = (vm0) obj;
                if (!vm0Var.a) {
                    wm0 wm0Var2 = vm0Var.d;
                    Bitmap[] bitmapArr = wm0Var2.g;
                    Canvas[] canvasArr = wm0Var2.h;
                    wm0Var2.g = wm0Var2.f;
                    wm0Var2.h = wm0Var2.i;
                    wm0Var2.f = bitmapArr;
                    wm0Var2.i = canvasArr;
                    wm0Var2.k = false;
                    ea1 ea1Var = wm0Var2.d;
                    if (ea1Var != null) {
                        ea1Var.invalidate();
                        break;
                    }
                }
                break;
            case 13:
                tn0 tn0Var = ((yn0) obj).t;
                if (tn0Var != null) {
                    tn0Var.d();
                    break;
                }
                break;
            case 14:
                tn0 tn0Var2 = (tn0) obj;
                tn0Var2.o = (Bitmap) tn0Var2.n.c;
                tn0Var2.d();
                break;
            case 15:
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
                do0Var.a.k3.O(true);
                za zaVar = do0Var.a;
                if (i2 < 0) {
                    zaVar.j3.g1(0, 0);
                    break;
                } else {
                    zaVar.j3.g1(i2, i);
                    break;
                }
            case 16:
                gb gbVar = ((do0) ((co0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    break;
                }
                break;
            case 17:
                ((sp0) obj).a(null);
                break;
            case 18:
                ((vp0) obj).a(null);
                break;
            case 19:
                ((cd5) obj).a(Collections.EMPTY_LIST);
                break;
            case 20:
                ((hr0) obj).invalidateSelf();
                break;
            case 21:
                ((ir0) obj).invalidateSelf();
                break;
            case 22:
                ((kr0) obj).d();
                break;
            case 23:
                xr0 xr0Var = (xr0) obj;
                cm.r(xr0Var.e0);
                xr0Var.Q = false;
                xr0Var.invalidate();
                break;
            case 24:
                ((wr0) obj).invalidateSelf();
                break;
            case 25:
                dt0 dt0Var = (dt0) obj;
                lxa lxaVar = dt0Var.J;
                inb inbVar = dt0Var.a;
                lxaVar.a(inbVar == null ? "" : inbVar.E);
                break;
            case 26:
                ((ot0) obj).f();
                break;
            case 27:
            case 28:
                ((pt0) obj).c();
                break;
            default:
                ((qt0) obj).a();
                break;
        }
    }
}
