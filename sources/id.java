// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                ((g39) this.b).b(view);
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
                uv7.e().b((dy2) this.b, uv7.n4);
                break;
            case 9:
                ((wg7) this.b).run();
                break;
            case 10:
                ((j35) this.b).l.a();
                break;
            case 11:
                ((du5) this.b).b.I();
                break;
            case 12:
                ((p38) this.b).f.I();
                break;
            case 13:
                om omVar = ((uc8) this.b).i;
                if (omVar != null) {
                    omVar.a();
                    break;
                }
                break;
            case 14:
                ck9 ck9Var = (ck9) this.b;
                om omVar2 = ck9Var.t;
                if (omVar2 != null) {
                    omVar2.a();
                }
                om omVar3 = ck9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    break;
                }
                break;
            case 15:
                vl9 vl9Var = (vl9) this.b;
                tl9 tl9Var = vl9Var.d0;
                if (tl9Var != null) {
                    tl9Var.b(vl9Var.c);
                    break;
                }
                break;
            case 16:
                yl9 yl9Var = (yl9) this.b;
                wl9 wl9Var = yl9Var.d0;
                if (wl9Var != null) {
                    wl9Var.b(yl9Var.c);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
                xka xkaVar = (xka) this.b;
                xkaVar.h.a();
                xkaVar.n.a();
                break;
            case 19:
                break;
            case 20:
                ArrayList arrayList2 = ((g4b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    e4b e4bVar = (e4b) obj;
                    if (e4bVar.c) {
                        e4bVar.d.I();
                    }
                }
                break;
            default:
                en9 en9Var = (en9) this.b;
                ktc ktcVar = (ktc) en9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) en9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) en9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) en9Var.d).removeOnPreDrawListener(ktcVar);
                        }
                        en9Var.d = null;
                    }
                    en9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(ktcVar);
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
                ((g39) this.b).o(view);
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
                uv7.e().n((dy2) this.b, uv7.n4);
                break;
            case 9:
                break;
            case 10:
                ((j35) this.b).l.b();
                break;
            case 11:
                ((du5) this.b).b.K();
                break;
            case 12:
                ((p38) this.b).f.K();
                break;
            case 13:
                om omVar = ((uc8) this.b).i;
                if (omVar != null) {
                    omVar.b();
                    break;
                }
                break;
            case 14:
                ck9 ck9Var = (ck9) this.b;
                om omVar2 = ck9Var.t;
                if (omVar2 != null) {
                    omVar2.b();
                }
                om omVar3 = ck9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    break;
                }
                break;
            case 15:
                vl9 vl9Var = (vl9) this.b;
                tl9 tl9Var = vl9Var.d0;
                if (tl9Var != null) {
                    tl9Var.o(vl9Var.c);
                    break;
                }
                break;
            case 16:
                yl9 yl9Var = (yl9) this.b;
                wl9 wl9Var = yl9Var.d0;
                if (wl9Var != null) {
                    wl9Var.o(yl9Var.c);
                    break;
                }
                break;
            case 17:
                view.removeCallbacks((Runnable) ((t7a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 18:
                xka xkaVar = (xka) this.b;
                xkaVar.h.b();
                xkaVar.n.b();
                break;
            case 19:
                p0b p0bVar = (p0b) this.b;
                ViewTreeObserver viewTreeObserver3 = p0bVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        p0bVar.F = view.getViewTreeObserver();
                    }
                    p0bVar.F.removeGlobalOnLayoutListener(p0bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 20:
                ArrayList arrayList = ((g4b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((e4b) obj).a();
                }
                break;
            default:
                en9 en9Var = (en9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) en9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) en9Var.d).removeOnPreDrawListener((ktc) en9Var.c);
                    }
                    en9Var.d = null;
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
