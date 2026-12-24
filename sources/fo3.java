// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fo3 extends n5b {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final cq3 D;
    public final /* synthetic */ fq3 E;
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
    public cm3 z;

    public fo3(cq3 cq3Var, fq3 fq3Var) {
        this.E = fq3Var;
        this.m = false;
        this.D = cq3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, vp9 vp9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            kr3 kr3Var = (kr3) arrayList.get(size);
            if (C(kr3Var, vp9Var) && kr3Var.a == null && kr3Var.b == null) {
                arrayList.remove(kr3Var);
            }
        }
    }

    public final boolean C(kr3 kr3Var, vp9 vp9Var) {
        if (kr3Var.b == vp9Var) {
            kr3Var.b = null;
        } else {
            if (kr3Var.a != vp9Var) {
                return false;
            }
            kr3Var.a = null;
        }
        View view = vp9Var.a;
        View view2 = vp9Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        d(vp9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(vp9 vp9Var) {
        vp9Var.a.animate().setInterpolator(F);
        f(vp9Var);
    }

    @Override // ep9
    public final void f(vp9 vp9Var) {
        View view = vp9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((lr3) arrayList.get(size)).a == vp9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(vp9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, vp9Var);
        if (this.o.remove(vp9Var)) {
            if (view instanceof cm3) {
                ((cm3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(vp9Var);
        }
        if (this.p.remove(vp9Var)) {
            if (view instanceof cm3) {
                ((cm3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(vp9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, vp9Var);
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
                if (((lr3) arrayList5.get(size4)).a == vp9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(vp9Var);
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
            if (arrayList7.remove(vp9Var)) {
                if (view instanceof cm3) {
                    ((cm3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(vp9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(vp9Var);
        this.v.remove(vp9Var);
        this.y.remove(vp9Var);
        this.w.remove(vp9Var);
        A();
    }

    @Override // ep9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            lr3 lr3Var = (lr3) arrayList.get(size);
            View view = lr3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(lr3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            vp9 vp9Var = (vp9) arrayList2.get(size2);
            View view2 = vp9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(vp9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            vp9 vp9Var2 = (vp9) arrayList3.get(size3);
            View view3 = vp9Var2.a;
            if (view3 instanceof cm3) {
                ((cm3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(vp9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            kr3 kr3Var = (kr3) arrayList4.get(size4);
            vp9 vp9Var3 = kr3Var.a;
            if (vp9Var3 != null) {
                C(kr3Var, vp9Var3);
            }
            vp9 vp9Var4 = kr3Var.b;
            if (vp9Var4 != null) {
                C(kr3Var, vp9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    lr3 lr3Var2 = (lr3) arrayList6.get(size6);
                    View view4 = lr3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(lr3Var2.a);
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
                    vp9 vp9Var5 = (vp9) arrayList8.get(size8);
                    View view5 = vp9Var5.a;
                    if (view5 instanceof cm3) {
                        ((cm3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(vp9Var5);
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
                    kr3 kr3Var2 = (kr3) arrayList10.get(size10);
                    vp9 vp9Var6 = kr3Var2.a;
                    if (vp9Var6 != null) {
                        C(kr3Var2, vp9Var6);
                    }
                    vp9 vp9Var7 = kr3Var2.b;
                    if (vp9Var7 != null) {
                        C(kr3Var2, vp9Var7);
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

    @Override // ep9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // ep9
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
            vp9 vp9Var = (vp9) obj;
            View view = vp9Var.a;
            this.x.add(vp9Var);
            if (!(view instanceof cm3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new jr3(this, vp9Var, animate, view)).start();
            } else {
                cm3 cm3Var = (cm3) view;
                cm3 cm3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == cm3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = cm3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = cm3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    cm3Var.setElevation(-1.0f);
                    cm3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(cm3Var, up.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new ir3(this, vp9Var, cm3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(cm3Var, (Property<cm3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new ir3(this, vp9Var, cm3Var, (byte) 1));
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
            new Runnable(this) { // from class: gr3
                public final /* synthetic */ fo3 b;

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
                                fo3 fo3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    fo3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    lr3 lr3Var = (lr3) obj2;
                                    vp9 vp9Var2 = lr3Var.a;
                                    int i5 = lr3Var.b;
                                    int i6 = lr3Var.c;
                                    int i7 = lr3Var.d;
                                    int i8 = lr3Var.e;
                                    View view2 = vp9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        fo3Var.C = i6 - i8;
                                    } else {
                                        fo3Var.B = i10;
                                    }
                                    cm3 cm3Var3 = fo3Var.z;
                                    if (cm3Var3 != null) {
                                        if (fo3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = cm3Var3.getMeasuredHeight();
                                            int i11 = fo3Var.B;
                                            fo3Var.C = measuredHeight3 - i11;
                                            fo3Var.z.setTopClip(i11);
                                            fo3Var.z.setBottomClip(fo3Var.C);
                                        } else if (fo3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = cm3Var3.getMeasuredHeight() - fo3Var.C;
                                            fo3Var.B = measuredHeight4;
                                            fo3Var.z.setTopClip(measuredHeight4);
                                            fo3Var.z.setBottomClip(fo3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    fo3Var.w.add(vp9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ph3(fo3Var, vp9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                fo3 fo3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    fo3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    kr3 kr3Var = (kr3) obj3;
                                    ArrayList arrayList8 = fo3Var2.y;
                                    vp9 vp9Var3 = kr3Var.a;
                                    vp9 vp9Var4 = kr3Var.b;
                                    if (vp9Var3 != null && vp9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = vp9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(vp9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(kr3Var.a);
                                        arrayList8.add(kr3Var.b);
                                        animatorSet.addListener(new f42(fo3Var2, kr3Var, vp9Var3, animatorSet, (byte) 2));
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
            new Runnable(this) { // from class: gr3
                public final /* synthetic */ fo3 b;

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
                                fo3 fo3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    fo3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    lr3 lr3Var = (lr3) obj2;
                                    vp9 vp9Var2 = lr3Var.a;
                                    int i5 = lr3Var.b;
                                    int i6 = lr3Var.c;
                                    int i7 = lr3Var.d;
                                    int i8 = lr3Var.e;
                                    View view2 = vp9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        fo3Var.C = i6 - i8;
                                    } else {
                                        fo3Var.B = i10;
                                    }
                                    cm3 cm3Var3 = fo3Var.z;
                                    if (cm3Var3 != null) {
                                        if (fo3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = cm3Var3.getMeasuredHeight();
                                            int i11 = fo3Var.B;
                                            fo3Var.C = measuredHeight3 - i11;
                                            fo3Var.z.setTopClip(i11);
                                            fo3Var.z.setBottomClip(fo3Var.C);
                                        } else if (fo3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = cm3Var3.getMeasuredHeight() - fo3Var.C;
                                            fo3Var.B = measuredHeight4;
                                            fo3Var.z.setTopClip(measuredHeight4);
                                            fo3Var.z.setBottomClip(fo3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    fo3Var.w.add(vp9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ph3(fo3Var, vp9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                fo3 fo3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    fo3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    kr3 kr3Var = (kr3) obj3;
                                    ArrayList arrayList8 = fo3Var2.y;
                                    vp9 vp9Var3 = kr3Var.a;
                                    vp9 vp9Var4 = kr3Var.b;
                                    if (vp9Var3 != null && vp9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = vp9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(vp9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(kr3Var.a);
                                        arrayList8.add(kr3Var.b);
                                        animatorSet.addListener(new f42(fo3Var2, kr3Var, vp9Var3, animatorSet, (byte) 2));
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
            new Runnable(arrayList8, j3) { // from class: hr3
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
                        fo3 fo3Var = fo3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            fo3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        vp9 vp9Var2 = (vp9) obj2;
                        View view2 = vp9Var2.a;
                        fo3Var.v.add(vp9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new jr3(fo3Var, vp9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // n5b
    public final void p(vp9 vp9Var) {
        E(vp9Var);
        View view = vp9Var.a;
        if (!(view instanceof cm3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(vp9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((vp9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((vp9) arrayList.get(i)).a instanceof cm3) {
                    ((cm3) ((vp9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // n5b
    public final boolean q(vp9 vp9Var, vp9 vp9Var2, gi9 gi9Var, int i, int i2, int i3, int i4) {
        View view = vp9Var.a;
        if (!(view instanceof cm3)) {
            return false;
        }
        E(vp9Var);
        E(vp9Var2);
        View view2 = vp9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        kr3 kr3Var = new kr3();
        kr3Var.a = vp9Var;
        kr3Var.b = vp9Var2;
        kr3Var.c = i;
        kr3Var.d = i2;
        kr3Var.e = i3;
        kr3Var.f = i4;
        this.r.add(kr3Var);
        return true;
    }

    @Override // n5b
    public final boolean r(vp9 vp9Var, gi9 gi9Var, int i, int i2, int i3, int i4) {
        View view = vp9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = vp9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(vp9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(vp9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof cm3) {
            ((cm3) view2).setMoving(true);
        } else if (view2 instanceof qq3) {
            ((qq3) view2).a = true;
        }
        lr3 lr3Var = new lr3();
        lr3Var.a = vp9Var;
        lr3Var.b = translationX;
        lr3Var.c = translationY;
        lr3Var.d = i3;
        lr3Var.e = i4;
        this.q.add(lr3Var);
        return true;
    }

    @Override // n5b
    public final void s(vp9 vp9Var, gi9 gi9Var) {
        E(vp9Var);
        this.o.add(vp9Var);
        if (this.A) {
            return;
        }
        cm3 cm3Var = null;
        int i = 0;
        while (true) {
            cq3 cq3Var = this.D;
            if (i >= cq3Var.getChildCount()) {
                break;
            }
            View childAt = cq3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof cm3)) {
                cm3Var = (cm3) childAt;
            }
            i++;
        }
        if (vp9Var.a == cm3Var) {
            this.z = cm3Var;
        }
    }

    @Override // n5b
    public final void y() {
        fq3 fq3Var = this.E;
        if (fq3Var.c.K0() == 0) {
            View m = fq3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (fq3Var.w == 2) {
                fq3Var.w = (byte) 1;
            }
            ko3 ko3Var = fq3Var.n;
            if (ko3Var != null) {
                ko3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((vp9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
