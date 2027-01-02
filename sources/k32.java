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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k32 extends v79 {
    public ei4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final /* synthetic */ l32 b0;
    public final Context r;
    public f32 w;
    public nx1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final jh4 L = new jh4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final ep Y = new ep((int[]) null);
    public final o1 a0 = new o1(this, 18);

    public k32(l32 l32Var, Context context) {
        this.b0 = l32Var;
        this.r = context;
    }

    @Override // i79
    public final String F(int i) {
        return null;
    }

    @Override // i79
    public final void G(a89 a89Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // v79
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

    @Override // v79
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

    @Override // v79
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

    @Override // v79
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override // v79
    public final View T(int i, View view) {
        ave aveVar = this.b0.c;
        u85 u85Var = (u85) view;
        if (u85Var == null) {
            u85Var = new u85(this.r, aveVar);
            u85Var.setBackgroundColor(eve.u0(eve.Y6, aveVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            u85Var.setAlpha(0.0f);
            return u85Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        if (i2 < arrayList.size()) {
            u85Var.setAlpha(1.0f);
            if (((ArrayList) this.U.get((String) arrayList.get(i2))) != null) {
                u85Var.setText((i2 != 0 || this.s.isEmpty()) ? md6.e0(((n57) r0.get(0)).k.date, false) : md6.M0(2131749194, null));
            }
        }
        return view;
    }

    @Override // v79
    public final void W(int i, int i2, z89 z89Var) {
        int i3 = i2;
        int i4 = z89Var.f;
        View view = z89Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.U;
        ArrayList arrayList = this.T;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((u85) view).setText((i5 != 0 || this.s.isEmpty()) ? md6.e0(((n57) r3.get(0)).k.date, false) : md6.M0(2131749194, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            aea aeaVar = (aea) view;
            if (i == 0) {
                e32 e32Var = (e32) O(S(i3), Q(i3));
                int i6 = e32Var.a;
                if (i6 != 0) {
                    aeaVar.d(e32Var.b, e32Var.c, null, null, i6, false);
                } else {
                    aeaVar.d(e32Var.b, e32Var.c, e32Var.d.toUpperCase().substring(0, Math.min(e32Var.d.length(), 4)), e32Var.e, 0, false);
                }
                File file = e32Var.f;
                l32 l32Var = this.b0;
                if (file != null) {
                    aeaVar.b(l32Var.j0.containsKey(file.toString()), !l32Var.m0);
                    return;
                } else {
                    aeaVar.b(false, !l32Var.m0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                n57 n57Var = (n57) arrayList2.get(i3);
                boolean z2 = aeaVar.getMessage() != null && aeaVar.getMessage().j1() == n57Var.j1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.W)) {
                    z = true;
                }
                aeaVar.c(n57Var, z);
                aeaVar.getViewTreeObserver().addOnPreDrawListener(new j32(this, aeaVar, n57Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        l32 l32Var = this.b0;
        d32 d32Var = l32Var.P;
        z22 z22Var = l32Var.N;
        nx1 nx1Var = this.x;
        if (nx1Var != null) {
            pm.r(nx1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (z22Var.getAdapter() != d32Var) {
                z22Var.setAdapter(d32Var);
            }
            f();
        } else {
            nx1 nx1Var2 = new nx1(this, str, (byte) 15);
            this.x = nx1Var2;
            pm.i3(nx1Var2, 300L);
        }
        if (l32Var.o0 || !d32Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, gi4.n3[2], str, z);
                return;
            }
            ei4 ei4Var = (ei4) arrayList.get(i);
            byte b = ei4Var.d;
            if (b == 4) {
                TLObject tLObject = ei4Var.f;
                if (tLObject instanceof w8d) {
                    j = ((w8d) tLObject).id;
                } else if (tLObject instanceof jlb) {
                    j = -((jlb) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                ci4 ci4Var = ei4Var.g;
                j3 = ci4Var.b;
                j4 = ci4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [f32, java.lang.Runnable] */
    public final void Z(final long j, final long j2, final long j3, ei4 ei4Var, final String str, boolean z) {
        l32 l32Var = this.b0;
        z22 z22Var = l32Var.N;
        y22 y22Var = l32Var.d0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) ei4Var.d) + str;
        String str3 = this.M;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.H = ei4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        f32 f32Var = this.w;
        if (f32Var != null) {
            pm.r(f32Var);
        }
        o1 o1Var = this.a0;
        pm.r(o1Var);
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
            y22Var.setVisibility(0);
            f();
            this.X++;
            if (z22Var.getPinnedHeader() != null) {
                z22Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            y22Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final l5 a = l5.a(yhf.w0);
        ?? r0 = new Runnable() { // from class: f32
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                l5 l5Var;
                int i2;
                long j4;
                final ArrayList arrayList4;
                long j5;
                uee ueeVar;
                l5 l5Var2 = a;
                int i3 = l5Var2.a;
                final k32 k32Var = k32.this;
                ArrayList arrayList5 = k32Var.R;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    ree reeVar = new ree();
                    reeVar.q = str4;
                    reeVar.limit = 20;
                    reeVar.filter = k32Var.H.e;
                    reeVar.peer = rd7.w1(i3).n1(j6);
                    if (j7 > 0) {
                        reeVar.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        reeVar.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(k32Var.N) && !arrayList5.isEmpty()) {
                        reeVar.offset_id = ((n57) b50.g(1, arrayList5)).j1();
                    } else {
                        reeVar.offset_id = 0;
                    }
                    l5Var = l5Var2;
                    arrayList4 = null;
                    ueeVar = reeVar;
                } else {
                    if (TextUtils.isEmpty(str4)) {
                        l5Var = l5Var2;
                        i2 = 20;
                        j4 = j8;
                        arrayList4 = null;
                    } else {
                        ArrayList arrayList6 = new ArrayList();
                        j4 = j8;
                        l5Var = l5Var2;
                        i2 = 20;
                        hg7.c0(i3).R0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    uee ueeVar2 = new uee();
                    ueeVar2.limit = i2;
                    ueeVar2.q = str4;
                    ueeVar2.filter = k32Var.H.e;
                    if (j7 > 0) {
                        ueeVar2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        ueeVar2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(k32Var.N) && !arrayList5.isEmpty()) {
                        n57 n57Var = (n57) b50.g(1, arrayList5);
                        ueeVar2.offset_id = n57Var.j1();
                        ueeVar2.offset_rate = k32Var.K;
                        ylc ylcVar = n57Var.k.peer_id;
                        long j9 = ylcVar.channel_id;
                        if (j9 == 0) {
                            j9 = ylcVar.chat_id;
                            if (j9 == 0) {
                                j5 = ylcVar.user_id;
                                ueeVar2.offset_peer = rd7.w1(i3).n1(j5);
                                ueeVar = ueeVar2;
                            }
                        }
                        j5 = -j9;
                        ueeVar2.offset_peer = rd7.w1(i3).n1(j5);
                        ueeVar = ueeVar2;
                    } else {
                        ueeVar2.offset_rate = 0;
                        ueeVar2.offset_id = 0;
                        ueeVar2.offset_peer = new z2c();
                        ueeVar = ueeVar2;
                    }
                }
                k32Var.N = str4;
                k32Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                gi4.K1(k32Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final l5 l5Var3 = l5Var;
                connectionsManager.sendRequest(ueeVar, new RequestDelegate() { // from class: g32
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, bvb bvbVar) {
                        ArrayList arrayList8 = new ArrayList();
                        l5 l5Var4 = l5Var3;
                        String str5 = str4;
                        if (bvbVar == null) {
                            und undVar = (und) tLObject;
                            int size = undVar.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                n57 n57Var2 = new n57(l5Var4.a, undVar.messages.get(i5), false, true);
                                n57Var2.a6(str5, true);
                                arrayList8.add(n57Var2);
                            }
                        }
                        pm.h3(new ug1(k32.this, i4, bvbVar, tLObject, l5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        pm.i3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        l32Var.b0.setViewType(3);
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
        l32 l32Var = this.b0;
        gi4 gi4Var = l32Var.W;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.V;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((ei4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((ei4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((ei4) arrayList3.get(i)).d == 6) {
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
                gi4Var.M1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    gi4Var.M1(null, null, false);
                }
                gi4Var.setEnabled(z2);
                Object tag = gi4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                gi4Var.setTag(z2 ? 1 : null);
                animatorSet = l32Var.a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    gi4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                l32Var.a0 = animatorSet2;
                z22 z22Var = l32Var.N;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(z22Var, (Property<z22, Float>) property, !z2 ? pm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(gi4Var, (Property<gi4, Float>) property, !z2 ? 0.0f : -pm.M(44.0f)), ObjectAnimator.ofFloat(l32Var.b0, (Property<fl4, Float>) property, !z2 ? pm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(l32Var.d0, (Property<y22, Float>) property, z2 ? pm.M(44.0f) : 0.0f));
                l32Var.a0.addListener(new cz0(this, (byte) 19));
                l32Var.a0.setInterpolator(q33.g);
                l32Var.a0.setDuration(180L);
                l32Var.a0.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        gi4Var.setEnabled(z2);
        Object tag2 = gi4Var.getTag();
        if (z2) {
        }
        gi4Var.setTag(z2 ? 1 : null);
        animatorSet = l32Var.a0;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        l32Var.a0 = animatorSet22;
        z22 z22Var2 = l32Var.N;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(z22Var2, (Property<z22, Float>) property2, !z2 ? pm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(gi4Var, (Property<gi4, Float>) property2, !z2 ? 0.0f : -pm.M(44.0f)), ObjectAnimator.ofFloat(l32Var.b0, (Property<fl4, Float>) property2, !z2 ? pm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(l32Var.d0, (Property<y22, Float>) property2, z2 ? pm.M(44.0f) : 0.0f));
        l32Var.a0.addListener(new cz0(this, (byte) 19));
        l32Var.a0.setInterpolator(q33.g);
        l32Var.a0.setDuration(180L);
        l32Var.a0.start();
    }

    @Override // v79, d89
    public final void f() {
        X(false);
        this.b0.m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        u85 u85Var;
        View view;
        ave aveVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    fl4 fl4Var = new fl4(context, aveVar);
                    fl4Var.setViewType(3);
                    fl4Var.setIsSingleCell(true);
                    u85Var = fl4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return tm6.k(view, view, -1, -2);
                }
            }
            aea aeaVar = new aea(i == 1 ? 1 : 2, aveVar, context);
            aeaVar.setDrawDownloadIcon(false);
            view = aeaVar;
            return tm6.k(view, view, -1, -2);
        }
        u85Var = new u85(context, aveVar);
        view = u85Var;
        return tm6.k(view, view, -1, -2);
    }
}
