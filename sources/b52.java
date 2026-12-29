// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.Property;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b52 extends xg9 {
    public lm4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final /* synthetic */ c52 b0;
    public final Context r;
    public w42 w;
    public bz1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final ol4 L = new ol4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final cp Y = new cp((int[]) null);
    public final o1 a0 = new o1(this, (byte) 18);

    public b52(c52 c52Var, Context context) {
        this.b0 = c52Var;
        this.r = context;
    }

    @Override // kg9
    public final String F(int i) {
        return null;
    }

    @Override // kg9
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // xg9
    public final int M(int i) {
        if (i == 0) {
            return this.s.size();
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        int i3 = 1;
        if (i2 >= arrayList.size()) {
            return 1;
        }
        ArrayList arrayList2 = (ArrayList) this.U.get(arrayList.get(i2));
        if (arrayList2 == null) {
            return 0;
        }
        int size = arrayList2.size();
        if (i2 == 0 && this.s.isEmpty()) {
            i3 = 0;
        }
        return size + i3;
    }

    @Override // xg9
    public final Object O(int i, int i2) {
        ArrayList arrayList;
        if (i == 0) {
            if (i2 < this.s.size()) {
                return this.s.get(i2);
            }
            return null;
        }
        int i3 = i - 1;
        ArrayList arrayList2 = this.T;
        if (i3 >= arrayList2.size() || (arrayList = (ArrayList) this.U.get(arrayList2.get(i3))) == null) {
            return null;
        }
        int i4 = i2 - ((i3 == 0 && this.s.isEmpty()) ? 0 : 1);
        if (i4 < 0 || i4 >= arrayList.size()) {
            return null;
        }
        return arrayList.get(i4);
    }

    @Override // xg9
    public final int P(int i, int i2) {
        if (i == 0) {
            return 1;
        }
        if (i == R() - 1) {
            return 3;
        }
        int i3 = i - 1;
        if (i3 < this.T.size()) {
            return (!(i3 == 0 && this.s.isEmpty()) && i2 == 0) ? 0 : 4;
        }
        return 2;
    }

    @Override // xg9
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override // xg9
    public final View T(int i, View view) {
        ule uleVar = this.b0.c;
        kd5 kd5Var = (kd5) view;
        if (kd5Var == null) {
            kd5Var = new kd5(this.r, uleVar);
            kd5Var.setBackgroundColor(yle.u0(yle.Y6, uleVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            kd5Var.setAlpha(0.0f);
            return kd5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        if (i2 < arrayList.size()) {
            kd5Var.setAlpha(1.0f);
            if (((ArrayList) this.U.get((String) arrayList.get(i2))) != null) {
                kd5Var.setText((i2 != 0 || this.s.isEmpty()) ? fj6.e0(((dc7) r0.get(0)).k.date, false) : fj6.M0(2131749194, null));
            }
        }
        return view;
    }

    @Override // xg9
    public final void W(int i, int i2, ci9 ci9Var) {
        int i3 = i2;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.U;
        ArrayList arrayList = this.T;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((kd5) view).setText((i5 != 0 || this.s.isEmpty()) ? fj6.e0(((dc7) r3.get(0)).k.date, false) : fj6.M0(2131749194, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            cpa cpaVar = (cpa) view;
            if (i == 0) {
                v42 v42Var = (v42) O(S(i3), Q(i3));
                int i6 = v42Var.a;
                if (i6 != 0) {
                    cpaVar.d(v42Var.b, v42Var.c, null, null, i6, false);
                } else {
                    cpaVar.d(v42Var.b, v42Var.c, v42Var.d.toUpperCase().substring(0, Math.min(v42Var.d.length(), 4)), v42Var.e, 0, false);
                }
                File file = v42Var.f;
                c52 c52Var = this.b0;
                if (file != null) {
                    cpaVar.b(c52Var.j0.containsKey(file.toString()), !c52Var.m0);
                    return;
                } else {
                    cpaVar.b(false, !c52Var.m0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                dc7 dc7Var = (dc7) arrayList2.get(i3);
                boolean z2 = cpaVar.getMessage() != null && cpaVar.getMessage().j1() == dc7Var.j1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.W)) {
                    z = true;
                }
                cpaVar.c(dc7Var, z);
                cpaVar.getViewTreeObserver().addOnPreDrawListener(new a52(this, cpaVar, dc7Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        c52 c52Var = this.b0;
        u42 u42Var = c52Var.P;
        q42 q42Var = c52Var.N;
        bz1 bz1Var = this.x;
        if (bz1Var != null) {
            nm.r(bz1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (q42Var.getAdapter() != u42Var) {
                q42Var.setAdapter(u42Var);
            }
            f();
        } else {
            bz1 bz1Var2 = new bz1(this, str, (byte) 15);
            this.x = bz1Var2;
            nm.i3(bz1Var2, 300L);
        }
        if (c52Var.o0 || !u42Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, nm4.n3[2], str, z);
                return;
            }
            lm4 lm4Var = (lm4) arrayList.get(i);
            byte b = lm4Var.d;
            if (b == 4) {
                TLObject tLObject = lm4Var.f;
                if (tLObject instanceof k2d) {
                    j = ((k2d) tLObject).id;
                } else if (tLObject instanceof bxb) {
                    j = -((bxb) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                jm4 jm4Var = lm4Var.g;
                j3 = jm4Var.b;
                j4 = jm4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, w42] */
    public final void Z(final long j, final long j2, final long j3, lm4 lm4Var, final String str, boolean z) {
        c52 c52Var = this.b0;
        q42 q42Var = c52Var.N;
        p42 p42Var = c52Var.d0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) lm4Var.d) + str;
        String str3 = this.M;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.H = lm4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        w42 w42Var = this.w;
        if (w42Var != null) {
            nm.r(w42Var);
        }
        o1 o1Var = this.a0;
        nm.r(o1Var);
        if (z2 && z) {
            return;
        }
        ArrayList arrayList = this.Q;
        ArrayList arrayList2 = this.P;
        ArrayList arrayList3 = this.R;
        if (z3) {
            arrayList3.clear();
            this.T.clear();
            this.U.clear();
            this.W = true;
            p42Var.setVisibility(0);
            f();
            this.X++;
            if (q42Var.getPinnedHeader() != null) {
                q42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            p42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final j5 a = j5.a(t9f.w0);
        ?? r0 = new Runnable() { // from class: w42
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                j5 j5Var;
                int i2;
                long j4;
                final ArrayList arrayList4;
                long j5;
                n5e n5eVar;
                j5 j5Var2 = a;
                int i3 = j5Var2.a;
                final b52 b52Var = b52.this;
                ArrayList arrayList5 = b52Var.R;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    k5e k5eVar = new k5e();
                    k5eVar.q = str4;
                    k5eVar.limit = 20;
                    k5eVar.filter = b52Var.H.e;
                    k5eVar.peer = mk7.w1(i3).n1(j6);
                    if (j7 > 0) {
                        k5eVar.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        k5eVar.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.N) && !arrayList5.isEmpty()) {
                        k5eVar.offset_id = ((dc7) h50.g(1, arrayList5)).j1();
                    } else {
                        k5eVar.offset_id = 0;
                    }
                    j5Var = j5Var2;
                    arrayList4 = null;
                    n5eVar = k5eVar;
                } else {
                    if (TextUtils.isEmpty(str4)) {
                        j5Var = j5Var2;
                        i2 = 20;
                        j4 = j8;
                        arrayList4 = null;
                    } else {
                        ArrayList arrayList6 = new ArrayList();
                        j4 = j8;
                        j5Var = j5Var2;
                        i2 = 20;
                        cn7.c0(i3).R0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    n5e n5eVar2 = new n5e();
                    n5eVar2.limit = i2;
                    n5eVar2.q = str4;
                    n5eVar2.filter = b52Var.H.e;
                    if (j7 > 0) {
                        n5eVar2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        n5eVar2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(b52Var.N) && !arrayList5.isEmpty()) {
                        dc7 dc7Var = (dc7) h50.g(1, arrayList5);
                        n5eVar2.offset_id = dc7Var.j1();
                        n5eVar2.offset_rate = b52Var.K;
                        ukc ukcVar = dc7Var.k.peer_id;
                        long j9 = ukcVar.channel_id;
                        if (j9 == 0) {
                            j9 = ukcVar.chat_id;
                            if (j9 == 0) {
                                j5 = ukcVar.user_id;
                                n5eVar2.offset_peer = mk7.w1(i3).n1(j5);
                                n5eVar = n5eVar2;
                            }
                        }
                        j5 = -j9;
                        n5eVar2.offset_peer = mk7.w1(i3).n1(j5);
                        n5eVar = n5eVar2;
                    } else {
                        n5eVar2.offset_rate = 0;
                        n5eVar2.offset_id = 0;
                        n5eVar2.offset_peer = new o8c();
                        n5eVar = n5eVar2;
                    }
                }
                b52Var.N = str4;
                b52Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                nm4.K1(b52Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final j5 j5Var3 = j5Var;
                connectionsManager.sendRequest(n5eVar, new RequestDelegate() { // from class: x42
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        j5 j5Var4 = j5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            ifd ifdVar = (ifd) tLObject;
                            int size = ifdVar.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                dc7 dc7Var2 = new dc7(j5Var4.a, ifdVar.messages.get(i5), false, true);
                                dc7Var2.a6(str5, true);
                                arrayList8.add(dc7Var2);
                            }
                        }
                        nm.h3(new ph1(b52.this, i4, tL_error, tLObject, j5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        nm.i3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        c52Var.b0.setViewType(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a0(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        boolean z2;
        AnimatorSet animatorSet;
        c52 c52Var = this.b0;
        nm4 nm4Var = c52Var.W;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.V;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((lm4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((lm4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((lm4) arrayList3.get(i)).d == 6) {
                z5 = true;
            }
            i++;
        }
        boolean z6 = ((arrayList == null || arrayList.isEmpty()) && (arrayList2 == null || arrayList2.isEmpty())) ? false : true;
        if ((z3 || z6 || !z) && z6) {
            if (arrayList == null || arrayList.isEmpty() || z4) {
                arrayList = null;
            }
            if (arrayList2 == null || arrayList2.isEmpty() || z5) {
                arrayList2 = null;
            }
            if (arrayList != null || arrayList2 != null) {
                nm4Var.M1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    nm4Var.M1(null, null, false);
                }
                nm4Var.setEnabled(z2);
                Object tag = nm4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                nm4Var.setTag(z2 ? 1 : null);
                animatorSet = c52Var.a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    nm4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                c52Var.a0 = animatorSet2;
                q42 q42Var = c52Var.N;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(q42Var, (Property<q42, Float>) property, !z2 ? nm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(nm4Var, (Property<nm4, Float>) property, !z2 ? 0.0f : -nm.M(44.0f)), ObjectAnimator.ofFloat(c52Var.b0, (Property<lp4, Float>) property, !z2 ? nm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(c52Var.d0, (Property<p42, Float>) property, z2 ? nm.M(44.0f) : 0.0f));
                c52Var.a0.addListener(new sz0(this, (byte) 19));
                c52Var.a0.setInterpolator(i63.g);
                c52Var.a0.setDuration(180L);
                c52Var.a0.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        nm4Var.setEnabled(z2);
        Object tag2 = nm4Var.getTag();
        if (z2) {
        }
        nm4Var.setTag(z2 ? 1 : null);
        animatorSet = c52Var.a0;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        c52Var.a0 = animatorSet22;
        q42 q42Var2 = c52Var.N;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(q42Var2, (Property<q42, Float>) property2, !z2 ? nm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(nm4Var, (Property<nm4, Float>) property2, !z2 ? 0.0f : -nm.M(44.0f)), ObjectAnimator.ofFloat(c52Var.b0, (Property<lp4, Float>) property2, !z2 ? nm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(c52Var.d0, (Property<p42, Float>) property2, z2 ? nm.M(44.0f) : 0.0f));
        c52Var.a0.addListener(new sz0(this, (byte) 19));
        c52Var.a0.setInterpolator(i63.g);
        c52Var.a0.setDuration(180L);
        c52Var.a0.start();
    }

    @Override // xg9, gh9
    public final void f() {
        X(false);
        this.b0.m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        kd5 kd5Var;
        View view;
        ule uleVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    lp4 lp4Var = new lp4(context, uleVar);
                    lp4Var.setViewType(3);
                    lp4Var.setIsSingleCell(true);
                    kd5Var = lp4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return zt6.i(view, view, -1, -2);
                }
            }
            cpa cpaVar = new cpa(i == 1 ? 1 : 2, uleVar, context);
            cpaVar.setDrawDownloadIcon(false);
            view = cpaVar;
            return zt6.i(view, view, -1, -2);
        }
        kd5Var = new kd5(context, uleVar);
        view = kd5Var;
        return zt6.i(view, view, -1, -2);
    }
}
