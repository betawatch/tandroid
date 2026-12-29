// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bl3 extends zva {
    public static final DecelerateInterpolator F = new DecelerateInterpolator();
    public boolean A;
    public int B;
    public int C;
    public final wm3 D;
    public final /* synthetic */ zm3 E;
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
    public yi3 z;

    public bl3(wm3 wm3Var, zm3 zm3Var) {
        this.E = zm3Var;
        this.m = false;
        this.D = wm3Var;
    }

    public final void A() {
        if (k()) {
            return;
        }
        e();
    }

    public final void B(ArrayList arrayList, ci9 ci9Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            eo3 eo3Var = (eo3) arrayList.get(size);
            if (C(eo3Var, ci9Var) && eo3Var.a == null && eo3Var.b == null) {
                arrayList.remove(eo3Var);
            }
        }
    }

    public final boolean C(eo3 eo3Var, ci9 ci9Var) {
        if (eo3Var.b == ci9Var) {
            eo3Var.b = null;
        } else {
            if (eo3Var.a != ci9Var) {
                return false;
            }
            eo3Var.a = null;
        }
        View view = ci9Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(ci9Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(ci9 ci9Var) {
        ci9Var.a.animate().setInterpolator(F);
        f(ci9Var);
    }

    @Override // lh9
    public final void f(ci9 ci9Var) {
        View view = ci9Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((fo3) arrayList.get(size)).a == ci9Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(ci9Var);
                arrayList.remove(size);
            }
        }
        B(this.r, ci9Var);
        if (this.o.remove(ci9Var)) {
            if (view instanceof yi3) {
                ((yi3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(ci9Var);
        }
        if (this.p.remove(ci9Var)) {
            if (view instanceof yi3) {
                ((yi3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(ci9Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, ci9Var);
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
                if (((fo3) arrayList5.get(size4)).a == ci9Var) {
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
        ArrayList arrayList6 = this.s;
        for (int size5 = arrayList6.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList7 = (ArrayList) arrayList6.get(size5);
            if (arrayList7.remove(ci9Var)) {
                if (view instanceof yi3) {
                    ((yi3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(ci9Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(ci9Var);
        this.v.remove(ci9Var);
        this.y.remove(ci9Var);
        this.w.remove(ci9Var);
        A();
    }

    @Override // lh9
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            fo3 fo3Var = (fo3) arrayList.get(size);
            View view = fo3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(fo3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ci9 ci9Var = (ci9) arrayList2.get(size2);
            View view2 = ci9Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(ci9Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ci9 ci9Var2 = (ci9) arrayList3.get(size3);
            View view3 = ci9Var2.a;
            if (view3 instanceof yi3) {
                ((yi3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(ci9Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            eo3 eo3Var = (eo3) arrayList4.get(size4);
            ci9 ci9Var3 = eo3Var.a;
            if (ci9Var3 != null) {
                C(eo3Var, ci9Var3);
            }
            ci9 ci9Var4 = eo3Var.b;
            if (ci9Var4 != null) {
                C(eo3Var, ci9Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    fo3 fo3Var2 = (fo3) arrayList6.get(size6);
                    View view4 = fo3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(fo3Var2.a);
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
                    ci9 ci9Var5 = (ci9) arrayList8.get(size8);
                    View view5 = ci9Var5.a;
                    if (view5 instanceof yi3) {
                        ((yi3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(ci9Var5);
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
                    eo3 eo3Var2 = (eo3) arrayList10.get(size10);
                    ci9 ci9Var6 = eo3Var2.a;
                    if (ci9Var6 != null) {
                        C(eo3Var2, ci9Var6);
                    }
                    ci9 ci9Var7 = eo3Var2.b;
                    if (ci9Var7 != null) {
                        C(eo3Var2, ci9Var7);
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

    @Override // lh9
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // lh9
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
            ci9 ci9Var = (ci9) obj;
            View view = ci9Var.a;
            this.x.add(ci9Var);
            if (!(view instanceof yi3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new do3(this, ci9Var, animate, view)).start();
            } else {
                yi3 yi3Var = (yi3) view;
                yi3 yi3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == yi3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = yi3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = yi3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    yi3Var.setElevation(-1.0f);
                    yi3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(yi3Var, fp.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new co3(this, ci9Var, yi3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(yi3Var, (Property<yi3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new co3(this, ci9Var, yi3Var, (byte) 1));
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
            new Runnable(this) { // from class: ao3
                public final /* synthetic */ bl3 b;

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
                                bl3 bl3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    bl3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    fo3 fo3Var = (fo3) obj2;
                                    ci9 ci9Var2 = fo3Var.a;
                                    int i5 = fo3Var.b;
                                    int i6 = fo3Var.c;
                                    int i7 = fo3Var.d;
                                    int i8 = fo3Var.e;
                                    View view2 = ci9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        bl3Var.C = i6 - i8;
                                    } else {
                                        bl3Var.B = i10;
                                    }
                                    yi3 yi3Var3 = bl3Var.z;
                                    if (yi3Var3 != null) {
                                        if (bl3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = yi3Var3.getMeasuredHeight();
                                            int i11 = bl3Var.B;
                                            bl3Var.C = measuredHeight3 - i11;
                                            bl3Var.z.setTopClip(i11);
                                            bl3Var.z.setBottomClip(bl3Var.C);
                                        } else if (bl3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = yi3Var3.getMeasuredHeight() - bl3Var.C;
                                            bl3Var.B = measuredHeight4;
                                            bl3Var.z.setTopClip(measuredHeight4);
                                            bl3Var.z.setBottomClip(bl3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    bl3Var.w.add(ci9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ne3(bl3Var, ci9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                bl3 bl3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    bl3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    eo3 eo3Var = (eo3) obj3;
                                    ArrayList arrayList8 = bl3Var2.y;
                                    ci9 ci9Var3 = eo3Var.a;
                                    ci9 ci9Var4 = eo3Var.b;
                                    if (ci9Var3 != null && ci9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = ci9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(ci9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(eo3Var.a);
                                        arrayList8.add(eo3Var.b);
                                        animatorSet.addListener(new d22(bl3Var2, eo3Var, ci9Var3, animatorSet, (byte) 2));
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
            new Runnable(this) { // from class: ao3
                public final /* synthetic */ bl3 b;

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
                                bl3 bl3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    bl3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    fo3 fo3Var = (fo3) obj2;
                                    ci9 ci9Var2 = fo3Var.a;
                                    int i5 = fo3Var.b;
                                    int i6 = fo3Var.c;
                                    int i7 = fo3Var.d;
                                    int i8 = fo3Var.e;
                                    View view2 = ci9Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        bl3Var.C = i6 - i8;
                                    } else {
                                        bl3Var.B = i10;
                                    }
                                    yi3 yi3Var3 = bl3Var.z;
                                    if (yi3Var3 != null) {
                                        if (bl3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = yi3Var3.getMeasuredHeight();
                                            int i11 = bl3Var.B;
                                            bl3Var.C = measuredHeight3 - i11;
                                            bl3Var.z.setTopClip(i11);
                                            bl3Var.z.setBottomClip(bl3Var.C);
                                        } else if (bl3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = yi3Var3.getMeasuredHeight() - bl3Var.C;
                                            bl3Var.B = measuredHeight4;
                                            bl3Var.z.setTopClip(measuredHeight4);
                                            bl3Var.z.setBottomClip(bl3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    bl3Var.w.add(ci9Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new ne3(bl3Var, ci9Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                bl3 bl3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    bl3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    eo3 eo3Var = (eo3) obj3;
                                    ArrayList arrayList8 = bl3Var2.y;
                                    ci9 ci9Var3 = eo3Var.a;
                                    ci9 ci9Var4 = eo3Var.b;
                                    if (ci9Var3 != null && ci9Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = ci9Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(ci9Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(eo3Var.a);
                                        arrayList8.add(eo3Var.b);
                                        animatorSet.addListener(new d22(bl3Var2, eo3Var, ci9Var3, animatorSet, (byte) 2));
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
            new Runnable(arrayList8, j3) { // from class: bo3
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
                        bl3 bl3Var = bl3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            bl3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        ci9 ci9Var2 = (ci9) obj2;
                        View view2 = ci9Var2.a;
                        bl3Var.v.add(ci9Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new do3(bl3Var, ci9Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // zva
    public final void p(ci9 ci9Var) {
        E(ci9Var);
        View view = ci9Var.a;
        if (!(view instanceof yi3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(ci9Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((ci9) arrayList.get(i)).a.setAlpha(0.0f);
                if (((ci9) arrayList.get(i)).a instanceof yi3) {
                    ((yi3) ((ci9) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // zva
    public final boolean q(ci9 ci9Var, ci9 ci9Var2, ua9 ua9Var, int i, int i2, int i3, int i4) {
        View view = ci9Var.a;
        if (!(view instanceof yi3)) {
            return false;
        }
        E(ci9Var);
        E(ci9Var2);
        View view2 = ci9Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        eo3 eo3Var = new eo3();
        eo3Var.a = ci9Var;
        eo3Var.b = ci9Var2;
        eo3Var.c = i;
        eo3Var.d = i2;
        eo3Var.e = i3;
        eo3Var.f = i4;
        this.r.add(eo3Var);
        return true;
    }

    @Override // zva
    public final boolean r(ci9 ci9Var, ua9 ua9Var, int i, int i2, int i3, int i4) {
        View view = ci9Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = ci9Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(ci9Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(ci9Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof yi3) {
            ((yi3) view2).setMoving(true);
        } else if (view2 instanceof kn3) {
            ((kn3) view2).a = true;
        }
        fo3 fo3Var = new fo3();
        fo3Var.a = ci9Var;
        fo3Var.b = translationX;
        fo3Var.c = translationY;
        fo3Var.d = i3;
        fo3Var.e = i4;
        this.q.add(fo3Var);
        return true;
    }

    @Override // zva
    public final void s(ci9 ci9Var, ua9 ua9Var) {
        E(ci9Var);
        this.o.add(ci9Var);
        if (this.A) {
            return;
        }
        yi3 yi3Var = null;
        int i = 0;
        while (true) {
            wm3 wm3Var = this.D;
            if (i >= wm3Var.getChildCount()) {
                break;
            }
            View childAt = wm3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof yi3)) {
                yi3Var = (yi3) childAt;
            }
            i++;
        }
        if (ci9Var.a == yi3Var) {
            this.z = yi3Var;
        }
    }

    @Override // zva
    public final void y() {
        zm3 zm3Var = this.E;
        if (zm3Var.c.K0() == 0) {
            View m = zm3Var.c.m(0);
            if (m != null) {
                m.invalidate();
            }
            if (zm3Var.w == 2) {
                zm3Var.w = (byte) 1;
            }
            gl3 gl3Var = zm3Var.n;
            if (gl3Var != null) {
                gl3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ci9) arrayList.get(size)).a.animate().cancel();
        }
    }
}
