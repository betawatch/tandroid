// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ak3 extends oua {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final xl3 D;
    public final /* synthetic */ am3 E;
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
    public yh3 z;

    public ak3(xl3 xl3Var, am3 am3Var) {
        this.E = am3Var;
        this.m = false;
        this.D = xl3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, ig9 ig9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            fn3 fn3Var = (fn3) arrayList.get(size);
            if (C(fn3Var, ig9Var) && fn3Var.a == null && fn3Var.b == null) {
                arrayList.remove(fn3Var);
            }
        }
    }

    public final boolean C(fn3 fn3Var, ig9 ig9Var) {
        if (fn3Var.b == ig9Var) {
            fn3Var.b = null;
        } else {
            if (fn3Var.a != ig9Var) {
                return false;
            }
            fn3Var.a = null;
        }
        View view = ig9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(ig9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(ig9 ig9Var) {
        ig9Var.a.animate().setInterpolator(F);
        f(ig9Var);
    }

    @Override // rf9
    public final void f(ig9 ig9Var) {
        View view = ig9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((gn3) arrayList.get(size)).a == ig9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(ig9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, ig9Var);
        if (this.o.remove(ig9Var)) {
            if (view instanceof yh3) {
                ((yh3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(ig9Var);
        }
        if (this.p.remove(ig9Var)) {
            if (view instanceof yh3) {
                ((yh3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(ig9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, ig9Var);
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
                if (((gn3) arrayList5.get(size4)).a == ig9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(ig9Var);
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
            if (arrayList7.remove(ig9Var)) {
                if (view instanceof yh3) {
                    ((yh3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(ig9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(ig9Var);
        this.v.remove(ig9Var);
        this.y.remove(ig9Var);
        this.w.remove(ig9Var);
        A();
    }

    @Override // rf9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            gn3 gn3Var = (gn3) arrayList.get(size);
            View view = gn3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(gn3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ig9 ig9Var = (ig9) arrayList2.get(size2);
            View view2 = ig9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(ig9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ig9 ig9Var2 = (ig9) arrayList3.get(size3);
            View view3 = ig9Var2.a;
            if (view3 instanceof yh3) {
                ((yh3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(ig9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            fn3 fn3Var = (fn3) arrayList4.get(size4);
            ig9 ig9Var3 = fn3Var.a;
            if (ig9Var3 != null) {
                C(fn3Var, ig9Var3);
            }
            ig9 ig9Var4 = fn3Var.b;
            if (ig9Var4 != null) {
                C(fn3Var, ig9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    gn3 gn3Var2 = (gn3) arrayList6.get(size6);
                    View view4 = gn3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(gn3Var2.a);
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
                    ig9 ig9Var5 = (ig9) arrayList8.get(size8);
                    View view5 = ig9Var5.a;
                    if (view5 instanceof yh3) {
                        ((yh3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(ig9Var5);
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
                    fn3 fn3Var2 = (fn3) arrayList10.get(size10);
                    ig9 ig9Var6 = fn3Var2.a;
                    if (ig9Var6 != null) {
                        C(fn3Var2, ig9Var6);
                    }
                    ig9 ig9Var7 = fn3Var2.b;
                    if (ig9Var7 != null) {
                        C(fn3Var2, ig9Var7);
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

    @Override // rf9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // rf9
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
            ig9 ig9Var = (ig9) obj;
            View view = ig9Var.a;
            this.x.add(ig9Var);
            if (!(view instanceof yh3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new en3(this, ig9Var, animate, view)).start();
            } else {
                yh3 yh3Var = (yh3) view;
                yh3 yh3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == yh3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = yh3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = yh3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    yh3Var.setElevation(-1.0f);
                    yh3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(yh3Var, so.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new dn3(this, ig9Var, yh3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(yh3Var, (Property<yh3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new dn3(this, ig9Var, yh3Var, (byte) 1));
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
            new Runnable(this) { // from class: bn3
                public final /* synthetic */ ak3 b;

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
                                ak3 ak3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    ak3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    gn3 gn3Var = (gn3) obj2;
                                    ig9 ig9Var2 = gn3Var.a;
                                    int i5 = gn3Var.b;
                                    int i6 = gn3Var.c;
                                    int i7 = gn3Var.d;
                                    int i8 = gn3Var.e;
                                    View view2 = ig9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        ak3Var.C = i6 - i8;
                                    } else {
                                        ak3Var.B = i10;
                                    }
                                    yh3 yh3Var3 = ak3Var.z;
                                    if (yh3Var3 != null) {
                                        if (ak3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = yh3Var3.getMeasuredHeight();
                                            int i11 = ak3Var.B;
                                            ak3Var.C = measuredHeight3 - i11;
                                            ak3Var.z.setTopClip(i11);
                                            ak3Var.z.setBottomClip(ak3Var.C);
                                        } else if (ak3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = yh3Var3.getMeasuredHeight() - ak3Var.C;
                                            ak3Var.B = measuredHeight4;
                                            ak3Var.z.setTopClip(measuredHeight4);
                                            ak3Var.z.setBottomClip(ak3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    ak3Var.w.add(ig9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new fe3(ak3Var, ig9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                ak3 ak3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    ak3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    fn3 fn3Var = (fn3) obj3;
                                    ArrayList arrayList8 = ak3Var2.y;
                                    ig9 ig9Var3 = fn3Var.a;
                                    ig9 ig9Var4 = fn3Var.b;
                                    if (ig9Var3 != null && ig9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = ig9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(ig9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(fn3Var.a);
                                        arrayList8.add(fn3Var.b);
                                        animatorSet.addListener(new k22(ak3Var2, fn3Var, ig9Var3, animatorSet, (byte) 2));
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
            new Runnable(this) { // from class: bn3
                public final /* synthetic */ ak3 b;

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
                                ak3 ak3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    ak3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    gn3 gn3Var = (gn3) obj2;
                                    ig9 ig9Var2 = gn3Var.a;
                                    int i5 = gn3Var.b;
                                    int i6 = gn3Var.c;
                                    int i7 = gn3Var.d;
                                    int i8 = gn3Var.e;
                                    View view2 = ig9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        ak3Var.C = i6 - i8;
                                    } else {
                                        ak3Var.B = i10;
                                    }
                                    yh3 yh3Var3 = ak3Var.z;
                                    if (yh3Var3 != null) {
                                        if (ak3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = yh3Var3.getMeasuredHeight();
                                            int i11 = ak3Var.B;
                                            ak3Var.C = measuredHeight3 - i11;
                                            ak3Var.z.setTopClip(i11);
                                            ak3Var.z.setBottomClip(ak3Var.C);
                                        } else if (ak3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = yh3Var3.getMeasuredHeight() - ak3Var.C;
                                            ak3Var.B = measuredHeight4;
                                            ak3Var.z.setTopClip(measuredHeight4);
                                            ak3Var.z.setBottomClip(ak3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    ak3Var.w.add(ig9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new fe3(ak3Var, ig9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                ak3 ak3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    ak3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    fn3 fn3Var = (fn3) obj3;
                                    ArrayList arrayList8 = ak3Var2.y;
                                    ig9 ig9Var3 = fn3Var.a;
                                    ig9 ig9Var4 = fn3Var.b;
                                    if (ig9Var3 != null && ig9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = ig9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(ig9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(fn3Var.a);
                                        arrayList8.add(fn3Var.b);
                                        animatorSet.addListener(new k22(ak3Var2, fn3Var, ig9Var3, animatorSet, (byte) 2));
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
            new Runnable(arrayList8, j3) { // from class: cn3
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
                        ak3 ak3Var = ak3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            ak3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        ig9 ig9Var2 = (ig9) obj2;
                        View view2 = ig9Var2.a;
                        ak3Var.v.add(ig9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new en3(ak3Var, ig9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // oua
    public final void p(ig9 ig9Var) {
        E(ig9Var);
        View view = ig9Var.a;
        if (!(view instanceof yh3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(ig9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ig9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((ig9) arrayList.get(i)).a instanceof yh3) {
                    ((yh3) ((ig9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // oua
    public final boolean q(ig9 ig9Var, ig9 ig9Var2, t89 t89Var, int i, int i2, int i3, int i4) {
        View view = ig9Var.a;
        if (!(view instanceof yh3)) {
            return false;
        }
        E(ig9Var);
        E(ig9Var2);
        View view2 = ig9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        fn3 fn3Var = new fn3();
        fn3Var.a = ig9Var;
        fn3Var.b = ig9Var2;
        fn3Var.c = i;
        fn3Var.d = i2;
        fn3Var.e = i3;
        fn3Var.f = i4;
        this.r.add(fn3Var);
        return true;
    }

    @Override // oua
    public final boolean r(ig9 ig9Var, t89 t89Var, int i, int i2, int i3, int i4) {
        View view = ig9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = ig9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(ig9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(ig9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof yh3) {
            ((yh3) view2).setMoving(true);
        } else if (view2 instanceof lm3) {
            ((lm3) view2).a = true;
        }
        gn3 gn3Var = new gn3();
        gn3Var.a = ig9Var;
        gn3Var.b = translationX;
        gn3Var.c = translationY;
        gn3Var.d = i3;
        gn3Var.e = i4;
        this.q.add(gn3Var);
        return true;
    }

    @Override // oua
    public final void s(ig9 ig9Var, t89 t89Var) {
        E(ig9Var);
        this.o.add(ig9Var);
        if (this.A) {
            return;
        }
        yh3 yh3Var = null;
        int i = 0;
        while (true) {
            xl3 xl3Var = this.D;
            if (i >= xl3Var.getChildCount()) {
                break;
            }
            View childAt = xl3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof yh3)) {
                yh3Var = (yh3) childAt;
            }
            i++;
        }
        if (ig9Var.a == yh3Var) {
            this.z = yh3Var;
        }
    }

    @Override // oua
    public final void y() {
        am3 am3Var = this.E;
        if (am3Var.c.K0() == 0) {
            View m = am3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (am3Var.w == 2) {
                am3Var.w = (byte) 1;
            }
            fk3 fk3Var = am3Var.n;
            if (fk3Var != null) {
                fk3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ig9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
