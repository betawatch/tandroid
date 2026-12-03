// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ed implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ed() {
        this.a = (byte) 8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((yy) this.b).c(null);
                break;
            case 1:
                ((hz8) this.b).b(view);
                break;
            case 2:
                ((dd0) this.b).b.I();
                break;
            case 3:
                qm0 qm0Var = (qm0) this.b;
                ArrayList arrayList = qm0Var.c;
                arrayList.clear();
                for (View view2 = qm0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                w22 w22Var = (w22) this.b;
                viewTreeObserver.addOnPreDrawListener(w22Var.a4);
                w22Var.S0(true);
                break;
            case 7:
                ((hr2) this.b).a();
                break;
            case 8:
                ds7.e().b((kx2) this.b, ds7.l4);
                break;
            case 9:
                ((ge7) this.b).run();
                break;
            case 10:
                ((x05) this.b).l.a();
                break;
            case 11:
                ((kr5) this.b).b.I();
                break;
            case 12:
                ((xz7) this.b).f.I();
                break;
            case 13:
                bm bmVar = ((a98) this.b).i;
                if (bmVar != null) {
                    bmVar.a();
                    break;
                }
                break;
            case 14:
                jg9 jg9Var = (jg9) this.b;
                bm bmVar2 = jg9Var.t;
                if (bmVar2 != null) {
                    bmVar2.a();
                }
                bm bmVar3 = jg9Var.u;
                if (bmVar3 != null) {
                    bmVar3.a();
                    break;
                }
                break;
            case 15:
                di9 di9Var = (di9) this.b;
                bi9 bi9Var = di9Var.b0;
                if (bi9Var != null) {
                    bi9Var.b(di9Var.c);
                    break;
                }
                break;
            case 16:
                ji9 ji9Var = (ji9) this.b;
                hi9 hi9Var = ji9Var.b0;
                if (hi9Var != null) {
                    hi9Var.b(ji9Var.c);
                    break;
                }
                break;
            case 17:
                mi9 mi9Var = (mi9) this.b;
                ki9 ki9Var = mi9Var.b0;
                if (ki9Var != null) {
                    ki9Var.b(mi9Var.c);
                    break;
                }
                break;
            case 18:
                break;
            case 19:
                aha ahaVar = (aha) this.b;
                ahaVar.h.a();
                ahaVar.n.a();
                break;
            case 20:
                break;
            case 21:
                ArrayList arrayList2 = ((b0b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    zza zzaVar = (zza) obj;
                    if (zzaVar.c) {
                        zzaVar.d.I();
                    }
                }
                break;
            default:
                xs9 xs9Var = (xs9) this.b;
                yoc yocVar = (yoc) xs9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) xs9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) xs9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) xs9Var.d).removeOnPreDrawListener(yocVar);
                        }
                        xs9Var.d = null;
                    }
                    xs9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(yocVar);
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
                ((yy) this.b).b(null);
                break;
            case 1:
                ((hz8) this.b).o(view);
                break;
            case 2:
                ((dd0) this.b).b.K();
                break;
            case 3:
                ((qm0) this.b).c.clear();
                break;
            case 4:
                t31 t31Var = (t31) this.b;
                t31Var.e.removeOnAttachStateChangeListener(this);
                t31Var.c(0L, false);
                break;
            case 5:
                fe1 fe1Var = (fe1) this.b;
                ViewTreeObserver viewTreeObserver = fe1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        fe1Var.O = view.getViewTreeObserver();
                    }
                    fe1Var.O.removeGlobalOnLayoutListener(fe1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                w22 w22Var = (w22) this.b;
                viewTreeObserver2.removeOnPreDrawListener(w22Var.a4);
                w22Var.S0(false);
                break;
            case 7:
                ((hr2) this.b).b();
                break;
            case 8:
                ds7.e().n((kx2) this.b, ds7.l4);
                break;
            case 9:
                break;
            case 10:
                ((x05) this.b).l.b();
                break;
            case 11:
                ((kr5) this.b).b.K();
                break;
            case 12:
                ((xz7) this.b).f.K();
                break;
            case 13:
                bm bmVar = ((a98) this.b).i;
                if (bmVar != null) {
                    bmVar.b();
                    break;
                }
                break;
            case 14:
                jg9 jg9Var = (jg9) this.b;
                bm bmVar2 = jg9Var.t;
                if (bmVar2 != null) {
                    bmVar2.b();
                }
                bm bmVar3 = jg9Var.u;
                if (bmVar3 != null) {
                    bmVar3.a();
                    break;
                }
                break;
            case 15:
                di9 di9Var = (di9) this.b;
                bi9 bi9Var = di9Var.b0;
                if (bi9Var != null) {
                    bi9Var.o(di9Var.c);
                    break;
                }
                break;
            case 16:
                ji9 ji9Var = (ji9) this.b;
                hi9 hi9Var = ji9Var.b0;
                if (hi9Var != null) {
                    hi9Var.o(ji9Var.c);
                    break;
                }
                break;
            case 17:
                mi9 mi9Var = (mi9) this.b;
                ki9 ki9Var = mi9Var.b0;
                if (ki9Var != null) {
                    ki9Var.o(mi9Var.c);
                    break;
                }
                break;
            case 18:
                view.removeCallbacks((Runnable) ((c4a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 19:
                aha ahaVar = (aha) this.b;
                ahaVar.h.b();
                ahaVar.n.b();
                break;
            case 20:
                mwa mwaVar = (mwa) this.b;
                ViewTreeObserver viewTreeObserver3 = mwaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        mwaVar.F = view.getViewTreeObserver();
                    }
                    mwaVar.F.removeGlobalOnLayoutListener(mwaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 21:
                ArrayList arrayList = ((b0b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((zza) obj).a();
                }
                break;
            default:
                xs9 xs9Var = (xs9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) xs9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) xs9Var.d).removeOnPreDrawListener((yoc) xs9Var.c);
                    }
                    xs9Var.d = null;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ed(Object obj, byte b) {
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
