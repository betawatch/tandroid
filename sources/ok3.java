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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ok3 extends z79 implements bg3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public zj3 O;
    public mi3 P;
    public Drawable S;
    public final lk3 T;
    public boolean U;
    public final dk3 V;
    public boolean W;
    public final erc X;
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
        boolean z = i21.a;
    }

    public ok3(dk3 dk3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, erc ercVar) {
        this.c = context;
        this.V = dk3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = dk3Var.d3;
        if (i2 == 0) {
            lk3 lk3Var = new lk3();
            lk3Var.a = new HashSet();
            lk3Var.b = new HashSet();
            lk3Var.c = new HashSet();
            lk3Var.d = new ArrayList();
            lk3Var.e = new ud(lk3Var, (byte) 28);
            this.T = lk3Var;
        }
        this.X = ercVar;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                fwe.x(view, drawable, eve.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                xc4.g(e, true);
                return;
            }
        }
        int i = eve.U6;
        o93 o93Var = new o93((byte) 25);
        o93 o93Var2 = new o93((byte) 24);
        int P = fwe.P(i, -1, 0, 0.0f, null);
        o93Var2.a(P, view);
        zve w = fwe.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = o93Var;
        w.o = o93Var2;
        w.m = false;
        w.g = P;
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        int i = z89Var.f;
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
                    return (i == 0 || rd7.w1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return rd7.w1(i2).Z1.get(i3) ? 2 : 3;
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
            if (((mk3) this.Q.get(i)).c != null && ((mk3) this.Q.get(i)).c.id == j) {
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
            i = sr2.l(2, i, rd7.w1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final xc7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return rd7.w1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        mk3 mk3Var = (mk3) this.Q.get(i);
        String str = mk3Var.l;
        ppb ppbVar = mk3Var.e;
        if (str != null) {
            return str;
        }
        jlb jlbVar = mk3Var.m;
        if (jlbVar != null) {
            return jlbVar;
        }
        w8d w8dVar = mk3Var.n;
        if (w8dVar != null) {
            return w8dVar;
        }
        krb krbVar = mk3Var.c;
        if (krbVar != null) {
            return krbVar;
        }
        if (ppbVar != null) {
            return rd7.w1(this.J).b2(Long.valueOf(ppbVar.user_id));
        }
        jqc jqcVar = mk3Var.d;
        if (jqcVar != null) {
            return jqcVar;
        }
        return null;
    }

    public final void N(a89 a89Var, boolean z) {
        this.N = z;
        for (int i = 0; i < a89Var.getChildCount(); i++) {
            if (a89Var.getChildAt(i) instanceof fg3) {
                ((fg3) a89Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < a89Var.getCachedChildCount(); i2++) {
            if (a89Var.S(i2) instanceof fg3) {
                ((fg3) a89Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < a89Var.getHiddenChildCount(); i3++) {
            if (a89Var.Z(i3) instanceof fg3) {
                ((fg3) a89Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < a89Var.getAttachedScrapChildCount(); i4++) {
            if (a89Var.R(i4) instanceof fg3) {
                ((fg3) a89Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new yt2(rd7.w1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !rd7.w1(this.J).s.isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:305:0x01d1, code lost:
    
        if (r7 != r16) goto L94;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x04f4 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R() {
        long j;
        ArrayList v3;
        int i;
        int i2;
        krb krbVar;
        boolean z;
        int i3;
        xhd xhdVar;
        erc ercVar;
        int i4;
        ArrayList arrayList;
        int i5;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        krb krbVar2;
        int i6;
        boolean z3;
        int i7;
        krb krbVar3;
        ArrayList arrayList4;
        int i8;
        String M0;
        ArrayList arrayList5;
        long j2 = this.Z;
        int i9 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        ArrayList arrayList6 = this.Q;
        int i10 = this.J;
        if (i9 != 0) {
            arrayList6.clear();
            Q();
            m7g v = rd7.w1(i10).v(j2);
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
                    M0 = md6.M0(2131751801, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = md6.M0(2131751798, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = md6.M0(2131751799, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = md6.M0(2131751796, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new mk3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        wc7 wc7Var = (wc7) arrayList5.get(i13);
                        krb krbVar4 = wc7Var.d;
                        if (krbVar4 != null) {
                            this.Q.add(new mk3(this, 0, krbVar4));
                        } else {
                            jlb jlbVar = wc7Var.b;
                            if (jlbVar != null) {
                                this.Q.add(new mk3(this, jlbVar));
                            } else {
                                w8d w8dVar = wc7Var.c;
                                if (w8dVar != null) {
                                    this.Q.add(new mk3(this, w8dVar));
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
        rd7 w1 = rd7.w1(i10);
        int i14 = this.r;
        dk3 dk3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) w1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = dk3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 > 0 && (i8 = this.h) != 7 && i8 != 8) {
            dk3Var.e5(false);
        }
        if (this.f == 0 && dk3Var.N3()) {
            sr2.q(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !w1.Z1.get(i14) || this.e) {
            i = i9;
            i2 = i14;
        } else if (w1.F0() > 10 || !wu2.r(i10).n || wu2.r(i10).i0.isEmpty()) {
            i = i9;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(wu2.r(i10).i0);
            i = i9;
            long j3 = yhf.h(i10).n;
            int size5 = this.d.size();
            int i15 = 0;
            while (true) {
                arrayList4 = this.d;
                if (i15 >= size5) {
                    break;
                }
                int i16 = i14;
                long j4 = ((ppb) arrayList4.get(i15)).user_id;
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
        xc7 I = I();
        if ((I == null || I.d()) && dk3Var.R0) {
            long j5 = dk3Var.U0;
            if (j5 == j) {
                j5 = dk3Var.T0;
            }
            sr2.q(this, 20, this.Q);
            int i17 = 0;
            while (true) {
                if (i17 >= v3.size()) {
                    krbVar = null;
                    break;
                } else {
                    if (((krb) v3.get(i17)).id == j5) {
                        krbVar = (krb) v3.get(i17);
                        break;
                    }
                    i17++;
                }
            }
            if (krbVar == null) {
                krbVar = new yrb();
                krbVar.id = j5;
            }
            this.Q.add(new mk3(this, 0, krbVar));
            sr2.q(this, 20, this.Q);
            z = false;
            this.I = z;
            i3 = this.h;
            if ((i3 != 7 || i3 == 8) && I != null && I.c()) {
                w1.F(I.a, z);
                tc7 tc7Var = (tc7) w1.i0.get(I.a);
                xhdVar = tc7Var != null ? tc7Var.c : null;
                if (xhdVar != null && xhdVar.missing_peers.size() > 0) {
                    this.I = true;
                    this.Q.add(new mk3(this, xhdVar));
                }
            }
            ercVar = this.X;
            if (ercVar != null) {
                sr2.q(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i4 = 0; i4 < v3.size(); i4++) {
                    if (this.h == 2 && (v3.get(i4) instanceof yj3)) {
                        this.Q.add(new mk3(this, 14, (krb) v3.get(i4)));
                    } else {
                        this.Q.add(new mk3(this, 0, (krb) v3.get(i4)));
                    }
                }
                sr2.q(this, 10, this.Q);
            }
            boolean z4 = j2 == j && dk3Var.Q3(this.h);
            boolean z5 = z4 && this.f > 0;
            if (z5) {
                int i18 = 0;
                while (true) {
                    if (i18 >= v3.size()) {
                        break;
                    }
                    if (!(v3.get(i18) instanceof asb)) {
                        z5 = false;
                        break;
                    }
                    i18++;
                }
            }
            if (this.f == 0 && this.e && !z4) {
                this.Y = true;
                ArrayList arrayList11 = this.Q;
                if (ercVar != null) {
                    sr2.q(this, 16, arrayList11);
                } else {
                    arrayList11.add(new mk3(this, F(), 0));
                }
                sr2.q(this, 8, this.Q);
                sr2.q(this, 7, this.Q);
                sr2.q(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i5 = this.h) != 7 && i5 != 8 && !z4) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (ercVar != null) {
                            sr2.q(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new mk3(this, F(), 0));
                        }
                        sr2.q(this, 8, this.Q);
                        sr2.q(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new mk3(this, 0, (krb) v3.get(i19)));
                            i19++;
                        }
                        sr2.q(this, 8, arrayList2);
                        sr2.q(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new mk3(this, (ppb) this.d.get(i20)));
                        i20++;
                    }
                    sr2.q(this, 10, arrayList3);
                    z2 = true;
                    if ((!(ercVar instanceof frc) || (ercVar instanceof grc)) && this.f > 0) {
                        sr2.q(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        sr2.q(this, 21, this.Q);
                    }
                    if (!z2) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof yj3)) {
                                this.Q.add(new mk3(this, 14, (krb) v3.get(i21)));
                            } else {
                                this.Q.add(new mk3(this, 0, (krb) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i7 = this.h) == 7 || i7 == 8) {
                            i6 = i2;
                        } else {
                            i6 = i2;
                            if (!rd7.w1(i10).Z1.get(i6)) {
                                if (this.f != 0) {
                                    sr2.q(this, 1, this.Q);
                                }
                                sr2.q(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z3 = true;
                        } else if (z5) {
                            z3 = false;
                        } else {
                            if (i6 == 0 && i22 > 10 && this.h == 0) {
                                sr2.q(this, 11, this.Q);
                            }
                            sr2.q(this, 10, this.Q);
                        }
                        this.Y = z3;
                        ArrayList arrayList14 = this.Q;
                        if (ercVar != null) {
                            sr2.q(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new mk3(this, F(), 0));
                        }
                    }
                    if (w1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            mk3 mk3Var = (mk3) this.Q.get(i23);
                            if (mk3Var.a == 0 && (krbVar2 = mk3Var.c) != null && w1.C2(krbVar2.id)) {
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
                    int size8 = rd7.w1(i10).s.size();
                    sr2.q(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new mk3(this, (jqc) rd7.w1(i10).s.get(i24)));
                        i24++;
                    }
                    sr2.q(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        sr2.q(this, 7, this.Q);
                        sr2.q(this, 12, this.Q);
                    } else if (i25 == 12) {
                        sr2.q(this, 7, this.Q);
                    }
                }
            }
            z2 = false;
            if (!(ercVar instanceof frc)) {
            }
            sr2.q(this, 12, this.Q);
            if (this.n) {
                sr2.q(this, 21, this.Q);
            }
            if (!z2) {
            }
            if (w1.N0.isEmpty()) {
            }
        }
        if ((I == null || I.d()) && this.h == 3 && dk3Var.V0 != j) {
            sr2.q(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    krbVar3 = null;
                    break;
                } else {
                    if (((krb) v3.get(i26)).id == dk3Var.V0) {
                        krbVar3 = (krb) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (krbVar3 == null) {
                krbVar3 = new yrb();
                krbVar3.id = dk3Var.V0;
            }
            z = false;
            this.Q.add(new mk3(this, 0, krbVar3));
            sr2.q(this, 20, this.Q);
            this.I = z;
            i3 = this.h;
            if (i3 != 7) {
            }
            w1.F(I.a, z);
            tc7 tc7Var2 = (tc7) w1.i0.get(I.a);
            if (tc7Var2 != null) {
            }
            if (xhdVar != null) {
                this.I = true;
                this.Q.add(new mk3(this, xhdVar));
            }
            ercVar = this.X;
            if (ercVar != null) {
            }
            if (this.N) {
            }
            while (i4 < v3.size()) {
            }
            sr2.q(this, 10, this.Q);
        }
        z = false;
        this.I = z;
        i3 = this.h;
        if (i3 != 7) {
        }
        w1.F(I.a, z);
        tc7 tc7Var22 = (tc7) w1.i0.get(I.a);
        if (tc7Var22 != null) {
        }
        if (xhdVar != null) {
        }
        ercVar = this.X;
        if (ercVar != null) {
        }
        if (this.N) {
        }
        while (i4 < v3.size()) {
        }
        sr2.q(this, 10, this.Q);
    }

    public final void S(ii3 ii3Var) {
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
        c52 c52Var = new c52(this, arrayList2, (byte) 1);
        arrayList3.size();
        nm2 a = vp7.a(c52Var, true);
        this.d0 = false;
        if (ii3Var != null) {
            ii3Var.run();
        }
        this.Q = arrayList2;
        a.c(this);
    }

    @Override // d89
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // d89
    public final long c(int i) {
        return ((mk3) this.Q.get(i)).k;
    }

    @Override // d89
    public final int d(int i) {
        return ((mk3) this.Q.get(i)).a;
    }

    @Override // d89
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // bg3
    public final void k(fg3 fg3Var) {
        int i = this.J;
        rd7.w1(i);
        if (rd7.w1(i).S1().J(fg3Var.getDialogId())) {
            dk3 dk3Var = this.V;
            dk3Var.getOrCreateStoryViewer().getClass();
            dk3Var.getOrCreateStoryViewer().H(dk3Var.getParentActivity(), fg3Var.getDialogId(), w3b.a((a89) fg3Var.getParent()));
        }
    }

    @Override // bg3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // bg3
    public final void r() {
        o3b S1 = rd7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, pth.n(((nmc) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = pth.n(((nmc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new w3b(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        jlb jlbVar;
        String str;
        jlb jlbVar2;
        String str2;
        String H;
        jlb O0;
        String M0;
        int i2;
        String str3;
        int i3;
        int i4 = z89Var.f;
        View view = z89Var.a;
        int i5 = this.J;
        dk3 dk3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            krb krbVar = (krb) J(i);
            Object J = J(i + 1);
            krb krbVar2 = J instanceof krb ? (krb) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                ww8 ww8Var = (ww8) view;
                long dialogId = ww8Var.getDialogId();
                if (krbVar.id != 0) {
                    jlbVar = rd7.w1(i5).O0(Long.valueOf(-krbVar.id));
                    if (jlbVar != null && jlbVar.migrated_to != null && (O0 = rd7.w1(i5).O0(Long.valueOf(jlbVar.migrated_to.channel_id))) != null) {
                        jlbVar = O0;
                    }
                } else {
                    jlbVar = null;
                }
                if (jlbVar != null) {
                    String str4 = jlbVar.title;
                    if (!lc2.T(jlbVar) || jlbVar.megagroup) {
                        int i7 = jlbVar.participants_count;
                        H = i7 != 0 ? md6.H(',', "Members", i7) : jlbVar.has_geo ? md6.M0(2131748248, null) : !lc2.t0(jlbVar) ? md6.M0(2131748247, null).toLowerCase() : md6.M0(2131748244, null).toLowerCase();
                    } else {
                        int i8 = jlbVar.participants_count;
                        H = i8 != 0 ? md6.H(',', "Subscribers", i8) : !lc2.t0(jlbVar) ? md6.M0(2131752258, null).toLowerCase() : md6.M0(2131752247, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    jlbVar2 = jlbVar;
                } else {
                    w8d b2 = rd7.w1(i5).b2(Long.valueOf(krbVar.id));
                    if (b2 != 0) {
                        String r = hif.r(b2);
                        if (hif.B(b2)) {
                            jlbVar2 = b2;
                            str = "";
                        } else {
                            jlbVar2 = b2;
                            str = b2.bot ? md6.M0(2131753111, null) : md6.d0(i5, b2, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        jlbVar2 = null;
                        str2 = null;
                    }
                }
                ww8Var.P = krbVar2 != null;
                ww8Var.v(jlbVar2, null, str2, str, false, false);
                ww8Var.u(arrayList.contains(Long.valueOf(ww8Var.getDialogId())), dialogId == ww8Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            fg3 fg3Var = (fg3) view;
            fg3Var.T0 = this.Z != 0 && lc2.d0(i5, krbVar.id);
            fg3Var.w2 = false;
            fg3Var.x2 = false;
            if (this.h == 0 && pm.S1()) {
                fg3Var.setDialogSelected(krbVar.id == this.s);
            }
            fg3Var.Y(arrayList.contains(Long.valueOf(krbVar.id)), false);
            if (i == 1 && dk3Var.R0 && dk3Var.U0 != 0 && krbVar.top_message == 0) {
                xc7 I = I();
                fg3Var.setCustomMessage((I == null || I.d()) ? md6.M0(2131745790, null) : null);
            } else if (i == 1 && dk3Var.R0 && dk3Var.T0 != 0 && krbVar.top_message == 0) {
                xc7 I2 = I();
                if (I2 == null || I2.d()) {
                    fg3Var.setCustomMessage(pth.v(dk3Var.T0));
                } else {
                    fg3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && dk3Var.V0 != 0 && krbVar.top_message == 0) {
                xc7 I3 = I();
                if (I3 == null || I3.d()) {
                    fg3Var.setCustomMessage(pth.v(dk3Var.V0));
                } else {
                    fg3Var.setCustomMessage(null);
                }
            } else {
                fg3Var.setCustomMessage(null);
            }
            fg3Var.a0(krbVar, this.h, this.r);
            if (fg3Var.getMeasuredHeight() > 0 && fg3Var.getMeasuredHeight() != fg3Var.A()) {
                fg3Var.requestLayout();
            }
            boolean z = fg3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                fg3Var.e = z2;
                fg3Var.requestLayout();
            }
            lk3 lk3Var = this.T;
            if (lk3Var != null && i < 10) {
                long j = krbVar.id;
                ArrayList arrayList2 = lk3Var.d;
                if (!lk3Var.a.contains(Long.valueOf(j)) && !lk3Var.b.contains(Long.valueOf(j)) && !lk3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((lg3) view).setRecentMeUrl((jqc) J(i));
        } else if (i4 == 5) {
            al3 al3Var = (al3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            bue bueVar = al3Var.n;
            TextView textView = al3Var.h;
            p39 p39Var = al3Var.f;
            if (al3Var.r != F) {
                al3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = md6.M0(2131747764, null);
                    textView.setText(md6.M0(2131747766, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        p39Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(md6.M0(2131750646, null));
                            str3 = md6.M0(2131750645, null);
                        } else {
                            textView.setText(md6.M0(2131750648, null));
                            str3 = md6.M0(2131750647, null);
                        }
                    } else if (F != 4) {
                        p39Var.setAutoRepeat(true);
                        M0 = md6.M0(2131750731, null);
                        textView.setText(md6.M0(2131750732, null));
                        i2 = R.raw.filter_new;
                    } else {
                        p39Var.setAutoRepeat(false);
                        textView.setText(md6.M0(2131750644, null));
                        str3 = md6.M0(2131750643, null);
                    }
                    p39Var.setVisibility(0);
                    if (al3Var.r == 1) {
                        if (al3Var.d) {
                            al3Var.a = 1.0f;
                            String M02 = md6.M0(2131747765, null);
                            if (pm.S1() && !pm.R1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            bueVar.a(M02, true, false);
                            al3Var.requestLayout();
                        } else {
                            al3Var.a(true);
                        }
                    }
                    if (al3Var.s != i3) {
                        p39Var.f(i3, 100, 100, null);
                        p39Var.d();
                        al3Var.s = i3;
                    }
                    if (pm.S1() && !pm.R1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    bueVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                p39Var.setVisibility(0);
                if (al3Var.r == 1) {
                }
                if (al3Var.s != i3) {
                }
                if (pm.S1()) {
                    str3 = str3.replace('\n', ' ');
                }
                bueVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    al3Var.setOnUtyanAnimationEndListener(new hk3(this, objArr == true ? 1 : 0));
                    al3Var.setOnUtyanAnimationUpdateListener(new lx(this, b));
                    if (!al3Var.d && this.f == 0) {
                        dk3Var.b5(0.0f);
                        dk3Var.e5(true);
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                al3Var.a(false);
                            }
                        } else if (al3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = al3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            al3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(al3Var.a, 0.0f).setDuration(250L);
                            al3Var.e = duration;
                            duration.setInterpolator(tt3.d);
                            al3Var.e.addUpdateListener(new yk3(al3Var, (byte) 1));
                            al3Var.e.addListener(new zk3(al3Var, (byte) 0));
                            al3Var.e.start();
                        }
                    } else if (!al3Var.d) {
                        al3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((vhf) view).e((w8d) J(i), null, null, false);
        } else if (i4 == 7) {
            bh5 bh5Var = (bh5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                bh5Var.setText(md6.M0((this.f == 0 && this.e) ? 2131751727 : 2131742073, null));
            } else if (i == 0) {
                bh5Var.setText(md6.M0(2131748891, null));
            } else {
                bh5Var.setText(md6.M0(2131748890, null));
            }
        } else if (i4 != 11) {
            erc ercVar = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        bh5 bh5Var2 = (bh5) view;
                        bh5Var2.setTextSize(14.0f);
                        if (bh5Var2.getTextView() != null) {
                            fwe.X(bh5Var2.getTextView(), eve.s6, null);
                        } else {
                            bh5Var2.setTextColor(eve.v0(null, eve.s6, false));
                        }
                        fwe.h(eve.Y6, null, bh5Var2);
                        byte b3 = ((yj3) J(i)).a;
                        if (b3 == 0) {
                            bh5Var2.setText(md6.M0(2131747906, null));
                            break;
                        } else if (b3 == 1) {
                            bh5Var2.setText(md6.M0(2131747905, null));
                            break;
                        } else if (b3 == 2) {
                            bh5Var2.setText(md6.M0(2131750697, null));
                            break;
                        }
                        break;
                    case 15:
                        ((sc9) view).set(ercVar);
                        break;
                    case 16:
                        ((kl3) view).set(ercVar);
                        break;
                    case 17:
                        bl3 bl3Var = (bl3) view;
                        xhd xhdVar = ((mk3) this.Q.get(i)).i;
                        if (xhdVar != null) {
                            int size = xhdVar.missing_peers.size();
                            bl3Var.b(pm.S2(md6.G(size, "FolderUpdatesTitle", new Object[0]), eve.C6, 0, null, null), md6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                u85 u85Var = (u85) view;
                                if (!dk3Var.R0) {
                                    if (this.h == 3) {
                                        if (i != 0) {
                                            u85Var.setText(md6.M0(2131745788, null));
                                            break;
                                        } else {
                                            u85Var.setText(md6.M0(2131750504, null));
                                            break;
                                        }
                                    }
                                } else if (i != 0) {
                                    u85Var.setText(md6.M0(2131745788, null));
                                    break;
                                } else {
                                    u85Var.setText(md6.M0(dk3Var.U0 != 0 ? 2131745791 : 2131745789, null));
                                    break;
                                }
                                break;
                            case 21:
                                fg3 fg3Var2 = (fg3) view;
                                ag3 ag3Var = new ag3();
                                ag3Var.a = md6.M0(2131744154, null);
                                ag3Var.b = md6.M0(2131744155, null);
                                fg3Var2.w2 = false;
                                fg3Var2.x2 = false;
                                fg3Var2.setDialog(ag3Var);
                                if (fg3Var2.getMeasuredHeight() > 0 && fg3Var2.getMeasuredHeight() != fg3Var2.A()) {
                                    fg3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((bh5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                fg3 fg3Var3 = (fg3) view;
                                if (!(J2 instanceof jlb)) {
                                    w8d w8dVar = (w8d) J2;
                                    fg3Var3.T0 = lc2.f0(i5, w8dVar);
                                    fg3Var3.setCustomMessageWithoutRebuild(md6.M0(2131753111, null));
                                    fg3Var3.Z(w8dVar.id, null, 0, false, false);
                                    break;
                                } else {
                                    jlb jlbVar3 = (jlb) J2;
                                    fg3Var3.T0 = lc2.e0(i5, jlbVar3);
                                    fg3Var3.setCustomMessageWithoutRebuild(md6.G(jlbVar3.participants_count, "Members", new Object[0]));
                                    fg3Var3.Z(-jlbVar3.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof wre)) {
                    return;
                }
                wre wreVar = (wre) view;
                int i13 = eve.k6;
                wreVar.g(i13, i13);
                if (ercVar == null) {
                    wreVar.o(R.drawable.msg_groups_create, md6.M0(2131751670, null), this.f != 0);
                } else if (ercVar instanceof frc) {
                    wreVar.o(R.drawable.msg_channel_create, md6.M0(2131751675, null), true);
                } else {
                    wreVar.o(R.drawable.msg_groups_create, md6.M0(2131751669, null), true);
                }
                wreVar.H = true;
                wreVar.setOffsetFromImage(75);
            }
        } else {
            mse mseVar = (mse) view;
            mseVar.setText(md6.M0(2131743618, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            x76 textView2 = mseVar.getTextView();
            if (textView2 != null) {
                fwe.x(textView2, this.S, eve.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(pm.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, dk3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // bg3
    public final void u(fg3 fg3Var) {
        this.V.l5(fg3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [m62] */
    /* JADX WARN: Type inference failed for: r0v3, types: [fl4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, fg3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, bh5] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        ave aveVar;
        View view;
        ?? fl4Var;
        View view2;
        dk3 dk3Var = this.V;
        byte b = 13;
        long j = this.Z;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    aveVar = null;
                    view = new ww8(context, null);
                } else {
                    aveVar = null;
                    ?? fg3Var = new fg3(dk3Var, this.c, false, this.J, null);
                    if (O()) {
                        ik3 ik3Var = new ik3(this, b2);
                        fg3Var.M1 = true;
                        fg3Var.N1 = ik3Var;
                    }
                    fg3Var.setArchivedPullAnimation(this.P);
                    fg3Var.setPreloader(this.T);
                    fg3Var.setDialogCellDelegate(this);
                    fg3Var.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        fg3Var.J = new nda(fg3Var.getContext(), fg3Var, false, R.drawable.forward_to_stories, fg3Var.N4);
                        fg3Var.I = true;
                    }
                    if (j != 0) {
                        fg3Var.R0 = true;
                    }
                    view = fg3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    fwe.h(eve.X5, aveVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                fl4Var = new fl4(context, null);
                fl4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                fl4Var.setViewType(r2);
                if (r2 == 18) {
                    fl4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    fl4Var.setItemsCount((int) ((pm.q.y * 0.5f) / pm.M(64.0f)));
                }
                view2 = fl4Var;
                break;
            case 2:
                ?? bh5Var = new bh5(context);
                bh5Var.setText(md6.M0(2131745891, null));
                TextView textView = new TextView(context);
                sr2.s(textView, 1, 15.0f);
                qm8.y(textView, eve.F6, null, null, 2131745890);
                byte b3 = 3;
                textView.setGravity((md6.a0 ? 3 : 5) | 16);
                bh5Var.addView(textView, f2i.d(-1, -1.0f, (md6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new af3(this, b3));
                view2 = bh5Var;
                break;
            case 3:
                ViewGroup c6Var = new c6(context, b);
                fwe.h(eve.U6, null, c6Var);
                View view3 = new View(context);
                fwe.Z(view3, context, R.drawable.greydivider, eve.V6);
                c6Var.addView(view3, f2i.c(-1.0f, -1));
                view2 = c6Var;
                break;
            case 4:
                lg3 lg3Var = new lg3(context);
                ImageReceiver imageReceiver = new ImageReceiver(lg3Var);
                lg3Var.f = imageReceiver;
                lg3Var.h = new md0((ave) null);
                lg3Var.w = pm.M(40.0f);
                lg3Var.I = pm.M(10.0f);
                lg3Var.K = yhf.w0;
                eve.Q(context);
                imageReceiver.o0(pm.M(26.0f));
                view2 = lg3Var;
                break;
            case 5:
                view2 = new al3(context);
                break;
            case 6:
                view2 = new vhf(context, 8, 0, false);
                break;
            case 7:
                View bh5Var2 = new bh5(context);
                view2 = bh5Var2;
                if (!dk3Var.R0) {
                    bh5Var2.setPadding(0, 0, 0, pm.M(12.0f));
                    view2 = bh5Var2;
                    break;
                }
                break;
            case 8:
                View ubaVar = new uba(context, (s98) null);
                Drawable Y0 = eve.Y0(context, R.drawable.greydivider, eve.V6);
                mm2 mm2Var = new mm2(new ColorDrawable(eve.v0(null, eve.U6, false)), Y0);
                mm2Var.x = true;
                ubaVar.setBackgroundDrawable(mm2Var);
                E(ubaVar, Y0);
                view2 = ubaVar;
                break;
            case 9:
            case 12:
            default:
                View wreVar = new wre(context);
                view2 = wreVar;
                if (this.h == 15) {
                    fwe.h(eve.X5, null, wreVar);
                    view2 = wreVar;
                    break;
                }
                break;
            case 10:
                view2 = new nk3(this, context);
                break;
            case 11:
                View kk3Var = new kk3(this, context);
                Drawable Y02 = eve.Y0(context, R.drawable.greydivider, eve.V6);
                mm2 mm2Var2 = new mm2(new ColorDrawable(eve.v0(null, eve.U6, false)), Y02);
                mm2Var2.x = true;
                kk3Var.setBackgroundDrawable(mm2Var2);
                E(kk3Var, Y02);
                view2 = kk3Var;
                break;
            case 14:
                bh5 bh5Var3 = new bh5(this.c, eve.Z6, 16, 0, false, null);
                bh5Var3.setHeight(32);
                bh5Var3.setClickable(false);
                view2 = bh5Var3;
                break;
            case 15:
                sc9 sc9Var = new sc9(context);
                sc9Var.b = new ArrayList();
                sc9Var.setOrientation(1);
                fwe.h(eve.U6, null, sc9Var);
                view2 = sc9Var;
                break;
            case 16:
                view2 = new jk3(this, context);
                break;
            case 17:
                view2 = new bl3(context);
                break;
            case 18:
                fl4Var = new m62(context, r2);
                view2 = fl4Var;
                break;
            case 19:
                ViewGroup nk3Var = new nk3(this, context);
                nk3Var.addView(new mt(this.c, this.J, null, new hk3(this, (byte) 1), null), f2i.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = nk3Var;
                break;
            case 20:
                view2 = new u85(context, null);
                break;
            case 22:
                view2 = new bh5(context);
                break;
            case 23:
                fg3 fg3Var2 = new fg3(dk3Var, this.c, false, this.J, null);
                if (j != 0) {
                    fg3Var2.R0 = true;
                    fg3Var2.S0 = true;
                }
                view2 = fg3Var2;
                break;
        }
        view2.setLayoutParams(new l89(-1, (i == 5 || i == 19) ? -1 : -2));
        return new k79(view2);
    }

    @Override // d89
    public final void y(z89 z89Var) {
        View view = z89Var.a;
        if (view instanceof fg3) {
            fg3 fg3Var = (fg3) view;
            fg3Var.W(this.L, false);
            fg3Var.Y(this.y.contains(Long.valueOf(fg3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(w8d w8dVar) {
    }

    public void n(fg3 fg3Var) {
    }

    public void v(fg3 fg3Var) {
    }
}
