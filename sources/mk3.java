// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class mk3 extends vxa {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final km3 D;
    public final /* synthetic */ nm3 E;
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
    public ii3 z;

    public mk3(km3 km3Var, nm3 nm3Var) {
        this.E = nm3Var;
        this.m = false;
        this.D = km3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, cj9 cj9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            rn3 rn3Var = (rn3) arrayList.get(size);
            if (C(rn3Var, cj9Var) && rn3Var.a == null && rn3Var.b == null) {
                arrayList.remove(rn3Var);
            }
        }
    }

    public final boolean C(rn3 rn3Var, cj9 cj9Var) {
        if (rn3Var.b == cj9Var) {
            rn3Var.b = null;
        } else {
            if (rn3Var.a != cj9Var) {
                return false;
            }
            rn3Var.a = null;
        }
        View view = cj9Var.a;
        View view2 = cj9Var.a;
        view.setAlpha(1.0f);
        view2.setTranslationX(0.0f);
        view2.setTranslationY(0.0f);
        d(cj9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(cj9 cj9Var) {
        cj9Var.a.animate().setInterpolator(F);
        f(cj9Var);
    }

    @Override // li9
    public final void f(cj9 cj9Var) {
        View view = cj9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((sn3) arrayList.get(size)).a == cj9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(cj9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, cj9Var);
        if (this.o.remove(cj9Var)) {
            if (view instanceof ii3) {
                ((ii3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(cj9Var);
        }
        if (this.p.remove(cj9Var)) {
            if (view instanceof ii3) {
                ((ii3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(cj9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, cj9Var);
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
                if (((sn3) arrayList5.get(size4)).a == cj9Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(cj9Var);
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
            if (arrayList7.remove(cj9Var)) {
                if (view instanceof ii3) {
                    ((ii3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(cj9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(cj9Var);
        this.v.remove(cj9Var);
        this.y.remove(cj9Var);
        this.w.remove(cj9Var);
        A();
    }

    @Override // li9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            sn3 sn3Var = (sn3) arrayList.get(size);
            View view = sn3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(sn3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            cj9 cj9Var = (cj9) arrayList2.get(size2);
            View view2 = cj9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(cj9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            cj9 cj9Var2 = (cj9) arrayList3.get(size3);
            View view3 = cj9Var2.a;
            if (view3 instanceof ii3) {
                ((ii3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(cj9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            rn3 rn3Var = (rn3) arrayList4.get(size4);
            cj9 cj9Var3 = rn3Var.a;
            if (cj9Var3 != null) {
                C(rn3Var, cj9Var3);
            }
            cj9 cj9Var4 = rn3Var.b;
            if (cj9Var4 != null) {
                C(rn3Var, cj9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    sn3 sn3Var2 = (sn3) arrayList6.get(size6);
                    View view4 = sn3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(sn3Var2.a);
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
                    cj9 cj9Var5 = (cj9) arrayList8.get(size8);
                    View view5 = cj9Var5.a;
                    if (view5 instanceof ii3) {
                        ((ii3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(cj9Var5);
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
                    rn3 rn3Var2 = (rn3) arrayList10.get(size10);
                    cj9 cj9Var6 = rn3Var2.a;
                    if (cj9Var6 != null) {
                        C(rn3Var2, cj9Var6);
                    }
                    cj9 cj9Var7 = rn3Var2.b;
                    if (cj9Var7 != null) {
                        C(rn3Var2, cj9Var7);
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

    @Override // li9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // li9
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
            cj9 cj9Var = (cj9) obj;
            View view = cj9Var.a;
            this.x.add(cj9Var);
            if (!(view instanceof ii3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new qn3(this, cj9Var, animate, view)).start();
            } else {
                ii3 ii3Var = (ii3) view;
                ii3 ii3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == ii3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = ii3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = ii3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    ii3Var.setElevation(-1.0f);
                    ii3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(ii3Var, to.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new pn3(this, cj9Var, ii3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(ii3Var, (Property<ii3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new pn3(this, cj9Var, ii3Var, (byte) 1));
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
            new Runnable(this) { // from class: nn3
                public final /* synthetic */ mk3 b;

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
                                mk3 mk3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    mk3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    sn3 sn3Var = (sn3) obj2;
                                    cj9 cj9Var2 = sn3Var.a;
                                    int i5 = sn3Var.b;
                                    int i6 = sn3Var.c;
                                    int i7 = sn3Var.d;
                                    int i8 = sn3Var.e;
                                    View view2 = cj9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        mk3Var.C = i6 - i8;
                                    } else {
                                        mk3Var.B = i10;
                                    }
                                    ii3 ii3Var3 = mk3Var.z;
                                    if (ii3Var3 != null) {
                                        if (mk3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = ii3Var3.getMeasuredHeight();
                                            int i11 = mk3Var.B;
                                            mk3Var.C = measuredHeight3 - i11;
                                            mk3Var.z.setTopClip(i11);
                                            mk3Var.z.setBottomClip(mk3Var.C);
                                        } else if (mk3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = ii3Var3.getMeasuredHeight() - mk3Var.C;
                                            mk3Var.B = measuredHeight4;
                                            mk3Var.z.setTopClip(measuredHeight4);
                                            mk3Var.z.setBottomClip(mk3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    mk3Var.w.add(cj9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new me3(mk3Var, cj9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                mk3 mk3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    mk3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    rn3 rn3Var = (rn3) obj3;
                                    ArrayList arrayList8 = mk3Var2.y;
                                    cj9 cj9Var3 = rn3Var.a;
                                    cj9 cj9Var4 = rn3Var.b;
                                    if (cj9Var3 != null && cj9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = cj9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(cj9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(rn3Var.a);
                                        arrayList8.add(rn3Var.b);
                                        animatorSet.addListener(new z12(mk3Var2, rn3Var, cj9Var3, animatorSet, (byte) 2));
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
            new Runnable(this) { // from class: nn3
                public final /* synthetic */ mk3 b;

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
                                mk3 mk3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    mk3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    sn3 sn3Var = (sn3) obj2;
                                    cj9 cj9Var2 = sn3Var.a;
                                    int i5 = sn3Var.b;
                                    int i6 = sn3Var.c;
                                    int i7 = sn3Var.d;
                                    int i8 = sn3Var.e;
                                    View view2 = cj9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        mk3Var.C = i6 - i8;
                                    } else {
                                        mk3Var.B = i10;
                                    }
                                    ii3 ii3Var3 = mk3Var.z;
                                    if (ii3Var3 != null) {
                                        if (mk3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = ii3Var3.getMeasuredHeight();
                                            int i11 = mk3Var.B;
                                            mk3Var.C = measuredHeight3 - i11;
                                            mk3Var.z.setTopClip(i11);
                                            mk3Var.z.setBottomClip(mk3Var.C);
                                        } else if (mk3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = ii3Var3.getMeasuredHeight() - mk3Var.C;
                                            mk3Var.B = measuredHeight4;
                                            mk3Var.z.setTopClip(measuredHeight4);
                                            mk3Var.z.setBottomClip(mk3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    mk3Var.w.add(cj9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new me3(mk3Var, cj9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                mk3 mk3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    mk3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    rn3 rn3Var = (rn3) obj3;
                                    ArrayList arrayList8 = mk3Var2.y;
                                    cj9 cj9Var3 = rn3Var.a;
                                    cj9 cj9Var4 = rn3Var.b;
                                    if (cj9Var3 != null && cj9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = cj9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(cj9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(rn3Var.a);
                                        arrayList8.add(rn3Var.b);
                                        animatorSet.addListener(new z12(mk3Var2, rn3Var, cj9Var3, animatorSet, (byte) 2));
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
            new Runnable(arrayList8, j3) { // from class: on3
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
                        mk3 mk3Var = mk3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            mk3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        cj9 cj9Var2 = (cj9) obj2;
                        View view2 = cj9Var2.a;
                        mk3Var.v.add(cj9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new qn3(mk3Var, cj9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // vxa
    public final void p(cj9 cj9Var) {
        E(cj9Var);
        View view = cj9Var.a;
        if (!(view instanceof ii3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(cj9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((cj9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((cj9) arrayList.get(i)).a instanceof ii3) {
                    ((ii3) ((cj9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // vxa
    public final boolean q(cj9 cj9Var, cj9 cj9Var2, mb9 mb9Var, int i, int i2, int i3, int i4) {
        View view = cj9Var.a;
        if (!(view instanceof ii3)) {
            return false;
        }
        E(cj9Var);
        E(cj9Var2);
        View view2 = cj9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        rn3 rn3Var = new rn3();
        rn3Var.a = cj9Var;
        rn3Var.b = cj9Var2;
        rn3Var.c = i;
        rn3Var.d = i2;
        rn3Var.e = i3;
        rn3Var.f = i4;
        this.r.add(rn3Var);
        return true;
    }

    @Override // vxa
    public final boolean r(cj9 cj9Var, mb9 mb9Var, int i, int i2, int i3, int i4) {
        View view = cj9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = cj9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(cj9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(cj9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof ii3) {
            ((ii3) view2).setMoving(true);
        } else if (view2 instanceof xm3) {
            ((xm3) view2).a = true;
        }
        sn3 sn3Var = new sn3();
        sn3Var.a = cj9Var;
        sn3Var.b = translationX;
        sn3Var.c = translationY;
        sn3Var.d = i3;
        sn3Var.e = i4;
        this.q.add(sn3Var);
        return true;
    }

    @Override // vxa
    public final void s(cj9 cj9Var, mb9 mb9Var) {
        E(cj9Var);
        this.o.add(cj9Var);
        if (this.A) {
            return;
        }
        ii3 ii3Var = null;
        int i = 0;
        while (true) {
            km3 km3Var = this.D;
            if (i >= km3Var.getChildCount()) {
                break;
            }
            View childAt = km3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof ii3)) {
                ii3Var = (ii3) childAt;
            }
            i++;
        }
        if (cj9Var.a == ii3Var) {
            this.z = ii3Var;
        }
    }

    @Override // vxa
    public final void y() {
        nm3 nm3Var = this.E;
        if (nm3Var.c.K0() == 0) {
            View m = nm3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (nm3Var.w == 2) {
                nm3Var.w = (byte) 1;
            }
            rk3 rk3Var = nm3Var.n;
            if (rk3Var != null) {
                rk3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((cj9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
