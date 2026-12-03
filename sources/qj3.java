// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qj3 extends rra {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final nl3 D;
    public final /* synthetic */ ql3 E;
    public final ArrayList o = new ArrayList();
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
    public mh3 z;

    public qj3(nl3 nl3Var, ql3 ql3Var) {
        this.E = ql3Var;
        this.m = false;
        this.D = nl3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, od9 od9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vm3 vm3Var = (vm3) arrayList.get(size);
            if (C(vm3Var, od9Var) && vm3Var.a == null && vm3Var.b == null) {
                arrayList.remove(vm3Var);
            }
        }
    }

    public final boolean C(vm3 vm3Var, od9 od9Var) {
        if (vm3Var.b == od9Var) {
            vm3Var.b = null;
        } else {
            if (vm3Var.a != od9Var) {
                return false;
            }
            vm3Var.a = null;
        }
        View view = od9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(od9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(od9 od9Var) {
        od9Var.a.animate().setInterpolator(F);
        f(od9Var);
    }

    @Override // wc9
    public final void f(od9 od9Var) {
        View view = od9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((wm3) arrayList.get(size)).a == od9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(od9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, od9Var);
        if (this.o.remove(od9Var)) {
            if (view instanceof mh3) {
                ((mh3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(od9Var);
        }
        if (this.p.remove(od9Var)) {
            if (view instanceof mh3) {
                ((mh3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(od9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, od9Var);
            if (arrayList3.isEmpty()) {
                arrayList2.remove(size2);
            }
        }
        ArrayList arrayList4 = this.t;
        for (int size3 = arrayList4.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList5 = (ArrayList) arrayList4.get(size3);
            int size4 = arrayList5.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((wm3) arrayList5.get(size4)).a == od9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(od9Var);
                    arrayList5.remove(size4);
                    if (arrayList5.isEmpty()) {
                        arrayList4.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList6 = this.s;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(od9Var)) {
                if (view instanceof mh3) {
                    ((mh3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(od9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(od9Var);
        this.v.remove(od9Var);
        this.y.remove(od9Var);
        this.w.remove(od9Var);
        A();
    }

    @Override // wc9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            wm3 wm3Var = (wm3) arrayList.get(size);
            View view = wm3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(wm3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            od9 od9Var = (od9) arrayList2.get(size2);
            View view2 = od9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(od9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            od9 od9Var2 = (od9) arrayList3.get(size3);
            View view3 = od9Var2.a;
            if (view3 instanceof mh3) {
                ((mh3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(od9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            vm3 vm3Var = (vm3) arrayList4.get(size4);
            od9 od9Var3 = vm3Var.a;
            if (od9Var3 != null) {
                C(vm3Var, od9Var3);
            }
            od9 od9Var4 = vm3Var.b;
            if (od9Var4 != null) {
                C(vm3Var, od9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    wm3 wm3Var2 = (wm3) arrayList6.get(size6);
                    View view4 = wm3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(wm3Var2.a);
                    arrayList6.remove(size6);
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            ArrayList arrayList7 = this.s;
            for (int size7 = arrayList7.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList8 = (ArrayList) arrayList7.get(size7);
                for (int size8 = arrayList8.size() - 1; size8 >= 0; size8--) {
                    od9 od9Var5 = (od9) arrayList8.get(size8);
                    View view5 = od9Var5.a;
                    if (view5 instanceof mh3) {
                        ((mh3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(od9Var5);
                    arrayList8.remove(size8);
                    if (arrayList8.isEmpty()) {
                        arrayList7.remove(arrayList8);
                    }
                }
            }
            ArrayList arrayList9 = this.u;
            for (int size9 = arrayList9.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList10 = (ArrayList) arrayList9.get(size9);
                for (int size10 = arrayList10.size() - 1; size10 >= 0; size10--) {
                    vm3 vm3Var2 = (vm3) arrayList10.get(size10);
                    od9 od9Var6 = vm3Var2.a;
                    if (od9Var6 != null) {
                        C(vm3Var2, od9Var6);
                    }
                    od9 od9Var7 = vm3Var2.b;
                    if (od9Var7 != null) {
                        C(vm3Var2, od9Var7);
                    }
                    if (arrayList10.isEmpty()) {
                        arrayList9.remove(arrayList10);
                    }
                }
            }
            z(this.x);
            z(this.w);
            z(this.v);
            z(this.y);
            e();
        }
    }

    @Override // wc9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // wc9
    public final void m() {
        ArrayList arrayList;
        int i;
        long j;
        ArrayList arrayList2 = this.o;
        boolean isEmpty = arrayList2.isEmpty();
        ArrayList arrayList3 = this.q;
        boolean isEmpty2 = arrayList3.isEmpty();
        ArrayList arrayList4 = this.r;
        boolean isEmpty3 = arrayList4.isEmpty();
        ArrayList arrayList5 = this.p;
        boolean isEmpty4 = arrayList5.isEmpty();
        if (isEmpty && isEmpty2 && isEmpty4 && isEmpty3) {
            return;
        }
        long j2 = (!this.A || isEmpty) ? 0L : 180L;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            byte b = 0;
            od9 od9Var = (od9) obj;
            View view = od9Var.a;
            this.x.add(od9Var);
            if (!(view instanceof mh3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new um3(this, od9Var, animate, view)).start();
            } else {
                mh3 mh3Var = (mh3) view;
                mh3 mh3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == mh3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = mh3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = mh3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    mh3Var.setElevation(-1.0f);
                    mh3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(mh3Var, fo.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new tm3(this, od9Var, mh3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(mh3Var, (Property<mh3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new tm3(this, od9Var, mh3Var, (byte) 1));
                    duration2.start();
                }
            }
            arrayList2 = arrayList;
            size = i;
            j2 = j;
        }
        final long j3 = j2;
        arrayList2.clear();
        if (!isEmpty2) {
            final ArrayList arrayList6 = new ArrayList(arrayList3);
            this.t.add(arrayList6);
            arrayList3.clear();
            final byte b2 = 0;
            new Runnable(this) { // from class: rm3
                public final /* synthetic */ qj3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b3 = b2;
                    long j4 = 180;
                    ArrayList arrayList7 = arrayList6;
                    switch (b3) {
                        case 0:
                            int size2 = arrayList7.size();
                            int i4 = 0;
                            while (true) {
                                qj3 qj3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    qj3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    wm3 wm3Var = (wm3) obj2;
                                    od9 od9Var2 = wm3Var.a;
                                    int i5 = wm3Var.b;
                                    int i6 = wm3Var.c;
                                    int i7 = wm3Var.d;
                                    int i8 = wm3Var.e;
                                    View view2 = od9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        qj3Var.C = i6 - i8;
                                    } else {
                                        qj3Var.B = i10;
                                    }
                                    mh3 mh3Var3 = qj3Var.z;
                                    if (mh3Var3 != null) {
                                        if (qj3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = mh3Var3.getMeasuredHeight();
                                            int i11 = qj3Var.B;
                                            qj3Var.C = measuredHeight3 - i11;
                                            qj3Var.z.setTopClip(i11);
                                            qj3Var.z.setBottomClip(qj3Var.C);
                                        } else if (qj3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = mh3Var3.getMeasuredHeight() - qj3Var.C;
                                            qj3Var.B = measuredHeight4;
                                            qj3Var.z.setTopClip(measuredHeight4);
                                            qj3Var.z.setBottomClip(qj3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    qj3Var.w.add(od9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ud3(qj3Var, od9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                qj3 qj3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    qj3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    vm3 vm3Var = (vm3) obj3;
                                    ArrayList arrayList8 = qj3Var2.y;
                                    od9 od9Var3 = vm3Var.a;
                                    od9 od9Var4 = vm3Var.b;
                                    if (od9Var3 != null && od9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = od9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(od9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(vm3Var.a);
                                        arrayList8.add(vm3Var.b);
                                        animatorSet.addListener(new b22(qj3Var2, vm3Var, od9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                }
                            }
                            break;
                    }
                }
            }.run();
        }
        if (!isEmpty3) {
            final ArrayList arrayList7 = new ArrayList(arrayList4);
            this.u.add(arrayList7);
            arrayList4.clear();
            final byte b3 = 1;
            new Runnable(this) { // from class: rm3
                public final /* synthetic */ qj3 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b3;
                    long j4 = 180;
                    ArrayList arrayList72 = arrayList7;
                    switch (b32) {
                        case 0:
                            int size2 = arrayList72.size();
                            int i4 = 0;
                            while (true) {
                                qj3 qj3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    qj3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    wm3 wm3Var = (wm3) obj2;
                                    od9 od9Var2 = wm3Var.a;
                                    int i5 = wm3Var.b;
                                    int i6 = wm3Var.c;
                                    int i7 = wm3Var.d;
                                    int i8 = wm3Var.e;
                                    View view2 = od9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        qj3Var.C = i6 - i8;
                                    } else {
                                        qj3Var.B = i10;
                                    }
                                    mh3 mh3Var3 = qj3Var.z;
                                    if (mh3Var3 != null) {
                                        if (qj3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = mh3Var3.getMeasuredHeight();
                                            int i11 = qj3Var.B;
                                            qj3Var.C = measuredHeight3 - i11;
                                            qj3Var.z.setTopClip(i11);
                                            qj3Var.z.setBottomClip(qj3Var.C);
                                        } else if (qj3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = mh3Var3.getMeasuredHeight() - qj3Var.C;
                                            qj3Var.B = measuredHeight4;
                                            qj3Var.z.setTopClip(measuredHeight4);
                                            qj3Var.z.setBottomClip(qj3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    qj3Var.w.add(od9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ud3(qj3Var, od9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                qj3 qj3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    qj3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    vm3 vm3Var = (vm3) obj3;
                                    ArrayList arrayList8 = qj3Var2.y;
                                    od9 od9Var3 = vm3Var.a;
                                    od9 od9Var4 = vm3Var.b;
                                    if (od9Var3 != null && od9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = od9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(od9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(vm3Var.a);
                                        arrayList8.add(vm3Var.b);
                                        animatorSet.addListener(new b22(qj3Var2, vm3Var, od9Var3, animatorSet, (byte) 2));
                                        animatorSet.start();
                                    }
                                    j4 = 180;
                                }
                            }
                            break;
                    }
                }
            }.run();
        }
        if (!isEmpty4) {
            final ArrayList arrayList8 = new ArrayList(arrayList5);
            this.s.add(arrayList8);
            arrayList5.clear();
            new Runnable(arrayList8, j3) { // from class: sm3
                public final /* synthetic */ ArrayList b;
                public final /* synthetic */ short c;

                /* JADX WARN: Type inference failed for: r1v1, types: [int, short] */
                {
                    this.c = (int) j3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    long j4 = this.c;
                    ArrayList arrayList9 = this.b;
                    int size2 = arrayList9.size();
                    int i4 = 0;
                    while (true) {
                        qj3 qj3Var = qj3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            qj3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        od9 od9Var2 = (od9) obj2;
                        View view2 = od9Var2.a;
                        qj3Var.v.add(od9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new um3(qj3Var, od9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // rra
    public final void p(od9 od9Var) {
        E(od9Var);
        View view = od9Var.a;
        if (!(view instanceof mh3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(od9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((od9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((od9) arrayList.get(i)).a instanceof mh3) {
                    ((mh3) ((od9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // rra
    public final boolean q(od9 od9Var, od9 od9Var2, v59 v59Var, int i, int i2, int i3, int i4) {
        View view = od9Var.a;
        if (!(view instanceof mh3)) {
            return false;
        }
        E(od9Var);
        E(od9Var2);
        View view2 = od9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        vm3 vm3Var = new vm3();
        vm3Var.a = od9Var;
        vm3Var.b = od9Var2;
        vm3Var.c = i;
        vm3Var.d = i2;
        vm3Var.e = i3;
        vm3Var.f = i4;
        this.r.add(vm3Var);
        return true;
    }

    @Override // rra
    public final boolean r(od9 od9Var, v59 v59Var, int i, int i2, int i3, int i4) {
        View view = od9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = od9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(od9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(od9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof mh3) {
            ((mh3) view2).setMoving(true);
        } else if (view2 instanceof bm3) {
            ((bm3) view2).a = true;
        }
        wm3 wm3Var = new wm3();
        wm3Var.a = od9Var;
        wm3Var.b = translationX;
        wm3Var.c = translationY;
        wm3Var.d = i3;
        wm3Var.e = i4;
        this.q.add(wm3Var);
        return true;
    }

    @Override // rra
    public final void s(od9 od9Var, v59 v59Var) {
        E(od9Var);
        this.o.add(od9Var);
        if (this.A) {
            return;
        }
        mh3 mh3Var = null;
        int i = 0;
        while (true) {
            nl3 nl3Var = this.D;
            if (i >= nl3Var.getChildCount()) {
                break;
            }
            View childAt = nl3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof mh3)) {
                mh3Var = (mh3) childAt;
            }
            i++;
        }
        if (od9Var.a == mh3Var) {
            this.z = mh3Var;
        }
    }

    @Override // rra
    public final void y() {
        ql3 ql3Var = this.E;
        if (ql3Var.c.K0() == 0) {
            View m = ql3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (ql3Var.w == 2) {
                ql3Var.w = (byte) 1;
            }
            vj3 vj3Var = ql3Var.n;
            if (vj3Var != null) {
                vj3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((od9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
