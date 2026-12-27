// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f00(Object obj, byte b) {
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
                    ((m00) ((g0) obj).b).d();
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                t42 t42Var = ((g00) obj).b;
                DialogInterface.OnDismissListener onDismissListener = t42Var.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(t42Var);
                }
                try {
                    t42Var.d();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 2:
                i10 i10Var = (i10) obj;
                i10Var.b2.setTranslationX(i10Var.a2.getAnimatedWidth() + an.M(28.0f));
                break;
            case 3:
                ((a20) obj).onBackPressed();
                break;
            case 4:
                mq4 mq4Var = (mq4) obj;
                ((Context) mq4Var.b).unregisterReceiver((d20) mq4Var.c);
                break;
            case 5:
                d20 d20Var = (d20) obj;
                if (d20Var.c.a) {
                    d20Var.a.a.y1(3, false);
                    break;
                }
                break;
            case 6:
                ((i20) obj).q();
                break;
            case 7:
                ((x40) obj).n.q1.setVisibility(8);
                break;
            case 8:
                el6 el6Var = (el6) obj;
                el6Var.getClass();
                if (Thread.currentThread() == el6Var.b) {
                    el6Var.e(-1, new yz((byte) 5));
                    break;
                }
                break;
            case 9:
                ((r90) ((s90) obj).d).r();
                break;
            case 10:
                ve0 ve0Var = (ve0) obj;
                if (!ve0Var.x) {
                    ve0Var.x = true;
                    ica.d(new d(ve0Var, (byte) 13));
                    break;
                }
                break;
            case 11:
                vf0 vf0Var = (vf0) obj;
                vf0Var.b.j3.O(true);
                vf0Var.h0(true);
                break;
            case 12:
                ah0 ah0Var = (ah0) obj;
                new mib(ah0Var.getContext(), ah0Var.b).show();
                break;
            case 13:
                tn0 tn0Var = (tn0) obj;
                tn0Var.o = true;
                tn0Var.d.invalidate();
                break;
            case 14:
                sn0 sn0Var = (sn0) obj;
                if (!sn0Var.a) {
                    tn0 tn0Var2 = sn0Var.d;
                    Bitmap[] bitmapArr = tn0Var2.g;
                    Canvas[] canvasArr = tn0Var2.h;
                    tn0Var2.g = tn0Var2.f;
                    tn0Var2.h = tn0Var2.i;
                    tn0Var2.f = bitmapArr;
                    tn0Var2.i = canvasArr;
                    tn0Var2.k = false;
                    ya1 ya1Var = tn0Var2.d;
                    if (ya1Var != null) {
                        ya1Var.invalidate();
                        break;
                    }
                }
                break;
            case 15:
                po0 po0Var = ((uo0) obj).t;
                if (po0Var != null) {
                    po0Var.d();
                    break;
                }
                break;
            case 16:
                po0 po0Var2 = (po0) obj;
                po0Var2.o = (Bitmap) po0Var2.n.c;
                po0Var2.d();
                break;
            case 17:
                zo0 zo0Var = (zo0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < zo0Var.a.getChildCount()) {
                        View childAt = zo0Var.a.getChildAt(i3);
                        zo0Var.a.getClass();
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
                zo0Var.a.j3.O(true);
                za zaVar = zo0Var.a;
                if (i2 < 0) {
                    zaVar.i3.g1(0, 0);
                    break;
                } else {
                    zaVar.i3.g1(i2, i);
                    break;
                }
            case 18:
                gb gbVar = ((zo0) ((yo0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    break;
                }
                break;
            case 19:
                ((oq0) obj).a(null);
                break;
            case 20:
                ((rq0) obj).a(null);
                break;
            case 21:
                ((ee5) obj).a(Collections.EMPTY_LIST);
                break;
            case 22:
                ((cs0) obj).invalidateSelf();
                break;
            case 23:
                ((ds0) obj).invalidateSelf();
                break;
            case 24:
                ((fs0) obj).d();
                break;
            case 25:
                ss0 ss0Var = (ss0) obj;
                an.r(ss0Var.e0);
                ss0Var.Q = false;
                ss0Var.invalidate();
                break;
            case 26:
                ((rs0) obj).invalidateSelf();
                break;
            case 27:
                yt0 yt0Var = (yt0) obj;
                tya tyaVar = yt0Var.J;
                zob zobVar = yt0Var.a;
                tyaVar.a(zobVar == null ? "" : zobVar.E);
                break;
            case 28:
                ((ju0) obj).f();
                break;
            default:
                ((ku0) obj).c();
                break;
        }
    }
}
