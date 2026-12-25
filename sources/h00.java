// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class h00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h00(Object obj, byte b) {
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
                    ((o00) ((g0) obj).b).d();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                y42 y42Var = ((i00) obj).b;
                DialogInterface.OnDismissListener onDismissListener = y42Var.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(y42Var);
                }
                try {
                    y42Var.d();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 2:
                k10 k10Var = (k10) obj;
                k10Var.b2.setTranslationX(k10Var.a2.getAnimatedWidth() + cn.M(28.0f));
                break;
            case 3:
                ((c20) obj).onBackPressed();
                break;
            case 4:
                tq4 tq4Var = (tq4) obj;
                ((Context) tq4Var.b).unregisterReceiver((f20) tq4Var.c);
                break;
            case 5:
                f20 f20Var = (f20) obj;
                if (f20Var.c.a) {
                    f20Var.a.a.y1(3, false);
                    break;
                }
                break;
            case 6:
                ((k20) obj).q();
                break;
            case 7:
                ((z40) obj).n.q1.setVisibility(8);
                break;
            case 8:
                il6 il6Var = (il6) obj;
                il6Var.getClass();
                if (Thread.currentThread() == il6Var.b) {
                    il6Var.e(-1, new a00((byte) 5));
                    break;
                }
                break;
            case 9:
                ((t90) ((u90) obj).d).l();
                break;
            case 10:
                xe0 xe0Var = (xe0) obj;
                if (!xe0Var.x) {
                    xe0Var.x = true;
                    qba.d(new c(xe0Var, (byte) 13));
                    break;
                }
                break;
            case 11:
                xf0 xf0Var = (xf0) obj;
                xf0Var.b.j3.O(true);
                xf0Var.g0(true);
                break;
            case 12:
                dh0 dh0Var = (dh0) obj;
                new uhb(dh0Var.getContext(), dh0Var.b).show();
                break;
            case 13:
                wn0 wn0Var = (wn0) obj;
                wn0Var.o = true;
                wn0Var.d.invalidate();
                break;
            case 14:
                vn0 vn0Var = (vn0) obj;
                if (!vn0Var.a) {
                    wn0 wn0Var2 = vn0Var.d;
                    Bitmap[] bitmapArr = wn0Var2.g;
                    Canvas[] canvasArr = wn0Var2.h;
                    wn0Var2.g = wn0Var2.f;
                    wn0Var2.h = wn0Var2.i;
                    wn0Var2.f = bitmapArr;
                    wn0Var2.i = canvasArr;
                    wn0Var2.k = false;
                    cb1 cb1Var = wn0Var2.d;
                    if (cb1Var != null) {
                        cb1Var.invalidate();
                        break;
                    }
                }
                break;
            case 15:
                so0 so0Var = ((xo0) obj).t;
                if (so0Var != null) {
                    so0Var.d();
                    break;
                }
                break;
            case 16:
                so0 so0Var2 = (so0) obj;
                so0Var2.o = (Bitmap) so0Var2.n.c;
                so0Var2.d();
                break;
            case 17:
                cp0 cp0Var = (cp0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < cp0Var.a.getChildCount()) {
                        View childAt = cp0Var.a.getChildAt(i3);
                        cp0Var.a.getClass();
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
                cp0Var.a.j3.O(true);
                za zaVar = cp0Var.a;
                if (i2 < 0) {
                    zaVar.i3.g1(0, 0);
                    break;
                } else {
                    zaVar.i3.g1(i2, i);
                    break;
                }
            case 18:
                gb gbVar = ((cp0) ((bp0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    break;
                }
                break;
            case 19:
                ((rq0) obj).a(null);
                break;
            case 20:
                ((uq0) obj).a(null);
                break;
            case 21:
                ((fe5) obj).a(Collections.EMPTY_LIST);
                break;
            case 22:
                ((gs0) obj).invalidateSelf();
                break;
            case 23:
                ((hs0) obj).invalidateSelf();
                break;
            case 24:
                ((js0) obj).d();
                break;
            case 25:
                ws0 ws0Var = (ws0) obj;
                cn.r(ws0Var.e0);
                ws0Var.Q = false;
                ws0Var.invalidate();
                break;
            case 26:
                ((vs0) obj).invalidateSelf();
                break;
            case 27:
                cu0 cu0Var = (cu0) obj;
                cya cyaVar = cu0Var.J;
                hob hobVar = cu0Var.a;
                cyaVar.a(hobVar == null ? "" : hobVar.E);
                break;
            case 28:
                ((nu0) obj).f();
                break;
            default:
                ((ou0) obj).c();
                break;
        }
    }
}
