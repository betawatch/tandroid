// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ke implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ ke() {
        this.a = (byte) 8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((o00) this.b).c(null);
                break;
            case 1:
                ((ja9) this.b).b(view);
                break;
            case 2:
                ((ye0) this.b).b.H();
                break;
            case 3:
                po0 po0Var = (po0) this.b;
                ArrayList arrayList = po0Var.c;
                arrayList.clear();
                for (View view2 = po0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                s42 s42Var = (s42) this.b;
                viewTreeObserver.addOnPreDrawListener(s42Var.d4);
                s42Var.S0(true);
                break;
            case 7:
                ((bu2) this.b).a();
                break;
            case 8:
                q28.e().b((c03) this.b, q28.r4);
                break;
            case 9:
                ((fn7) this.b).run();
                break;
            case 10:
                ((n85) this.b).l.a();
                break;
            case 11:
                ((uz5) this.b).b.H();
                break;
            case 12:
                ((na8) this.b).f.H();
                break;
            case 13:
                nn nnVar = ((rj8) this.b).i;
                if (nnVar != null) {
                    nnVar.a();
                    break;
                }
                break;
            case 14:
                nr9 nr9Var = (nr9) this.b;
                nn nnVar2 = nr9Var.t;
                if (nnVar2 != null) {
                    nnVar2.a();
                }
                nn nnVar3 = nr9Var.u;
                if (nnVar3 != null) {
                    nnVar3.a();
                    break;
                }
                break;
            case 15:
                et9 et9Var = (et9) this.b;
                ct9 ct9Var = et9Var.g0;
                if (ct9Var != null) {
                    ct9Var.b(et9Var.c);
                    break;
                }
                break;
            case 16:
                ht9 ht9Var = (ht9) this.b;
                ft9 ft9Var = ht9Var.g0;
                if (ft9Var != null) {
                    ft9Var.b(ht9Var.c);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
                eta etaVar = (eta) this.b;
                etaVar.h.a();
                etaVar.n.a();
                break;
            case 19:
                break;
            case 20:
                ArrayList arrayList2 = ((tcb) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    rcb rcbVar = (rcb) obj;
                    if (rcbVar.c) {
                        rcbVar.d.H();
                    }
                }
                break;
            default:
                sg8 sg8Var = (sg8) this.b;
                tne tneVar = (tne) sg8Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) sg8Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) sg8Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) sg8Var.d).removeOnPreDrawListener(tneVar);
                        }
                        sg8Var.d = null;
                    }
                    sg8Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(tneVar);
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
                ((o00) this.b).b(null);
                break;
            case 1:
                ((ja9) this.b).o(view);
                break;
            case 2:
                ((ye0) this.b).b.J();
                break;
            case 3:
                ((po0) this.b).c.clear();
                break;
            case 4:
                p51 p51Var = (p51) this.b;
                p51Var.e.removeOnAttachStateChangeListener(this);
                p51Var.c(0L, false);
                break;
            case 5:
                dg1 dg1Var = (dg1) this.b;
                ViewTreeObserver viewTreeObserver = dg1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        dg1Var.R = view.getViewTreeObserver();
                    }
                    dg1Var.R.removeGlobalOnLayoutListener(dg1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                s42 s42Var = (s42) this.b;
                viewTreeObserver2.removeOnPreDrawListener(s42Var.d4);
                s42Var.S0(false);
                break;
            case 7:
                ((bu2) this.b).b();
                break;
            case 8:
                q28.e().n((c03) this.b, q28.r4);
                break;
            case 9:
                break;
            case 10:
                ((n85) this.b).l.b();
                break;
            case 11:
                ((uz5) this.b).b.J();
                break;
            case 12:
                ((na8) this.b).f.J();
                break;
            case 13:
                nn nnVar = ((rj8) this.b).i;
                if (nnVar != null) {
                    nnVar.b();
                    break;
                }
                break;
            case 14:
                nr9 nr9Var = (nr9) this.b;
                nn nnVar2 = nr9Var.t;
                if (nnVar2 != null) {
                    nnVar2.b();
                }
                nn nnVar3 = nr9Var.u;
                if (nnVar3 != null) {
                    nnVar3.a();
                    break;
                }
                break;
            case 15:
                et9 et9Var = (et9) this.b;
                ct9 ct9Var = et9Var.g0;
                if (ct9Var != null) {
                    ct9Var.o(et9Var.c);
                    break;
                }
                break;
            case 16:
                ht9 ht9Var = (ht9) this.b;
                ft9 ft9Var = ht9Var.g0;
                if (ft9Var != null) {
                    ft9Var.o(ht9Var.c);
                    break;
                }
                break;
            case 17:
                view.removeCallbacks((Runnable) ((ufa) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 18:
                eta etaVar = (eta) this.b;
                etaVar.h.b();
                etaVar.n.b();
                break;
            case 19:
                y8b y8bVar = (y8b) this.b;
                ViewTreeObserver viewTreeObserver3 = y8bVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        y8bVar.I = view.getViewTreeObserver();
                    }
                    y8bVar.I.removeGlobalOnLayoutListener(y8bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 20:
                ArrayList arrayList = ((tcb) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((rcb) obj).a();
                }
                break;
            default:
                sg8 sg8Var = (sg8) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) sg8Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) sg8Var.d).removeOnPreDrawListener((tne) sg8Var.c);
                    }
                    sg8Var.d = null;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ke(Object obj, byte b) {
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
