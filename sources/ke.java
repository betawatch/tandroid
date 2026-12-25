// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                ((q00) this.b).c(null);
                break;
            case 1:
                ((na9) this.b).b(view);
                break;
            case 2:
                ((af0) this.b).b.H();
                break;
            case 3:
                so0 so0Var = (so0) this.b;
                ArrayList arrayList = so0Var.c;
                arrayList.clear();
                for (View view2 = so0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                y42 y42Var = (y42) this.b;
                viewTreeObserver.addOnPreDrawListener(y42Var.d4);
                y42Var.S0(true);
                break;
            case 7:
                ((iu2) this.b).a();
                break;
            case 8:
                v28.e().b((j03) this.b, v28.r4);
                break;
            case 9:
                ((dn7) this.b).run();
                break;
            case 10:
                ((r85) this.b).l.a();
                break;
            case 11:
                ((a06) this.b).b.H();
                break;
            case 12:
                ((sa8) this.b).f.H();
                break;
            case 13:
                pn pnVar = ((wj8) this.b).i;
                if (pnVar != null) {
                    pnVar.a();
                    break;
                }
                break;
            case 14:
                sr9 sr9Var = (sr9) this.b;
                pn pnVar2 = sr9Var.t;
                if (pnVar2 != null) {
                    pnVar2.a();
                }
                pn pnVar3 = sr9Var.u;
                if (pnVar3 != null) {
                    pnVar3.a();
                    break;
                }
                break;
            case 15:
                jt9 jt9Var = (jt9) this.b;
                ht9 ht9Var = jt9Var.g0;
                if (ht9Var != null) {
                    ht9Var.b(jt9Var.c);
                    break;
                }
                break;
            case 16:
                mt9 mt9Var = (mt9) this.b;
                kt9 kt9Var = mt9Var.g0;
                if (kt9Var != null) {
                    kt9Var.b(mt9Var.c);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
                mta mtaVar = (mta) this.b;
                mtaVar.h.a();
                mtaVar.n.a();
                break;
            case 19:
                break;
            case 20:
                ArrayList arrayList2 = ((zcb) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    xcb xcbVar = (xcb) obj;
                    if (xcbVar.c) {
                        xcbVar.d.H();
                    }
                }
                break;
            default:
                xg8 xg8Var = (xg8) this.b;
                r4d r4dVar = (r4d) xg8Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) xg8Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) xg8Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) xg8Var.d).removeOnPreDrawListener(r4dVar);
                        }
                        xg8Var.d = null;
                    }
                    xg8Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(r4dVar);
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
                ((q00) this.b).b(null);
                break;
            case 1:
                ((na9) this.b).o(view);
                break;
            case 2:
                ((af0) this.b).b.J();
                break;
            case 3:
                ((so0) this.b).c.clear();
                break;
            case 4:
                u51 u51Var = (u51) this.b;
                u51Var.e.removeOnAttachStateChangeListener(this);
                u51Var.c(0L, false);
                break;
            case 5:
                ig1 ig1Var = (ig1) this.b;
                ViewTreeObserver viewTreeObserver = ig1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        ig1Var.R = view.getViewTreeObserver();
                    }
                    ig1Var.R.removeGlobalOnLayoutListener(ig1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                y42 y42Var = (y42) this.b;
                viewTreeObserver2.removeOnPreDrawListener(y42Var.d4);
                y42Var.S0(false);
                break;
            case 7:
                ((iu2) this.b).b();
                break;
            case 8:
                v28.e().n((j03) this.b, v28.r4);
                break;
            case 9:
                break;
            case 10:
                ((r85) this.b).l.b();
                break;
            case 11:
                ((a06) this.b).b.J();
                break;
            case 12:
                ((sa8) this.b).f.J();
                break;
            case 13:
                pn pnVar = ((wj8) this.b).i;
                if (pnVar != null) {
                    pnVar.b();
                    break;
                }
                break;
            case 14:
                sr9 sr9Var = (sr9) this.b;
                pn pnVar2 = sr9Var.t;
                if (pnVar2 != null) {
                    pnVar2.b();
                }
                pn pnVar3 = sr9Var.u;
                if (pnVar3 != null) {
                    pnVar3.a();
                    break;
                }
                break;
            case 15:
                jt9 jt9Var = (jt9) this.b;
                ht9 ht9Var = jt9Var.g0;
                if (ht9Var != null) {
                    ht9Var.o(jt9Var.c);
                    break;
                }
                break;
            case 16:
                mt9 mt9Var = (mt9) this.b;
                kt9 kt9Var = mt9Var.g0;
                if (kt9Var != null) {
                    kt9Var.o(mt9Var.c);
                    break;
                }
                break;
            case 17:
                view.removeCallbacks((Runnable) ((bga) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 18:
                mta mtaVar = (mta) this.b;
                mtaVar.h.b();
                mtaVar.n.b();
                break;
            case 19:
                f9b f9bVar = (f9b) this.b;
                ViewTreeObserver viewTreeObserver3 = f9bVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        f9bVar.I = view.getViewTreeObserver();
                    }
                    f9bVar.I.removeGlobalOnLayoutListener(f9bVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 20:
                ArrayList arrayList = ((zcb) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xcb) obj).a();
                }
                break;
            default:
                xg8 xg8Var = (xg8) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) xg8Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) xg8Var.d).removeOnPreDrawListener((r4d) xg8Var.c);
                    }
                    xg8Var.d = null;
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
