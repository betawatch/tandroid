// default package

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class ee3 extends rta {
    public static TimeInterpolator E;
    public n63 o;
    public final ArrayList p = new ArrayList();
    public final ArrayList q = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList t = new ArrayList();
    public final ArrayList u = new ArrayList();
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final ArrayList x = new ArrayList();
    public final ArrayList y = new ArrayList();
    public final ArrayList z = new ArrayList();
    public final ArrayList A = new ArrayList();
    public final ArrayList B = new ArrayList();
    public boolean C = true;
    public byte D = 0;

    static {
        boolean z = j21.a;
    }

    public float A(View view) {
        return 0.0f;
    }

    public void B(final ce3 ce3Var) {
        final ee3 ee3Var;
        final ce3 ce3Var2;
        ef9 ef9Var = ce3Var.a;
        View view = ef9Var == null ? null : ef9Var.a;
        ef9 ef9Var2 = ce3Var.b;
        View view2 = ef9Var2 != null ? ef9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator startDelay = view.animate().setDuration(this.g).setStartDelay(0L);
            arrayList.add(ce3Var.a);
            startDelay.translationX(ce3Var.e - ce3Var.c);
            startDelay.translationY(ce3Var.f - ce3Var.d);
            startDelay.alpha(0.0f);
            if (A(view) > 0.0f) {
                startDelay.scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
            }
            final byte b = 0;
            startDelay.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: xd3
                public final /* synthetic */ ee3 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    ce3 ce3Var3 = ce3Var;
                    ee3 ee3Var2 = this.b;
                    switch (b2) {
                        case 0:
                            ef9 ef9Var3 = ce3Var3.a;
                            ee3Var2.O();
                            break;
                        default:
                            ef9 ef9Var4 = ce3Var3.b;
                            ee3Var2.O();
                            break;
                    }
                }
            });
            ee3Var = this;
            ce3Var2 = ce3Var;
            startDelay.setStartDelay(0L).setInterpolator(this.k).setListener(new be3(ee3Var, ce3Var2, startDelay, view, b)).start();
        } else {
            ee3Var = this;
            ce3Var2 = ce3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(ce3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(ee3Var.f).setStartDelay(ee3Var.i() - ee3Var.f).setInterpolator(ee3Var.k).alpha(1.0f);
            if (ee3Var.A(view2) > 0.0f) {
                animate.scaleX(1.0f).scaleY(1.0f);
            }
            final byte b2 = 1;
            animate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(ee3Var) { // from class: xd3
                public final /* synthetic */ ee3 b;

                {
                    this.b = ee3Var;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b22 = b2;
                    ce3 ce3Var3 = ce3Var2;
                    ee3 ee3Var2 = this.b;
                    switch (b22) {
                        case 0:
                            ef9 ef9Var3 = ce3Var3.a;
                            ee3Var2.O();
                            break;
                        default:
                            ef9 ef9Var4 = ce3Var3.b;
                            ee3Var2.O();
                            break;
                    }
                }
            });
            animate.setListener(new be3(ee3Var, ce3Var2, animate, view2, (byte) 1)).start();
        }
    }

    public void C(ef9 ef9Var, de3 de3Var) {
        int i = de3Var.b;
        int i2 = de3Var.c;
        int i3 = de3Var.d;
        int i4 = de3Var.e;
        View view = ef9Var.a;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.z.add(ef9Var);
        animate.setUpdateListener(new zk(this, ef9Var, (byte) 12));
        n63 n63Var = this.o;
        if (n63Var != null) {
            animate.setInterpolator(n63Var);
        } else {
            animate.setInterpolator(this.i);
        }
        animate.setDuration(j()).setStartDelay(0L).setListener(new ae3(this, ef9Var, i5, view, i6, animate, (byte) 0)).start();
    }

    public void D(ef9 ef9Var) {
        View view = ef9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ef9Var);
        if (this.l > 0) {
            view.bringToFront();
        }
        animate.setDuration(this.d).setStartDelay(this.l).setInterpolator(this.j).alpha(0.0f).scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
        animate.setUpdateListener(new wd3(this, ef9Var, (byte) 0));
        animate.setListener(new zd3(this, ef9Var, animate, view)).start();
    }

    public final void E(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ef9) arrayList.get(size)).a.animate().cancel();
        }
    }

    public final void G() {
        if (k()) {
            return;
        }
        e();
        N();
        this.w.clear();
        this.x.clear();
    }

    public final void H(ArrayList arrayList, ef9 ef9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ce3 ce3Var = (ce3) arrayList.get(size);
            if (J(ce3Var, ef9Var) && ce3Var.a == null && ce3Var.b == null) {
                arrayList.remove(ce3Var);
            }
        }
    }

    public final void I(ce3 ce3Var) {
        ef9 ef9Var = ce3Var.a;
        if (ef9Var != null) {
            J(ce3Var, ef9Var);
        }
        ef9 ef9Var2 = ce3Var.b;
        if (ef9Var2 != null) {
            J(ce3Var, ef9Var2);
        }
    }

    public boolean J(ce3 ce3Var, ef9 ef9Var) {
        if (ce3Var.b == ef9Var) {
            ce3Var.b = null;
        } else {
            if (ce3Var.a != ef9Var) {
                return false;
            }
            ce3Var.a = null;
        }
        View view = ef9Var.a;
        view.setAlpha(1.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(ef9Var);
        return true;
    }

    public long K(long j, long j2, long j3) {
        return Math.max(j2, j3) + j;
    }

    public long L() {
        return this.d;
    }

    public final void R(ef9 ef9Var) {
        if (E == null) {
            E = new ValueAnimator().getInterpolator();
        }
        ef9Var.a.animate().setInterpolator(E);
        f(ef9Var);
    }

    @Override // ne9
    public final boolean c(ef9 ef9Var, List list) {
        return !list.isEmpty() || t(ef9Var);
    }

    @Override // ne9
    public void f(ef9 ef9Var) {
        View view = ef9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((de3) arrayList.get(size)).a == ef9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(ef9Var);
                arrayList.remove(size);
            }
        }
        H(this.s, ef9Var);
        if (this.p.remove(ef9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            d(ef9Var);
        }
        if (this.q.remove(ef9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            u(ef9Var);
        }
        ArrayList arrayList2 = this.v;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            H(arrayList3, ef9Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.u;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((de3) arrayList5.get(size4)).a == ef9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(ef9Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.t;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(ef9Var)) {
                view.setAlpha(1.0f);
                if (A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                u(ef9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        if (this.A.remove(ef9Var)) {
            boolean z = j21.a;
            fpb.c("after animation is cancelled, item should not be in mRemoveAnimations list");
            return;
        }
        if (this.y.remove(ef9Var)) {
            boolean z2 = j21.a;
            fpb.c("after animation is cancelled, item should not be in mAddAnimations list");
        } else if (this.B.remove(ef9Var)) {
            boolean z3 = j21.a;
            fpb.c("after animation is cancelled, item should not be in mChangeAnimations list");
        } else if (!this.z.remove(ef9Var)) {
            G();
        } else {
            boolean z4 = j21.a;
            fpb.c("after animation is cancelled, item should not be in mMoveAnimations list");
        }
    }

    @Override // ne9
    public void g() {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            de3 de3Var = (de3) arrayList.get(size);
            View view = de3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(de3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.p;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            d((ef9) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.q;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ef9 ef9Var = (ef9) arrayList3.get(size3);
            View view2 = ef9Var.a;
            view2.setAlpha(1.0f);
            if (A(view2) > 0.0f) {
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
            }
            u(ef9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.s;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            I((ce3) arrayList4.get(size4));
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.u;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    de3 de3Var2 = (de3) arrayList6.get(size6);
                    View view3 = de3Var2.a.a;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    v(de3Var2.a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.t;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    ef9 ef9Var2 = (ef9) arrayList8.get(size8);
                    View view4 = ef9Var2.a;
                    view4.setAlpha(1.0f);
                    if (A(view4) > 0.0f) {
                        view4.setScaleX(1.0f);
                        view4.setScaleY(1.0f);
                    }
                    u(ef9Var2);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.v;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    I((ce3) arrayList10.get(size10));
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            E(this.A);
            E(this.z);
            E(this.y);
            E(this.B);
            e();
        }
    }

    @Override // ne9
    public final boolean k() {
        return (this.q.isEmpty() && this.s.isEmpty() && this.r.isEmpty() && this.p.isEmpty() && this.z.isEmpty() && this.A.isEmpty() && this.y.isEmpty() && this.B.isEmpty() && this.u.isEmpty() && this.t.isEmpty() && this.v.isEmpty()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ne9
    public void m() {
        ArrayList arrayList = this.p;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.r;
        boolean isEmpty2 = arrayList2.isEmpty();
        ArrayList arrayList3 = this.s;
        boolean isEmpty3 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.q;
        boolean isEmpty4 = arrayList4.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        int size = arrayList.size();
        byte b = 0;
        Object[] objArr = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            D((ef9) obj);
        }
        arrayList.clear();
        if (!isEmpty2) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList2);
            this.u.add(arrayList5);
            arrayList2.clear();
            yd3 yd3Var = new yd3(this, arrayList5, b);
            if (!this.C || isEmpty) {
                yd3Var.run();
            } else {
                View view = ((de3) arrayList5.get(0)).a.a;
                long L = L();
                WeakHashMap weakHashMap = gpc.a;
                view.postOnAnimationDelayed(yd3Var, L);
            }
        }
        if (!isEmpty3) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(arrayList3);
            this.v.add(arrayList6);
            arrayList3.clear();
            dw4 dw4Var = new dw4(this, arrayList6, objArr == true ? 1 : 0, (byte) 6);
            if (!this.C || isEmpty) {
                dw4Var.run();
            } else {
                View view2 = ((ce3) arrayList6.get(0)).a.a;
                long j = this.d;
                WeakHashMap weakHashMap2 = gpc.a;
                view2.postOnAnimationDelayed(dw4Var, j);
            }
        }
        if (isEmpty4) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.addAll(arrayList4);
        this.t.add(arrayList7);
        arrayList4.clear();
        yd3 yd3Var2 = new yd3(this, arrayList7, (byte) 1);
        if (!this.C || (isEmpty && isEmpty2 && isEmpty3)) {
            yd3Var2.run();
            return;
        }
        long K = K(!isEmpty ? this.d : 0L, !isEmpty2 ? j() : 0L, isEmpty3 ? 0L : i());
        View view3 = ((ef9) arrayList7.get(0)).a;
        WeakHashMap weakHashMap3 = gpc.a;
        view3.postOnAnimationDelayed(yd3Var2, K);
    }

    @Override // rta
    public void p(ef9 ef9Var) {
        R(ef9Var);
        View view = ef9Var.a;
        view.setAlpha(0.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f - A(view));
            view.setScaleY(1.0f - A(view));
        }
        this.q.add(ef9Var);
        F();
    }

    @Override // rta
    public boolean q(ef9 ef9Var, ef9 ef9Var2, n79 n79Var, int i, int i2, int i3, int i4) {
        if (ef9Var == ef9Var2) {
            return r(ef9Var, n79Var, i, i2, i3, i4);
        }
        View view = ef9Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ef9Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ef9Var2.a;
        R(ef9Var2);
        view2.setTranslationX(-((int) ((i3 - i) - translationX)));
        view2.setTranslationY(-((int) ((i4 - i2) - translationY)));
        view2.setAlpha(0.0f);
        if (A(view2) > 0.0f) {
            view2.setScaleX(1.0f - A(view2));
            view2.setScaleY(1.0f - A(view2));
        }
        this.s.add(new ce3(ef9Var, ef9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override // rta
    public boolean r(ef9 ef9Var, n79 n79Var, int i, int i2, int i3, int i4) {
        View view = ef9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) ef9Var.a.getTranslationY());
        R(ef9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r10);
        } else if (i5 == 0) {
            v(ef9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new de3(ef9Var, translationX, translationY, i3, i4));
        F();
        return true;
    }

    @Override // rta
    public void s(ef9 ef9Var, n79 n79Var) {
        R(ef9Var);
        this.p.add(ef9Var);
        F();
    }

    public void F() {
    }

    public void M() {
    }

    public void N() {
    }

    public void O() {
    }

    public void Q() {
    }

    public void P(ef9 ef9Var) {
    }

    public void z(ef9 ef9Var) {
    }
}
