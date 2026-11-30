// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bi3 extends ooa {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final zj3 D;
    public final /* synthetic */ ck3 E;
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
    public xf3 z;

    public bi3(zj3 zj3Var, ck3 ck3Var) {
        this.E = ck3Var;
        this.m = false;
        this.D = zj3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, na9 na9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            il3 il3Var = (il3) arrayList.get(size);
            if (C(il3Var, na9Var) && il3Var.a == null && il3Var.b == null) {
                arrayList.remove(il3Var);
            }
        }
    }

    public final boolean C(il3 il3Var, na9 na9Var) {
        if (il3Var.b == na9Var) {
            il3Var.b = null;
        } else {
            if (il3Var.a != na9Var) {
                return false;
            }
            il3Var.a = null;
        }
        View view = na9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(na9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(na9 na9Var) {
        na9Var.a.animate().setInterpolator(F);
        f(na9Var);
    }

    @Override // w99
    public final void f(na9 na9Var) {
        View view = na9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((jl3) arrayList.get(size)).a == na9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(na9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, na9Var);
        if (this.o.remove(na9Var)) {
            if (view instanceof xf3) {
                ((xf3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(na9Var);
        }
        if (this.p.remove(na9Var)) {
            if (view instanceof xf3) {
                ((xf3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(na9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, na9Var);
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
                if (((jl3) arrayList5.get(size4)).a == na9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(na9Var);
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
            if (arrayList7.remove(na9Var)) {
                if (view instanceof xf3) {
                    ((xf3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(na9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(na9Var);
        this.v.remove(na9Var);
        this.y.remove(na9Var);
        this.w.remove(na9Var);
        A();
    }

    @Override // w99
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            jl3 jl3Var = (jl3) arrayList.get(size);
            View view = jl3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(jl3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            na9 na9Var = (na9) arrayList2.get(size2);
            View view2 = na9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(na9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            na9 na9Var2 = (na9) arrayList3.get(size3);
            View view3 = na9Var2.a;
            if (view3 instanceof xf3) {
                ((xf3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(na9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            il3 il3Var = (il3) arrayList4.get(size4);
            na9 na9Var3 = il3Var.a;
            if (na9Var3 != null) {
                C(il3Var, na9Var3);
            }
            na9 na9Var4 = il3Var.b;
            if (na9Var4 != null) {
                C(il3Var, na9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    jl3 jl3Var2 = (jl3) arrayList6.get(size6);
                    View view4 = jl3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(jl3Var2.a);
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
                    na9 na9Var5 = (na9) arrayList8.get(size8);
                    View view5 = na9Var5.a;
                    if (view5 instanceof xf3) {
                        ((xf3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(na9Var5);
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
                    il3 il3Var2 = (il3) arrayList10.get(size10);
                    na9 na9Var6 = il3Var2.a;
                    if (na9Var6 != null) {
                        C(il3Var2, na9Var6);
                    }
                    na9 na9Var7 = il3Var2.b;
                    if (na9Var7 != null) {
                        C(il3Var2, na9Var7);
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

    @Override // w99
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // w99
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
            na9 na9Var = (na9) obj;
            View view = na9Var.a;
            this.x.add(na9Var);
            if (!(view instanceof xf3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new hl3(this, na9Var, animate, view)).start();
            } else {
                xf3 xf3Var = (xf3) view;
                xf3 xf3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == xf3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = xf3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = xf3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    xf3Var.setElevation(-1.0f);
                    xf3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(xf3Var, rn.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new gl3(this, na9Var, xf3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(xf3Var, (Property<xf3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new gl3(this, na9Var, xf3Var, (byte) 1));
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
            new Runnable(this) { // from class: el3
                public final /* synthetic */ bi3 b;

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
                                bi3 bi3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    bi3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    jl3 jl3Var = (jl3) obj2;
                                    na9 na9Var2 = jl3Var.a;
                                    int i5 = jl3Var.b;
                                    int i6 = jl3Var.c;
                                    int i7 = jl3Var.d;
                                    int i8 = jl3Var.e;
                                    View view2 = na9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        bi3Var.C = i6 - i8;
                                    } else {
                                        bi3Var.B = i10;
                                    }
                                    xf3 xf3Var3 = bi3Var.z;
                                    if (xf3Var3 != null) {
                                        if (bi3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = xf3Var3.getMeasuredHeight();
                                            int i11 = bi3Var.B;
                                            bi3Var.C = measuredHeight3 - i11;
                                            bi3Var.z.setTopClip(i11);
                                            bi3Var.z.setBottomClip(bi3Var.C);
                                        } else if (bi3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = xf3Var3.getMeasuredHeight() - bi3Var.C;
                                            bi3Var.B = measuredHeight4;
                                            bi3Var.z.setTopClip(measuredHeight4);
                                            bi3Var.z.setBottomClip(bi3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    bi3Var.w.add(na9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ec3(bi3Var, na9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                bi3 bi3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    bi3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    il3 il3Var = (il3) obj3;
                                    ArrayList arrayList8 = bi3Var2.y;
                                    na9 na9Var3 = il3Var.a;
                                    na9 na9Var4 = il3Var.b;
                                    if (na9Var3 != null && na9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = na9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(na9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(il3Var.a);
                                        arrayList8.add(il3Var.b);
                                        animatorSet.addListener(new db2(bi3Var2, il3Var, na9Var3, animatorSet, (byte) 1));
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
            new Runnable(this) { // from class: el3
                public final /* synthetic */ bi3 b;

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
                                bi3 bi3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    bi3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    jl3 jl3Var = (jl3) obj2;
                                    na9 na9Var2 = jl3Var.a;
                                    int i5 = jl3Var.b;
                                    int i6 = jl3Var.c;
                                    int i7 = jl3Var.d;
                                    int i8 = jl3Var.e;
                                    View view2 = na9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        bi3Var.C = i6 - i8;
                                    } else {
                                        bi3Var.B = i10;
                                    }
                                    xf3 xf3Var3 = bi3Var.z;
                                    if (xf3Var3 != null) {
                                        if (bi3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = xf3Var3.getMeasuredHeight();
                                            int i11 = bi3Var.B;
                                            bi3Var.C = measuredHeight3 - i11;
                                            bi3Var.z.setTopClip(i11);
                                            bi3Var.z.setBottomClip(bi3Var.C);
                                        } else if (bi3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = xf3Var3.getMeasuredHeight() - bi3Var.C;
                                            bi3Var.B = measuredHeight4;
                                            bi3Var.z.setTopClip(measuredHeight4);
                                            bi3Var.z.setBottomClip(bi3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    bi3Var.w.add(na9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ec3(bi3Var, na9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                bi3 bi3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    bi3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    il3 il3Var = (il3) obj3;
                                    ArrayList arrayList8 = bi3Var2.y;
                                    na9 na9Var3 = il3Var.a;
                                    na9 na9Var4 = il3Var.b;
                                    if (na9Var3 != null && na9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = na9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(na9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(il3Var.a);
                                        arrayList8.add(il3Var.b);
                                        animatorSet.addListener(new db2(bi3Var2, il3Var, na9Var3, animatorSet, (byte) 1));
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
            new Runnable(arrayList8, j3) { // from class: fl3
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
                        bi3 bi3Var = bi3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            bi3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        na9 na9Var2 = (na9) obj2;
                        View view2 = na9Var2.a;
                        bi3Var.v.add(na9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new hl3(bi3Var, na9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // ooa
    public final void p(na9 na9Var) {
        E(na9Var);
        View view = na9Var.a;
        if (!(view instanceof xf3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(na9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((na9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((na9) arrayList.get(i)).a instanceof xf3) {
                    ((xf3) ((na9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // ooa
    public final boolean q(na9 na9Var, na9 na9Var2, u29 u29Var, int i, int i2, int i3, int i4) {
        View view = na9Var.a;
        if (!(view instanceof xf3)) {
            return false;
        }
        E(na9Var);
        E(na9Var2);
        View view2 = na9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        il3 il3Var = new il3();
        il3Var.a = na9Var;
        il3Var.b = na9Var2;
        il3Var.c = i;
        il3Var.d = i2;
        il3Var.e = i3;
        il3Var.f = i4;
        this.r.add(il3Var);
        return true;
    }

    @Override // ooa
    public final boolean r(na9 na9Var, u29 u29Var, int i, int i2, int i3, int i4) {
        View view = na9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = na9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(na9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(na9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof xf3) {
            ((xf3) view2).setMoving(true);
        } else if (view2 instanceof ok3) {
            ((ok3) view2).a = true;
        }
        jl3 jl3Var = new jl3();
        jl3Var.a = na9Var;
        jl3Var.b = translationX;
        jl3Var.c = translationY;
        jl3Var.d = i3;
        jl3Var.e = i4;
        this.q.add(jl3Var);
        return true;
    }

    @Override // ooa
    public final void s(na9 na9Var, u29 u29Var) {
        E(na9Var);
        this.o.add(na9Var);
        if (this.A) {
            return;
        }
        xf3 xf3Var = null;
        int i = 0;
        while (true) {
            zj3 zj3Var = this.D;
            if (i >= zj3Var.getChildCount()) {
                break;
            }
            View childAt = zj3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof xf3)) {
                xf3Var = (xf3) childAt;
            }
            i++;
        }
        if (na9Var.a == xf3Var) {
            this.z = xf3Var;
        }
    }

    @Override // ooa
    public final void y() {
        ck3 ck3Var = this.E;
        if (ck3Var.c.K0() == 0) {
            View m = ck3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (ck3Var.w == 2) {
                ck3Var.w = (byte) 1;
            }
            gi3 gi3Var = ck3Var.n;
            if (gi3Var != null) {
                gi3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((na9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
