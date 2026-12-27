// default package

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class kh3 extends h4b {
    public static TimeInterpolator E;
    public c93 o;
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
        boolean z = z31.a;
    }

    public float A(View view) {
        return 0.0f;
    }

    public void B(final ih3 ih3Var) {
        final kh3 kh3Var;
        final ih3 ih3Var2;
        qo9 qo9Var = ih3Var.a;
        View view = qo9Var == null ? null : qo9Var.a;
        qo9 qo9Var2 = ih3Var.b;
        View view2 = qo9Var2 != null ? qo9Var2.a : null;
        ArrayList arrayList = this.B;
        if (view != null) {
            ViewPropertyAnimator startDelay = view.animate().setDuration(this.g).setStartDelay(0L);
            arrayList.add(ih3Var.a);
            startDelay.translationX(ih3Var.e - ih3Var.c);
            startDelay.translationY(ih3Var.f - ih3Var.d);
            startDelay.alpha(0.0f);
            if (A(view) > 0.0f) {
                startDelay.scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
            }
            final byte b = 0;
            startDelay.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: dh3
                public final /* synthetic */ kh3 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b2 = b;
                    ih3 ih3Var3 = ih3Var;
                    kh3 kh3Var2 = this.b;
                    switch (b2) {
                        case 0:
                            qo9 qo9Var3 = ih3Var3.a;
                            kh3Var2.O();
                            break;
                        default:
                            qo9 qo9Var4 = ih3Var3.b;
                            kh3Var2.O();
                            break;
                    }
                }
            });
            kh3Var = this;
            ih3Var2 = ih3Var;
            startDelay.setStartDelay(0L).setInterpolator(this.k).setListener(new hh3(kh3Var, ih3Var2, startDelay, view, b)).start();
        } else {
            kh3Var = this;
            ih3Var2 = ih3Var;
        }
        if (view2 != null) {
            ViewPropertyAnimator animate = view2.animate();
            arrayList.add(ih3Var2.b);
            animate.translationX(0.0f).translationY(0.0f).setDuration(kh3Var.f).setStartDelay(kh3Var.i() - kh3Var.f).setInterpolator(kh3Var.k).alpha(1.0f);
            if (kh3Var.A(view2) > 0.0f) {
                animate.scaleX(1.0f).scaleY(1.0f);
            }
            final byte b2 = 1;
            animate.setUpdateListener(new ValueAnimator.AnimatorUpdateListener(kh3Var) { // from class: dh3
                public final /* synthetic */ kh3 b;

                {
                    this.b = kh3Var;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b22 = b2;
                    ih3 ih3Var3 = ih3Var2;
                    kh3 kh3Var2 = this.b;
                    switch (b22) {
                        case 0:
                            qo9 qo9Var3 = ih3Var3.a;
                            kh3Var2.O();
                            break;
                        default:
                            qo9 qo9Var4 = ih3Var3.b;
                            kh3Var2.O();
                            break;
                    }
                }
            });
            animate.setListener(new hh3(kh3Var, ih3Var2, animate, view2, (byte) 1)).start();
        }
    }

    public void C(qo9 qo9Var, jh3 jh3Var) {
        int i = jh3Var.b;
        int i2 = jh3Var.c;
        int i3 = jh3Var.d;
        int i4 = jh3Var.e;
        View view = qo9Var.a;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (i5 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i6 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator animate = view.animate();
        this.z.add(qo9Var);
        animate.setUpdateListener(new em(this, qo9Var, (byte) 12));
        c93 c93Var = this.o;
        if (c93Var != null) {
            animate.setInterpolator(c93Var);
        } else {
            animate.setInterpolator(this.i);
        }
        animate.setDuration(j()).setStartDelay(0L).setListener(new gh3(this, qo9Var, i5, view, i6, animate, (byte) 0)).start();
    }

    public void D(qo9 qo9Var) {
        View view = qo9Var.a;
        ViewPropertyAnimator animate = view.animate();
        this.A.add(qo9Var);
        if (this.l > 0) {
            view.bringToFront();
        }
        animate.setDuration(this.d).setStartDelay(this.l).setInterpolator(this.j).alpha(0.0f).scaleX(1.0f - A(view)).scaleY(1.0f - A(view));
        animate.setUpdateListener(new ch3(this, qo9Var, (byte) 0));
        animate.setListener(new fh3(this, qo9Var, animate, view)).start();
    }

    public final void E(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((qo9) arrayList.get(size)).a.animate().cancel();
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

    public final void H(ArrayList arrayList, qo9 qo9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ih3 ih3Var = (ih3) arrayList.get(size);
            if (J(ih3Var, qo9Var) && ih3Var.a == null && ih3Var.b == null) {
                arrayList.remove(ih3Var);
            }
        }
    }

    public final void I(ih3 ih3Var) {
        qo9 qo9Var = ih3Var.a;
        if (qo9Var != null) {
            J(ih3Var, qo9Var);
        }
        qo9 qo9Var2 = ih3Var.b;
        if (qo9Var2 != null) {
            J(ih3Var, qo9Var2);
        }
    }

    public boolean J(ih3 ih3Var, qo9 qo9Var) {
        if (ih3Var.b == qo9Var) {
            ih3Var.b = null;
        } else {
            if (ih3Var.a != qo9Var) {
                return false;
            }
            ih3Var.a = null;
        }
        View view = qo9Var.a;
        view.setAlpha(1.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(qo9Var);
        return true;
    }

    public long K(long j, long j2, long j3) {
        return Math.max(j2, j3) + j;
    }

    public long L() {
        return this.d;
    }

    public final void R(qo9 qo9Var) {
        if (E == null) {
            E = new ValueAnimator().getInterpolator();
        }
        qo9Var.a.animate().setInterpolator(E);
        f(qo9Var);
    }

    @Override // zn9
    public boolean c(qo9 qo9Var, List list) {
        return !list.isEmpty() || t(qo9Var);
    }

    @Override // zn9
    public void f(qo9 qo9Var) {
        View view = qo9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((jh3) arrayList.get(size)).a == qo9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(qo9Var);
                arrayList.remove(size);
            }
        }
        H(this.s, qo9Var);
        if (this.p.remove(qo9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            d(qo9Var);
        }
        if (this.q.remove(qo9Var)) {
            view.setAlpha(1.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            u(qo9Var);
        }
        ArrayList arrayList2 = this.v;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            H(arrayList3, qo9Var);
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
                if (((jh3) arrayList5.get(size4)).a == qo9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(qo9Var);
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
            if (arrayList7.remove(qo9Var)) {
                view.setAlpha(1.0f);
                if (A(view) > 0.0f) {
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                }
                u(qo9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        if (this.A.remove(qo9Var)) {
            boolean z = z31.a;
            ujd.b("after animation is cancelled, item should not be in mRemoveAnimations list");
            return;
        }
        if (this.y.remove(qo9Var)) {
            boolean z2 = z31.a;
            ujd.b("after animation is cancelled, item should not be in mAddAnimations list");
        } else if (this.B.remove(qo9Var)) {
            boolean z3 = z31.a;
            ujd.b("after animation is cancelled, item should not be in mChangeAnimations list");
        } else if (!this.z.remove(qo9Var)) {
            G();
        } else {
            boolean z4 = z31.a;
            ujd.b("after animation is cancelled, item should not be in mMoveAnimations list");
        }
    }

    @Override // zn9
    public void g() {
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            jh3 jh3Var = (jh3) arrayList.get(size);
            View view = jh3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(jh3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.p;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            d((qo9) arrayList2.get(size2));
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.q;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            qo9 qo9Var = (qo9) arrayList3.get(size3);
            View view2 = qo9Var.a;
            view2.setAlpha(1.0f);
            if (A(view2) > 0.0f) {
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
            }
            u(qo9Var);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.s;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            I((ih3) arrayList4.get(size4));
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.u;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    jh3 jh3Var2 = (jh3) arrayList6.get(size6);
                    View view3 = jh3Var2.a.a;
                    view3.setTranslationY(0.0f);
                    view3.setTranslationX(0.0f);
                    v(jh3Var2.a);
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
                    qo9 qo9Var2 = (qo9) arrayList8.get(size8);
                    View view4 = qo9Var2.a;
                    view4.setAlpha(1.0f);
                    if (A(view4) > 0.0f) {
                        view4.setScaleX(1.0f);
                        view4.setScaleY(1.0f);
                    }
                    u(qo9Var2);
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
                    I((ih3) arrayList10.get(size10));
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

    @Override // zn9
    public final boolean k() {
        return (this.q.isEmpty() && this.s.isEmpty() && this.r.isEmpty() && this.p.isEmpty() && this.z.isEmpty() && this.A.isEmpty() && this.y.isEmpty() && this.B.isEmpty() && this.u.isEmpty() && this.t.isEmpty() && this.v.isEmpty()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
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
            D((qo9) obj);
        }
        arrayList.clear();
        if (!isEmpty2) {
            ArrayList arrayList5 = new ArrayList();
            arrayList5.addAll(arrayList2);
            this.u.add(arrayList5);
            arrayList2.clear();
            eh3 eh3Var = new eh3(this, arrayList5, b);
            if (!this.C || isEmpty) {
                eh3Var.run();
            } else {
                View view = ((jh3) arrayList5.get(0)).a.a;
                long L = L();
                WeakHashMap weakHashMap = dme.a;
                view.postOnAnimationDelayed(eh3Var, L);
            }
        }
        if (!isEmpty3) {
            ArrayList arrayList6 = new ArrayList();
            arrayList6.addAll(arrayList3);
            this.v.add(arrayList6);
            arrayList3.clear();
            y15 y15Var = new y15((Object) this, (Object) arrayList6, (boolean) (objArr == true ? 1 : 0), (byte) 6);
            if (!this.C || isEmpty) {
                y15Var.run();
            } else {
                View view2 = ((ih3) arrayList6.get(0)).a.a;
                long j = this.d;
                WeakHashMap weakHashMap2 = dme.a;
                view2.postOnAnimationDelayed(y15Var, j);
            }
        }
        if (isEmpty4) {
            return;
        }
        ArrayList arrayList7 = new ArrayList();
        arrayList7.addAll(arrayList4);
        this.t.add(arrayList7);
        arrayList4.clear();
        eh3 eh3Var2 = new eh3(this, arrayList7, (byte) 1);
        if (!this.C || (isEmpty && isEmpty2 && isEmpty3)) {
            eh3Var2.run();
            return;
        }
        long K = K(!isEmpty ? this.d : 0L, !isEmpty2 ? j() : 0L, isEmpty3 ? 0L : i());
        View view3 = ((qo9) arrayList7.get(0)).a;
        WeakHashMap weakHashMap3 = dme.a;
        view3.postOnAnimationDelayed(eh3Var2, K);
    }

    @Override // h4b
    public void p(qo9 qo9Var) {
        R(qo9Var);
        View view = qo9Var.a;
        view.setAlpha(0.0f);
        if (A(view) > 0.0f) {
            view.setScaleX(1.0f - A(view));
            view.setScaleY(1.0f - A(view));
        }
        this.q.add(qo9Var);
        F();
    }

    @Override // h4b
    public boolean q(qo9 qo9Var, qo9 qo9Var2, bh9 bh9Var, int i, int i2, int i3, int i4) {
        if (qo9Var == qo9Var2) {
            return r(qo9Var, bh9Var, i, i2, i3, i4);
        }
        View view = qo9Var.a;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        float alpha = view.getAlpha();
        R(qo9Var);
        view.setTranslationX(translationX);
        view.setTranslationY(translationY);
        view.setAlpha(alpha);
        View view2 = qo9Var2.a;
        R(qo9Var2);
        view2.setTranslationX(-((int) ((i3 - i) - translationX)));
        view2.setTranslationY(-((int) ((i4 - i2) - translationY)));
        view2.setAlpha(0.0f);
        if (A(view2) > 0.0f) {
            view2.setScaleX(1.0f - A(view2));
            view2.setScaleY(1.0f - A(view2));
        }
        this.s.add(new ih3(qo9Var, qo9Var2, i, i2, i3, i4));
        F();
        return true;
    }

    @Override // h4b
    public boolean r(qo9 qo9Var, bh9 bh9Var, int i, int i2, int i3, int i4) {
        View view = qo9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) qo9Var.a.getTranslationY());
        R(qo9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r10);
        } else if (i5 == 0) {
            v(qo9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        this.r.add(new jh3(qo9Var, translationX, translationY, i3, i4));
        F();
        return true;
    }

    @Override // h4b
    public void s(qo9 qo9Var, bh9 bh9Var) {
        R(qo9Var);
        this.p.add(qo9Var);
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

    public void P(qo9 qo9Var) {
    }

    public void z(qo9 qo9Var) {
    }
}
