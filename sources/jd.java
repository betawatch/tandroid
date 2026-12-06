// default package

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jd implements View.OnAttachStateChangeListener {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ jd() {
        this.a = (byte) 8;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = 0;
        switch (this.a) {
            case 0:
                ((ez) this.b).c(null);
                break;
            case 1:
                ((z09) this.b).b(view);
                break;
            case 2:
                ((jd0) this.b).b.I();
                break;
            case 3:
                wm0 wm0Var = (wm0) this.b;
                ArrayList arrayList = wm0Var.c;
                arrayList.clear();
                for (View view2 = wm0Var.b; view2 != null; view2 = (View) view2.getParent()) {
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
                ((mr2) this.b).a();
                break;
            case 8:
                yt7.e().b((px2) this.b, yt7.n4);
                break;
            case 9:
                ((af7) this.b).run();
                break;
            case 10:
                ((n15) this.b).l.a();
                break;
            case 11:
                ((as5) this.b).b.I();
                break;
            case 12:
                ((m18) this.b).f.I();
                break;
            case 13:
                hm hmVar = ((qa8) this.b).i;
                if (hmVar != null) {
                    hmVar.a();
                    break;
                }
                break;
            case 14:
                ai9 ai9Var = (ai9) this.b;
                hm hmVar2 = ai9Var.t;
                if (hmVar2 != null) {
                    hmVar2.a();
                }
                hm hmVar3 = ai9Var.u;
                if (hmVar3 != null) {
                    hmVar3.a();
                    break;
                }
                break;
            case 15:
                vj9 vj9Var = (vj9) this.b;
                tj9 tj9Var = vj9Var.d0;
                if (tj9Var != null) {
                    tj9Var.b(vj9Var.c);
                    break;
                }
                break;
            case 16:
                bk9 bk9Var = (bk9) this.b;
                zj9 zj9Var = bk9Var.d0;
                if (zj9Var != null) {
                    zj9Var.b(bk9Var.c);
                    break;
                }
                break;
            case 17:
                ek9 ek9Var = (ek9) this.b;
                ck9 ck9Var = ek9Var.d0;
                if (ck9Var != null) {
                    ck9Var.b(ek9Var.c);
                    break;
                }
                break;
            case 18:
                break;
            case 19:
                tia tiaVar = (tia) this.b;
                tiaVar.h.a();
                tiaVar.n.a();
                break;
            case 20:
                break;
            case 21:
                ArrayList arrayList2 = ((y1b) this.b).e;
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    w1b w1bVar = (w1b) obj;
                    if (w1bVar.c) {
                        w1bVar.d.I();
                    }
                }
                break;
            default:
                ou9 ou9Var = (ou9) this.b;
                wqc wqcVar = (wqc) ou9Var.c;
                ViewTreeObserver viewTreeObserver2 = ((View) ou9Var.b).getViewTreeObserver();
                ViewTreeObserver viewTreeObserver3 = (ViewTreeObserver) ou9Var.d;
                if (viewTreeObserver3 != viewTreeObserver2) {
                    if (viewTreeObserver3 != null) {
                        if (viewTreeObserver3.isAlive()) {
                            ((ViewTreeObserver) ou9Var.d).removeOnPreDrawListener(wqcVar);
                        }
                        ou9Var.d = null;
                    }
                    ou9Var.d = viewTreeObserver2;
                    if (viewTreeObserver2.isAlive()) {
                        viewTreeObserver2.addOnPreDrawListener(wqcVar);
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
                ((ez) this.b).b(null);
                break;
            case 1:
                ((z09) this.b).o(view);
                break;
            case 2:
                ((jd0) this.b).b.K();
                break;
            case 3:
                ((wm0) this.b).c.clear();
                break;
            case 4:
                z31 z31Var = (z31) this.b;
                z31Var.e.removeOnAttachStateChangeListener(this);
                z31Var.c(0L, false);
                break;
            case 5:
                le1 le1Var = (le1) this.b;
                ViewTreeObserver viewTreeObserver = le1Var.O;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        le1Var.O = view.getViewTreeObserver();
                    }
                    le1Var.O.removeGlobalOnLayoutListener(le1Var.r);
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
                ((mr2) this.b).b();
                break;
            case 8:
                yt7.e().n((px2) this.b, yt7.n4);
                break;
            case 9:
                break;
            case 10:
                ((n15) this.b).l.b();
                break;
            case 11:
                ((as5) this.b).b.K();
                break;
            case 12:
                ((m18) this.b).f.K();
                break;
            case 13:
                hm hmVar = ((qa8) this.b).i;
                if (hmVar != null) {
                    hmVar.b();
                    break;
                }
                break;
            case 14:
                ai9 ai9Var = (ai9) this.b;
                hm hmVar2 = ai9Var.t;
                if (hmVar2 != null) {
                    hmVar2.b();
                }
                hm hmVar3 = ai9Var.u;
                if (hmVar3 != null) {
                    hmVar3.a();
                    break;
                }
                break;
            case 15:
                vj9 vj9Var = (vj9) this.b;
                tj9 tj9Var = vj9Var.d0;
                if (tj9Var != null) {
                    tj9Var.o(vj9Var.c);
                    break;
                }
                break;
            case 16:
                bk9 bk9Var = (bk9) this.b;
                zj9 zj9Var = bk9Var.d0;
                if (zj9Var != null) {
                    zj9Var.o(bk9Var.c);
                    break;
                }
                break;
            case 17:
                ek9 ek9Var = (ek9) this.b;
                ck9 ck9Var = ek9Var.d0;
                if (ck9Var != null) {
                    ck9Var.o(ek9Var.c);
                    break;
                }
                break;
            case 18:
                view.removeCallbacks((Runnable) ((v5a) this.b).a.remove(view));
                view.removeOnAttachStateChangeListener(this);
                break;
            case 19:
                tia tiaVar = (tia) this.b;
                tiaVar.h.b();
                tiaVar.n.b();
                break;
            case 20:
                jya jyaVar = (jya) this.b;
                ViewTreeObserver viewTreeObserver3 = jyaVar.F;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        jyaVar.F = view.getViewTreeObserver();
                    }
                    jyaVar.F.removeGlobalOnLayoutListener(jyaVar.r);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 21:
                ArrayList arrayList = ((y1b) this.b).e;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((w1b) obj).a();
                }
                break;
            default:
                ou9 ou9Var = (ou9) this.b;
                ViewTreeObserver viewTreeObserver4 = (ViewTreeObserver) ou9Var.d;
                if (viewTreeObserver4 != null) {
                    if (viewTreeObserver4.isAlive()) {
                        ((ViewTreeObserver) ou9Var.d).removeOnPreDrawListener((wqc) ou9Var.c);
                    }
                    ou9Var.d = null;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jd(Object obj, byte b) {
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
