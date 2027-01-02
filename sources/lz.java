// default package

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lz(Object obj, byte b) {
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
                    ((sz) ((g0) obj).b).d();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 1:
                f12 f12Var = ((mz) obj).b;
                DialogInterface.OnDismissListener onDismissListener = f12Var.U;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(f12Var);
                }
                try {
                    f12Var.d();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 2:
                o00 o00Var = (o00) obj;
                o00Var.b2.setTranslationX(o00Var.a2.getAnimatedWidth() + pm.M(28.0f));
                break;
            case 3:
                ((f10) obj).onBackPressed();
                break;
            case 4:
                mi4 mi4Var = (mi4) obj;
                ((Context) mi4Var.c).unregisterReceiver((i10) mi4Var.d);
                break;
            case 5:
                i10 i10Var = (i10) obj;
                if (i10Var.c.b) {
                    i10Var.a.a.y1(3, false);
                    break;
                }
                break;
            case 6:
                ((n10) obj).q();
                break;
            case 7:
                ((d40) ((c40) obj).r).q1.setVisibility(8);
                break;
            case 8:
                m96 m96Var = (m96) obj;
                m96Var.getClass();
                if (Thread.currentThread() == m96Var.b) {
                    m96Var.e(-1, new ez((byte) 5));
                    break;
                }
                break;
            case 9:
                ((v80) ((w80) obj).d).J();
                break;
            case 10:
                xd0 xd0Var = (xd0) obj;
                if (!xd0Var.x) {
                    xd0Var.x = true;
                    fu9.d(new d(xd0Var, (byte) 13));
                    break;
                }
                break;
            case 11:
                we0 we0Var = (we0) obj;
                we0Var.b.j3.O(true);
                we0Var.e0(true);
                break;
            case 12:
                ag0 ag0Var = (ag0) obj;
                new exa(ag0Var.getContext(), ag0Var.b).show();
                break;
            case 13:
                om0 om0Var = (om0) obj;
                om0Var.o = true;
                om0Var.d.invalidate();
                break;
            case 14:
                nm0 nm0Var = (nm0) obj;
                if (!nm0Var.a) {
                    om0 om0Var2 = nm0Var.d;
                    Bitmap[] bitmapArr = om0Var2.g;
                    Canvas[] canvasArr = om0Var2.h;
                    om0Var2.g = om0Var2.f;
                    om0Var2.h = om0Var2.i;
                    om0Var2.f = bitmapArr;
                    om0Var2.i = canvasArr;
                    om0Var2.k = false;
                    c91 c91Var = om0Var2.d;
                    if (c91Var != null) {
                        c91Var.invalidate();
                        break;
                    }
                }
                break;
            case 15:
                kn0 kn0Var = ((pn0) obj).t;
                if (kn0Var != null) {
                    kn0Var.d();
                    break;
                }
                break;
            case 16:
                kn0 kn0Var2 = (kn0) obj;
                kn0Var2.o = (Bitmap) kn0Var2.n.c;
                kn0Var2.d();
                break;
            case 17:
                un0 un0Var = (un0) obj;
                int i3 = 0;
                while (true) {
                    if (i3 < un0Var.a.getChildCount()) {
                        View childAt = un0Var.a.getChildAt(i3);
                        un0Var.a.getClass();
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
                un0Var.a.j3.O(true);
                za zaVar = un0Var.a;
                if (i2 < 0) {
                    zaVar.i3.g1(0, 0);
                    break;
                } else {
                    zaVar.i3.g1(i2, i);
                    break;
                }
            case 18:
                gb gbVar = ((un0) ((tn0) obj).c).f;
                if (gbVar != null) {
                    gbVar.d();
                    break;
                }
                break;
            case 19:
                ((hp0) obj).a(null);
                break;
            case 20:
                ((kp0) obj).a(null);
                break;
            case 21:
                ((m55) obj).a(Collections.EMPTY_LIST);
                break;
            case 22:
                ((tq0) obj).invalidateSelf();
                break;
            case 23:
                ((uq0) obj).invalidateSelf();
                break;
            case 24:
                ((wq0) obj).d();
                break;
            case 25:
                jr0 jr0Var = (jr0) obj;
                pm.r(jr0Var.e0);
                jr0Var.Q = false;
                jr0Var.invalidate();
                break;
            case 26:
                ((ir0) obj).invalidateSelf();
                break;
            case 27:
                ns0 ns0Var = (ns0) obj;
                bfa bfaVar = ns0Var.J;
                a3b a3bVar = ns0Var.a;
                bfaVar.a(a3bVar == null ? "" : a3bVar.E);
                break;
            case 28:
                ((xs0) obj).f();
                break;
            default:
                ((ys0) obj).c();
                break;
        }
    }
}
