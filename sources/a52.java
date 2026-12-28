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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a52 extends ff9 {
    public km4 H;
    public long I;
    public long J;
    public int K;
    public String M;
    public String N;
    public String O;
    public boolean W;
    public int X;
    public boolean Z;
    public final /* synthetic */ b52 b0;
    public final Context r;
    public v42 w;
    public az1 x;
    public long y;
    public ArrayList s = new ArrayList();
    public final nl4 L = new nl4(0, 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public final ArrayList R = new ArrayList();
    public final SparseArray S = new SparseArray();
    public final ArrayList T = new ArrayList();
    public final HashMap U = new HashMap();
    public final ArrayList V = new ArrayList();
    public final cp Y = new cp((int[]) null);
    public final o1 a0 = new o1(this, (byte) 18);

    public a52(b52 b52Var, Context context) {
        this.b0 = b52Var;
        this.r = context;
    }

    @Override // se9
    public final String F(int i) {
        return null;
    }

    @Override // se9
    public final void G(kf9 kf9Var, float f, int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
    }

    @Override // ff9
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

    @Override // ff9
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

    @Override // ff9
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

    @Override // ff9
    public final int R() {
        ArrayList arrayList = this.T;
        if (arrayList.isEmpty()) {
            return 2;
        }
        return arrayList.size() + (!this.Z ? 1 : 0) + 2;
    }

    @Override // ff9
    public final View T(int i, View view) {
        wie wieVar = this.b0.c;
        id5 id5Var = (id5) view;
        if (id5Var == null) {
            id5Var = new id5(this.r, wieVar);
            id5Var.setBackgroundColor(aje.u0(aje.Y6, wieVar) & (-218103809));
        }
        if (i == 0 || (i == 1 && this.s.isEmpty())) {
            id5Var.setAlpha(0.0f);
            return id5Var;
        }
        int i2 = i - 1;
        ArrayList arrayList = this.T;
        if (i2 < arrayList.size()) {
            id5Var.setAlpha(1.0f);
            if (((ArrayList) this.U.get((String) arrayList.get(i2))) != null) {
                id5Var.setText((i2 != 0 || this.s.isEmpty()) ? ki6.e0(((xa7) r0.get(0)).k.date, false) : ki6.M0(2131749194, null));
            }
        }
        return view;
    }

    @Override // ff9
    public final void W(int i, int i2, kg9 kg9Var) {
        int i3 = i2;
        int i4 = kg9Var.f;
        View view = kg9Var.a;
        if (i4 == 2 || i4 == 3) {
            return;
        }
        HashMap hashMap = this.U;
        ArrayList arrayList = this.T;
        boolean z = false;
        if (i4 == 0) {
            int i5 = i - 1;
            if (((ArrayList) hashMap.get((String) arrayList.get(i5))) != null) {
                ((id5) view).setText((i5 != 0 || this.s.isEmpty()) ? ki6.e0(((xa7) r3.get(0)).k.date, false) : ki6.M0(2131749194, null));
                return;
            }
            return;
        }
        if (i4 == 1 || i4 == 4) {
            hna hnaVar = (hna) view;
            if (i == 0) {
                u42 u42Var = (u42) O(S(i3), Q(i3));
                int i6 = u42Var.a;
                if (i6 != 0) {
                    hnaVar.d(u42Var.b, u42Var.c, null, null, i6, false);
                } else {
                    hnaVar.d(u42Var.b, u42Var.c, u42Var.d.toUpperCase().substring(0, Math.min(u42Var.d.length(), 4)), u42Var.e, 0, false);
                }
                File file = u42Var.f;
                b52 b52Var = this.b0;
                if (file != null) {
                    hnaVar.b(b52Var.j0.containsKey(file.toString()), !b52Var.m0);
                    return;
                } else {
                    hnaVar.b(false, !b52Var.m0);
                    return;
                }
            }
            int i7 = i - 1;
            if (i7 != 0 || !this.s.isEmpty()) {
                i3--;
            }
            ArrayList arrayList2 = (ArrayList) hashMap.get((String) arrayList.get(i7));
            if (arrayList2 != null) {
                xa7 xa7Var = (xa7) arrayList2.get(i3);
                boolean z2 = hnaVar.getMessage() != null && hnaVar.getMessage().j1() == xa7Var.j1();
                if (i3 != arrayList2.size() - 1 || (i7 == arrayList.size() - 1 && this.W)) {
                    z = true;
                }
                hnaVar.c(xa7Var, z);
                hnaVar.getViewTreeObserver().addOnPreDrawListener(new z42(this, hnaVar, xa7Var, z2, (byte) 0));
            }
        }
    }

    public final void Y(String str, boolean z) {
        long j;
        b52 b52Var = this.b0;
        t42 t42Var = b52Var.P;
        p42 p42Var = b52Var.N;
        az1 az1Var = this.x;
        if (az1Var != null) {
            nm.r(az1Var);
            this.x = null;
        }
        if (TextUtils.isEmpty(str)) {
            if (!this.s.isEmpty()) {
                this.s.clear();
            }
            if (p42Var.getAdapter() != t42Var) {
                p42Var.setAdapter(t42Var);
            }
            f();
        } else {
            az1 az1Var2 = new az1(this, str, (byte) 15);
            this.x = az1Var2;
            nm.i3(az1Var2, 300L);
        }
        if (b52Var.o0 || !t42Var.f.isEmpty()) {
            return;
        }
        int i = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (true) {
            ArrayList arrayList = this.V;
            if (i >= arrayList.size()) {
                Z(j2, j3, j4, mm4.n3[2], str, z);
                return;
            }
            km4 km4Var = (km4) arrayList.get(i);
            byte b = km4Var.d;
            if (b == 4) {
                TLObject tLObject = km4Var.f;
                if (tLObject instanceof qzc) {
                    j = ((qzc) tLObject).id;
                } else if (tLObject instanceof tub) {
                    j = -((tub) tLObject).id;
                }
                j2 = j;
            } else if (b == 6) {
                im4 im4Var = km4Var.g;
                j3 = im4Var.b;
                j4 = im4Var.c;
            }
            i++;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Runnable, v42] */
    public final void Z(final long j, final long j2, final long j3, km4 km4Var, final String str, boolean z) {
        b52 b52Var = this.b0;
        p42 p42Var = b52Var.N;
        o42 o42Var = b52Var.d0;
        Locale locale = Locale.ENGLISH;
        final String str2 = j + j2 + j3 + ((int) km4Var.d) + str;
        String str3 = this.M;
        final boolean z2 = str3 != null && str3.equals(str2);
        boolean z3 = !z2 && z;
        this.H = km4Var;
        this.y = j;
        this.I = j2;
        this.J = j3;
        v42 v42Var = this.w;
        if (v42Var != null) {
            nm.r(v42Var);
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
            o42Var.setVisibility(0);
            f();
            this.X++;
            if (p42Var.getPinnedHeader() != null) {
                p42Var.getPinnedHeader().setAlpha(0.0f);
            }
            arrayList2.clear();
            arrayList.clear();
        }
        this.W = true;
        f();
        if (!z2) {
            o1Var.run();
            o42Var.e(true, !z);
        }
        if (TextUtils.isEmpty(str)) {
            arrayList.clear();
            arrayList2.clear();
            a0(null, null, false);
            return;
        }
        final int i = 1 + this.X;
        this.X = i;
        final j5 a = j5.a(b6f.w0);
        ?? r0 = new Runnable() { // from class: v42
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                j5 j5Var;
                int i2;
                long j4;
                final ArrayList arrayList4;
                long j5;
                q2e q2eVar;
                j5 j5Var2 = a;
                int i3 = j5Var2.a;
                final a52 a52Var = a52.this;
                ArrayList arrayList5 = a52Var.R;
                final long j6 = j;
                final String str4 = str;
                final long j7 = j2;
                long j8 = j3;
                final boolean z4 = z2;
                if (j6 != 0) {
                    n2e n2eVar = new n2e();
                    n2eVar.q = str4;
                    n2eVar.limit = 20;
                    n2eVar.filter = a52Var.H.e;
                    n2eVar.peer = gj7.w1(i3).n1(j6);
                    if (j7 > 0) {
                        n2eVar.min_date = (int) (j7 / 1000);
                    }
                    if (j8 > 0) {
                        n2eVar.max_date = (int) (j8 / 1000);
                    }
                    if (z4 && str4.equals(a52Var.N) && !arrayList5.isEmpty()) {
                        n2eVar.offset_id = ((xa7) h50.g(1, arrayList5)).j1();
                    } else {
                        n2eVar.offset_id = 0;
                    }
                    j5Var = j5Var2;
                    arrayList4 = null;
                    q2eVar = n2eVar;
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
                        xl7.b0(i3).Q0(0, str4, arrayList6, new ArrayList(), new ArrayList(), null, -1);
                        arrayList4 = arrayList6;
                    }
                    q2e q2eVar2 = new q2e();
                    q2eVar2.limit = i2;
                    q2eVar2.q = str4;
                    q2eVar2.filter = a52Var.H.e;
                    if (j7 > 0) {
                        q2eVar2.min_date = (int) (j7 / 1000);
                    }
                    if (j4 > 0) {
                        q2eVar2.max_date = (int) (j4 / 1000);
                    }
                    if (z4 && str4.equals(a52Var.N) && !arrayList5.isEmpty()) {
                        xa7 xa7Var = (xa7) h50.g(1, arrayList5);
                        q2eVar2.offset_id = xa7Var.j1();
                        q2eVar2.offset_rate = a52Var.K;
                        cic cicVar = xa7Var.k.peer_id;
                        long j9 = cicVar.channel_id;
                        if (j9 == 0) {
                            j9 = cicVar.chat_id;
                            if (j9 == 0) {
                                j5 = cicVar.user_id;
                                q2eVar2.offset_peer = gj7.w1(i3).n1(j5);
                                q2eVar = q2eVar2;
                            }
                        }
                        j5 = -j9;
                        q2eVar2.offset_peer = gj7.w1(i3).n1(j5);
                        q2eVar = q2eVar2;
                    } else {
                        q2eVar2.offset_rate = 0;
                        q2eVar2.offset_id = 0;
                        q2eVar2.offset_peer = new x5c();
                        q2eVar = q2eVar2;
                    }
                }
                a52Var.N = str4;
                a52Var.M = str2;
                final ArrayList arrayList7 = new ArrayList();
                mm4.K1(a52Var.N, arrayList7);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                final int i4 = i;
                final j5 j5Var3 = j5Var;
                connectionsManager.sendRequest(q2eVar, new RequestDelegate() { // from class: w42
                    @Override // org.telegram.tgnet.RequestDelegate
                    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                        ArrayList arrayList8 = new ArrayList();
                        j5 j5Var4 = j5Var3;
                        String str5 = str4;
                        if (tL_error == null) {
                            pcd pcdVar = (pcd) tLObject;
                            int size = pcdVar.messages.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                xa7 xa7Var2 = new xa7(j5Var4.a, pcdVar.messages.get(i5), false, true);
                                xa7Var2.Z5(str5, true);
                                arrayList8.add(xa7Var2);
                            }
                        }
                        nm.h3(new oh1(a52.this, i4, tL_error, tLObject, j5Var4, z4, str5, arrayList8, j6, j7, arrayList4, arrayList7));
                    }
                });
            }
        };
        this.w = r0;
        nm.i3(r0, (!z2 || arrayList3.isEmpty()) ? 350L : 0L);
        b52Var.b0.setViewType(3);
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
        b52 b52Var = this.b0;
        mm4 mm4Var = b52Var.W;
        int i = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList3 = this.V;
            if (i >= arrayList3.size()) {
                break;
            }
            if (((km4) arrayList3.get(i)).a()) {
                z3 = true;
            } else if (((km4) arrayList3.get(i)).d == 4) {
                z4 = true;
            } else if (((km4) arrayList3.get(i)).d == 6) {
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
                mm4Var.M1(arrayList, arrayList2, false);
                z2 = true;
                if (!z2) {
                    mm4Var.M1(null, null, false);
                }
                mm4Var.setEnabled(z2);
                Object tag = mm4Var.getTag();
                if (z2) {
                    if (tag == null) {
                        return;
                    }
                } else if (tag != null) {
                    return;
                }
                mm4Var.setTag(z2 ? 1 : null);
                animatorSet = b52Var.a0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                if (z2) {
                    mm4Var.setVisibility(0);
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                b52Var.a0 = animatorSet2;
                p42 p42Var = b52Var.N;
                Property property = View.TRANSLATION_Y;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(p42Var, (Property<p42, Float>) property, !z2 ? nm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(mm4Var, (Property<mm4, Float>) property, !z2 ? 0.0f : -nm.M(44.0f)), ObjectAnimator.ofFloat(b52Var.b0, (Property<kp4, Float>) property, !z2 ? nm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(b52Var.d0, (Property<o42, Float>) property, z2 ? nm.M(44.0f) : 0.0f));
                b52Var.a0.addListener(new sz0(this, (byte) 19));
                b52Var.a0.setInterpolator(h63.g);
                b52Var.a0.setDuration(180L);
                b52Var.a0.start();
            }
        }
        z2 = false;
        if (!z2) {
        }
        mm4Var.setEnabled(z2);
        Object tag2 = mm4Var.getTag();
        if (z2) {
        }
        mm4Var.setTag(z2 ? 1 : null);
        animatorSet = b52Var.a0;
        if (animatorSet != null) {
        }
        if (z2) {
        }
        AnimatorSet animatorSet22 = new AnimatorSet();
        b52Var.a0 = animatorSet22;
        p42 p42Var2 = b52Var.N;
        Property property2 = View.TRANSLATION_Y;
        animatorSet22.playTogether(ObjectAnimator.ofFloat(p42Var2, (Property<p42, Float>) property2, !z2 ? nm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(mm4Var, (Property<mm4, Float>) property2, !z2 ? 0.0f : -nm.M(44.0f)), ObjectAnimator.ofFloat(b52Var.b0, (Property<kp4, Float>) property2, !z2 ? nm.M(44.0f) : 0.0f), ObjectAnimator.ofFloat(b52Var.d0, (Property<o42, Float>) property2, z2 ? nm.M(44.0f) : 0.0f));
        b52Var.a0.addListener(new sz0(this, (byte) 19));
        b52Var.a0.setInterpolator(h63.g);
        b52Var.a0.setDuration(180L);
        b52Var.a0.start();
    }

    @Override // ff9, of9
    public final void f() {
        X(false);
        this.b0.m0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        id5 id5Var;
        View view;
        wie wieVar = this.b0.c;
        Context context = this.r;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    kp4 kp4Var = new kp4(context, wieVar);
                    kp4Var.setViewType(3);
                    kp4Var.setIsSingleCell(true);
                    id5Var = kp4Var;
                } else if (i != 4) {
                    view = new View(context);
                    view.setTag(-33024);
                    return ss6.i(view, view, -1, -2);
                }
            }
            hna hnaVar = new hna(i == 1 ? 1 : 2, wieVar, context);
            hnaVar.setDrawDownloadIcon(false);
            view = hnaVar;
            return ss6.i(view, view, -1, -2);
        }
        id5Var = new id5(context, wieVar);
        view = id5Var;
        return ss6.i(view, view, -1, -2);
    }
}
