// default package

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class re3 extends zva {
    public static TimeInterpolator E;
    public i63 o;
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
        boolean z = z21.a;
    }

    public float A(View view) {
        return 0.0f;
    }

    public void B(final pe3 pe3Var) {
        final re3 re3Var;
        final pe3 pe3Var2;
        ci9 ci9Var = pe3Var.a;
        View view = ci9Var == null ? null : ci9Var.a;
        ci9 ci9Var2 = pe3Var.b;
        View view2 = ci9Var2 != null ? ci9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator startDelay = view.animate().setDuration(this.g).setStartDelay(0L);
            arrayList.add(pe3Var.a);
            startDelay.translationX(pe3Var.e - pe3Var.c);
            startDelay.translationY(pe3Var.f - pe3Var.d);
            startDelay.alpha(0.0f);
            if (A(view) > 0.0f) {
                startDelay.scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
            }
            final byte b = 0;
            startDelay.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ke3
                public final /* synthetic */ re3 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    pe3 pe3Var3 = pe3Var;
                    re3 re3Var2 = this.b;
                    switch (b2) {
                        case 0:
                            ci9 ci9Var3 = pe3Var3.a;
                            re3Var2.O();
                            break;
                        default:
                            ci9 ci9Var4 = pe3Var3.b;
                            re3Var2.O();
                            break;
                    }
                }
            });
            re3Var = this;
            pe3Var2 = pe3Var;
            startDelay.setStartDelay(0L).setInterpolator(this.k).setListener(new oe3(re3Var, pe3Var2, startDelay, view, b)).start();
        } else {
            re3Var = this;
            pe3Var2 = pe3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(pe3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(re3Var.f).setStartDelay(re3Var.i() - re3Var.f).setInterpolator(re3Var.k).alpha(1.0f);
            if (re3Var.A(view2) > 0.0f) {
                animate.scaleX(1.0f).scaleY(1.0f);
            }
            final byte b2 = 1;
            animate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(re3Var) { // from class: ke3
                public final /* synthetic */ re3 b;

                {
                    this.b = re3Var;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b22 = b2;
                    pe3 pe3Var3 = pe3Var2;
                    re3 re3Var2 = this.b;
                    switch (b22) {
                        case 0:
                            ci9 ci9Var3 = pe3Var3.a;
                            re3Var2.O();
                            break;
                        default:
                            ci9 ci9Var4 = pe3Var3.b;
                            re3Var2.O();
                            break;
                    }
                }
            });
            animate.setListener(new oe3(re3Var, pe3Var2, animate, view2, (byte) 1)).start();
        }
    }

    public void C(ci9 ci9Var, qe3 qe3Var) {
        int i = qe3Var.b;
        int i2 = qe3Var.c;
        int i3 = qe3Var.d;
        int i4 = qe3Var.e;
        View view = ci9Var.a;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.z.add(ci9Var);
        animate.setUpdateListener(new rl(this, ci9Var, (byte) 12));
        i63 i63Var = this.o;
        if (i63Var != null) {
            animate.setInterpolator(i63Var);
        } else {
            animate.setInterpolator(this.i);
        }
        animate.setDuration(j()).setStartDelay(0L).setListener(new ne3(this, ci9Var, i5, view, i6, animate, (byte) 0)).start();
    }

    public void D(ci9 ci9Var) {
        View view = ci9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(ci9Var);
        if (this.l > 0) {
            view.bringToFront();
        }
        animate.setDuration(this.d).setStartDelay(this.l).setInterpolator(this.j).alpha(0.0f).scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
        animate.setUpdateListener(new je3(this, ci9Var, (byte) 0));
        animate.setListener(new me3(this, ci9Var, animate, view)).start();
    }

    public final void E(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ci9) arrayList.get(size)).a.animate().cancel();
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

    public final void H(ArrayList arrayList, ci9 ci9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            pe3 pe3Var = (pe3) arrayList.get(size);
            if (J(pe3Var, ci9Var) && pe3Var.a == null && pe3Var.b == null) {
                arrayList.remove(pe3Var);
            }
        }
    }

    public final void I(pe3 pe3Var) {
        ci9 ci9Var = pe3Var.a;
        if (ci9Var != null) {
            J(pe3Var, ci9Var);
        }
        ci9 ci9Var2 = pe3Var.b;
        if (ci9Var2 != null) {
            J(pe3Var, ci9Var2);
        }
    }

    public boolean J(pe3 pe3Var, ci9 ci9Var) {
        if (pe3Var.b == ci9Var) {
            pe3Var.b = null;
        } else {
            if (pe3Var.a != ci9Var) {
                return false;
            }
            pe3Var.a = null;
        }
        View view = ci9Var.a;
        view.setAlpha(1.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(ci9Var);
        return true;
    }

    public long K(long j, long j2, long j3) {
        return Math.max(j2, j3) + j;
    }

    public long L() {
        return this.d;
    }

    public final void R(ci9 ci9Var) {
        if (E == null) {
            E = new ValueAnimator().getInterpolator();
        }
        ci9Var.a.animate().setInterpolator(E);
        f(ci9Var);
    }

    @Override // lh9
    public boolean c(ci9 ci9Var, List list) {
        return !list.isEmpty() || t(ci9Var);
    }

    @Override // lh9
    public void f(ci9 ci9Var) {
        View view = ci9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((qe3) arrayList.get(size)).a == ci9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(ci9Var);
                arrayList.remove(size);
            }
        }
        H(this.s, ci9Var);
        if (this.p.remove(ci9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            d(ci9Var);
        }
        if (this.q.remove(ci9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            u(ci9Var);
        }
        ArrayList arrayList2 = this.v;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            H(arrayList3, ci9Var);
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
                if (((qe3) arrayList5.get(size4)).a == ci9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(ci9Var);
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
            if (arrayList7.remove(ci9Var)) {
                view.setAlpha(1.0f);
                if (A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                u(ci9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        if (this.A.remove(ci9Var)) {
            boolean z = z21.a;
            rfe.b("after animation is cancelled, item should not be in mRemoveAnimations list");
            return;
        }
        if (this.y.remove(ci9Var)) {
            boolean z2 = z21.a;
            rfe.b("after animation is cancelled, item should not be in mAddAnimations list");
        } else if (this.B.remove(ci9Var)) {
            boolean z3 = z21.a;
            rfe.b("after animation is cancelled, item should not be in mChangeAnimations list");
        } else if (!this.z.remove(ci9Var)) {
            G();
        } else {
            boolean z4 = z21.a;
            rfe.b("after animation is cancelled, item should not be in mMoveAnimations list");
        }
    }

    @Override // lh9
    public void g() {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            qe3 qe3Var = (qe3) arrayList.get(size);
            View view = qe3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(qe3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.p;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            d((ci9) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.q;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ci9 ci9Var = (ci9) arrayList3.get(size3);
            View view2 = ci9Var.a;
            view2.setAlpha(1.0f);
            if (A(view2) > 0.0f) {
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
            }
            u(ci9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.s;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            I((pe3) arrayList4.get(size4));
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.u;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    qe3 qe3Var2 = (qe3) arrayList6.get(size6);
                    View view3 = qe3Var2.a.a;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    v(qe3Var2.a);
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
                    ci9 ci9Var2 = (ci9) arrayList8.get(size8);
                    View view4 = ci9Var2.a;
                    view4.setAlpha(1.0f);
                    if (A(view4) > 0.0f) {
                        view4.setScaleX(1.0f);
                        view4.setScaleY(1.0f);
                    }
                    u(ci9Var2);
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
                    I((pe3) arrayList10.get(size10));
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

    @Override // lh9
    public final boolean k() {
        return (this.q.isEmpty() && this.s.isEmpty() && this.r.isEmpty() && this.p.isEmpty() && this.z.isEmpty() && this.A.isEmpty() && this.y.isEmpty() && this.B.isEmpty() && this.u.isEmpty() && this.t.isEmpty() && this.v.isEmpty()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // lh9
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
            D((ci9) obj);
        }
        arrayList.clear();
        if (!isEmpty2) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList2);
            this.u.add(arrayList5);
            arrayList2.clear();
            le3 le3Var = new le3(this, arrayList5, b);
            if (!this.C || isEmpty) {
                le3Var.run();
            } else {
                View view = ((qe3) arrayList5.get(0)).a.a;
                long L = L();
                WeakHashMap weakHashMap = cif.a;
                view.postOnAnimationDelayed(le3Var, L);
            }
        }
        if (!isEmpty3) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(arrayList3);
            this.v.add(arrayList6);
            arrayList3.clear();
            ay4 ay4Var = new ay4((Object) this, (Object) arrayList6, (boolean) (objArr == true ? 1 : 0), (byte) 6);
            if (!this.C || isEmpty) {
                ay4Var.run();
            } else {
                View view2 = ((pe3) arrayList6.get(0)).a.a;
                long j = this.d;
                WeakHashMap weakHashMap2 = cif.a;
                view2.postOnAnimationDelayed(ay4Var, j);
            }
        }
        if (isEmpty4) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.addAll(arrayList4);
        this.t.add(arrayList7);
        arrayList4.clear();
        le3 le3Var2 = new le3(this, arrayList7, (byte) 1);
        if (!this.C || (isEmpty && isEmpty2 && isEmpty3)) {
            le3Var2.run();
            return;
        }
        long K = K(!isEmpty ? this.d : 0L, !isEmpty2 ? j() : 0L, isEmpty3 ? 0L : i());
        View view3 = ((ci9) arrayList7.get(0)).a;
        WeakHashMap weakHashMap3 = cif.a;
        view3.postOnAnimationDelayed(le3Var2, K);
    }

    @Override // zva
    public void p(ci9 ci9Var) {
        R(ci9Var);
        View view = ci9Var.a;
        view.setAlpha(0.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f - A(view));
            view.setScaleY(1.0f - A(view));
        }
        this.q.add(ci9Var);
        F();
    }

    @Override // zva
    public boolean q(ci9 ci9Var, ci9 ci9Var2, ua9 ua9Var, int i, int i2, int i3, int i4) {
        if (ci9Var == ci9Var2) {
            return r(ci9Var, ua9Var, i, i2, i3, i4);
        }
        View view = ci9Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(ci9Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = ci9Var2.a;
        R(ci9Var2);
        view2.setTranslationX(-((int) ((i3 - i) - translationX)));
        view2.setTranslationY(-((int) ((i4 - i2) - translationY)));
        view2.setAlpha(0.0f);
        if (A(view2) > 0.0f) {
            view2.setScaleX(1.0f - A(view2));
            view2.setScaleY(1.0f - A(view2));
        }
        this.s.add(new pe3(ci9Var, ci9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override // zva
    public boolean r(ci9 ci9Var, ua9 ua9Var, int i, int i2, int i3, int i4) {
        View view = ci9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) ci9Var.a.getTranslationY());
        R(ci9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r10);
        } else if (i5 == 0) {
            v(ci9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new qe3(ci9Var, translationX, translationY, i3, i4));
        F();
        return true;
    }

    @Override // zva
    public void s(ci9 ci9Var, ua9 ua9Var) {
        R(ci9Var);
        this.p.add(ci9Var);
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

    public void P(ci9 ci9Var) {
    }

    public void z(ci9 ci9Var) {
    }
}
