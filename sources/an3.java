// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class an3 extends r3b {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final xo3 D;
    public final /* synthetic */ ap3 E;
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
    public yk3 z;

    public an3(xo3 xo3Var, ap3 ap3Var) {
        this.E = ap3Var;
        this.m = false;
        this.D = xo3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, co9 co9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            fq3 fq3Var = (fq3) arrayList.get(size);
            if (C(fq3Var, co9Var) && fq3Var.a == null && fq3Var.b == null) {
                arrayList.remove(fq3Var);
            }
        }
    }

    public final boolean C(fq3 fq3Var, co9 co9Var) {
        if (fq3Var.b == co9Var) {
            fq3Var.b = null;
        } else {
            if (fq3Var.a != co9Var) {
                return false;
            }
            fq3Var.a = null;
        }
        View view = co9Var.a;
        View view2 = co9Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        d(co9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(co9 co9Var) {
        co9Var.a.animate().setInterpolator(F);
        f(co9Var);
    }

    @Override // ln9
    public final void f(co9 co9Var) {
        View view = co9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((gq3) arrayList.get(size)).a == co9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(co9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, co9Var);
        if (this.o.remove(co9Var)) {
            if (view instanceof yk3) {
                ((yk3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(co9Var);
        }
        if (this.p.remove(co9Var)) {
            if (view instanceof yk3) {
                ((yk3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(co9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, co9Var);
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
                if (((gq3) arrayList5.get(size4)).a == co9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(co9Var);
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
            if (arrayList7.remove(co9Var)) {
                if (view instanceof yk3) {
                    ((yk3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(co9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(co9Var);
        this.v.remove(co9Var);
        this.y.remove(co9Var);
        this.w.remove(co9Var);
        A();
    }

    @Override // ln9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            gq3 gq3Var = (gq3) arrayList.get(size);
            View view = gq3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(gq3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            co9 co9Var = (co9) arrayList2.get(size2);
            View view2 = co9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(co9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            co9 co9Var2 = (co9) arrayList3.get(size3);
            View view3 = co9Var2.a;
            if (view3 instanceof yk3) {
                ((yk3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(co9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            fq3 fq3Var = (fq3) arrayList4.get(size4);
            co9 co9Var3 = fq3Var.a;
            if (co9Var3 != null) {
                C(fq3Var, co9Var3);
            }
            co9 co9Var4 = fq3Var.b;
            if (co9Var4 != null) {
                C(fq3Var, co9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    gq3 gq3Var2 = (gq3) arrayList6.get(size6);
                    View view4 = gq3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(gq3Var2.a);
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
                    co9 co9Var5 = (co9) arrayList8.get(size8);
                    View view5 = co9Var5.a;
                    if (view5 instanceof yk3) {
                        ((yk3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(co9Var5);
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
                    fq3 fq3Var2 = (fq3) arrayList10.get(size10);
                    co9 co9Var6 = fq3Var2.a;
                    if (co9Var6 != null) {
                        C(fq3Var2, co9Var6);
                    }
                    co9 co9Var7 = fq3Var2.b;
                    if (co9Var7 != null) {
                        C(fq3Var2, co9Var7);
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

    @Override // ln9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // ln9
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
            co9 co9Var = (co9) obj;
            View view = co9Var.a;
            this.x.add(co9Var);
            if (!(view instanceof yk3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new eq3(this, co9Var, animate, view)).start();
            } else {
                yk3 yk3Var = (yk3) view;
                yk3 yk3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == yk3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = yk3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = yk3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    yk3Var.setElevation(-1.0f);
                    yk3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(yk3Var, uo.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new dq3(this, co9Var, yk3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(yk3Var, (Property<yk3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new dq3(this, co9Var, yk3Var, (byte) 1));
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
            new Runnable(this) { // from class: bq3
                public final /* synthetic */ an3 b;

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
                                an3 an3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    an3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    gq3 gq3Var = (gq3) obj2;
                                    co9 co9Var2 = gq3Var.a;
                                    int i5 = gq3Var.b;
                                    int i6 = gq3Var.c;
                                    int i7 = gq3Var.d;
                                    int i8 = gq3Var.e;
                                    View view2 = co9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        an3Var.C = i6 - i8;
                                    } else {
                                        an3Var.B = i10;
                                    }
                                    yk3 yk3Var3 = an3Var.z;
                                    if (yk3Var3 != null) {
                                        if (an3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = yk3Var3.getMeasuredHeight();
                                            int i11 = an3Var.B;
                                            an3Var.C = measuredHeight3 - i11;
                                            an3Var.z.setTopClip(i11);
                                            an3Var.z.setBottomClip(an3Var.C);
                                        } else if (an3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = yk3Var3.getMeasuredHeight() - an3Var.C;
                                            an3Var.B = measuredHeight4;
                                            an3Var.z.setTopClip(measuredHeight4);
                                            an3Var.z.setBottomClip(an3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    an3Var.w.add(co9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new lg3(an3Var, co9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                an3 an3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    an3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    fq3 fq3Var = (fq3) obj3;
                                    ArrayList arrayList8 = an3Var2.y;
                                    co9 co9Var3 = fq3Var.a;
                                    co9 co9Var4 = fq3Var.b;
                                    if (co9Var3 != null && co9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = co9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(co9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(fq3Var.a);
                                        arrayList8.add(fq3Var.b);
                                        animatorSet.addListener(new i32(an3Var2, fq3Var, co9Var3, animatorSet, (byte) 2));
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
            new Runnable(this) { // from class: bq3
                public final /* synthetic */ an3 b;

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
                                an3 an3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    an3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    gq3 gq3Var = (gq3) obj2;
                                    co9 co9Var2 = gq3Var.a;
                                    int i5 = gq3Var.b;
                                    int i6 = gq3Var.c;
                                    int i7 = gq3Var.d;
                                    int i8 = gq3Var.e;
                                    View view2 = co9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        an3Var.C = i6 - i8;
                                    } else {
                                        an3Var.B = i10;
                                    }
                                    yk3 yk3Var3 = an3Var.z;
                                    if (yk3Var3 != null) {
                                        if (an3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = yk3Var3.getMeasuredHeight();
                                            int i11 = an3Var.B;
                                            an3Var.C = measuredHeight3 - i11;
                                            an3Var.z.setTopClip(i11);
                                            an3Var.z.setBottomClip(an3Var.C);
                                        } else if (an3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = yk3Var3.getMeasuredHeight() - an3Var.C;
                                            an3Var.B = measuredHeight4;
                                            an3Var.z.setTopClip(measuredHeight4);
                                            an3Var.z.setBottomClip(an3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    an3Var.w.add(co9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new lg3(an3Var, co9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                an3 an3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    an3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    fq3 fq3Var = (fq3) obj3;
                                    ArrayList arrayList8 = an3Var2.y;
                                    co9 co9Var3 = fq3Var.a;
                                    co9 co9Var4 = fq3Var.b;
                                    if (co9Var3 != null && co9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = co9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(co9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(fq3Var.a);
                                        arrayList8.add(fq3Var.b);
                                        animatorSet.addListener(new i32(an3Var2, fq3Var, co9Var3, animatorSet, (byte) 2));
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
            new Runnable(arrayList8, j3) { // from class: cq3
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
                        an3 an3Var = an3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            an3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        co9 co9Var2 = (co9) obj2;
                        View view2 = co9Var2.a;
                        an3Var.v.add(co9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new eq3(an3Var, co9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // r3b
    public final void p(co9 co9Var) {
        E(co9Var);
        View view = co9Var.a;
        if (!(view instanceof yk3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(co9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((co9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((co9) arrayList.get(i)).a instanceof yk3) {
                    ((yk3) ((co9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // r3b
    public final boolean q(co9 co9Var, co9 co9Var2, mg9 mg9Var, int i, int i2, int i3, int i4) {
        View view = co9Var.a;
        if (!(view instanceof yk3)) {
            return false;
        }
        E(co9Var);
        E(co9Var2);
        View view2 = co9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        fq3 fq3Var = new fq3();
        fq3Var.a = co9Var;
        fq3Var.b = co9Var2;
        fq3Var.c = i;
        fq3Var.d = i2;
        fq3Var.e = i3;
        fq3Var.f = i4;
        this.r.add(fq3Var);
        return true;
    }

    @Override // r3b
    public final boolean r(co9 co9Var, mg9 mg9Var, int i, int i2, int i3, int i4) {
        View view = co9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = co9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(co9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(co9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof yk3) {
            ((yk3) view2).setMoving(true);
        } else if (view2 instanceof lp3) {
            ((lp3) view2).a = true;
        }
        gq3 gq3Var = new gq3();
        gq3Var.a = co9Var;
        gq3Var.b = translationX;
        gq3Var.c = translationY;
        gq3Var.d = i3;
        gq3Var.e = i4;
        this.q.add(gq3Var);
        return true;
    }

    @Override // r3b
    public final void s(co9 co9Var, mg9 mg9Var) {
        E(co9Var);
        this.o.add(co9Var);
        if (this.A) {
            return;
        }
        yk3 yk3Var = null;
        int i = 0;
        while (true) {
            xo3 xo3Var = this.D;
            if (i >= xo3Var.getChildCount()) {
                break;
            }
            View childAt = xo3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof yk3)) {
                yk3Var = (yk3) childAt;
            }
            i++;
        }
        if (co9Var.a == yk3Var) {
            this.z = yk3Var;
        }
    }

    @Override // r3b
    public final void y() {
        ap3 ap3Var = this.E;
        if (ap3Var.c.K0() == 0) {
            View m = ap3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (ap3Var.w == 2) {
                ap3Var.w = (byte) 1;
            }
            fn3 fn3Var = ap3Var.n;
            if (fn3Var != null) {
                fn3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((co9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
