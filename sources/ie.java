// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ie implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public Object b;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((uz) this.b).c(null);
                break;
            case 1:
                ((sv8) this.b).b(view);
                break;
            case 2:
                ((zd0) this.b).b.H();
                break;
            case 3:
                kn0 kn0Var = (kn0) this.b;
                ArrayList arrayList = kn0Var.c;
                arrayList.clear();
                for (View view2 = kn0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                f12 f12Var = (f12) this.b;
                viewTreeObserver.addOnPreDrawListener(f12Var.d4);
                f12Var.S0(true);
                break;
            case 7:
                ((cp2) this.b).a();
                break;
            case 8:
                jq7.e().b((yu2) this.b, jq7.r4);
                break;
            case 9:
                ((sa7) this.b).run();
                break;
            case 10:
                ((yz4) this.b).l.a();
                break;
            case 11:
                ((cp5) this.b).b.H();
                break;
            case 12:
                ((ny7) this.b).f.H();
                break;
            case 13:
                cn cnVar = ((w68) this.b).i;
                if (cnVar != null) {
                    cnVar.a();
                    break;
                }
                break;
            case 14:
                ((qj8) this.b).c.d();
                break;
            case 15:
                wb9 wb9Var = (wb9) this.b;
                cn cnVar2 = wb9Var.t;
                if (cnVar2 != null) {
                    cnVar2.a();
                }
                cn cnVar3 = wb9Var.u;
                if (cnVar3 != null) {
                    cnVar3.a();
                    break;
                }
                break;
            case 16:
                kd9 kd9Var = (kd9) this.b;
                sv8 sv8Var = kd9Var.g0;
                if (sv8Var != null) {
                    sv8Var.b(kd9Var.c);
                    break;
                }
                break;
            case 17:
                md9 md9Var = (md9) this.b;
                sv8 sv8Var2 = md9Var.g0;
                if (sv8Var2 != null) {
                    sv8Var2.b(md9Var.c);
                    break;
                }
                break;
            case 18:
                break;
            case 19:
                saa saaVar = (saa) this.b;
                saaVar.h.a();
                saaVar.n.a();
                break;
            case 20:
                break;
            case 21:
                ArrayList arrayList2 = ((osa) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    msa msaVar = (msa) obj;
                    if (msaVar.c) {
                        msaVar.d.H();
                    }
                }
                break;
            default:
                mlf mlfVar = (mlf) this.b;
                vrf vrfVar = (vrf) mlfVar.b;
                ViewTreeObserver viewTreeObserver2 = ((View) mlfVar.d).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) mlfVar.c;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) mlfVar.c).removeOnPreDrawListener(vrfVar);
                        }
                        mlfVar.c = null;
                    }
                    mlfVar.c = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(vrfVar);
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
                ((uz) this.b).b(null);
                break;
            case 1:
                ((sv8) this.b).o(view);
                break;
            case 2:
                ((zd0) this.b).b.J();
                break;
            case 3:
                ((kn0) this.b).c.clear();
                break;
            case 4:
                w31 w31Var = (w31) this.b;
                w31Var.e.removeOnAttachStateChangeListener(this);
                w31Var.c(0L, false);
                break;
            case 5:
                be1 be1Var = (be1) this.b;
                ViewTreeObserver viewTreeObserver = be1Var.R;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        be1Var.R = view.getViewTreeObserver();
                    }
                    be1Var.R.removeGlobalOnLayoutListener(be1Var.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 6:
                ViewTreeObserver viewTreeObserver2 = view.getViewTreeObserver();
                f12 f12Var = (f12) this.b;
                viewTreeObserver2.removeOnPreDrawListener(f12Var.d4);
                f12Var.S0(false);
                break;
            case 7:
                ((cp2) this.b).b();
                break;
            case 8:
                jq7.e().n((yu2) this.b, jq7.r4);
                break;
            case 9:
                break;
            case 10:
                ((yz4) this.b).l.b();
                break;
            case 11:
                ((cp5) this.b).b.J();
                break;
            case 12:
                ((ny7) this.b).f.J();
                break;
            case 13:
                cn cnVar = ((w68) this.b).i;
                if (cnVar != null) {
                    cnVar.b();
                    break;
                }
                break;
            case 14:
                ((qj8) this.b).c.e();
                break;
            case 15:
                wb9 wb9Var = (wb9) this.b;
                cn cnVar2 = wb9Var.t;
                if (cnVar2 != null) {
                    cnVar2.b();
                }
                cn cnVar3 = wb9Var.u;
                if (cnVar3 != null) {
                    cnVar3.a();
                    break;
                }
                break;
            case 16:
                kd9 kd9Var = (kd9) this.b;
                sv8 sv8Var = kd9Var.g0;
                if (sv8Var != null) {
                    sv8Var.o(kd9Var.c);
                    break;
                }
                break;
            case 17:
                md9 md9Var = (md9) this.b;
                sv8 sv8Var2 = md9Var.g0;
                if (sv8Var2 != null) {
                    sv8Var2.o(md9Var.c);
                    break;
                }
                break;
            case 18:
                view.removeCallbacks((Runnable) ((jy9) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 19:
                saa saaVar = (saa) this.b;
                saaVar.h.b();
                saaVar.n.b();
                break;
            case 20:
                cpa cpaVar = (cpa) this.b;
                ViewTreeObserver viewTreeObserver3 = cpaVar.I;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        cpaVar.I = view.getViewTreeObserver();
                    }
                    cpaVar.I.removeGlobalOnLayoutListener(cpaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 21:
                ArrayList arrayList = ((osa) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((msa) obj).a();
                }
                break;
            default:
                mlf mlfVar = (mlf) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) mlfVar.c;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) mlfVar.c).removeOnPreDrawListener((vrf) mlfVar.b);
                    }
                    mlfVar.c = null;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ie(Object obj, byte b) {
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
