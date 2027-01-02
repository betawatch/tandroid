// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hi3 extends lka {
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
    public fg3 z;

    public hi3(zj3 zj3Var, ck3 ck3Var) {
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

    public final void B(ArrayList arrayList, z89 z89Var) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            gl3 gl3Var = (gl3) arrayList.get(size);
            if (C(gl3Var, z89Var) && gl3Var.a == null && gl3Var.b == null) {
                arrayList.remove(gl3Var);
            }
        }
    }

    public final boolean C(gl3 gl3Var, z89 z89Var) {
        if (gl3Var.b == z89Var) {
            gl3Var.b = null;
        } else {
            if (gl3Var.a != z89Var) {
                return false;
            }
            gl3Var.a = null;
        }
        View view = z89Var.a;
        view.setAlpha(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        d(z89Var);
        return true;
    }

    public final void D() {
        this.B = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.C = ConnectionsManager.DEFAULT_DATACENTER_ID;
        this.z = null;
        this.A = false;
    }

    public final void E(z89 z89Var) {
        z89Var.a.animate().setInterpolator(F);
        f(z89Var);
    }

    @Override // i89
    public final void f(z89 z89Var) {
        View view = z89Var.a;
        view.animate().cancel();
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((hl3) arrayList.get(size)).a == z89Var) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                v(z89Var);
                arrayList.remove(size);
            }
        }
        B(this.r, z89Var);
        if (this.o.remove(z89Var)) {
            if (view instanceof fg3) {
                ((fg3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            d(z89Var);
        }
        if (this.p.remove(z89Var)) {
            if (view instanceof fg3) {
                ((fg3) view).setClipProgress(0.0f);
            } else {
                view.setAlpha(1.0f);
            }
            u(z89Var);
        }
        ArrayList arrayList2 = this.u;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList3 = (ArrayList) arrayList2.get(size2);
            B(arrayList3, z89Var);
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
                if (((hl3) arrayList5.get(size4)).a == z89Var) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    v(z89Var);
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
            if (arrayList7.remove(z89Var)) {
                if (view instanceof fg3) {
                    ((fg3) view).setClipProgress(1.0f);
                } else {
                    view.setAlpha(1.0f);
                }
                u(z89Var);
                if (arrayList7.isEmpty()) {
                    arrayList6.remove(size5);
                }
            }
        }
        this.x.remove(z89Var);
        this.v.remove(z89Var);
        this.y.remove(z89Var);
        this.w.remove(z89Var);
        A();
    }

    @Override // i89
    public final void g() {
        ArrayList arrayList = this.q;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            hl3 hl3Var = (hl3) arrayList.get(size);
            View view = hl3Var.a.a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            v(hl3Var.a);
            arrayList.remove(size);
        }
        ArrayList arrayList2 = this.o;
        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
            z89 z89Var = (z89) arrayList2.get(size2);
            View view2 = z89Var.a;
            view2.setTranslationY(0.0f);
            view2.setTranslationX(0.0f);
            d(z89Var);
            arrayList2.remove(size2);
        }
        ArrayList arrayList3 = this.p;
        int size3 = arrayList3.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            z89 z89Var2 = (z89) arrayList3.get(size3);
            View view3 = z89Var2.a;
            if (view3 instanceof fg3) {
                ((fg3) view3).setClipProgress(0.0f);
            } else {
                view3.setAlpha(1.0f);
            }
            u(z89Var2);
            arrayList3.remove(size3);
        }
        ArrayList arrayList4 = this.r;
        for (int size4 = arrayList4.size() - 1; size4 >= 0; size4--) {
            gl3 gl3Var = (gl3) arrayList4.get(size4);
            z89 z89Var3 = gl3Var.a;
            if (z89Var3 != null) {
                C(gl3Var, z89Var3);
            }
            z89 z89Var4 = gl3Var.b;
            if (z89Var4 != null) {
                C(gl3Var, z89Var4);
            }
        }
        arrayList4.clear();
        if (k()) {
            ArrayList arrayList5 = this.t;
            for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
                for (int size6 = arrayList6.size() - 1; size6 >= 0; size6--) {
                    hl3 hl3Var2 = (hl3) arrayList6.get(size6);
                    View view4 = hl3Var2.a.a;
                    view4.setTranslationY(0.0f);
                    view4.setTranslationX(0.0f);
                    v(hl3Var2.a);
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
                    z89 z89Var5 = (z89) arrayList8.get(size8);
                    View view5 = z89Var5.a;
                    if (view5 instanceof fg3) {
                        ((fg3) view5).setClipProgress(0.0f);
                    } else {
                        view5.setAlpha(1.0f);
                    }
                    u(z89Var5);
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
                    gl3 gl3Var2 = (gl3) arrayList10.get(size10);
                    z89 z89Var6 = gl3Var2.a;
                    if (z89Var6 != null) {
                        C(gl3Var2, z89Var6);
                    }
                    z89 z89Var7 = gl3Var2.b;
                    if (z89Var7 != null) {
                        C(gl3Var2, z89Var7);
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

    @Override // i89
    public final boolean k() {
        if (!this.p.isEmpty()) {
            return true;
        }
        ArrayList arrayList = this.r;
        return (arrayList.isEmpty() && this.q.isEmpty() && arrayList.isEmpty() && this.w.isEmpty() && this.x.isEmpty() && this.v.isEmpty() && this.y.isEmpty() && this.t.isEmpty() && this.s.isEmpty() && this.u.isEmpty()) ? false : true;
    }

    @Override // i89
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
            z89 z89Var = (z89) obj;
            View view = z89Var.a;
            this.x.add(z89Var);
            if (!(view instanceof fg3) || this.A) {
                arrayList = arrayList2;
                i = size;
                j = j2;
                ViewPropertyAnimator animate = view.animate();
                animate.setDuration(180L).setStartDelay(0L).alpha(0.0f).setListener(new fl3(this, z89Var, animate, view)).start();
            } else {
                fg3 fg3Var = (fg3) view;
                fg3 fg3Var2 = this.z;
                arrayList = arrayList2;
                DecelerateInterpolator decelerateInterpolator = F;
                if (view == fg3Var2) {
                    i = size;
                    if (this.B != Integer.MAX_VALUE) {
                        int measuredHeight = fg3Var2.getMeasuredHeight();
                        int i3 = this.B;
                        this.C = measuredHeight - i3;
                        this.z.setTopClip(i3);
                        this.z.setBottomClip(this.C);
                    } else if (this.C != Integer.MAX_VALUE) {
                        int measuredHeight2 = fg3Var2.getMeasuredHeight() - this.C;
                        this.B = measuredHeight2;
                        this.z.setTopClip(measuredHeight2);
                        this.z.setBottomClip(this.C);
                    }
                    fg3Var.setElevation(-1.0f);
                    fg3Var.setOutlineProvider(null);
                    ObjectAnimator duration = ObjectAnimator.ofFloat(fg3Var, hp.h, 1.0f).setDuration(180L);
                    duration.setInterpolator(decelerateInterpolator);
                    duration.addListener(new el3(this, z89Var, fg3Var, b));
                    duration.start();
                    j = j2;
                } else {
                    i = size;
                    j = j2;
                    ObjectAnimator duration2 = ObjectAnimator.ofFloat(fg3Var, (Property<fg3, Float>) View.ALPHA, 1.0f).setDuration(180L);
                    duration2.setInterpolator(decelerateInterpolator);
                    duration2.addListener(new el3(this, z89Var, fg3Var, (byte) 1));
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
            new Runnable(this) { // from class: cl3
                public final /* synthetic */ hi3 b;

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
                                hi3 hi3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList7.clear();
                                    hi3Var.t.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj2 = arrayList7.get(i4);
                                    i4++;
                                    hl3 hl3Var = (hl3) obj2;
                                    z89 z89Var2 = hl3Var.a;
                                    int i5 = hl3Var.b;
                                    int i6 = hl3Var.c;
                                    int i7 = hl3Var.d;
                                    int i8 = hl3Var.e;
                                    View view2 = z89Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        hi3Var.C = i6 - i8;
                                    } else {
                                        hi3Var.B = i10;
                                    }
                                    fg3 fg3Var3 = hi3Var.z;
                                    if (fg3Var3 != null) {
                                        if (hi3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = fg3Var3.getMeasuredHeight();
                                            int i11 = hi3Var.B;
                                            hi3Var.C = measuredHeight3 - i11;
                                            hi3Var.z.setTopClip(i11);
                                            hi3Var.z.setBottomClip(hi3Var.C);
                                        } else if (hi3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = fg3Var3.getMeasuredHeight() - hi3Var.C;
                                            hi3Var.B = measuredHeight4;
                                            hi3Var.z.setTopClip(measuredHeight4);
                                            hi3Var.z.setBottomClip(hi3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    hi3Var.w.add(z89Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new sb3(hi3Var, z89Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList7.size();
                            int i12 = 0;
                            while (true) {
                                hi3 hi3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList7.clear();
                                    hi3Var2.u.remove(arrayList7);
                                    break;
                                } else {
                                    Object obj3 = arrayList7.get(i12);
                                    i12++;
                                    gl3 gl3Var = (gl3) obj3;
                                    ArrayList arrayList8 = hi3Var2.y;
                                    z89 z89Var3 = gl3Var.a;
                                    z89 z89Var4 = gl3Var.b;
                                    if (z89Var3 != null && z89Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = z89Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(z89Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(gl3Var.a);
                                        arrayList8.add(gl3Var.b);
                                        animatorSet.addListener(new m02(hi3Var2, gl3Var, z89Var3, animatorSet, (byte) 2));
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
            new Runnable(this) { // from class: cl3
                public final /* synthetic */ hi3 b;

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
                                hi3 hi3Var = this.b;
                                if (i4 >= size2) {
                                    arrayList72.clear();
                                    hi3Var.t.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj2 = arrayList72.get(i4);
                                    i4++;
                                    hl3 hl3Var = (hl3) obj2;
                                    z89 z89Var2 = hl3Var.a;
                                    int i5 = hl3Var.b;
                                    int i6 = hl3Var.c;
                                    int i7 = hl3Var.d;
                                    int i8 = hl3Var.e;
                                    View view2 = z89Var2.a;
                                    int i9 = i7 - i5;
                                    int i10 = i8 - i6;
                                    if (i9 != 0) {
                                        view2.animate().translationX(0.0f);
                                    }
                                    if (i10 != 0) {
                                        view2.animate().translationY(0.0f);
                                    }
                                    if (i6 > i8) {
                                        hi3Var.C = i6 - i8;
                                    } else {
                                        hi3Var.B = i10;
                                    }
                                    fg3 fg3Var3 = hi3Var.z;
                                    if (fg3Var3 != null) {
                                        if (hi3Var.B != Integer.MAX_VALUE) {
                                            int measuredHeight3 = fg3Var3.getMeasuredHeight();
                                            int i11 = hi3Var.B;
                                            hi3Var.C = measuredHeight3 - i11;
                                            hi3Var.z.setTopClip(i11);
                                            hi3Var.z.setBottomClip(hi3Var.C);
                                        } else if (hi3Var.C != Integer.MAX_VALUE) {
                                            int measuredHeight4 = fg3Var3.getMeasuredHeight() - hi3Var.C;
                                            hi3Var.B = measuredHeight4;
                                            hi3Var.z.setTopClip(measuredHeight4);
                                            hi3Var.z.setBottomClip(hi3Var.C);
                                        }
                                    }
                                    ViewPropertyAnimator animate2 = view2.animate();
                                    hi3Var.w.add(z89Var2);
                                    animate2.setDuration(180L).setStartDelay(0L).setListener(new sb3(hi3Var, z89Var2, i9, view2, i10, animate2, (byte) 1)).start();
                                }
                            }
                        default:
                            int size3 = arrayList72.size();
                            int i12 = 0;
                            while (true) {
                                hi3 hi3Var2 = this.b;
                                if (i12 >= size3) {
                                    arrayList72.clear();
                                    hi3Var2.u.remove(arrayList72);
                                    break;
                                } else {
                                    Object obj3 = arrayList72.get(i12);
                                    i12++;
                                    gl3 gl3Var = (gl3) obj3;
                                    ArrayList arrayList8 = hi3Var2.y;
                                    z89 z89Var3 = gl3Var.a;
                                    z89 z89Var4 = gl3Var.b;
                                    if (z89Var3 != null && z89Var4 != null) {
                                        AnimatorSet animatorSet = new AnimatorSet();
                                        animatorSet.setDuration(j4);
                                        View view3 = z89Var3.a;
                                        Property property = View.ALPHA;
                                        animatorSet.playTogether(ObjectAnimator.ofFloat(view3, (Property<View, Float>) property, 0.0f), ObjectAnimator.ofFloat(z89Var4.a, (Property<View, Float>) property, 1.0f));
                                        arrayList8.add(gl3Var.a);
                                        arrayList8.add(gl3Var.b);
                                        animatorSet.addListener(new m02(hi3Var2, gl3Var, z89Var3, animatorSet, (byte) 2));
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
            new Runnable(arrayList8, j3) { // from class: dl3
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
                        hi3 hi3Var = hi3.this;
                        if (i4 >= size2) {
                            arrayList9.clear();
                            hi3Var.s.remove(arrayList9);
                            return;
                        }
                        Object obj2 = arrayList9.get(i4);
                        i4++;
                        z89 z89Var2 = (z89) obj2;
                        View view2 = z89Var2.a;
                        hi3Var.v.add(z89Var2);
                        ViewPropertyAnimator animate2 = view2.animate();
                        animate2.alpha(1.0f).setDuration(180L).setStartDelay(j4).setListener(new fl3(hi3Var, z89Var2, view2, animate2)).start();
                    }
                }
            }.run();
        }
        this.A = false;
    }

    @Override // lka
    public final void p(z89 z89Var) {
        E(z89Var);
        View view = z89Var.a;
        if (!(view instanceof fg3)) {
            view.setAlpha(0.0f);
        }
        ArrayList arrayList = this.p;
        arrayList.add(z89Var);
        if (arrayList.size() > 2) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((z89) arrayList.get(i)).a.setAlpha(0.0f);
                if (((z89) arrayList.get(i)).a instanceof fg3) {
                    ((fg3) ((z89) arrayList.get(i)).a).setMoving(true);
                }
            }
        }
    }

    @Override // lka
    public final boolean q(z89 z89Var, z89 z89Var2, a29 a29Var, int i, int i2, int i3, int i4) {
        View view = z89Var.a;
        if (!(view instanceof fg3)) {
            return false;
        }
        E(z89Var);
        E(z89Var2);
        View view2 = z89Var2.a;
        view.setAlpha(1.0f);
        view2.setAlpha(0.0f);
        view2.setTranslationX(0.0f);
        gl3 gl3Var = new gl3();
        gl3Var.a = z89Var;
        gl3Var.b = z89Var2;
        gl3Var.c = i;
        gl3Var.d = i2;
        gl3Var.e = i3;
        gl3Var.f = i4;
        this.r.add(gl3Var);
        return true;
    }

    @Override // lka
    public final boolean r(z89 z89Var, a29 a29Var, int i, int i2, int i3, int i4) {
        View view = z89Var.a;
        int translationX = i + ((int) view.getTranslationX());
        View view2 = z89Var.a;
        int translationY = i2 + ((int) view2.getTranslationY());
        E(z89Var);
        int i5 = i4 - translationY;
        if (i3 - translationX != 0) {
            view.setTranslationX(-r1);
        } else if (i5 == 0) {
            v(z89Var);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationY(-i5);
        }
        if (view2 instanceof fg3) {
            ((fg3) view2).setMoving(true);
        } else if (view2 instanceof nk3) {
            ((nk3) view2).a = true;
        }
        hl3 hl3Var = new hl3();
        hl3Var.a = z89Var;
        hl3Var.b = translationX;
        hl3Var.c = translationY;
        hl3Var.d = i3;
        hl3Var.e = i4;
        this.q.add(hl3Var);
        return true;
    }

    @Override // lka
    public final void s(z89 z89Var, a29 a29Var) {
        E(z89Var);
        this.o.add(z89Var);
        if (this.A) {
            return;
        }
        fg3 fg3Var = null;
        int i = 0;
        while (true) {
            zj3 zj3Var = this.D;
            if (i >= zj3Var.getChildCount()) {
                break;
            }
            View childAt = zj3Var.getChildAt(i);
            if (childAt.getTop() > Integer.MIN_VALUE && (childAt instanceof fg3)) {
                fg3Var = (fg3) childAt;
            }
            i++;
        }
        if (z89Var.a == fg3Var) {
            this.z = fg3Var;
        }
    }

    @Override // lka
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
            mi3 mi3Var = ck3Var.n;
            if (mi3Var != null) {
                mi3Var.b();
            }
        }
    }

    public final void z(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((z89) arrayList.get(size)).a.animate().cancel();
        }
    }
}
