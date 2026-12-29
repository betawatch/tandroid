// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ge implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ge() {
        this.a = (byte) 8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((zz) this.b).c(null);
                break;
            case 1:
                ((g49) this.b).b(view);
                break;
            case 2:
                ((fe0) this.b).b.H();
                break;
            case 3:
                tn0 tn0Var = (tn0) this.b;
                ArrayList arrayList = tn0Var.c;
                arrayList.clear();
                for (View view2 = tn0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                viewTreeObserver.addOnPreDrawListener(w22Var.d4);
                w22Var.S0(true);
                break;
            case 7:
                ((or2) this.b).a();
                break;
            case 8:
                ex7.e().b((lx2) this.b, ex7.r4);
                break;
            case 9:
                ((sh7) this.b).run();
                break;
            case 10:
                ((n45) this.b).l.a();
                break;
            case 11:
                ((iu5) this.b).b.H();
                break;
            case 12:
                ((n58) this.b).f.H();
                break;
            case 13:
                an anVar = ((ge8) this.b).i;
                if (anVar != null) {
                    anVar.a();
                    break;
                }
                break;
            case 14:
                al9 al9Var = (al9) this.b;
                an anVar2 = al9Var.t;
                if (anVar2 != null) {
                    anVar2.a();
                }
                an anVar3 = al9Var.u;
                if (anVar3 != null) {
                    anVar3.a();
                    break;
                }
                break;
            case 15:
                qm9 qm9Var = (qm9) this.b;
                om9 om9Var = qm9Var.g0;
                if (om9Var != null) {
                    om9Var.b(qm9Var.c);
                    break;
                }
                break;
            case 16:
                tm9 tm9Var = (tm9) this.b;
                rm9 rm9Var = tm9Var.g0;
                if (rm9Var != null) {
                    rm9Var.b(tm9Var.c);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
                pla plaVar = (pla) this.b;
                plaVar.h.a();
                plaVar.n.a();
                break;
            case 19:
                break;
            case 20:
                ArrayList arrayList2 = ((h4b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    f4b f4bVar = (f4b) obj;
                    if (f4bVar.c) {
                        f4bVar.d.H();
                    }
                }
                break;
            default:
                cc7 cc7Var = (cc7) this.b;
                tjf tjfVar = (tjf) cc7Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) cc7Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) cc7Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) cc7Var.d).removeOnPreDrawListener(tjfVar);
                        }
                        cc7Var.d = null;
                    }
                    cc7Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(tjfVar);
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
                ((zz) this.b).b(null);
                break;
            case 1:
                ((g49) this.b).o(view);
                break;
            case 2:
                ((fe0) this.b).b.J();
                break;
            case 3:
                ((tn0) this.b).c.clear();
                break;
            case 4:
                o41 o41Var = (o41) this.b;
                o41Var.e.removeOnAttachStateChangeListener(this);
                o41Var.c(0L, false);
                break;
            case 5:
                we1 we1Var = (we1) this.b;
                ViewTreeObserver viewTreeObserver = we1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        we1Var.R = view.getViewTreeObserver();
                    }
                    we1Var.R.removeGlobalOnLayoutListener(we1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                w22 w22Var = (w22) this.b;
                viewTreeObserver2.removeOnPreDrawListener(w22Var.d4);
                w22Var.S0(false);
                break;
            case 7:
                ((or2) this.b).b();
                break;
            case 8:
                ex7.e().n((lx2) this.b, ex7.r4);
                break;
            case 9:
                break;
            case 10:
                ((n45) this.b).l.b();
                break;
            case 11:
                ((iu5) this.b).b.J();
                break;
            case 12:
                ((n58) this.b).f.J();
                break;
            case 13:
                an anVar = ((ge8) this.b).i;
                if (anVar != null) {
                    anVar.b();
                    break;
                }
                break;
            case 14:
                al9 al9Var = (al9) this.b;
                an anVar2 = al9Var.t;
                if (anVar2 != null) {
                    anVar2.b();
                }
                an anVar3 = al9Var.u;
                if (anVar3 != null) {
                    anVar3.a();
                    break;
                }
                break;
            case 15:
                qm9 qm9Var = (qm9) this.b;
                om9 om9Var = qm9Var.g0;
                if (om9Var != null) {
                    om9Var.o(qm9Var.c);
                    break;
                }
                break;
            case 16:
                tm9 tm9Var = (tm9) this.b;
                rm9 rm9Var = tm9Var.g0;
                if (rm9Var != null) {
                    rm9Var.o(tm9Var.c);
                    break;
                }
                break;
            case 17:
                view.removeCallbacks((Runnable) ((u8a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 18:
                pla plaVar = (pla) this.b;
                plaVar.h.b();
                plaVar.n.b();
                break;
            case 19:
                q0b q0bVar = (q0b) this.b;
                ViewTreeObserver viewTreeObserver3 = q0bVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        q0bVar.I = view.getViewTreeObserver();
                    }
                    q0bVar.I.removeGlobalOnLayoutListener(q0bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 20:
                ArrayList arrayList = ((h4b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((f4b) obj).a();
                }
                break;
            default:
                cc7 cc7Var = (cc7) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) cc7Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) cc7Var.d).removeOnPreDrawListener((tjf) cc7Var.c);
                    }
                    cc7Var.d = null;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ge(Object obj, byte b) {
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
