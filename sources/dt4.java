// default package

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class dt4 {
    public final xs4 A;
    public final xk7 B;
    public v9 C;
    public v9 D;
    public v9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public gt4 O;
    public final gw3 P;
    public boolean b;
    public ArrayList e;
    public tw7 g;
    public final ArrayList n;
    public final up4 o;
    public final CopyOnWriteArrayList p;
    public final us4 q;
    public final us4 r;
    public final us4 s;
    public final us4 t;
    public final ws4 u;
    public int v;
    public cs4 w;
    public aue x;
    public as4 y;
    public as4 z;
    public final ArrayList a = new ArrayList();
    public final hea c = new hea((byte) 6);
    public ArrayList d = new ArrayList();
    public final ts4 f = new ts4(this);
    public ie0 h = null;
    public boolean i = false;
    public final vs4 j = new vs4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [us4] */
    /* JADX WARN: Type inference failed for: r0v17, types: [us4] */
    /* JADX WARN: Type inference failed for: r0v18, types: [us4] */
    /* JADX WARN: Type inference failed for: r0v19, types: [us4] */
    public dt4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new up4(this);
        this.p = new CopyOnWriteArrayList();
        final byte b = 0;
        this.q = new mv2(this) { // from class: us4
            public final /* synthetic */ dt4 b;

            {
                this.b = this;
            }

            @Override // mv2
            public final void accept(Object obj) {
                byte b2 = b;
                dt4 dt4Var = this.b;
                switch (b2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (dt4Var.M()) {
                            dt4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dt4Var.M() && num.intValue() == 80) {
                            dt4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        dn7 dn7Var = (dn7) obj;
                        if (dt4Var.M()) {
                            boolean z = dn7Var.a;
                            dt4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        vi8 vi8Var = (vi8) obj;
                        if (dt4Var.M()) {
                            boolean z2 = vi8Var.a;
                            dt4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.r = new mv2(this) { // from class: us4
            public final /* synthetic */ dt4 b;

            {
                this.b = this;
            }

            @Override // mv2
            public final void accept(Object obj) {
                byte b22 = b2;
                dt4 dt4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (dt4Var.M()) {
                            dt4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dt4Var.M() && num.intValue() == 80) {
                            dt4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        dn7 dn7Var = (dn7) obj;
                        if (dt4Var.M()) {
                            boolean z = dn7Var.a;
                            dt4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        vi8 vi8Var = (vi8) obj;
                        if (dt4Var.M()) {
                            boolean z2 = vi8Var.a;
                            dt4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.s = new mv2(this) { // from class: us4
            public final /* synthetic */ dt4 b;

            {
                this.b = this;
            }

            @Override // mv2
            public final void accept(Object obj) {
                byte b22 = b3;
                dt4 dt4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (dt4Var.M()) {
                            dt4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dt4Var.M() && num.intValue() == 80) {
                            dt4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        dn7 dn7Var = (dn7) obj;
                        if (dt4Var.M()) {
                            boolean z = dn7Var.a;
                            dt4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        vi8 vi8Var = (vi8) obj;
                        if (dt4Var.M()) {
                            boolean z2 = vi8Var.a;
                            dt4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.t = new mv2(this) { // from class: us4
            public final /* synthetic */ dt4 b;

            {
                this.b = this;
            }

            @Override // mv2
            public final void accept(Object obj) {
                byte b22 = b4;
                dt4 dt4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (dt4Var.M()) {
                            dt4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (dt4Var.M() && num.intValue() == 80) {
                            dt4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        dn7 dn7Var = (dn7) obj;
                        if (dt4Var.M()) {
                            boolean z = dn7Var.a;
                            dt4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        vi8 vi8Var = (vi8) obj;
                        if (dt4Var.M()) {
                            boolean z2 = vi8Var.a;
                            dt4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        this.u = new ws4(this);
        this.v = -1;
        this.A = new xs4(this);
        this.B = new xk7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new gw3(this, (byte) 10);
    }

    public static HashSet F(ie0 ie0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < ie0Var.a.size(); i++) {
            as4 as4Var = ((tt4) ie0Var.a.get(i)).b;
            if (as4Var != null && ie0Var.g) {
                hashSet.add(as4Var);
            }
        }
        return hashSet;
    }

    public static boolean K(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean L(as4 as4Var) {
        ArrayList q = as4Var.M.c.q();
        int size = q.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            as4 as4Var2 = (as4) obj;
            if (as4Var2 != null) {
                z = L(as4Var2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(as4 as4Var) {
        if (as4Var == null) {
            return true;
        }
        if (as4Var.U) {
            return as4Var.K == null || N(as4Var.N);
        }
        return false;
    }

    public static boolean O(as4 as4Var) {
        if (as4Var == null) {
            return true;
        }
        dt4 dt4Var = as4Var.K;
        return as4Var == dt4Var.z && O(dt4Var.y);
    }

    public static void e0(as4 as4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + as4Var);
        }
        if (as4Var.R) {
            as4Var.R = false;
            as4Var.a0 = !as4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        ie0 ie0Var;
        z(z);
        if (!this.i && (ie0Var = this.h) != null) {
            ie0Var.r = false;
            ie0Var.d();
            if (K(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.h + " as part of execPendingActions for actions " + this.a);
            }
            this.h.e(false, false);
            this.a.add(0, this.h);
            ArrayList arrayList = this.h.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                as4 as4Var = ((tt4) obj).b;
                if (as4Var != null) {
                    as4Var.y = false;
                }
            }
            this.h = null;
        }
        boolean z3 = false;
        while (true) {
            ArrayList arrayList2 = this.L;
            ArrayList arrayList3 = this.M;
            synchronized (this.a) {
                if (this.a.isEmpty()) {
                    z2 = false;
                } else {
                    try {
                        int size2 = this.a.size();
                        z2 = false;
                        for (int i2 = 0; i2 < size2; i2++) {
                            z2 |= ((at4) this.a.get(i2)).a(arrayList2, arrayList3);
                        }
                    } finally {
                    }
                }
            }
            if (!z2) {
                h0();
                v();
                ((HashMap) this.c.b).values().removeAll(Collections.singleton(null));
                return z3;
            }
            z3 = true;
            this.b = true;
            try {
                W(this.L, this.M);
            } finally {
                d();
            }
        }
    }

    public final void B(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        String str;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        hea heaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((ie0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(heaVar.r());
        as4 as4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            ie0 ie0Var = (ie0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (booleanValue) {
                z = z4;
                i3 = i6;
                z2 = z5;
                int i7 = 1;
                ArrayList arrayList6 = ie0Var.a;
                int size = arrayList6.size() - 1;
                while (size >= 0) {
                    tt4 tt4Var = (tt4) arrayList6.get(size);
                    int i8 = tt4Var.a;
                    if (i8 != i7) {
                        if (i8 != 3) {
                            switch (i8) {
                                case 8:
                                    as4Var = null;
                                    break;
                                case 9:
                                    as4Var = tt4Var.b;
                                    break;
                                case 10:
                                    tt4Var.i = tt4Var.h;
                                    break;
                            }
                            size--;
                            i7 = 1;
                        }
                        arrayList5.add(tt4Var.b);
                        size--;
                        i7 = 1;
                    }
                    arrayList5.remove(tt4Var.b);
                    size--;
                    i7 = 1;
                }
            } else {
                ArrayList arrayList7 = ie0Var.a;
                int i9 = 0;
                while (i9 < arrayList7.size()) {
                    tt4 tt4Var2 = (tt4) arrayList7.get(i9);
                    boolean z6 = z4;
                    int i10 = tt4Var2.a;
                    int i11 = i6;
                    int i12 = 1;
                    if (i10 != 1) {
                        z3 = z5;
                        if (i10 != 2) {
                            if (i10 == 3 || i10 == 6) {
                                arrayList5.remove(tt4Var2.b);
                                as4 as4Var2 = tt4Var2.b;
                                if (as4Var2 == as4Var) {
                                    arrayList7.add(i9, new tt4(9, as4Var2));
                                    i9++;
                                    as4Var = null;
                                }
                            } else if (i10 == 7) {
                                i12 = 1;
                            } else if (i10 == 8) {
                                arrayList7.add(i9, new tt4(9, as4Var, 0));
                                tt4Var2.c = true;
                                i9++;
                                as4Var = tt4Var2.b;
                            }
                            i12 = 1;
                        } else {
                            as4 as4Var3 = tt4Var2.b;
                            int i13 = as4Var3.P;
                            int size2 = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size2 >= 0) {
                                int i14 = size2;
                                as4 as4Var4 = (as4) arrayList5.get(size2);
                                if (as4Var4.P != i13) {
                                    i4 = i13;
                                } else if (as4Var4 == as4Var3) {
                                    i4 = i13;
                                    z7 = true;
                                } else {
                                    if (as4Var4 == as4Var) {
                                        i4 = i13;
                                        arrayList7.add(i9, new tt4(9, as4Var4, 0));
                                        i9++;
                                        i5 = 0;
                                        as4Var = null;
                                    } else {
                                        i4 = i13;
                                        i5 = 0;
                                    }
                                    tt4 tt4Var3 = new tt4(3, as4Var4, i5);
                                    tt4Var3.d = tt4Var2.d;
                                    tt4Var3.f = tt4Var2.f;
                                    tt4Var3.e = tt4Var2.e;
                                    tt4Var3.g = tt4Var2.g;
                                    arrayList7.add(i9, tt4Var3);
                                    arrayList5.remove(as4Var4);
                                    i9++;
                                    as4Var = as4Var;
                                }
                                size2 = i14 - 1;
                                i13 = i4;
                            }
                            i12 = 1;
                            if (z7) {
                                arrayList7.remove(i9);
                                i9--;
                            } else {
                                tt4Var2.a = 1;
                                tt4Var2.c = true;
                                arrayList5.add(as4Var3);
                            }
                        }
                        i9 += i12;
                        z4 = z6;
                        i6 = i11;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(tt4Var2.b);
                    i9 += i12;
                    z4 = z6;
                    i6 = i11;
                    z5 = z3;
                }
                z = z4;
                i3 = i6;
                z2 = z5;
            }
            z5 = z2 || ie0Var.g;
            i6 = i3 + 1;
            z4 = z;
        }
        boolean z8 = z4;
        boolean z9 = z5;
        this.N.clear();
        if (!z8 && this.v >= 1) {
            for (int i15 = i; i15 < i2; i15++) {
                ArrayList arrayList8 = ((ie0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    as4 as4Var5 = ((tt4) obj).b;
                    if (as4Var5 != null && as4Var5.K != null) {
                        heaVar.w(g(as4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            ie0 ie0Var2 = (ie0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                ie0Var2.c(-1);
                dt4 dt4Var = ie0Var2.q;
                ArrayList arrayList9 = ie0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    tt4 tt4Var4 = (tt4) arrayList9.get(size4);
                    as4 as4Var6 = tt4Var4.b;
                    if (as4Var6 != null) {
                        if (as4Var6.Z != null) {
                            as4Var6.j().a = z10;
                        }
                        int i18 = ie0Var2.f;
                        char c = 8194;
                        char c2 = 4097;
                        if (i18 != 4097) {
                            if (i18 != 8194) {
                                c = 4100;
                                if (i18 != 8197) {
                                    c2 = 4099;
                                    if (i18 != 4099) {
                                        c = i18 != 4100 ? (char) 0 : (char) 8197;
                                    }
                                }
                            }
                            c = c2;
                        }
                        if (as4Var6.Z != null || c != 0) {
                            as4Var6.j();
                            as4Var6.Z.getClass();
                        }
                        as4Var6.j();
                        as4Var6.Z.getClass();
                    }
                    switch (tt4Var4.a) {
                        case 1:
                            as4Var6.M(tt4Var4.d, tt4Var4.e, tt4Var4.f, tt4Var4.g);
                            z10 = true;
                            dt4Var.a0(as4Var6, true);
                            dt4Var.V(as4Var6);
                        case 2:
                        default:
                            el4.e(tt4Var4.a, str2);
                            return;
                        case 3:
                            as4Var6.M(tt4Var4.d, tt4Var4.e, tt4Var4.f, tt4Var4.g);
                            dt4Var.a(as4Var6);
                            z10 = true;
                        case 4:
                            as4Var6.M(tt4Var4.d, tt4Var4.e, tt4Var4.f, tt4Var4.g);
                            dt4Var.getClass();
                            e0(as4Var6);
                            z10 = true;
                        case 5:
                            as4Var6.M(tt4Var4.d, tt4Var4.e, tt4Var4.f, tt4Var4.g);
                            dt4Var.a0(as4Var6, true);
                            dt4Var.J(as4Var6);
                            z10 = true;
                        case 6:
                            as4Var6.M(tt4Var4.d, tt4Var4.e, tt4Var4.f, tt4Var4.g);
                            dt4Var.c(as4Var6);
                            z10 = true;
                        case 7:
                            as4Var6.M(tt4Var4.d, tt4Var4.e, tt4Var4.f, tt4Var4.g);
                            dt4Var.a0(as4Var6, true);
                            dt4Var.h(as4Var6);
                            z10 = true;
                        case 8:
                            dt4Var.c0(null);
                            z10 = true;
                        case 9:
                            dt4Var.c0(as4Var6);
                            z10 = true;
                        case 10:
                            tt4Var4.i = as4Var6.d0;
                            dt4Var.b0(as4Var6, tt4Var4.h);
                            z10 = true;
                    }
                }
            } else {
                ie0Var2.c(1);
                dt4 dt4Var2 = ie0Var2.q;
                ArrayList arrayList10 = ie0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    tt4 tt4Var5 = (tt4) arrayList10.get(i19);
                    as4 as4Var7 = tt4Var5.b;
                    if (as4Var7 != null) {
                        if (as4Var7.Z != null) {
                            as4Var7.j().a = false;
                        }
                        int i20 = ie0Var2.f;
                        if (as4Var7.Z != null || i20 != 0) {
                            as4Var7.j();
                            as4Var7.Z.getClass();
                        }
                        as4Var7.j();
                        as4Var7.Z.getClass();
                    }
                    switch (tt4Var5.a) {
                        case 1:
                            str = str2;
                            as4Var7.M(tt4Var5.d, tt4Var5.e, tt4Var5.f, tt4Var5.g);
                            dt4Var2.a0(as4Var7, false);
                            dt4Var2.a(as4Var7);
                            i19++;
                            str2 = str;
                        case 2:
                        default:
                            el4.e(tt4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            as4Var7.M(tt4Var5.d, tt4Var5.e, tt4Var5.f, tt4Var5.g);
                            dt4Var2.V(as4Var7);
                            i19++;
                            str2 = str;
                        case 4:
                            str = str2;
                            as4Var7.M(tt4Var5.d, tt4Var5.e, tt4Var5.f, tt4Var5.g);
                            dt4Var2.J(as4Var7);
                            i19++;
                            str2 = str;
                        case 5:
                            str = str2;
                            as4Var7.M(tt4Var5.d, tt4Var5.e, tt4Var5.f, tt4Var5.g);
                            dt4Var2.a0(as4Var7, false);
                            e0(as4Var7);
                            i19++;
                            str2 = str;
                        case 6:
                            str = str2;
                            as4Var7.M(tt4Var5.d, tt4Var5.e, tt4Var5.f, tt4Var5.g);
                            dt4Var2.h(as4Var7);
                            i19++;
                            str2 = str;
                        case 7:
                            str = str2;
                            as4Var7.M(tt4Var5.d, tt4Var5.e, tt4Var5.f, tt4Var5.g);
                            dt4Var2.a0(as4Var7, false);
                            dt4Var2.c(as4Var7);
                            i19++;
                            str2 = str;
                        case 8:
                            dt4Var2.c0(as4Var7);
                            str = str2;
                            i19++;
                            str2 = str;
                        case 9:
                            dt4Var2.c0(null);
                            str = str2;
                            i19++;
                            str2 = str;
                        case 10:
                            tt4Var5.h = as4Var7.d0;
                            dt4Var2.b0(as4Var7, tt4Var5.i);
                            str = str2;
                            i19++;
                            str2 = str;
                    }
                }
            }
            i17++;
            str2 = str2;
        }
        boolean booleanValue2 = ((Boolean) arrayList2.get(i2 - 1)).booleanValue();
        if (z9 && !arrayList3.isEmpty()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size6 = arrayList.size();
            int i21 = 0;
            while (i21 < size6) {
                Object obj2 = arrayList.get(i21);
                i21++;
                linkedHashSet.addAll(F((ie0) obj2));
            }
            if (this.h == null) {
                int size7 = arrayList3.size();
                int i22 = 0;
                while (i22 < size7) {
                    Object obj3 = arrayList3.get(i22);
                    i22++;
                    if (obj3 != null) {
                        rkc.c();
                        return;
                    }
                    Iterator it = linkedHashSet.iterator();
                    if (it.hasNext()) {
                        throw null;
                    }
                }
                int size8 = arrayList3.size();
                int i23 = 0;
                while (i23 < size8) {
                    Object obj4 = arrayList3.get(i23);
                    i23++;
                    if (obj4 != null) {
                        rkc.c();
                        return;
                    }
                    Iterator it2 = linkedHashSet.iterator();
                    if (it2.hasNext()) {
                        throw null;
                    }
                }
            }
        }
        for (int i24 = i; i24 < i2; i24++) {
            ie0 ie0Var3 = (ie0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = ie0Var3.a.size() - 1; size9 >= 0; size9--) {
                    as4 as4Var8 = ((tt4) ie0Var3.a.get(size9)).b;
                    if (as4Var8 != null) {
                        g(as4Var8).j();
                    }
                }
            } else {
                ArrayList arrayList11 = ie0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    as4 as4Var9 = ((tt4) obj5).b;
                    if (as4Var9 != null) {
                        g(as4Var9).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            te3 te3Var = (te3) it3.next();
            te3Var.e = booleanValue2;
            synchronized (te3Var.b) {
                te3Var.e();
                ArrayList arrayList12 = te3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    throw null;
                }
            }
            te3Var.b();
        }
        while (i26 < i2) {
            ie0 ie0Var4 = (ie0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && ie0Var4.s >= 0) {
                ie0Var4.s = -1;
            }
            if (ie0Var4.p != null) {
                for (int i27 = 0; i27 < ie0Var4.p.size(); i27++) {
                    ((Runnable) ie0Var4.p.get(i27)).run();
                }
                ie0Var4.p = null;
            }
            i26++;
        }
        if (!z9 || arrayList3.size() <= 0) {
            return;
        }
        arrayList3.get(0).getClass();
        rkc.c();
    }

    public final as4 C(int i) {
        hea heaVar = this.c;
        ArrayList arrayList = (ArrayList) heaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            as4 as4Var = (as4) arrayList.get(size);
            if (as4Var != null && as4Var.O == i) {
                return as4Var;
            }
        }
        for (qt4 qt4Var : ((HashMap) heaVar.b).values()) {
            if (qt4Var != null) {
                as4 as4Var2 = qt4Var.c;
                if (as4Var2.O == i) {
                    return as4Var2;
                }
            }
        }
        return null;
    }

    public final as4 D(String str) {
        hea heaVar = this.c;
        ArrayList arrayList = (ArrayList) heaVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            as4 as4Var = (as4) arrayList.get(size);
            if (as4Var != null && str.equals(as4Var.Q)) {
                return as4Var;
            }
        }
        for (qt4 qt4Var : ((HashMap) heaVar.b).values()) {
            if (qt4Var != null) {
                as4 as4Var2 = qt4Var.c;
                if (str.equals(as4Var2.Q)) {
                    return as4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((te3) it.next()).getClass();
        }
    }

    public final ViewGroup G(as4 as4Var) {
        ViewGroup viewGroup = as4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (as4Var.P <= 0 || !this.x.c()) {
            return null;
        }
        View b = this.x.b(as4Var.P);
        if (b instanceof ViewGroup) {
            return (ViewGroup) b;
        }
        return null;
    }

    public final xs4 H() {
        as4 as4Var = this.y;
        return as4Var != null ? as4Var.K.H() : this.A;
    }

    public final xk7 I() {
        as4 as4Var = this.y;
        return as4Var != null ? as4Var.K.I() : this.B;
    }

    public final void J(as4 as4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + as4Var);
        }
        if (as4Var.R) {
            return;
        }
        as4Var.R = true;
        as4Var.a0 = !as4Var.a0;
        d0(as4Var);
    }

    public final boolean M() {
        as4 as4Var = this.y;
        if (as4Var == null) {
            return true;
        }
        return as4Var.t() && this.y.p().M();
    }

    public final boolean P() {
        return this.H || this.I;
    }

    public final void Q(int i, boolean z) {
        cs4 cs4Var;
        if (this.w == null && i != -1) {
            knb.g("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            hea heaVar = this.c;
            HashMap hashMap = (HashMap) heaVar.b;
            ArrayList arrayList = (ArrayList) heaVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                qt4 qt4Var = (qt4) hashMap.get(((as4) obj).e);
                if (qt4Var != null) {
                    qt4Var.j();
                }
            }
            for (qt4 qt4Var2 : hashMap.values()) {
                if (qt4Var2 != null) {
                    qt4Var2.j();
                    as4 as4Var = qt4Var2.c;
                    if (as4Var.x && !as4Var.v()) {
                        heaVar.x(qt4Var2);
                    }
                }
            }
            f0();
            if (this.G && (cs4Var = this.w) != null && this.v == 7) {
                cs4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (as4 as4Var : this.c.r()) {
                if (as4Var != null) {
                    as4Var.M.R();
                }
            }
        }
    }

    public final boolean S() {
        return T(-1, 0);
    }

    public final boolean T(int i, int i2) {
        A(false);
        z(true);
        as4 as4Var = this.z;
        if (as4Var != null && i < 0 && as4Var.l().S()) {
            return true;
        }
        boolean U = U(this.L, this.M, i, i2);
        if (U) {
            this.b = true;
            try {
                W(this.L, this.M);
            } finally {
                d();
            }
        }
        h0();
        v();
        ((HashMap) this.c.b).values().removeAll(Collections.singleton(null));
        return U;
    }

    public final boolean U(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int i3 = -1;
        if (!this.d.isEmpty()) {
            if (i >= 0) {
                int size = this.d.size() - 1;
                while (true) {
                    if (size < 0) {
                        i3 = size;
                        break;
                    }
                    ie0 ie0Var = (ie0) this.d.get(size);
                    if (i < 0 || i != ie0Var.s) {
                        size--;
                    } else if (z) {
                        i3 = size;
                        while (i3 > 0) {
                            ie0 ie0Var2 = (ie0) this.d.get(i3 - 1);
                            if (i < 0 || i != ie0Var2.s) {
                                break;
                            }
                            i3--;
                        }
                    } else if (size != this.d.size() - 1) {
                        i3 = size + 1;
                    }
                }
            } else {
                i3 = z ? 0 : this.d.size() - 1;
            }
        }
        if (i3 < 0) {
            return false;
        }
        for (int size2 = this.d.size() - 1; size2 >= i3; size2--) {
            arrayList.add((ie0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(as4 as4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + as4Var + " nesting=" + as4Var.J);
        }
        boolean v = as4Var.v();
        if (as4Var.S && v) {
            return;
        }
        hea heaVar = this.c;
        synchronized (((ArrayList) heaVar.a)) {
            ((ArrayList) heaVar.a).remove(as4Var);
        }
        as4Var.w = false;
        if (L(as4Var)) {
            this.G = true;
        }
        as4Var.x = true;
        d0(as4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            knb.g("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((ie0) arrayList.get(i)).o) {
                if (i2 != i) {
                    B(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((ie0) arrayList.get(i2)).o) {
                        i2++;
                    }
                }
                B(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            B(arrayList, arrayList2, i2, size);
        }
    }

    public final void X(Bundle bundle) {
        up4 up4Var;
        int i;
        int i2;
        Bundle bundle2;
        qt4 qt4Var;
        Bundle bundle3;
        Bundle bundle4;
        for (String str : bundle.keySet()) {
            if (str.startsWith("result_") && (bundle4 = bundle.getBundle(str)) != null) {
                bundle4.setClassLoader(this.w.b.getClassLoader());
                this.m.put(str.substring(7), bundle4);
            }
        }
        HashMap hashMap = new HashMap();
        for (String str2 : bundle.keySet()) {
            if (str2.startsWith("fragment_") && (bundle3 = bundle.getBundle(str2)) != null) {
                bundle3.setClassLoader(this.w.b.getClassLoader());
                hashMap.put(str2.substring(9), bundle3);
            }
        }
        hea heaVar = this.c;
        HashMap hashMap2 = (HashMap) heaVar.c;
        HashMap hashMap3 = (HashMap) heaVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        ft4 ft4Var = (ft4) bundle.getParcelable("state");
        if (ft4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = ft4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            up4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle H = heaVar.H((String) obj, null);
            if (H != null) {
                as4 as4Var = (as4) this.O.b.get(((pt4) H.getParcelable("state")).b);
                if (as4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + as4Var);
                    } else {
                        i2 = 2;
                    }
                    qt4Var = new qt4(up4Var, heaVar, as4Var, H);
                    bundle2 = H;
                } else {
                    i2 = 2;
                    bundle2 = H;
                    qt4Var = new qt4(this.o, this.c, this.w.b.getClassLoader(), H(), H);
                }
                as4 as4Var2 = qt4Var.c;
                as4Var2.b = bundle2;
                as4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + as4Var2.e + "): " + as4Var2);
                }
                qt4Var.l(this.w.b.getClassLoader());
                heaVar.w(qt4Var);
                qt4Var.e = this.v;
            }
        }
        gt4 gt4Var = this.O;
        gt4Var.getClass();
        ArrayList arrayList2 = new ArrayList(gt4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            as4 as4Var3 = (as4) obj2;
            if (hashMap3.get(as4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + as4Var3 + " that was not found in the set of active Fragments " + ft4Var.a);
                }
                this.O.f(as4Var3);
                as4Var3.K = this;
                qt4 qt4Var2 = new qt4(up4Var, heaVar, as4Var3);
                qt4Var2.e = 1;
                qt4Var2.j();
                as4Var3.x = true;
                qt4Var2.j();
            }
        }
        ArrayList arrayList3 = ft4Var.b;
        ((ArrayList) heaVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                as4 m = heaVar.m(str3);
                if (m == null) {
                    knb.g(en4.x("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (K(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + m);
                }
                heaVar.c(m);
            }
        }
        if (ft4Var.c != null) {
            this.d = new ArrayList(ft4Var.c.length);
            int i6 = 0;
            while (true) {
                je0[] je0VarArr = ft4Var.c;
                if (i6 >= je0VarArr.length) {
                    break;
                }
                je0 je0Var = je0VarArr[i6];
                ArrayList arrayList4 = je0Var.b;
                ie0 ie0Var = new ie0(this);
                int[] iArr = je0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    tt4 tt4Var = new tt4();
                    int i9 = i7 + 1;
                    tt4Var.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + ie0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    tt4Var.h = x66.values()[je0Var.c[i8]];
                    tt4Var.i = x66.values()[je0Var.d[i8]];
                    int i10 = i7 + 2;
                    tt4Var.c = iArr[i9] != 0;
                    int i11 = iArr[i10];
                    tt4Var.d = i11;
                    int i12 = iArr[i7 + 3];
                    tt4Var.e = i12;
                    int i13 = i7 + 5;
                    int i14 = iArr[i7 + 4];
                    tt4Var.f = i14;
                    i7 += 6;
                    int[] iArr2 = iArr;
                    int i15 = iArr2[i13];
                    tt4Var.g = i15;
                    ie0Var.b = i11;
                    ie0Var.c = i12;
                    ie0Var.d = i14;
                    ie0Var.e = i15;
                    ie0Var.b(tt4Var);
                    i8++;
                    iArr = iArr2;
                }
                ie0Var.f = je0Var.e;
                ie0Var.h = je0Var.f;
                ie0Var.g = true;
                ie0Var.i = je0Var.n;
                ie0Var.j = je0Var.r;
                ie0Var.k = je0Var.s;
                ie0Var.l = je0Var.w;
                ie0Var.m = je0Var.x;
                ie0Var.n = je0Var.y;
                ie0Var.o = je0Var.E;
                ie0Var.s = je0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((tt4) ie0Var.a.get(i16)).b = heaVar.m(str4);
                    }
                }
                ie0Var.c(1);
                if (K(2)) {
                    StringBuilder l = ep9.l(i6, "restoreAllState: back stack #", " (index ");
                    l.append(ie0Var.s);
                    l.append("): ");
                    l.append(ie0Var);
                    Log.v("FragmentManager", l.toString());
                    PrintWriter printWriter = new PrintWriter(new ii6());
                    ie0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(ie0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(ft4Var.d);
        String str5 = ft4Var.e;
        if (str5 != null) {
            as4 m2 = heaVar.m(str5);
            this.z = m2;
            r(m2);
        }
        ArrayList arrayList5 = ft4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (ke0) ft4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(ft4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        je0[] je0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        hea heaVar = this.c;
        heaVar.getClass();
        HashMap hashMap = (HashMap) heaVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            qt4 qt4Var = (qt4) it.next();
            if (qt4Var != null) {
                as4 as4Var = qt4Var.c;
                String str = as4Var.e;
                Bundle bundle3 = new Bundle();
                as4 as4Var2 = qt4Var.c;
                if (as4Var2.a == -1 && (bundle = as4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new pt4(as4Var2));
                if (as4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    as4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    qt4Var.a.Q(as4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    as4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = as4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = as4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = as4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = as4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                heaVar.H(str, bundle3);
                arrayList2.add(as4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + as4Var + ": " + as4Var.b);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.c.c;
        if (!hashMap2.isEmpty()) {
            hea heaVar2 = this.c;
            synchronized (((ArrayList) heaVar2.a)) {
                if (((ArrayList) heaVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) heaVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) heaVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        as4 as4Var3 = (as4) obj;
                        arrayList.add(as4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + as4Var3.e + "): " + as4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                je0VarArr = new je0[size2];
                for (i = 0; i < size2; i++) {
                    je0VarArr[i] = new je0((ie0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder l = ep9.l(i, "saveAllState: adding back stack #", ": ");
                        l.append(this.d.get(i));
                        Log.v("FragmentManager", l.toString());
                    }
                }
            } else {
                je0VarArr = null;
            }
            ft4 ft4Var = new ft4();
            ft4Var.e = null;
            ArrayList arrayList4 = new ArrayList();
            ft4Var.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            ft4Var.h = arrayList5;
            ft4Var.a = arrayList2;
            ft4Var.b = arrayList;
            ft4Var.c = je0VarArr;
            ft4Var.d = this.k.get();
            as4 as4Var4 = this.z;
            if (as4Var4 != null) {
                ft4Var.e = as4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            ft4Var.n = new ArrayList(this.F);
            bundle2.putParcelable("state", ft4Var);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(a10.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(a10.i("fragment_", str3), (Bundle) hashMap2.get(str3));
            }
        } else if (K(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle2;
        }
        return bundle2;
    }

    public final void Z() {
        synchronized (this.a) {
            if (this.a.size() == 1) {
                this.w.c.removeCallbacks(this.P);
                this.w.c.post(this.P);
                h0();
            }
        }
    }

    public final qt4 a(as4 as4Var) {
        String str = as4Var.c0;
        if (str != null) {
            st4.c(as4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + as4Var);
        }
        qt4 g = g(as4Var);
        as4Var.K = this;
        hea heaVar = this.c;
        heaVar.w(g);
        if (!as4Var.S) {
            heaVar.c(as4Var);
            as4Var.x = false;
            as4Var.a0 = false;
            if (L(as4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(as4 as4Var, boolean z) {
        ViewGroup G = G(as4Var);
        if (G == null || !(G instanceof es4)) {
            return;
        }
        ((es4) G).setDrawDisappearingViewsLast(!z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(cs4 cs4Var, aue aueVar, as4 as4Var) {
        gt4 gt4Var;
        if (this.w != null) {
            knb.g("Already attached");
            return;
        }
        this.w = cs4Var;
        this.x = aueVar;
        this.y = as4Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (as4Var != 0) {
            copyOnWriteArrayList.add(new ys4(as4Var));
        } else if (cs4Var != null) {
            copyOnWriteArrayList.add(cs4Var);
        }
        if (this.y != null) {
            h0();
        }
        if (cs4Var != null) {
            tw7 p = cs4Var.e.p();
            this.g = p;
            cs4 cs4Var2 = as4Var != 0 ? as4Var : cs4Var;
            p.getClass();
            vs4 vs4Var = this.j;
            vs4Var.getClass();
            i76 m = cs4Var2.m();
            if (m.b != x66.a) {
                vs4Var.b.add(new rw7(p, m, vs4Var));
                p.c();
                vs4Var.c = new g23(0, p, tw7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
            }
        }
        if (as4Var != 0) {
            gt4 gt4Var2 = as4Var.K.O;
            HashMap hashMap = gt4Var2.c;
            gt4Var = (gt4) hashMap.get(as4Var.e);
            if (gt4Var == null) {
                gt4Var = new gt4(gt4Var2.e);
                hashMap.put(as4Var.e, gt4Var);
            }
            this.O = gt4Var;
        } else if (cs4Var != null) {
            gt4Var = (gt4) new yc9(cs4Var.e.f(), gt4.h).m(gt4.class);
            this.O = gt4Var;
        } else {
            gt4Var = new gt4(false);
            this.O = gt4Var;
        }
        gt4Var.g = P();
        this.c.d = this.O;
        cs4 cs4Var3 = this.w;
        byte b = 2;
        if (cs4Var3 != null && as4Var == 0) {
            bp g = cs4Var3.g();
            g.f("android:support:fragments", new yr2(this, b));
            Bundle c = g.c("android:support:fragments");
            if (c != null) {
                X(c);
            }
        }
        cs4 cs4Var4 = this.w;
        if (cs4Var4 != null) {
            as2 as2Var = cs4Var4.e.x;
            String concat = "FragmentManager:".concat(as4Var != 0 ? a10.k(new StringBuilder(), as4Var.e, ":") : "");
            this.C = as2Var.c(concat.concat("StartActivityForResult"), new t9((byte) 1), new oz3((Object) this, (byte) 6));
            this.D = as2Var.c(concat.concat("StartIntentSenderForResult"), new t9((byte) 3), new do4(this, b));
            this.E = as2Var.c(concat.concat("RequestPermissions"), new t9((byte) 0), new ap3((Object) this, (byte) 5));
        }
        cs4 cs4Var5 = this.w;
        if (cs4Var5 != null) {
            cs4Var5.e.o(this.q);
        }
        cs4 cs4Var6 = this.w;
        if (cs4Var6 != null) {
            cs4Var6.e.E.add(this.r);
        }
        cs4 cs4Var7 = this.w;
        if (cs4Var7 != null) {
            cs4Var7.e.G.add(this.s);
        }
        cs4 cs4Var8 = this.w;
        if (cs4Var8 != null) {
            cs4Var8.e.H.add(this.t);
        }
        cs4 cs4Var9 = this.w;
        if (cs4Var9 == null || as4Var != 0) {
            return;
        }
        oo3 oo3Var = cs4Var9.e.c;
        ((CopyOnWriteArrayList) oo3Var.c).add(this.u);
        ((Runnable) oo3Var.b).run();
    }

    public final void b0(as4 as4Var, x66 x66Var) {
        if (as4Var == this.c.m(as4Var.e) && (as4Var.L == null || as4Var.K == this)) {
            as4Var.d0 = x66Var;
        } else {
            l32.h("Fragment ", as4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(as4 as4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + as4Var);
        }
        if (as4Var.S) {
            as4Var.S = false;
            if (as4Var.w) {
                return;
            }
            this.c.c(as4Var);
            if (K(2)) {
                Log.v("FragmentManager", "add from attach: " + as4Var);
            }
            if (L(as4Var)) {
                this.G = true;
            }
        }
    }

    public final void c0(as4 as4Var) {
        if (as4Var != null) {
            if (as4Var != this.c.m(as4Var.e) || (as4Var.L != null && as4Var.K != this)) {
                l32.h("Fragment ", as4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        as4 as4Var2 = this.z;
        this.z = as4Var;
        r(as4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(as4 as4Var) {
        ViewGroup G = G(as4Var);
        if (G != null) {
            zr4 zr4Var = as4Var.Z;
            if ((zr4Var == null ? 0 : zr4Var.e) + (zr4Var == null ? 0 : zr4Var.d) + (zr4Var == null ? 0 : zr4Var.c) + (zr4Var == null ? 0 : zr4Var.b) > 0) {
                if (G.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    G.setTag(R.id.visible_removing_fragment_view_tag, as4Var);
                }
                as4 as4Var2 = (as4) G.getTag(R.id.visible_removing_fragment_view_tag);
                zr4 zr4Var2 = as4Var.Z;
                boolean z = zr4Var2 != null ? zr4Var2.a : false;
                if (as4Var2.Z != null) {
                    as4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        te3 te3Var;
        HashSet hashSet = new HashSet();
        ArrayList p = this.c.p();
        int size = p.size();
        int i = 0;
        while (i < size) {
            Object obj = p.get(i);
            i++;
            ViewGroup viewGroup = ((qt4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof te3) {
                    te3Var = (te3) tag;
                } else {
                    te3Var = new te3(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, te3Var);
                }
                hashSet.add(te3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        te3 te3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((ie0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                as4 as4Var = ((tt4) obj).b;
                if (as4Var != null && (viewGroup = as4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                    if (tag instanceof te3) {
                        te3Var = (te3) tag;
                    } else {
                        te3Var = new te3(viewGroup);
                        viewGroup.setTag(R.id.special_effects_controller_view_tag, te3Var);
                    }
                    hashSet.add(te3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList p = this.c.p();
        int size = p.size();
        int i = 0;
        while (i < size) {
            Object obj = p.get(i);
            i++;
            qt4 qt4Var = (qt4) obj;
            as4 as4Var = qt4Var.c;
            if (as4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    as4Var.X = false;
                    qt4Var.j();
                }
            }
        }
    }

    public final qt4 g(as4 as4Var) {
        String str = as4Var.e;
        hea heaVar = this.c;
        qt4 qt4Var = (qt4) ((HashMap) heaVar.b).get(str);
        if (qt4Var != null) {
            return qt4Var;
        }
        qt4 qt4Var2 = new qt4(this.o, heaVar, as4Var);
        qt4Var2.l(this.w.b.getClassLoader());
        qt4Var2.e = this.v;
        return qt4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ii6());
        cs4 cs4Var = this.w;
        if (cs4Var == null) {
            try {
                w("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            cs4Var.e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void h(as4 as4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + as4Var);
        }
        if (as4Var.S) {
            return;
        }
        as4Var.S = true;
        if (as4Var.w) {
            if (K(2)) {
                Log.v("FragmentManager", "remove from detach: " + as4Var);
            }
            hea heaVar = this.c;
            synchronized (((ArrayList) heaVar.a)) {
                ((ArrayList) heaVar.a).remove(as4Var);
            }
            as4Var.w = false;
            if (L(as4Var)) {
                this.G = true;
            }
            d0(as4Var);
        }
    }

    public final void h0() {
        synchronized (this.a) {
            if (!this.a.isEmpty()) {
                vs4 vs4Var = this.j;
                vs4Var.a = true;
                lu4 lu4Var = vs4Var.c;
                if (lu4Var != null) {
                    lu4Var.invoke();
                }
                if (K(3)) {
                    Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                }
                return;
            }
            boolean z = this.d.size() + (this.h != null ? 1 : 0) > 0 && O(this.y);
            if (K(3)) {
                Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
            }
            vs4 vs4Var2 = this.j;
            vs4Var2.a = z;
            lu4 lu4Var2 = vs4Var2.c;
            if (lu4Var2 != null) {
                lu4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (as4 as4Var : this.c.r()) {
            if (as4Var != null) {
                as4Var.onConfigurationChanged(configuration);
                if (z) {
                    as4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        if (this.v >= 1) {
            for (as4 as4Var : this.c.r()) {
                if (as4Var != null) {
                    if (!as4Var.R ? as4Var.M.j() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean k() {
        if (this.v < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (as4 as4Var : this.c.r()) {
            if (as4Var != null && N(as4Var)) {
                if (!as4Var.R ? as4Var.M.k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(as4Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                as4 as4Var2 = (as4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(as4Var2)) {
                    as4Var2.getClass();
                }
            }
        }
        this.e = arrayList;
        return z;
    }

    public final void l() {
        boolean z = true;
        this.J = true;
        A(true);
        x();
        cs4 cs4Var = this.w;
        hea heaVar = this.c;
        if (cs4Var != null) {
            z = ((gt4) heaVar.d).f;
        } else {
            Context context = cs4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((ke0) it.next()).a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((gt4) heaVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        cs4 cs4Var2 = this.w;
        if (cs4Var2 != null) {
            cs4Var2.e.E.remove(this.r);
        }
        cs4 cs4Var3 = this.w;
        if (cs4Var3 != null) {
            cs4Var3.e.y.remove(this.q);
        }
        cs4 cs4Var4 = this.w;
        if (cs4Var4 != null) {
            cs4Var4.e.G.remove(this.s);
        }
        cs4 cs4Var5 = this.w;
        if (cs4Var5 != null) {
            cs4Var5.e.H.remove(this.t);
        }
        cs4 cs4Var6 = this.w;
        if (cs4Var6 != null && this.y == null) {
            oo3 oo3Var = cs4Var6.e.c;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) oo3Var.c;
            ws4 ws4Var = this.u;
            copyOnWriteArrayList.remove(ws4Var);
            if (((HashMap) oo3Var.d).remove(ws4Var) == null) {
                ((Runnable) oo3Var.b).run();
            } else {
                rkc.c();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it2 = this.j.b.iterator();
            while (it2.hasNext()) {
                ((tb1) it2.next()).cancel();
            }
            this.g = null;
        }
        v9 v9Var = this.C;
        if (v9Var != null) {
            v9Var.d.e(v9Var.b);
            v9 v9Var2 = this.D;
            v9Var2.d.e(v9Var2.b);
            v9 v9Var3 = this.E;
            v9Var3.d.e(v9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (as4 as4Var : this.c.r()) {
            if (as4Var != null) {
                as4Var.V = true;
                if (z) {
                    as4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (as4 as4Var : this.c.r()) {
            if (as4Var != null && z) {
                as4Var.M.n(true);
            }
        }
    }

    public final void o() {
        ArrayList q = this.c.q();
        int size = q.size();
        int i = 0;
        while (i < size) {
            Object obj = q.get(i);
            i++;
            as4 as4Var = (as4) obj;
            if (as4Var != null) {
                as4Var.u();
                as4Var.M.o();
            }
        }
    }

    public final boolean p() {
        if (this.v >= 1) {
            for (as4 as4Var : this.c.r()) {
                if (as4Var != null) {
                    if (!as4Var.R ? as4Var.M.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v >= 1) {
            for (as4 as4Var : this.c.r()) {
                if (as4Var != null && !as4Var.R) {
                    as4Var.M.q();
                }
            }
        }
    }

    public final void r(as4 as4Var) {
        if (as4Var != null) {
            if (as4Var == this.c.m(as4Var.e)) {
                as4Var.K.getClass();
                boolean O = O(as4Var);
                Boolean bool = as4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    as4Var.s = Boolean.valueOf(O);
                    et4 et4Var = as4Var.M;
                    et4Var.h0();
                    et4Var.r(et4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (as4 as4Var : this.c.r()) {
            if (as4Var != null && z) {
                as4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        if (this.v < 1) {
            return false;
        }
        boolean z = false;
        for (as4 as4Var : this.c.r()) {
            if (as4Var != null && N(as4Var)) {
                if (!as4Var.R ? as4Var.M.t() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        as4 as4Var = this.y;
        if (as4Var != null) {
            sb.append(as4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            cs4 cs4Var = this.w;
            if (cs4Var != null) {
                sb.append(cs4Var.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.w)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void u(int i) {
        try {
            this.b = true;
            for (qt4 qt4Var : ((HashMap) this.c.b).values()) {
                if (qt4Var != null) {
                    qt4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((te3) it.next()).c();
            }
            this.b = false;
            A(true);
        } catch (Throwable th) {
            this.b = false;
            throw th;
        }
    }

    public final void v() {
        if (this.K) {
            this.K = false;
            f0();
        }
    }

    public final void w(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String o = en4.o(str, "    ");
        hea heaVar = this.c;
        ArrayList arrayList = (ArrayList) heaVar.a;
        String o2 = en4.o(str, "    ");
        HashMap hashMap = (HashMap) heaVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (qt4 qt4Var : hashMap.values()) {
                printWriter.print(str);
                if (qt4Var != null) {
                    as4 as4Var = qt4Var.c;
                    printWriter.println(as4Var);
                    as4Var.i(o2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = arrayList.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                as4 as4Var2 = (as4) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(as4Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                as4 as4Var3 = (as4) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(as4Var3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                ie0 ie0Var = (ie0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(ie0Var.toString());
                ie0Var.g(o, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.k.get());
        synchronized (this.a) {
            int size4 = this.a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i4 = 0; i4 < size4; i4++) {
                    Object obj = (at4) this.a.get(i4);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i4);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.w);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.x);
        if (this.y != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.y);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.v);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.H);
        printWriter.print(" mStopped=");
        printWriter.print(this.I);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.J);
        if (this.G) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.G);
        }
    }

    public final void x() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((te3) it.next()).c();
        }
    }

    public final void y(at4 at4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    knb.g("FragmentManager has been destroyed");
                    return;
                } else {
                    knb.g("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (P()) {
                knb.g("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            if (this.w == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.a.add(at4Var);
                Z();
            }
        }
    }

    public final void z(boolean z) {
        if (this.b) {
            knb.g("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                knb.g("FragmentManager has been destroyed");
                return;
            } else {
                knb.g("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.c.getLooper()) {
            knb.g("Must be called from main thread of fragment host");
            return;
        }
        if (!z && P()) {
            knb.g("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }
}
