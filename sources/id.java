// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                ((kz) this.b).c(null);
                break;
            case 1:
                ((i29) this.b).b(view);
                break;
            case 2:
                ((od0) this.b).b.I();
                break;
            case 3:
                bn0 bn0Var = (bn0) this.b;
                ArrayList arrayList = bn0Var.c;
                arrayList.clear();
                for (View view2 = bn0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                f32 f32Var = (f32) this.b;
                viewTreeObserver.addOnPreDrawListener(f32Var.a4);
                f32Var.S0(true);
                break;
            case 7:
                ((rr2) this.b).a();
                break;
            case 8:
                dv7.e().b((ux2) this.b, dv7.n4);
                break;
            case 9:
                ((gg7) this.b).run();
                break;
            case 10:
                ((r25) this.b).l.a();
                break;
            case 11:
                ((et5) this.b).b.I();
                break;
            case 12:
                ((s28) this.b).f.I();
                break;
            case 13:
                om omVar = ((vb8) this.b).i;
                if (omVar != null) {
                    omVar.a();
                    break;
                }
                break;
            case 14:
                dj9 dj9Var = (dj9) this.b;
                om omVar2 = dj9Var.t;
                if (omVar2 != null) {
                    omVar2.a();
                }
                om omVar3 = dj9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    break;
                }
                break;
            case 15:
                vk9 vk9Var = (vk9) this.b;
                tk9 tk9Var = vk9Var.d0;
                if (tk9Var != null) {
                    tk9Var.b(vk9Var.c);
                    break;
                }
                break;
            case 16:
                yk9 yk9Var = (yk9) this.b;
                wk9 wk9Var = yk9Var.d0;
                if (wk9Var != null) {
                    wk9Var.b(yk9Var.c);
                    break;
                }
                break;
            case 17:
                break;
            case 18:
                oja ojaVar = (oja) this.b;
                ojaVar.h.a();
                ojaVar.n.a();
                break;
            case 19:
                break;
            case 20:
                ArrayList arrayList2 = ((t2b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    r2b r2bVar = (r2b) obj;
                    if (r2bVar.c) {
                        r2bVar.d.I();
                    }
                }
                break;
            default:
                kv9 kv9Var = (kv9) this.b;
                prc prcVar = (prc) kv9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) kv9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) kv9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) kv9Var.d).removeOnPreDrawListener(prcVar);
                        }
                        kv9Var.d = null;
                    }
                    kv9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(prcVar);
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
                ((kz) this.b).b(null);
                break;
            case 1:
                ((i29) this.b).o(view);
                break;
            case 2:
                ((od0) this.b).b.K();
                break;
            case 3:
                ((bn0) this.b).c.clear();
                break;
            case 4:
                e41 e41Var = (e41) this.b;
                e41Var.e.removeOnAttachStateChangeListener(this);
                e41Var.c(0L, false);
                break;
            case 5:
                qe1 qe1Var = (qe1) this.b;
                ViewTreeObserver viewTreeObserver = qe1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        qe1Var.O = view.getViewTreeObserver();
                    }
                    qe1Var.O.removeGlobalOnLayoutListener(qe1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                f32 f32Var = (f32) this.b;
                viewTreeObserver2.removeOnPreDrawListener(f32Var.a4);
                f32Var.S0(false);
                break;
            case 7:
                ((rr2) this.b).b();
                break;
            case 8:
                dv7.e().n((ux2) this.b, dv7.n4);
                break;
            case 9:
                break;
            case 10:
                ((r25) this.b).l.b();
                break;
            case 11:
                ((et5) this.b).b.K();
                break;
            case 12:
                ((s28) this.b).f.K();
                break;
            case 13:
                om omVar = ((vb8) this.b).i;
                if (omVar != null) {
                    omVar.b();
                    break;
                }
                break;
            case 14:
                dj9 dj9Var = (dj9) this.b;
                om omVar2 = dj9Var.t;
                if (omVar2 != null) {
                    omVar2.b();
                }
                om omVar3 = dj9Var.u;
                if (omVar3 != null) {
                    omVar3.a();
                    break;
                }
                break;
            case 15:
                vk9 vk9Var = (vk9) this.b;
                tk9 tk9Var = vk9Var.d0;
                if (tk9Var != null) {
                    tk9Var.o(vk9Var.c);
                    break;
                }
                break;
            case 16:
                yk9 yk9Var = (yk9) this.b;
                wk9 wk9Var = yk9Var.d0;
                if (wk9Var != null) {
                    wk9Var.o(yk9Var.c);
                    break;
                }
                break;
            case 17:
                view.removeCallbacks((Runnable) ((p6a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 18:
                oja ojaVar = (oja) this.b;
                ojaVar.h.b();
                ojaVar.n.b();
                break;
            case 19:
                fza fzaVar = (fza) this.b;
                ViewTreeObserver viewTreeObserver3 = fzaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        fzaVar.F = view.getViewTreeObserver();
                    }
                    fzaVar.F.removeGlobalOnLayoutListener(fzaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 20:
                ArrayList arrayList = ((t2b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((r2b) obj).a();
                }
                break;
            default:
                kv9 kv9Var = (kv9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) kv9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) kv9Var.d).removeOnPreDrawListener((prc) kv9Var.c);
                    }
                    kv9Var.d = null;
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
