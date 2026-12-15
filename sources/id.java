// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class id implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ id() {
        this.a = (byte) 8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((jz) this.b).c(null);
                break;
            case 1:
                ((a39) this.b).b(view);
                break;
            case 2:
                ((pd0) this.b).b.I();
                break;
            case 3:
                cn0 cn0Var = (cn0) this.b;
                ArrayList arrayList = cn0Var.c;
                arrayList.clear();
                for (View view2 = cn0Var.b; view2 != null; view2 = (View) view2.getParent()) {
                    arrayList.add(0, view2);
                    if (!(view2.getParent() instanceof View)) {
                        break;
                    }
                }
                break;
            case 4:
            case 5:
                break;
            case 6:
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                b32 b32Var = (b32) this.b;
                viewTreeObserver.addOnPreDrawListener(b32Var.a4);
                b32Var.S0(true);
                break;
            case 7:
                ((cs2) this.b).a();
                break;
            case 8:
                ov7.e().b((dy2) this.b, ov7.n4);
                break;
            case 9:
                ((qg7) this.b).run();
                break;
            case 10:
                ((e35) this.b).l.a();
                break;
            case 11:
                ((yt5) this.b).b.I();
                break;
            case 12:
                ((i38) this.b).f.I();
                break;
            case 13:
                om omVar = ((oc8) this.b).i;
                if (omVar != null) {
                    omVar.a();
                    break;
                }
                break;
            case 14:
                wj9 wj9Var = (wj9) this.b;
                om omVar2 = wj9Var.t;
                if (omVar2 != null) {
                    omVar2.a();
                }
                om omVar3 = wj9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    break;
                }
                break;
            case 15:
                pl9 pl9Var = (pl9) this.b;
                nl9 nl9Var = pl9Var.d0;
                if (nl9Var != null) {
                    nl9Var.b(pl9Var.c);
                    break;
                }
                break;
            case 16:
                sl9 sl9Var = (sl9) this.b;
                ql9 ql9Var = sl9Var.d0;
                if (ql9Var != null) {
                    ql9Var.b(sl9Var.c);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
                rka rkaVar = (rka) this.b;
                rkaVar.h.a();
                rkaVar.n.a();
                break;
            case 19:
                break;
            case 20:
                ArrayList arrayList2 = ((a4b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    y3b y3bVar = (y3b) obj;
                    if (y3bVar.c) {
                        y3bVar.d.I();
                    }
                }
                break;
            default:
                ym9 ym9Var = (ym9) this.b;
                ysc yscVar = (ysc) ym9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) ym9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) ym9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) ym9Var.d).removeOnPreDrawListener(yscVar);
                        }
                        ym9Var.d = null;
                    }
                    ym9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(yscVar);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((jz) this.b).b(null);
                break;
            case 1:
                ((a39) this.b).o(view);
                break;
            case 2:
                ((pd0) this.b).b.K();
                break;
            case 3:
                ((cn0) this.b).c.clear();
                break;
            case 4:
                e41 e41Var = (e41) this.b;
                e41Var.e.removeOnAttachStateChangeListener(this);
                e41Var.c(0L, false);
                break;
            case 5:
                te1 te1Var = (te1) this.b;
                ViewTreeObserver viewTreeObserver = te1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        te1Var.O = view.getViewTreeObserver();
                    }
                    te1Var.O.removeGlobalOnLayoutListener(te1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                b32 b32Var = (b32) this.b;
                viewTreeObserver2.removeOnPreDrawListener(b32Var.a4);
                b32Var.S0(false);
                break;
            case 7:
                ((cs2) this.b).b();
                break;
            case 8:
                ov7.e().n((dy2) this.b, ov7.n4);
                break;
            case 9:
                break;
            case 10:
                ((e35) this.b).l.b();
                break;
            case 11:
                ((yt5) this.b).b.K();
                break;
            case 12:
                ((i38) this.b).f.K();
                break;
            case 13:
                om omVar = ((oc8) this.b).i;
                if (omVar != null) {
                    omVar.b();
                    break;
                }
                break;
            case 14:
                wj9 wj9Var = (wj9) this.b;
                om omVar2 = wj9Var.t;
                if (omVar2 != null) {
                    omVar2.b();
                }
                om omVar3 = wj9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    break;
                }
                break;
            case 15:
                pl9 pl9Var = (pl9) this.b;
                nl9 nl9Var = pl9Var.d0;
                if (nl9Var != null) {
                    nl9Var.o(pl9Var.c);
                    break;
                }
                break;
            case 16:
                sl9 sl9Var = (sl9) this.b;
                ql9 ql9Var = sl9Var.d0;
                if (ql9Var != null) {
                    ql9Var.o(sl9Var.c);
                    break;
                }
                break;
            case 17:
                view.removeCallbacks((Runnable) ((n7a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 18:
                rka rkaVar = (rka) this.b;
                rkaVar.h.b();
                rkaVar.n.b();
                break;
            case 19:
                j0b j0bVar = (j0b) this.b;
                ViewTreeObserver viewTreeObserver3 = j0bVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        j0bVar.F = view.getViewTreeObserver();
                    }
                    j0bVar.F.removeGlobalOnLayoutListener(j0bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 20:
                ArrayList arrayList = ((a4b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((y3b) obj).a();
                }
                break;
            default:
                ym9 ym9Var = (ym9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) ym9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) ym9Var.d).removeOnPreDrawListener((ysc) ym9Var.c);
                    }
                    ym9Var.d = null;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ id(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }

    private final void e(View view) {
    }
}
