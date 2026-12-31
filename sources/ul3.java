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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class ul3 extends qb9 implements dh3 {
    public boolean H;
    public boolean I;
    public final int J;
    public boolean K;
    public boolean L;
    public long M;
    public boolean N;
    public fl3 O;
    public qj3 P;
    public Drawable S;
    public final rl3 T;
    public boolean U;
    public final jl3 V;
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
        boolean z = n21.a;
    }

    public ul3(jl3 jl3Var, Context context, int i, int i2, boolean z, ArrayList arrayList, int i3, TLRPC.RequestPeerType requestPeerType) {
        this.c = context;
        this.V = jl3Var;
        this.h = i;
        this.r = i2;
        this.x = z;
        this.H = i2 == 0 && i == 0 && !z;
        this.y = arrayList;
        this.J = i3;
        this.Z = jl3Var.d3;
        if (i2 == 0) {
            rl3 rl3Var = new rl3();
            rl3Var.a = new HashSet();
            rl3Var.b = new HashSet();
            rl3Var.c = new HashSet();
            rl3Var.d = new ArrayList();
            rl3Var.e = new ud(rl3Var, (byte) 28);
            this.T = rl3Var;
        }
        this.X = requestPeerType;
    }

    public static void E(View view, Drawable drawable) {
        if (drawable != null) {
            try {
                bwe.x(view, drawable, ave.V6, null, PorterDuff.Mode.MULTIPLY);
            } catch (Exception e) {
                qe4.g(e, true);
                return;
            }
        }
        int i = ave.U6;
        ta3 ta3Var = new ta3((byte) 25);
        ta3 ta3Var2 = new ta3((byte) 24);
        int P = bwe.P(i, -1, 0, 0.0f, null);
        ta3Var2.b(P, view);
        vve w = bwe.w(101, view);
        w.c(i, -1, 0, 0.0f, null);
        w.n = ta3Var;
        w.o = ta3Var2;
        w.m = false;
        w.g = P;
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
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
                    return (i == 0 || gg7.w1(i2).Z1.get(i3)) ? 4 : 3;
                }
                if (i == 7 || i == 8) {
                    return gg7.w1(i2).Z1.get(i3) ? 2 : 3;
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
            if (((sl3) this.Q.get(i)).c != null && ((sl3) this.Q.get(i)).c.id == j) {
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
            i = os2.l(2, i, gg7.w1(this.J).s);
        }
        if (this.n && this.h == 3) {
            i--;
        }
        int i2 = this.h;
        return (i2 == 11 || i2 == 13) ? i - 2 : i2 == 12 ? i - 1 : i;
    }

    public final mf7 I() {
        int i = this.h;
        if (i == 7 || i == 8) {
            return gg7.w1(this.J).Q[this.h - 7];
        }
        return null;
    }

    public final Object J(int i) {
        if (i < 0 || i >= this.Q.size()) {
            return null;
        }
        sl3 sl3Var = (sl3) this.Q.get(i);
        String str = sl3Var.l;
        jub jubVar = sl3Var.e;
        if (str != null) {
            return str;
        }
        iqb iqbVar = sl3Var.m;
        if (iqbVar != null) {
            return iqbVar;
        }
        s8d s8dVar = sl3Var.n;
        if (s8dVar != null) {
            return s8dVar;
        }
        qub qubVar = sl3Var.c;
        if (qubVar != null) {
            return qubVar;
        }
        if (jubVar != null) {
            return gg7.w1(this.J).b2(Long.valueOf(jubVar.user_id));
        }
        arc arcVar = sl3Var.d;
        if (arcVar != null) {
            return arcVar;
        }
        return null;
    }

    public final void N(rb9 rb9Var, boolean z) {
        this.N = z;
        for (int i = 0; i < rb9Var.getChildCount(); i++) {
            if (rb9Var.getChildAt(i) instanceof hh3) {
                ((hh3) rb9Var.getChildAt(i)).e = z;
            }
        }
        for (int i2 = 0; i2 < rb9Var.getCachedChildCount(); i2++) {
            if (rb9Var.S(i2) instanceof hh3) {
                ((hh3) rb9Var.S(i2)).e = z;
            }
        }
        for (int i3 = 0; i3 < rb9Var.getHiddenChildCount(); i3++) {
            if (rb9Var.Z(i3) instanceof hh3) {
                ((hh3) rb9Var.Z(i3)).e = z;
            }
        }
        for (int i4 = 0; i4 < rb9Var.getAttachedScrapChildCount(); i4++) {
            if (rb9Var.R(i4) instanceof hh3) {
                ((hh3) rb9Var.R(i4)).e = z;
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
                    Collections.sort(this.d, new wu2(gg7.w1(i), currentTime, b));
                    if (z) {
                        f();
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
        }
    }

    public final void Q() {
        this.H = this.r == 0 && this.h == 0 && !this.x && !gg7.w1(this.J).s.isEmpty();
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
        qub qubVar;
        boolean z;
        int i3;
        thd thdVar;
        TLRPC.RequestPeerType requestPeerType;
        int i4;
        ArrayList arrayList;
        int i5;
        ArrayList arrayList2;
        ArrayList arrayList3;
        boolean z2;
        qub qubVar2;
        int i6;
        boolean z3;
        int i7;
        qub qubVar3;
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
            sca v = gg7.w1(i10).v(j2);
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
                    M0 = rf6.M0(2131751801, null);
                    arrayList5 = arrayList7;
                } else if (i12 == 1) {
                    M0 = rf6.M0(2131751798, null);
                    arrayList5 = arrayList8;
                } else if (i12 == 2) {
                    M0 = rf6.M0(2131751799, null);
                    arrayList5 = arrayList9;
                } else {
                    M0 = rf6.M0(2131751796, null);
                    arrayList5 = arrayList10;
                }
                if (!arrayList5.isEmpty()) {
                    this.Q.add(new sl3(this, M0));
                    for (int i13 = 0; i13 < arrayList5.size(); i13++) {
                        lf7 lf7Var = (lf7) arrayList5.get(i13);
                        qub qubVar4 = lf7Var.d;
                        if (qubVar4 != null) {
                            this.Q.add(new sl3(this, 0, qubVar4));
                        } else {
                            iqb iqbVar = lf7Var.b;
                            if (iqbVar != null) {
                                this.Q.add(new sl3(this, iqbVar));
                            } else {
                                s8d s8dVar = lf7Var.c;
                                if (s8dVar != null) {
                                    this.Q.add(new sl3(this, s8dVar));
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
        gg7 w1 = gg7.w1(i10);
        int i14 = this.r;
        jl3 jl3Var = this.V;
        if (i9 != 0) {
            v3 = (ArrayList) w1.x.f(j2);
            if (v3 == null) {
                v3 = new ArrayList();
            }
            j = 0;
        } else {
            j = 0;
            v3 = jl3Var.v3(i10, this.h, i14, this.K);
            if (v3 == null) {
                v3 = new ArrayList();
            }
        }
        int size4 = v3.size();
        this.f = size4;
        this.Y = false;
        if (size4 > 0 && (i8 = this.h) != 7 && i8 != 8) {
            jl3Var.e5(false);
        }
        if (this.f == 0 && jl3Var.N3()) {
            os2.r(this, 19, this.Q);
            return;
        }
        if (this.H || this.h != 0 || i14 != 0 || !w1.Z1.get(i14) || this.e) {
            i = i9;
            i2 = i14;
        } else if (w1.F0() > 10 || !uv2.r(i10).n || uv2.r(i10).i0.isEmpty()) {
            i = i9;
            i2 = i14;
            this.d = null;
        } else {
            this.d = new ArrayList(uv2.r(i10).i0);
            i = i9;
            long j3 = zhf.h(i10).n;
            int size5 = this.d.size();
            int i15 = 0;
            while (true) {
                arrayList4 = this.d;
                if (i15 >= size5) {
                    break;
                }
                int i16 = i14;
                long j4 = ((jub) arrayList4.get(i15)).user_id;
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
        mf7 I = I();
        if ((I == null || I.d()) && jl3Var.R0) {
            long j5 = jl3Var.U0;
            if (j5 == j) {
                j5 = jl3Var.T0;
            }
            os2.r(this, 20, this.Q);
            int i17 = 0;
            while (true) {
                if (i17 >= v3.size()) {
                    qubVar = null;
                    break;
                } else {
                    if (((qub) v3.get(i17)).id == j5) {
                        qubVar = (qub) v3.get(i17);
                        break;
                    }
                    i17++;
                }
            }
            if (qubVar == null) {
                qubVar = new evb();
                qubVar.id = j5;
            }
            this.Q.add(new sl3(this, 0, qubVar));
            os2.r(this, 20, this.Q);
            z = false;
            this.I = z;
            i3 = this.h;
            if ((i3 != 7 || i3 == 8) && I != null && I.c()) {
                w1.F(I.a, z);
                if7 if7Var = (if7) w1.i0.get(I.a);
                thdVar = if7Var != null ? if7Var.c : null;
                if (thdVar != null && thdVar.missing_peers.size() > 0) {
                    this.I = true;
                    this.Q.add(new sl3(this, thdVar));
                }
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
                os2.r(this, 15, this.Q);
            }
            if (!this.N || this.W) {
                for (i4 = 0; i4 < v3.size(); i4++) {
                    if (this.h == 2 && (v3.get(i4) instanceof el3)) {
                        this.Q.add(new sl3(this, 14, (qub) v3.get(i4)));
                    } else {
                        this.Q.add(new sl3(this, 0, (qub) v3.get(i4)));
                    }
                }
                os2.r(this, 10, this.Q);
            }
            boolean z4 = j2 == j && jl3Var.Q3(this.h);
            boolean z5 = z4 && this.f > 0;
            if (z5) {
                int i18 = 0;
                while (true) {
                    if (i18 >= v3.size()) {
                        break;
                    }
                    if (!(v3.get(i18) instanceof gvb)) {
                        z5 = false;
                        break;
                    }
                    i18++;
                }
            }
            if (this.f == 0 && this.e && !z4) {
                this.Y = true;
                ArrayList arrayList11 = this.Q;
                if (requestPeerType != null) {
                    os2.r(this, 16, arrayList11);
                } else {
                    arrayList11.add(new sl3(this, F(), 0));
                }
                os2.r(this, 8, this.Q);
                os2.r(this, 7, this.Q);
                os2.r(this, 13, this.Q);
            } else {
                ArrayList arrayList12 = this.d;
                if (arrayList12 != null && !arrayList12.isEmpty() && (i5 = this.h) != 7 && i5 != 8 && !z4) {
                    if (this.f == 0) {
                        this.Y = true;
                        ArrayList arrayList13 = this.Q;
                        if (requestPeerType != null) {
                            os2.r(this, 16, arrayList13);
                        } else {
                            arrayList13.add(new sl3(this, F(), 0));
                        }
                        os2.r(this, 8, this.Q);
                        os2.r(this, 7, this.Q);
                    } else {
                        int i19 = 0;
                        while (true) {
                            int size6 = v3.size();
                            arrayList2 = this.Q;
                            if (i19 >= size6) {
                                break;
                            }
                            arrayList2.add(new sl3(this, 0, (qub) v3.get(i19)));
                            i19++;
                        }
                        os2.r(this, 8, arrayList2);
                        os2.r(this, 7, this.Q);
                    }
                    int i20 = 0;
                    while (true) {
                        int size7 = this.d.size();
                        arrayList3 = this.Q;
                        if (i20 >= size7) {
                            break;
                        }
                        arrayList3.add(new sl3(this, (jub) this.d.get(i20)));
                        i20++;
                    }
                    os2.r(this, 10, arrayList3);
                    z2 = true;
                    if ((!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) || (requestPeerType instanceof TLRPC.TL_requestPeerTypeChat)) && this.f > 0) {
                        os2.r(this, 12, this.Q);
                    }
                    if (this.n && this.h == 3) {
                        os2.r(this, 21, this.Q);
                    }
                    if (!z2) {
                        for (int i21 = 0; i21 < v3.size(); i21++) {
                            if (this.h == 2 && (v3.get(i21) instanceof el3)) {
                                this.Q.add(new sl3(this, 14, (qub) v3.get(i21)));
                            } else {
                                this.Q.add(new sl3(this, 0, (qub) v3.get(i21)));
                            }
                        }
                        if (i != 0 || this.U || (i7 = this.h) == 7 || i7 == 8) {
                            i6 = i2;
                        } else {
                            i6 = i2;
                            if (!gg7.w1(i10).Z1.get(i6)) {
                                if (this.f != 0) {
                                    os2.r(this, 1, this.Q);
                                }
                                os2.r(this, 10, this.Q);
                            }
                        }
                        int i22 = this.f;
                        if (i22 == 0) {
                            z3 = true;
                        } else if (z5) {
                            z3 = false;
                        } else {
                            if (i6 == 0 && i22 > 10 && this.h == 0) {
                                os2.r(this, 11, this.Q);
                            }
                            os2.r(this, 10, this.Q);
                        }
                        this.Y = z3;
                        ArrayList arrayList14 = this.Q;
                        if (requestPeerType != null) {
                            os2.r(this, 16, arrayList14);
                        } else {
                            arrayList14.add(new sl3(this, F(), 0));
                        }
                    }
                    if (w1.N0.isEmpty()) {
                        int i23 = 0;
                        while (i23 < this.Q.size()) {
                            sl3 sl3Var = (sl3) this.Q.get(i23);
                            if (sl3Var.a == 0 && (qubVar2 = sl3Var.c) != null && w1.C2(qubVar2.id)) {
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
                    int size8 = gg7.w1(i10).s.size();
                    os2.r(this, 2, this.Q);
                    int i24 = 0;
                    while (true) {
                        arrayList = this.Q;
                        if (i24 >= size8) {
                            break;
                        }
                        arrayList.add(new sl3(this, (arc) gg7.w1(i10).s.get(i24)));
                        i24++;
                    }
                    os2.r(this, 3, arrayList);
                } else {
                    int i25 = this.h;
                    if (i25 == 11 || i25 == 13) {
                        os2.r(this, 7, this.Q);
                        os2.r(this, 12, this.Q);
                    } else if (i25 == 12) {
                        os2.r(this, 7, this.Q);
                    }
                }
            }
            z2 = false;
            if (!(requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast)) {
            }
            os2.r(this, 12, this.Q);
            if (this.n) {
                os2.r(this, 21, this.Q);
            }
            if (!z2) {
            }
            if (w1.N0.isEmpty()) {
            }
        }
        if ((I == null || I.d()) && this.h == 3 && jl3Var.V0 != j) {
            os2.r(this, 20, this.Q);
            int i26 = 0;
            while (true) {
                if (i26 >= v3.size()) {
                    qubVar3 = null;
                    break;
                } else {
                    if (((qub) v3.get(i26)).id == jl3Var.V0) {
                        qubVar3 = (qub) v3.get(i26);
                        break;
                    }
                    i26++;
                }
            }
            if (qubVar3 == null) {
                qubVar3 = new evb();
                qubVar3.id = jl3Var.V0;
            }
            z = false;
            this.Q.add(new sl3(this, 0, qubVar3));
            os2.r(this, 20, this.Q);
            this.I = z;
            i3 = this.h;
            if (i3 != 7) {
            }
            w1.F(I.a, z);
            if7 if7Var2 = (if7) w1.i0.get(I.a);
            if (if7Var2 != null) {
            }
            if (thdVar != null) {
                this.I = true;
                this.Q.add(new sl3(this, thdVar));
            }
            requestPeerType = this.X;
            if (requestPeerType != null) {
            }
            if (this.N) {
            }
            while (i4 < v3.size()) {
            }
            os2.r(this, 10, this.Q);
        }
        z = false;
        this.I = z;
        i3 = this.h;
        if (i3 != 7) {
        }
        w1.F(I.a, z);
        if7 if7Var22 = (if7) w1.i0.get(I.a);
        if (if7Var22 != null) {
        }
        if (thdVar != null) {
        }
        requestPeerType = this.X;
        if (requestPeerType != null) {
        }
        if (this.N) {
        }
        while (i4 < v3.size()) {
        }
        os2.r(this, 10, this.Q);
    }

    public final void S(lj3 lj3Var) {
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
        p52 p52Var = new p52(this, arrayList2, (byte) 1);
        arrayList3.size();
        jn2 a = f48.a(p52Var, true);
        this.d0 = false;
        if (lj3Var != null) {
            lj3Var.run();
        }
        this.Q = arrayList2;
        a.c(this);
    }

    @Override // vb9
    public final int b() {
        int size = this.Q.size();
        this.w = size;
        return size;
    }

    @Override // vb9
    public final long c(int i) {
        return ((sl3) this.Q.get(i)).k;
    }

    @Override // vb9
    public final int d(int i) {
        return ((sl3) this.Q.get(i)).a;
    }

    @Override // vb9
    public void f() {
        if (this.d0) {
            this.Q = new ArrayList();
        }
        this.d0 = false;
        R();
        super.f();
    }

    @Override // dh3
    public final void k(hh3 hh3Var) {
        int i = this.J;
        gg7.w1(i);
        if (gg7.w1(i).S1().J(hh3Var.getDialogId())) {
            jl3 jl3Var = this.V;
            jl3Var.getOrCreateStoryViewer().getClass();
            jl3Var.getOrCreateStoryViewer().H(jl3Var.getParentActivity(), hh3Var.getDialogId(), b9b.a((rb9) hh3Var.getParent()));
        }
    }

    @Override // dh3
    public final boolean l() {
        return this.y.isEmpty();
    }

    @Override // dh3
    public final void r() {
        t8b S1 = gg7.w1(this.J).S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = S1.D(0, nth.n(((qnc) arrayList.get(0)).peer)) != 0;
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = nth.n(((qnc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        this.V.getOrCreateStoryViewer().K(this.c, null, arrayList2, 0, null, null, new b9b(this.O, true), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
        iqb iqbVar;
        String str;
        iqb iqbVar2;
        String str2;
        String H;
        iqb O0;
        String M0;
        int i2;
        String str3;
        int i3;
        int i4 = rc9Var.f;
        View view = rc9Var.a;
        int i5 = this.J;
        jl3 jl3Var = this.V;
        Object[] objArr = 0;
        if (i4 == 0) {
            qub qubVar = (qub) J(i);
            Object J = J(i + 1);
            qub qubVar2 = J instanceof qub ? (qub) J : null;
            int i6 = this.h;
            ArrayList arrayList = this.y;
            if (i6 == 2 || i6 == 15) {
                f09 f09Var = (f09) view;
                long dialogId = f09Var.getDialogId();
                if (qubVar.id != 0) {
                    iqbVar = gg7.w1(i5).O0(Long.valueOf(-qubVar.id));
                    if (iqbVar != null && iqbVar.migrated_to != null && (O0 = gg7.w1(i5).O0(Long.valueOf(iqbVar.migrated_to.channel_id))) != null) {
                        iqbVar = O0;
                    }
                } else {
                    iqbVar = null;
                }
                if (iqbVar != null) {
                    String str4 = iqbVar.title;
                    if (!gd2.T(iqbVar) || iqbVar.megagroup) {
                        int i7 = iqbVar.participants_count;
                        H = i7 != 0 ? rf6.H(',', "Members", i7) : iqbVar.has_geo ? rf6.M0(2131748248, null) : !gd2.t0(iqbVar) ? rf6.M0(2131748247, null).toLowerCase() : rf6.M0(2131748244, null).toLowerCase();
                    } else {
                        int i8 = iqbVar.participants_count;
                        H = i8 != 0 ? rf6.H(',', "Subscribers", i8) : !gd2.t0(iqbVar) ? rf6.M0(2131752258, null).toLowerCase() : rf6.M0(2131752247, null).toLowerCase();
                    }
                    str2 = str4;
                    str = H;
                    iqbVar2 = iqbVar;
                } else {
                    s8d b2 = gg7.w1(i5).b2(Long.valueOf(qubVar.id));
                    if (b2 != 0) {
                        String r = iif.r(b2);
                        if (iif.B(b2)) {
                            iqbVar2 = b2;
                            str = "";
                        } else {
                            iqbVar2 = b2;
                            str = b2.bot ? rf6.M0(2131753111, null) : rf6.d0(i5, b2, null, null);
                        }
                        str2 = r;
                    } else {
                        str = "";
                        iqbVar2 = null;
                        str2 = null;
                    }
                }
                f09Var.P = qubVar2 != null;
                f09Var.v(iqbVar2, null, str2, str, false, false);
                f09Var.u(arrayList.contains(Long.valueOf(f09Var.getDialogId())), dialogId == f09Var.getDialogId());
                if (i < this.f + 1) {
                    view.setAlpha(1.0f);
                    return;
                }
                return;
            }
            hh3 hh3Var = (hh3) view;
            hh3Var.T0 = this.Z != 0 && gd2.d0(i5, qubVar.id);
            hh3Var.w2 = false;
            hh3Var.x2 = false;
            if (this.h == 0 && pm.S1()) {
                hh3Var.setDialogSelected(qubVar.id == this.s);
            }
            hh3Var.a0(arrayList.contains(Long.valueOf(qubVar.id)), false);
            if (i == 1 && jl3Var.R0 && jl3Var.U0 != 0 && qubVar.top_message == 0) {
                mf7 I = I();
                hh3Var.setCustomMessage((I == null || I.d()) ? rf6.M0(2131745790, null) : null);
            } else if (i == 1 && jl3Var.R0 && jl3Var.T0 != 0 && qubVar.top_message == 0) {
                mf7 I2 = I();
                if (I2 == null || I2.d()) {
                    hh3Var.setCustomMessage(nth.v(jl3Var.T0));
                } else {
                    hh3Var.setCustomMessage(null);
                }
            } else if (i == 1 && this.h == 3 && jl3Var.V0 != 0 && qubVar.top_message == 0) {
                mf7 I3 = I();
                if (I3 == null || I3.d()) {
                    hh3Var.setCustomMessage(nth.v(jl3Var.V0));
                } else {
                    hh3Var.setCustomMessage(null);
                }
            } else {
                hh3Var.setCustomMessage(null);
            }
            hh3Var.c0(qubVar, this.h, this.r);
            if (hh3Var.getMeasuredHeight() > 0 && hh3Var.getMeasuredHeight() != hh3Var.A()) {
                hh3Var.requestLayout();
            }
            boolean z = hh3Var.e;
            boolean z2 = this.N;
            if (z != z2) {
                hh3Var.e = z2;
                hh3Var.requestLayout();
            }
            rl3 rl3Var = this.T;
            if (rl3Var != null && i < 10) {
                long j = qubVar.id;
                ArrayList arrayList2 = rl3Var.d;
                if (!rl3Var.a.contains(Long.valueOf(j)) && !rl3Var.b.contains(Long.valueOf(j)) && !rl3Var.c.contains(Long.valueOf(j)) && !arrayList2.contains(Long.valueOf(j))) {
                    arrayList2.add(Long.valueOf(j));
                }
            }
        } else if (i4 == 4) {
            ((oh3) view).setRecentMeUrl((arc) J(i));
        } else if (i4 == 5) {
            gm3 gm3Var = (gm3) view;
            int i9 = this.e0;
            int F = F();
            this.e0 = F;
            xte xteVar = gm3Var.n;
            TextView textView = gm3Var.h;
            d79 d79Var = gm3Var.f;
            if (gm3Var.r != F) {
                gm3Var.r = F;
                if (F == 0 || F == 1) {
                    M0 = rf6.M0(2131747764, null);
                    textView.setText(rf6.M0(2131747766, null));
                    i2 = R.raw.utyan_newborn;
                } else {
                    i3 = R.raw.filter_no_chats;
                    if (F == 2) {
                        d79Var.setAutoRepeat(false);
                        if (this.x) {
                            textView.setText(rf6.M0(2131750646, null));
                            str3 = rf6.M0(2131750645, null);
                        } else {
                            textView.setText(rf6.M0(2131750648, null));
                            str3 = rf6.M0(2131750647, null);
                        }
                    } else if (F != 4) {
                        d79Var.setAutoRepeat(true);
                        M0 = rf6.M0(2131750731, null);
                        textView.setText(rf6.M0(2131750732, null));
                        i2 = R.raw.filter_new;
                    } else {
                        d79Var.setAutoRepeat(false);
                        textView.setText(rf6.M0(2131750644, null));
                        str3 = rf6.M0(2131750643, null);
                    }
                    d79Var.setVisibility(0);
                    if (gm3Var.r == 1) {
                        if (gm3Var.d) {
                            gm3Var.a = 1.0f;
                            String M02 = rf6.M0(2131747765, null);
                            if (pm.S1() && !pm.R1()) {
                                M02 = M02.replace('\n', ' ');
                            }
                            xteVar.a(M02, true, false);
                            gm3Var.requestLayout();
                        } else {
                            gm3Var.a(true);
                        }
                    }
                    if (gm3Var.s != i3) {
                        d79Var.f(i3, 100, 100, null);
                        d79Var.d();
                        gm3Var.s = i3;
                    }
                    if (pm.S1() && !pm.R1()) {
                        str3 = str3.replace('\n', ' ');
                    }
                    xteVar.a(str3, false, false);
                }
                int i10 = i2;
                str3 = M0;
                i3 = i10;
                d79Var.setVisibility(0);
                if (gm3Var.r == 1) {
                }
                if (gm3Var.s != i3) {
                }
                if (pm.S1()) {
                    str3 = str3.replace('\n', ' ');
                }
                xteVar.a(str3, false, false);
            }
            int i11 = this.h;
            if (i11 != 7) {
                byte b = 8;
                if (i11 != 8 && this.e0 != 4) {
                    gm3Var.setOnUtyanAnimationEndListener(new nl3(this, objArr == true ? 1 : 0));
                    gm3Var.setOnUtyanAnimationUpdateListener(new lx(this, b));
                    if (!gm3Var.d && this.f == 0) {
                        jl3Var.b5(0.0f);
                        jl3Var.e5(true);
                    }
                    if (this.d == null || i9 != 0) {
                        if (this.e) {
                            if (this.f == 0) {
                                gm3Var.a(false);
                            }
                        } else if (gm3Var.d && this.e0 == 0) {
                            ValueAnimator valueAnimator = gm3Var.e;
                            if (valueAnimator != null) {
                                valueAnimator.cancel();
                            }
                            gm3Var.d = false;
                            ValueAnimator duration = ValueAnimator.ofFloat(gm3Var.a, 0.0f).setDuration(250L);
                            gm3Var.e = duration;
                            duration.setInterpolator(dv3.d);
                            gm3Var.e.addUpdateListener(new em3(gm3Var, (byte) 1));
                            gm3Var.e.addListener(new fm3(gm3Var, (byte) 0));
                            gm3Var.e.start();
                        }
                    } else if (!gm3Var.d) {
                        gm3Var.a(true);
                    }
                }
            }
        } else if (i4 == 6) {
            ((whf) view).e((s8d) J(i), null, null, false);
        } else if (i4 == 7) {
            xi5 xi5Var = (xi5) view;
            int i12 = this.h;
            if (i12 != 11 && i12 != 12 && i12 != 13) {
                xi5Var.setText(rf6.M0((this.f == 0 && this.e) ? 2131751727 : 2131742135, null));
            } else if (i == 0) {
                xi5Var.setText(rf6.M0(2131748891, null));
            } else {
                xi5Var.setText(rf6.M0(2131748890, null));
            }
        } else if (i4 != 11) {
            TLRPC.RequestPeerType requestPeerType = this.X;
            if (i4 != 12) {
                switch (i4) {
                    case 14:
                        xi5 xi5Var2 = (xi5) view;
                        xi5Var2.setTextSize(14.0f);
                        if (xi5Var2.getTextView() != null) {
                            bwe.X(xi5Var2.getTextView(), ave.s6, null);
                        } else {
                            xi5Var2.setTextColor(ave.v0(null, ave.s6, false));
                        }
                        bwe.h(ave.Y6, null, xi5Var2);
                        byte b3 = ((el3) J(i)).a;
                        if (b3 == 0) {
                            xi5Var2.setText(rf6.M0(2131747906, null));
                            break;
                        } else if (b3 == 1) {
                            xi5Var2.setText(rf6.M0(2131747905, null));
                            break;
                        } else if (b3 == 2) {
                            xi5Var2.setText(rf6.M0(2131750697, null));
                            break;
                        }
                        break;
                    case 15:
                        ((lg9) view).set(requestPeerType);
                        break;
                    case 16:
                        ((qm3) view).set(requestPeerType);
                        break;
                    case 17:
                        hm3 hm3Var = (hm3) view;
                        thd thdVar = ((sl3) this.Q.get(i)).i;
                        if (thdVar != null) {
                            int size = thdVar.missing_peers.size();
                            hm3Var.b(pm.S2(rf6.G(size, "FolderUpdatesTitle", new Object[0]), ave.C6, 0, null, null), rf6.G(size, "FolderUpdatesSubtitle", new Object[0]));
                            break;
                        }
                        break;
                    default:
                        switch (i4) {
                            case 20:
                                qa5 qa5Var = (qa5) view;
                                if (!jl3Var.R0) {
                                    if (this.h == 3) {
                                        if (i != 0) {
                                            qa5Var.setText(rf6.M0(2131745788, null));
                                            break;
                                        } else {
                                            qa5Var.setText(rf6.M0(2131750504, null));
                                            break;
                                        }
                                    }
                                } else if (i != 0) {
                                    qa5Var.setText(rf6.M0(2131745788, null));
                                    break;
                                } else {
                                    qa5Var.setText(rf6.M0(jl3Var.U0 != 0 ? 2131745791 : 2131745789, null));
                                    break;
                                }
                                break;
                            case 21:
                                hh3 hh3Var2 = (hh3) view;
                                ch3 ch3Var = new ch3();
                                ch3Var.a = rf6.M0(2131744189, null);
                                ch3Var.b = rf6.M0(2131744190, null);
                                hh3Var2.w2 = false;
                                hh3Var2.x2 = false;
                                hh3Var2.setDialog(ch3Var);
                                if (hh3Var2.getMeasuredHeight() > 0 && hh3Var2.getMeasuredHeight() != hh3Var2.A()) {
                                    hh3Var2.requestLayout();
                                    break;
                                }
                                break;
                            case 22:
                                ((xi5) view).setText((String) J(i));
                                break;
                            case 23:
                                Object J2 = J(i);
                                hh3 hh3Var3 = (hh3) view;
                                if (!(J2 instanceof iqb)) {
                                    s8d s8dVar = (s8d) J2;
                                    hh3Var3.T0 = gd2.f0(i5, s8dVar);
                                    hh3Var3.setCustomMessageWithoutRebuild(rf6.M0(2131753111, null));
                                    hh3Var3.b0(s8dVar.id, null, 0, false, false);
                                    break;
                                } else {
                                    iqb iqbVar3 = (iqb) J2;
                                    hh3Var3.T0 = gd2.e0(i5, iqbVar3);
                                    hh3Var3.setCustomMessageWithoutRebuild(rf6.G(iqbVar3.participants_count, "Members", new Object[0]));
                                    hh3Var3.b0(-iqbVar3.id, null, 0, false, false);
                                    break;
                                }
                        }
                }
            } else {
                if (!(view instanceof rre)) {
                    return;
                }
                rre rreVar = (rre) view;
                int i13 = ave.k6;
                rreVar.g(i13, i13);
                if (requestPeerType == null) {
                    rreVar.o(R.drawable.msg_groups_create, rf6.M0(2131751670, null), this.f != 0);
                } else if (requestPeerType instanceof TLRPC.TL_requestPeerTypeBroadcast) {
                    rreVar.o(R.drawable.msg_channel_create, rf6.M0(2131751675, null), true);
                } else {
                    rreVar.o(R.drawable.msg_groups_create, rf6.M0(2131751669, null), true);
                }
                rreVar.H = true;
                rreVar.setOffsetFromImage(75);
            }
        } else {
            hse hseVar = (hse) view;
            hseVar.setText(rf6.M0(2131743680, null));
            if (this.S == null) {
                Drawable drawable = this.c.getResources().getDrawable(R.drawable.arrow_newchat);
                this.S = drawable;
                drawable.setColorFilter(new PorterDuffColorFilter(ave.v0(null, ave.v6, false), PorterDuff.Mode.MULTIPLY));
            }
            aa6 textView2 = hseVar.getTextView();
            if (textView2 != null) {
                bwe.x(textView2, this.S, ave.v6, null, PorterDuff.Mode.MULTIPLY);
            }
            textView2.setCompoundDrawablePadding(pm.M(4.0f));
            textView2.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, jl3Var.U3 ? null : this.S, (Drawable) null);
            textView2.getLayoutParams().width = -2;
        }
        if (i < this.f + 1) {
        }
    }

    @Override // dh3
    public final void u(hh3 hh3Var) {
        this.V.l5(hh3Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20, types: [b72] */
    /* JADX WARN: Type inference failed for: r0v3, types: [zm4] */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.view.View, hh3] */
    /* JADX WARN: Type inference failed for: r2v13, types: [android.view.ViewGroup, xi5] */
    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        wue wueVar;
        View view;
        ?? zm4Var;
        View view2;
        jl3 jl3Var = this.V;
        byte b = 13;
        long j = this.Z;
        byte b2 = 0;
        Context context = this.c;
        switch (i) {
            case 0:
            case 21:
                int i2 = this.h;
                if (i2 == 2 || i2 == 15) {
                    wueVar = null;
                    view = new f09(context, null);
                } else {
                    wueVar = null;
                    ?? hh3Var = new hh3(jl3Var, this.c, false, this.J, null);
                    if (O()) {
                        ol3 ol3Var = new ol3(this, b2);
                        hh3Var.M1 = true;
                        hh3Var.N1 = ol3Var;
                    }
                    hh3Var.setArchivedPullAnimation(this.P);
                    hh3Var.setPreloader(this.T);
                    hh3Var.setDialogCellDelegate(this);
                    hh3Var.setIsTransitionSupport(this.W);
                    if (i == 21) {
                        hh3Var.J = new dia(hh3Var.getContext(), hh3Var, false, R.drawable.forward_to_stories, hh3Var.N4);
                        hh3Var.I = true;
                    }
                    if (j != 0) {
                        hh3Var.R0 = true;
                    }
                    view = hh3Var;
                }
                view2 = view;
                if (this.h == 15) {
                    bwe.h(ave.X5, wueVar, view);
                    view2 = view;
                    break;
                }
                break;
            case 1:
            case 13:
                zm4Var = new zm4(context, null);
                zm4Var.setIsSingleCell(true);
                r2 = i == 13 ? (byte) 18 : (byte) 7;
                zm4Var.setViewType(r2);
                if (r2 == 18) {
                    zm4Var.setIgnoreHeightCheck(true);
                }
                if (i == 13) {
                    zm4Var.setItemsCount((int) ((pm.q.y * 0.5f) / pm.M(64.0f)));
                }
                view2 = zm4Var;
                break;
            case 2:
                ?? xi5Var = new xi5(context);
                xi5Var.setText(rf6.M0(2131745891, null));
                TextView textView = new TextView(context);
                os2.t(textView, 1, 15.0f);
                qp8.y(textView, ave.F6, null, null, 2131745890);
                byte b3 = 3;
                textView.setGravity((rf6.a0 ? 3 : 5) | 16);
                xi5Var.addView(textView, g2i.d(-1, -1.0f, (rf6.a0 ? 3 : 5) | 48, 17.0f, 15.0f, 17.0f, 0.0f));
                textView.setOnClickListener(new dg3(this, b3));
                view2 = xi5Var;
                break;
            case 3:
                ViewGroup c6Var = new c6(context, b);
                bwe.h(ave.U6, null, c6Var);
                View view3 = new View(context);
                bwe.Z(view3, context, R.drawable.greydivider, ave.V6);
                c6Var.addView(view3, g2i.c(-1.0f, -1));
                view2 = c6Var;
                break;
            case 4:
                oh3 oh3Var = new oh3(context);
                ImageReceiver imageReceiver = new ImageReceiver(oh3Var);
                oh3Var.f = imageReceiver;
                oh3Var.h = new nd0((wue) null);
                oh3Var.w = pm.M(40.0f);
                oh3Var.I = pm.M(10.0f);
                oh3Var.K = zhf.w0;
                ave.Q(context);
                imageReceiver.o0(pm.M(26.0f));
                view2 = oh3Var;
                break;
            case 5:
                view2 = new gm3(context);
                break;
            case 6:
                view2 = new whf(context, 8, 0, false);
                break;
            case 7:
                View xi5Var2 = new xi5(context);
                view2 = xi5Var2;
                if (!jl3Var.R0) {
                    xi5Var2.setPadding(0, 0, 0, pm.M(12.0f));
                    view2 = xi5Var2;
                    break;
                }
                break;
            case 8:
                View igaVar = new iga(context, (dd8) null);
                Drawable Y0 = ave.Y0(context, R.drawable.greydivider, ave.V6);
                in2 in2Var = new in2(new ColorDrawable(ave.v0(null, ave.U6, false)), Y0);
                in2Var.x = true;
                igaVar.setBackgroundDrawable(in2Var);
                E(igaVar, Y0);
                view2 = igaVar;
                break;
            case 9:
            case 12:
            default:
                View rreVar = new rre(context);
                view2 = rreVar;
                if (this.h == 15) {
                    bwe.h(ave.X5, null, rreVar);
                    view2 = rreVar;
                    break;
                }
                break;
            case 10:
                view2 = new tl3(this, context);
                break;
            case 11:
                View ql3Var = new ql3(this, context);
                Drawable Y02 = ave.Y0(context, R.drawable.greydivider, ave.V6);
                in2 in2Var2 = new in2(new ColorDrawable(ave.v0(null, ave.U6, false)), Y02);
                in2Var2.x = true;
                ql3Var.setBackgroundDrawable(in2Var2);
                E(ql3Var, Y02);
                view2 = ql3Var;
                break;
            case 14:
                xi5 xi5Var3 = new xi5(this.c, ave.Z6, 16, 0, false, null);
                xi5Var3.setHeight(32);
                xi5Var3.setClickable(false);
                view2 = xi5Var3;
                break;
            case 15:
                lg9 lg9Var = new lg9(context);
                lg9Var.b = new ArrayList();
                lg9Var.setOrientation(1);
                bwe.h(ave.U6, null, lg9Var);
                view2 = lg9Var;
                break;
            case 16:
                view2 = new pl3(this, context);
                break;
            case 17:
                view2 = new hm3(context);
                break;
            case 18:
                zm4Var = new b72(context, r2);
                view2 = zm4Var;
                break;
            case 19:
                ViewGroup tl3Var = new tl3(this, context);
                tl3Var.addView(new mt(this.c, this.J, null, new nl3(this, (byte) 1), null), g2i.d(-1, -1.0f, 17, 0.0f, -40.0f, 0.0f, 0.0f));
                view2 = tl3Var;
                break;
            case 20:
                view2 = new qa5(context, null);
                break;
            case 22:
                view2 = new xi5(context);
                break;
            case 23:
                hh3 hh3Var2 = new hh3(jl3Var, this.c, false, this.J, null);
                if (j != 0) {
                    hh3Var2.R0 = true;
                    hh3Var2.S0 = true;
                }
                view2 = hh3Var2;
                break;
        }
        view2.setLayoutParams(new dc9(-1, (i == 5 || i == 19) ? -1 : -2));
        return new bb9(view2);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        if (view instanceof hh3) {
            hh3 hh3Var = (hh3) view;
            hh3Var.Y(this.L, false);
            hh3Var.a0(this.y.contains(Long.valueOf(hh3Var.getDialogId())), false);
        }
    }

    public void K() {
    }

    public void L() {
    }

    public void M(s8d s8dVar) {
    }

    public void o(hh3 hh3Var) {
    }

    public void v(hh3 hh3Var) {
    }
}
