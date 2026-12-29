// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ln3 extends bh9 implements ui3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public wm3 O;
    public gl3 P;
    public Drawable S;
    public final in3 T;
    public boolean U;
    public final an3 V;
    public boolean W;
    public final TLRPC.RequestPeerType X;
    public boolean Y;
    public final long Z;
    public final Context c;
    public ArrayList d;
    public boolean d0;
    public boolean e;
    public int f;
    public int h;
    public boolean n;
    public final int r;
    public long s;
    public int w;
    public final boolean x;
    public final ArrayList y;
    public ArrayList Q = new ArrayList();
    public ArrayList R = new ArrayList();
    public int a0 = 10;
    public final LongSparseIntArray b0 = new LongSparseIntArray();
    public final HashMap c0 = new HashMap();
    public int e0 = -1;

    static {
        boolean z = z21.a;
    }

    public ln3(an3 an3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.V = an3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = an3Var.d3;
        if (i2 == 0) {
            in3 in3Var = new in3();
            in3Var.a = new HashSet();
            in3Var.b = new HashSet();
            in3Var.c = new HashSet();
            in3Var.d = new ArrayList();
            in3Var.e = new sd(in3Var, (byte) 28);
            this.T = in3Var;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                ane.x(view, drawable, yle.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                ug4.g(e, true);
                return;
            }
        }
        int i = yle.U6;
        ic3 ic3Var = new ic3((byte) 25);
        ic3 ic3Var2 = new ic3((byte) 24);
        int P = ane.P(i, -1, 0, 0.0f, null);
        ic3Var2.a(P, view);
        ume w = ane.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ic3Var;
        w.o = ic3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return (i == 1 || i == 5 || i == 3 || i == 8 || i == 7 || i == 10 || i == 11 || i == 13 || i == 15 || i == 16 || i == 18 || i == 19 || i == 20) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int F() {
        boolean z;
        if (this.Z == 0) {
            if (this.V.Q3(this.h)) {
                z = true;
                int i = this.h;
                int i2 = this.J;
                int i3 = this.r;
                if (!z) {
                    return (i == 0 || mk7.w1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return mk7.w1(i2).Z1.get(i3) ? 2 : 3;
                }
                if (i3 != 1) {
                    return this.d != null ? 1 : 0;
                }
                return 2;
            }
        }
        z = false;
        int i4 = this.h;
        int i22 = this.J;
        int i32 = this.r;
        if (!z) {
        }
    }

    public final int G(long j) {
        for (int i = 0; i < this.Q.size(); i++) {
            if (((jn3) this.Q.get(i)).c != null && ((jn3) this.Q.get(i)).c.id == j) {
                return i;
            }
        }
        return -1;
    }

    public final int H(int i) {
        if (this.I) {
            i--;
        }
        if (this.H) {
            i = eu2.l(2, i, mk7.w1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final sj7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return mk7.w1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        jn3 jn3Var = (jn3) this.Q.get(i);
        String str = jn3Var.l;
        zzb zzbVar = jn3Var.e;
        if (str != null) {
            return str;
        }
        bxb bxbVar = jn3Var.m;
        if (bxbVar != null) {
            return bxbVar;
        }
        k2d k2dVar = jn3Var.n;
        if (k2dVar != null) {
            return k2dVar;
        }
        g0c g0cVar = jn3Var.c;
        if (g0cVar != null) {
            return g0cVar;
        }
        if (zzbVar != null) {
            return mk7.w1(this.J).b2(Long.valueOf(zzbVar.user_id));
        }
        xnc xncVar = jn3Var.d;
        if (xncVar != null) {
            return xncVar;
        }
        return null;
    }

    public final void N(ch9 ch9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < ch9Var.getChildCount(); i++) {
            if (ch9Var.getChildAt(i) instanceof yi3) {
                ((yi3) ch9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < ch9Var.getCachedChildCount(); i2++) {
            if (ch9Var.S(i2) instanceof yi3) {
                ((yi3) ch9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < ch9Var.getHiddenChildCount(); i3++) {
            if (ch9Var.Z(i3) instanceof yi3) {
                ((yi3) ch9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < ch9Var.getAttachedScrapChildCount(); i4++) {
            if (ch9Var.R(i4) instanceof yi3) {
                ((yi3) ch9Var.R(i4)).e = z;
            }
        }
    }

    public boolean O() {
        return false;
    }

    public final void P(boolean z) {
        int i = this.J;
        if (this.d != null) {
            if (!z || SystemClock.elapsedRealtime() - this.M >= 2000) {
                this.M = SystemClock.elapsedRealtime();
                byte b = 1;
                try {
                    int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                    Collections.sort(this.d, new lw2(mk7.w1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !mk7.w1(this.J).s.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:298:0x01c5, code lost:
    
        if (r11 != r16) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04e2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0269 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R() {
        long j;
        ArrayList v3;
        int i;
        boolean z;
        int i2;
        int i3;
        g0c g0cVar;
        boolean z2;
        int i4;
        q9d q9dVar;
        TLRPC.RequestPeerType requestPeerType;
        int i5;
        ArrayList arrayList;
        int i6;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z3;
        g0c g0cVar2;
        int i7;
        boolean z4;
        int i8;
        g0c g0cVar3;
        ArrayList arrayList4;
        String M0;
        ArrayList arrayList5;
        long j2 = this.Z;
        int i9 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        ArrayList arrayList6 = this.Q;
        int i10 = this.J;
        if (i9 != 0) {
            arrayList6.clear();
            Q();
            zia v = mk7.w1(i10).v(j2);
            ArrayList arrayList7 = (ArrayList) v.b;
            int size = arrayList7.size();
            ArrayList arrayList8 = (ArrayList) v.c;
            int size2 = arrayList8.size() + size;
            ArrayList arrayList9 = (ArrayList) v.d;
            int size3 = arrayList9.size() + size2;
            ArrayList arrayList10 = (ArrayList) v.e;
            this.f = arrayList10.size() + size3;
            this.Y = false;
            int i11 = this.h == 3 ? 2 : 4;
            for (int i12 = 0; i12 < i11; i12++) {
                if (i12 == 0) {
                    M0 = fj6.M0(2131751801, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = fj6.M0(2131751798, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = fj6.M0(2131751799, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = fj6.M0(2131751796, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new jn3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        rj7 rj7Var = (rj7) arrayList5.get(i13);
                        g0c g0cVar4 = rj7Var.d;
                        if (g0cVar4 != null) {
                            this.Q.add(new jn3(this, 0, g0cVar4));
                        } else {
                            bxb bxbVar = rj7Var.b;
                            if (bxbVar != null) {
                                this.Q.add(new jn3(this, bxbVar));
                            } else {
                                k2d k2dVar = rj7Var.c;
                                if (k2dVar != null) {
                                    this.Q.add(new jn3(this, k2dVar));
                                }
                            }
                        }
                    }
                }
            }
            return;
        }
        arrayList6.clear();
        Q();
        mk7 w1 = mk7.w1(i10);
        int i14 = this.r;
        an3 an3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) w1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = an3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 == 0 && an3Var.N3()) {
            eu2.r(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !w1.Z1.get(i14) || this.e) {
            i = i9;
            z = true;
            i2 = i14;
        } else if (w1.F0() > 10 || !jx2.r(i10).n || jx2.r(i10).i0.isEmpty()) {
            i = i9;
            z = true;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(jx2.r(i10).i0);
            i = i9;
            long j3 = t9f.h(i10).n;
            int size5 = this.d.size();
            z = true;
            int i15 = 0;
            while (true) {
                arrayList4 = this.d;
                if (i15 >= size5) {
                    break;
                }
                int i16 = i14;
                long j4 = ((zzb) arrayList4.get(i15)).user_id;
                if (j4 == j3 || w1.W.f(j4) != null) {
                    this.d.remove(i15);
                    i15--;
                    size5--;
                }
                i15++;
                i14 = i16;
            }
            i2 = i14;
            if (arrayList4.isEmpty()) {
                this.d = null;
            } else {
                P(false);
            }
        }
        sj7 I = I();
        if ((I == null || I.d()) && an3Var.R0) {
            long j5 = an3Var.U0;
            if (j5 == j) {
                j5 = an3Var.T0;
            }
            eu2.r(this, 20, this.Q);
            int i17 = 0;
            while (true) {
                if (i17 >= v3.size()) {
                    i3 = i10;
                    g0cVar = null;
                    break;
                }
                i3 = i10;
                if (((g0c) v3.get(i17)).id == j5) {
                    g0cVar = (g0c) v3.get(i17);
                    break;
                } else {
                    i17++;
                    i10 = i3;
                }
            }
            if (g0cVar == null) {
                g0cVar = new q0c();
                g0cVar.id = j5;
            }
            this.Q.add(new jn3(this, 0, g0cVar));
            eu2.r(this, 20, this.Q);
            z2 = false;
            this.I = z2;
            i4 = this.h;
            if ((i4 != 7 || i4 == 8) && I != null && I.c()) {
                w1.F(I.a, false);
                oj7 oj7Var = (oj7) w1.i0.get(I.a);
                q9dVar = oj7Var == null ? null : oj7Var.c;
                if (q9dVar != null && q9dVar.missing_peers.size() > 0) {
                    this.I = z;
                    this.Q.add(new jn3(this, q9dVar));
                }
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
                eu2.r(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i5 = 0; i5 < v3.size(); i5++) {
                    if (this.h == 2 && (v3.get(i5) instanceof vm3)) {
                        this.Q.add(new jn3(this, 14, (g0c) v3.get(i5)));
                    } else {
                        this.Q.add(new jn3(this, 0, (g0c) v3.get(i5)));
                    }
                }
                eu2.r(this, 10, this.Q);
            }
            boolean z5 = j2 == j && an3Var.Q3(this.h);
            boolean z6 = z5 && this.f > 0;
            if (z6) {
                int i18 = 0;
                while (true) {
                    if (i18 >= v3.size()) {
                        break;
                    }
                    if (!(v3.get(i18) instanceof s0c)) {
                        z6 = false;
                        break;
                    }
                    i18++;
                }
            }
            if (this.f == 0 && this.e && !z5) {
                this.Y = true;
                ArrayList arrayList11 = this.Q;
                if (requestPeerType != null) {
                    eu2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new jn3(this, F(), 0));
                }
                eu2.r(this, 8, this.Q);
                eu2.r(this, 7, this.Q);
                eu2.r(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i6 = this.h) != 7 && i6 != 8 && !z5) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (requestPeerType != null) {
                            eu2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new jn3(this, F(), 0));
                        }
                        eu2.r(this, 8, this.Q);
                        eu2.r(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new jn3(this, 0, (g0c) v3.get(i19)));
                            i19++;
                        }
                        eu2.r(this, 8, arrayList2);
                        eu2.r(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new jn3(this, (zzb) this.d.get(i20)));
                        i20++;
                    }
                    eu2.r(this, 10, arrayList3);
                    z3 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        eu2.r(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        eu2.r(this, 21, this.Q);
                    }
                    if (!z3) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof vm3)) {
                                this.Q.add(new jn3(this, 14, (g0c) v3.get(i21)));
                            } else {
                                this.Q.add(new jn3(this, 0, (g0c) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i8 = this.h) == 7 || i8 == 8) {
                            i7 = i2;
                        } else {
                            i7 = i2;
                            if (!mk7.w1(i3).Z1.get(i7)) {
                                if (this.f != 0) {
                                    eu2.r(this, 1, this.Q);
                                }
                                eu2.r(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z4 = true;
                        } else if (z6) {
                            z4 = false;
                        } else {
                            if (i7 == 0 && i22 > 10 && this.h == 0) {
                                eu2.r(this, 11, this.Q);
                            }
                            eu2.r(this, 10, this.Q);
                        }
                        this.Y = z4;
                        ArrayList arrayList14 = this.Q;
                        if (requestPeerType != null) {
                            eu2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new jn3(this, F(), 0));
                        }
                    }
                    if (w1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            jn3 jn3Var = (jn3) this.Q.get(i23);
                            if (jn3Var.a == 0 && (g0cVar2 = jn3Var.c) != null && w1.C2(g0cVar2.id)) {
                                this.Q.remove(i23);
                                i23--;
                            }
                            i23++;
                        }
                        return;
                    }
                    return;
                }
                if (this.H) {
                    int size8 = mk7.w1(i3).s.size();
                    eu2.r(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new jn3(this, (xnc) mk7.w1(i3).s.get(i24)));
                        i24++;
                    }
                    eu2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        eu2.r(this, 7, this.Q);
                        eu2.r(this, 12, this.Q);
                    } else if (i25 == 12) {
                        eu2.r(this, 7, this.Q);
                    }
                }
            }
            z3 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            eu2.r(this, 12, this.Q);
            if (this.n) {
                eu2.r(this, 21, this.Q);
            }
            if (!z3) {
            }
            if (w1.N0.isEmpty()) {
            }
        }
        i3 = i10;
        if ((I == null || I.d()) && this.h == 3 && an3Var.V0 != j) {
            eu2.r(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    g0cVar3 = null;
                    break;
                } else {
                    if (((g0c) v3.get(i26)).id == an3Var.V0) {
                        g0cVar3 = (g0c) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (g0cVar3 == null) {
                g0cVar3 = new q0c();
                g0cVar3.id = an3Var.V0;
            }
            z2 = false;
            this.Q.add(new jn3(this, 0, g0cVar3));
            eu2.r(this, 20, this.Q);
            this.I = z2;
            i4 = this.h;
            if (i4 != 7) {
            }
            w1.F(I.a, false);
            oj7 oj7Var2 = (oj7) w1.i0.get(I.a);
            if (oj7Var2 == null) {
            }
            if (q9dVar != null) {
                this.I = z;
                this.Q.add(new jn3(this, q9dVar));
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
            }
            if (this.N) {
            }
            while (i5 < v3.size()) {
            }
            eu2.r(this, 10, this.Q);
        }
        z2 = false;
        this.I = z2;
        i4 = this.h;
        if (i4 != 7) {
        }
        w1.F(I.a, false);
        oj7 oj7Var22 = (oj7) w1.i0.get(I.a);
        if (oj7Var22 == null) {
        }
        if (q9dVar != null) {
        }
        requestPeerType = this.X;
        if (requestPeerType != null) {
        }
        if (this.N) {
        }
        while (i5 < v3.size()) {
        }
        eu2.r(this, 10, this.Q);
    }

    public final void S(cl3 cl3Var) {
        if (this.d0) {
            return;
        }
        this.d0 = true;
        ArrayList arrayList = new ArrayList();
        this.R = arrayList;
        arrayList.addAll(this.Q);
        R();
        ArrayList arrayList2 = new ArrayList(this.Q);
        ArrayList arrayList3 = this.R;
        this.Q = arrayList3;
        t62 t62Var = new t62(this, arrayList2, (byte) 1);
        arrayList3.size();
        xo2 a = p88.a(t62Var, true);
        this.d0 = false;
        if (cl3Var != null) {
            cl3Var.run();
        }
        this.Q = arrayList2;
        a.c(this);
    }

    @Override // gh9
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // gh9
    public final long c(int i) {
        return ((jn3) this.Q.get(i)).k;
    }

    @Override // gh9
    public final int d(int i) {
        return ((jn3) this.Q.get(i)).a;
    }

    @Override // gh9
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // ui3
    public final void k(yi3 yi3Var) {
        int i = this.J;
        mk7.w1(i);
        if (mk7.w1(i).S1().J(yi3Var.getDialogId())) {
            an3 an3Var = this.V;
            an3Var.getOrCreateStoryViewer().getClass();
            an3Var.getOrCreateStoryViewer().H(an3Var.getParentActivity(), yi3Var.getDialogId(), fgb.a((ch9) yi3Var.getParent()));
        }
    }

    @Override // ui3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // ui3
    public final void r() {
        xfb S1 = mk7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, gj3.n(((flc) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gj3.n(((flc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new fgb(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        bxb bxbVar;
        String str;
        bxb bxbVar2;
        String str2;
        String H;
        bxb O0;
        String M0;
        int i2;
        String str3;
        int i3;
        int i4 = ci9Var.f;
        View view = ci9Var.a;
        int i5 = this.J;
        an3 an3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            g0c g0cVar = (g0c) J(i);
            Object J = J(i + 1);
            g0c g0cVar2 = J instanceof g0c ? (g0c) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                l59 l59Var = (l59) view;
                long dialogId = l59Var.getDialogId();
                if (g0cVar.id != 0) {
                    bxbVar = mk7.w1(i5).O0(Long.valueOf(-g0cVar.id));
                    if (bxbVar != null && bxbVar.migrated_to != null && (O0 = mk7.w1(i5).O0(Long.valueOf(bxbVar.migrated_to.channel_id))) != null) {
                        bxbVar = O0;
                    }
                } else {
                    bxbVar = null;
                }
                if (bxbVar != null) {
                    String str4 = bxbVar.title;
                    if (!qe2.T(bxbVar) || bxbVar.megagroup) {
                        int i7 = bxbVar.participants_count;
                        H = i7 != 0 ? fj6.H(',', "Members", i7) : bxbVar.has_geo ? fj6.M0(2131748248, null) : !qe2.t0(bxbVar) ? fj6.M0(2131748247, null).toLowerCase() : fj6.M0(2131748244, null).toLowerCase();
                    } else {
                        int i8 = bxbVar.participants_count;
                        H = i8 != 0 ? fj6.H(',', "Subscribers", i8) : !qe2.t0(bxbVar) ? fj6.M0(2131752258, null).toLowerCase() : fj6.M0(2131752247, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    bxbVar2 = bxbVar;
                } else {
                    k2d b2 = mk7.w1(i5).b2(Long.valueOf(g0cVar.id));
                    if (b2 != 0) {
                        String r = faf.r(b2);
                        if (faf.B(b2)) {
                            bxbVar2 = b2;
                            str = "";
                        } else {
                            bxbVar2 = b2;
                            str = b2.bot ? fj6.M0(2131753111, null) : fj6.d0(i5, b2, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        bxbVar2 = null;
                        str2 = null;
                    }
                }
                l59Var.P = g0cVar2 != null;
                l59Var.w(bxbVar2, null, str2, str, false, false);
                l59Var.v(arrayList.contains(Long.valueOf(l59Var.getDialogId())), dialogId == l59Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            yi3 yi3Var = (yi3) view;
            yi3Var.T0 = this.Z != 0 && qe2.d0(i5, g0cVar.id);
            yi3Var.w2 = false;
            yi3Var.x2 = false;
            if (this.h == 0 && nm.S1()) {
                yi3Var.setDialogSelected(g0cVar.id == this.s);
            }
            yi3Var.c0(arrayList.contains(Long.valueOf(g0cVar.id)), false);
            if (i == 1 && an3Var.R0 && an3Var.U0 != 0 && g0cVar.top_message == 0) {
                sj7 I = I();
                yi3Var.setCustomMessage((I == null || I.d()) ? fj6.M0(2131745790, null) : null);
            } else if (i == 1 && an3Var.R0 && an3Var.T0 != 0 && g0cVar.top_message == 0) {
                sj7 I2 = I();
                if (I2 == null || I2.d()) {
                    yi3Var.setCustomMessage(gj3.v(an3Var.T0));
                } else {
                    yi3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && an3Var.V0 != 0 && g0cVar.top_message == 0) {
                sj7 I3 = I();
                if (I3 == null || I3.d()) {
                    yi3Var.setCustomMessage(gj3.v(an3Var.V0));
                } else {
                    yi3Var.setCustomMessage(null);
                }
            } else {
                yi3Var.setCustomMessage(null);
            }
            yi3Var.e0(g0cVar, this.h, this.r);
            if (yi3Var.getMeasuredHeight() > 0 && yi3Var.getMeasuredHeight() != yi3Var.C()) {
                yi3Var.requestLayout();
            }
            boolean z = yi3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                yi3Var.e = z2;
                yi3Var.requestLayout();
            }
            in3 in3Var = this.T;
            if (in3Var != null && i < 10) {
                long j = g0cVar.id;
                ArrayList arrayList2 = in3Var.d;
                if (!in3Var.a.contains(Long.valueOf(j)) && !in3Var.b.contains(Long.valueOf(j)) && !in3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((ej3) view).setRecentMeUrl((xnc) J(i));
        } else if (i4 == 5) {
            yn3 yn3Var = (yn3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            vke vkeVar = yn3Var.n;
            TextView textView = yn3Var.h;
            lc9 lc9Var = yn3Var.f;
            if (yn3Var.r != F) {
                yn3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = fj6.M0(2131747764, null);
                    textView.setText(fj6.M0(2131747766, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        lc9Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(fj6.M0(2131750646, null));
                            str3 = fj6.M0(2131750645, null);
                        } else {
                            textView.setText(fj6.M0(2131750648, null));
                            str3 = fj6.M0(2131750647, null);
                        }
                    } else if (F != 4) {
                        lc9Var.setAutoRepeat(true);
                        M0 = fj6.M0(2131750731, null);
                        textView.setText(fj6.M0(2131750732, null));
                        i2 = R.raw.filter_new;
                    } else {
                        lc9Var.setAutoRepeat(false);
                        textView.setText(fj6.M0(2131750644, null));
                        str3 = fj6.M0(2131750643, null);
                    }
                    lc9Var.setVisibility(0);
                    if (yn3Var.r == 1) {
                        if (yn3Var.d) {
                            yn3Var.a = 1.0f;
                            String M02 = fj6.M0(2131747765, null);
                            if (nm.S1() && !nm.R1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            vkeVar.a(M02, true, false);
                            yn3Var.requestLayout();
                        } else {
                            yn3Var.a(true);
                        }
                    }
                    if (yn3Var.s != i3) {
                        lc9Var.f(i3, 100, 100, null);
                        lc9Var.d();
                        yn3Var.s = i3;
                    }
                    if (nm.S1() && !nm.R1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    vkeVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                lc9Var.setVisibility(0);
                if (yn3Var.r == 1) {
                }
                if (yn3Var.s != i3) {
                }
                if (nm.S1()) {
                    str3 = str3.replace('\n', ' ');
                }
                vkeVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    yn3Var.setOnUtyanAnimationEndListener(new en3(this, objArr == true ? 1 : 0));
                    yn3Var.setOnUtyanAnimationUpdateListener(new px(this, b));
                    if (!yn3Var.d && this.f == 0) {
                        an3Var.b5(0.0f);
                        for (zm3 zm3Var : an3Var.i0) {
                            ((xb6) zm3Var.a.getLayoutManager()).u = true;
                        }
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                yn3Var.a(false);
                            }
                        } else if (yn3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = yn3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            yn3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(yn3Var.a, 0.0f).setDuration(250L);
                            yn3Var.e = duration;
                            duration.setInterpolator(tw3.d);
                            yn3Var.e.addUpdateListener(new wn3(yn3Var, (byte) 1));
                            yn3Var.e.addListener(new xn3(yn3Var, (byte) 0));
                            yn3Var.e.start();
                        }
                    } else if (!yn3Var.d) {
                        yn3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((q9f) view).e((k2d) J(i), null, null, false);
        } else if (i4 == 7) {
            bm5 bm5Var = (bm5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                bm5Var.setText(fj6.M0((this.f == 0 && this.e) ? 2131751727 : 2131742137, null));
            } else if (i == 0) {
                bm5Var.setText(fj6.M0(2131748891, null));
            } else {
                bm5Var.setText(fj6.M0(2131748890, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        bm5 bm5Var2 = (bm5) view;
                        bm5Var2.setTextSize(14.0f);
                        if (bm5Var2.getTextView() != null) {
                            ane.X(bm5Var2.getTextView(), yle.s6, null);
                        } else {
                            bm5Var2.setTextColor(yle.v0(null, yle.s6, false));
                        }
                        ane.h(yle.Y6, null, bm5Var2);
                        byte b3 = ((vm3) J(i)).a;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 == 2) {
                                    bm5Var2.setText(fj6.M0(2131750697, null));
                                    break;
                                }
                            } else {
                                bm5Var2.setText(fj6.M0(2131747905, null));
                                break;
                            }
                        } else {
                            bm5Var2.setText(fj6.M0(2131747906, null));
                            break;
                        }
                        break;
                    case 15:
                        ((xl9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((io3) view).set(requestPeerType);
                        break;
                    case 17:
                        zn3 zn3Var = (zn3) view;
                        q9d q9dVar = ((jn3) this.Q.get(i)).i;
                        if (q9dVar != null) {
                            int size = q9dVar.missing_peers.size();
                            zn3Var.b(nm.S2(fj6.G(size, "FolderUpdatesTitle", new Object[0]), yle.C6, 0, null, null), fj6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                kd5 kd5Var = (kd5) view;
                                if (an3Var.R0) {
                                    if (i == 0) {
                                        kd5Var.setText(fj6.M0(an3Var.U0 != 0 ? 2131745791 : 2131745789, null));
                                        break;
                                    } else {
                                        kd5Var.setText(fj6.M0(2131745788, null));
                                        break;
                                    }
                                } else if (this.h == 3) {
                                    if (i == 0) {
                                        kd5Var.setText(fj6.M0(2131750504, null));
                                        break;
                                    } else {
                                        kd5Var.setText(fj6.M0(2131745788, null));
                                        break;
                                    }
                                }
                                break;
                            case 21:
                                yi3 yi3Var2 = (yi3) view;
                                ti3 ti3Var = new ti3();
                                ti3Var.a = fj6.M0(2131744191, null);
                                ti3Var.b = fj6.M0(2131744192, null);
                                yi3Var2.w2 = false;
                                yi3Var2.x2 = false;
                                yi3Var2.setDialog(ti3Var);
                                if (yi3Var2.getMeasuredHeight() > 0 && yi3Var2.getMeasuredHeight() != yi3Var2.C()) {
                                    yi3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((bm5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                yi3 yi3Var3 = (yi3) view;
                                if (J2 instanceof bxb) {
                                    bxb bxbVar3 = (bxb) J2;
                                    yi3Var3.T0 = qe2.e0(i5, bxbVar3);
                                    yi3Var3.setCustomMessageWithoutRebuild(fj6.G(bxbVar3.participants_count, "Members", new Object[0]));
                                    yi3Var3.d0(-bxbVar3.id, null, 0, false, false);
                                    break;
                                } else {
                                    k2d k2dVar = (k2d) J2;
                                    yi3Var3.T0 = qe2.f0(i5, k2dVar);
                                    yi3Var3.setCustomMessageWithoutRebuild(fj6.M0(2131753111, null));
                                    yi3Var3.d0(k2dVar.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof pie)) {
                    return;
                }
                pie pieVar = (pie) view;
                int i13 = yle.k6;
                pieVar.g(i13, i13);
                if (requestPeerType == null) {
                    pieVar.o(R.drawable.msg_groups_create, fj6.M0(2131751670, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    pieVar.o(R.drawable.msg_channel_create, fj6.M0(2131751675, null), true);
                } else {
                    pieVar.o(R.drawable.msg_groups_create, fj6.M0(2131751669, null), true);
                }
                pieVar.H = true;
                pieVar.setOffsetFromImage(75);
            }
        } else {
            fje fjeVar = (fje) view;
            fjeVar.setText(fj6.M0(2131743682, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(yle.v0(null, yle.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            od6 textView2 = fjeVar.getTextView();
            if (textView2 != null) {
                ane.x(textView2, this.S, yle.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(nm.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, an3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // ui3
    public final void u(yi3 yi3Var) {
        this.V.k5(yi3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [h82] */
    /* JADX WARN: Type inference failed for: r0v3, types: [lp4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, yi3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, bm5] */
    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        ule uleVar;
        View view;
        ?? lp4Var;
        View view2;
        an3 an3Var = this.V;
        byte b = 13;
        long j = this.Z;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    uleVar = null;
                    view = new l59(context, null);
                } else {
                    uleVar = null;
                    ?? yi3Var = new yi3(an3Var, this.c, false, this.J, null);
                    if (O()) {
                        fn3 fn3Var = new fn3(this, b2);
                        yi3Var.M1 = true;
                        yi3Var.N1 = fn3Var;
                    }
                    yi3Var.setArchivedPullAnimation(this.P);
                    yi3Var.setPreloader(this.T);
                    yi3Var.setDialogCellDelegate(this);
                    yi3Var.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        yi3Var.J = new poa(yi3Var.getContext(), yi3Var, false, R.drawable.forward_to_stories, yi3Var.N4);
                        yi3Var.I = true;
                    }
                    if (j != 0) {
                        yi3Var.R0 = true;
                    }
                    view = yi3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    ane.h(yle.X5, uleVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                lp4Var = new lp4(context, null);
                lp4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                lp4Var.setViewType(r2);
                if (r2 == 18) {
                    lp4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    lp4Var.setItemsCount((int) ((nm.q.y * 0.5f) / nm.M(64.0f)));
                }
                view2 = lp4Var;
                break;
            case 2:
                ?? bm5Var = new bm5(context);
                bm5Var.setText(fj6.M0(2131745891, null));
                TextView textView = new TextView(context);
                eu2.t(textView, 1, 15.0f);
                nu8.y(textView, yle.F6, null, null, 2131745890);
                byte b3 = 3;
                textView.setGravity((fj6.a0 ? 3 : 5) | 16);
                bm5Var.addView(textView, euh.d(-1, -1.0f, (fj6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new uh3(this, b3));
                view2 = bm5Var;
                break;
            case 3:
                ViewGroup a6Var = new a6(context, b);
                ane.h(yle.U6, null, a6Var);
                View view3 = new View(context);
                ane.Z(view3, context, R.drawable.greydivider, yle.V6);
                a6Var.addView(view3, euh.c(-1.0f, -1));
                view2 = a6Var;
                break;
            case 4:
                ej3 ej3Var = new ej3(context);
                ImageReceiver imageReceiver = new ImageReceiver(ej3Var);
                ej3Var.f = imageReceiver;
                ej3Var.h = new sd0((ule) null);
                ej3Var.w = nm.M(40.0f);
                ej3Var.I = nm.M(10.0f);
                ej3Var.K = t9f.w0;
                yle.Q(context);
                imageReceiver.o0(nm.M(26.0f));
                view2 = ej3Var;
                break;
            case 5:
                view2 = new yn3(context);
                break;
            case 6:
                view2 = new q9f(context, 8, 0, false);
                break;
            case 7:
                View bm5Var2 = new bm5(context);
                view2 = bm5Var2;
                if (!an3Var.R0) {
                    bm5Var2.setPadding(0, 0, 0, nm.M(12.0f));
                    view2 = bm5Var2;
                    break;
                }
                break;
            case 8:
                View tmaVar = new tma(context, (y69) null);
                Drawable Y0 = yle.Y0(context, R.drawable.greydivider, yle.V6);
                wo2 wo2Var = new wo2(new ColorDrawable(yle.v0(null, yle.U6, false)), Y0);
                wo2Var.x = true;
                tmaVar.setBackgroundDrawable(wo2Var);
                E(tmaVar, Y0);
                view2 = tmaVar;
                break;
            case 9:
            case 12:
            default:
                View pieVar = new pie(context);
                view2 = pieVar;
                if (this.h == 15) {
                    ane.h(yle.X5, null, pieVar);
                    view2 = pieVar;
                    break;
                }
                break;
            case 10:
                view2 = new kn3(this, context);
                break;
            case 11:
                View hn3Var = new hn3(this, context);
                Drawable Y02 = yle.Y0(context, R.drawable.greydivider, yle.V6);
                wo2 wo2Var2 = new wo2(new ColorDrawable(yle.v0(null, yle.U6, false)), Y02);
                wo2Var2.x = true;
                hn3Var.setBackgroundDrawable(wo2Var2);
                E(hn3Var, Y02);
                view2 = hn3Var;
                break;
            case 14:
                bm5 bm5Var3 = new bm5(this.c, yle.Z6, 16, 0, false, null);
                bm5Var3.setHeight(32);
                bm5Var3.setClickable(false);
                view2 = bm5Var3;
                break;
            case 15:
                xl9 xl9Var = new xl9(context);
                xl9Var.b = new ArrayList();
                xl9Var.setOrientation(1);
                ane.h(yle.U6, null, xl9Var);
                view2 = xl9Var;
                break;
            case 16:
                view2 = new gn3(this, context);
                break;
            case 17:
                view2 = new zn3(context);
                break;
            case 18:
                lp4Var = new h82(context, r2);
                view2 = lp4Var;
                break;
            case 19:
                ViewGroup kn3Var = new kn3(this, context);
                kn3Var.addView(new kt(this.c, this.J, null, new en3(this, (byte) 1), null), euh.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = kn3Var;
                break;
            case 20:
                view2 = new kd5(context, null);
                break;
            case 22:
                view2 = new bm5(context);
                break;
            case 23:
                yi3 yi3Var2 = new yi3(an3Var, this.c, false, this.J, null);
                if (j != 0) {
                    yi3Var2.R0 = true;
                    yi3Var2.S0 = true;
                }
                view2 = yi3Var2;
                break;
        }
        view2.setLayoutParams(new oh9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new mg9(view2);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        if (view instanceof yi3) {
            yi3 yi3Var = (yi3) view;
            yi3Var.a0(this.L, false);
            yi3Var.c0(this.y.contains(Long.valueOf(yi3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(k2d k2dVar) {
    }

    public void o(yi3 yi3Var) {
    }

    public void v(yi3 yi3Var) {
    }
}
