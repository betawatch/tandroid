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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class ut4 {
    public final ot4 A;
    public final um7 B;
    public x9 C;
    public x9 D;
    public x9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public xt4 O;
    public final qw3 P;
    public boolean b;
    public ArrayList e;
    public oz7 g;
    public final ArrayList n;
    public final kt4 o;
    public final CopyOnWriteArrayList p;
    public final lt4 q;
    public final lt4 r;
    public final lt4 s;
    public final lt4 t;
    public final nt4 u;
    public int v;
    public ss4 w;
    public owe x;
    public qs4 y;
    public qs4 z;
    public final ArrayList a = new ArrayList();
    public final uga c = new uga((byte) 6);
    public ArrayList d = new ArrayList();
    public final jt4 f = new jt4(this);
    public se0 h = null;
    public boolean i = false;
    public final mt4 j = new mt4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [lt4] */
    /* JADX WARN: Type inference failed for: r0v17, types: [lt4] */
    /* JADX WARN: Type inference failed for: r0v18, types: [lt4] */
    /* JADX WARN: Type inference failed for: r0v19, types: [lt4] */
    public ut4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new kt4(this);
        this.p = new CopyOnWriteArrayList();
        final byte b = 0;
        this.q = new vv2(this) { // from class: lt4
            public final /* synthetic */ ut4 b;

            {
                this.b = this;
            }

            @Override // vv2
            public final void accept(Object obj) {
                byte b2 = b;
                ut4 ut4Var = this.b;
                switch (b2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (ut4Var.M()) {
                            ut4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (ut4Var.M() && num.intValue() == 80) {
                            ut4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        bp7 bp7Var = (bp7) obj;
                        if (ut4Var.M()) {
                            boolean z = bp7Var.a;
                            ut4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        rl8 rl8Var = (rl8) obj;
                        if (ut4Var.M()) {
                            boolean z2 = rl8Var.a;
                            ut4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.r = new vv2(this) { // from class: lt4
            public final /* synthetic */ ut4 b;

            {
                this.b = this;
            }

            @Override // vv2
            public final void accept(Object obj) {
                byte b22 = b2;
                ut4 ut4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (ut4Var.M()) {
                            ut4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (ut4Var.M() && num.intValue() == 80) {
                            ut4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        bp7 bp7Var = (bp7) obj;
                        if (ut4Var.M()) {
                            boolean z = bp7Var.a;
                            ut4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        rl8 rl8Var = (rl8) obj;
                        if (ut4Var.M()) {
                            boolean z2 = rl8Var.a;
                            ut4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.s = new vv2(this) { // from class: lt4
            public final /* synthetic */ ut4 b;

            {
                this.b = this;
            }

            @Override // vv2
            public final void accept(Object obj) {
                byte b22 = b3;
                ut4 ut4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (ut4Var.M()) {
                            ut4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (ut4Var.M() && num.intValue() == 80) {
                            ut4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        bp7 bp7Var = (bp7) obj;
                        if (ut4Var.M()) {
                            boolean z = bp7Var.a;
                            ut4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        rl8 rl8Var = (rl8) obj;
                        if (ut4Var.M()) {
                            boolean z2 = rl8Var.a;
                            ut4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.t = new vv2(this) { // from class: lt4
            public final /* synthetic */ ut4 b;

            {
                this.b = this;
            }

            @Override // vv2
            public final void accept(Object obj) {
                byte b22 = b4;
                ut4 ut4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (ut4Var.M()) {
                            ut4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (ut4Var.M() && num.intValue() == 80) {
                            ut4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        bp7 bp7Var = (bp7) obj;
                        if (ut4Var.M()) {
                            boolean z = bp7Var.a;
                            ut4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        rl8 rl8Var = (rl8) obj;
                        if (ut4Var.M()) {
                            boolean z2 = rl8Var.a;
                            ut4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        this.u = new nt4(this);
        this.v = -1;
        this.A = new ot4(this);
        this.B = new um7((byte) 20);
        this.F = new ArrayDeque();
        this.P = new qw3(this, (byte) 10);
    }

    public static HashSet F(se0 se0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < se0Var.a.size(); i++) {
            qs4 qs4Var = ((ku4) se0Var.a.get(i)).b;
            if (qs4Var != null && se0Var.g) {
                hashSet.add(qs4Var);
            }
        }
        return hashSet;
    }

    public static boolean K(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean L(qs4 qs4Var) {
        ArrayList z = qs4Var.M.c.z();
        int size = z.size();
        boolean z2 = false;
        int i = 0;
        while (i < size) {
            Object obj = z.get(i);
            i++;
            qs4 qs4Var2 = (qs4) obj;
            if (qs4Var2 != null) {
                z2 = L(qs4Var2);
            }
            if (z2) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(qs4 qs4Var) {
        if (qs4Var == null) {
            return true;
        }
        if (qs4Var.U) {
            return qs4Var.K == null || N(qs4Var.N);
        }
        return false;
    }

    public static boolean O(qs4 qs4Var) {
        if (qs4Var == null) {
            return true;
        }
        ut4 ut4Var = qs4Var.K;
        return qs4Var == ut4Var.z && O(ut4Var.y);
    }

    public static void e0(qs4 qs4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + qs4Var);
        }
        if (qs4Var.R) {
            qs4Var.R = false;
            qs4Var.a0 = !qs4Var.a0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        se0 se0Var;
        z(z);
        if (!this.i && (se0Var = this.h) != null) {
            se0Var.r = false;
            se0Var.d();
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
                qs4 qs4Var = ((ku4) obj).b;
                if (qs4Var != null) {
                    qs4Var.y = false;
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
                            z2 |= ((rt4) this.a.get(i2)).a(arrayList2, arrayList3);
                        }
                    } finally {
                    }
                }
            }
            if (!z2) {
                h0();
                v();
                ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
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
        uga ugaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((se0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(ugaVar.D());
        qs4 qs4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            se0 se0Var = (se0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (booleanValue) {
                z = z4;
                i3 = i6;
                z2 = z5;
                int i7 = 1;
                ArrayList arrayList6 = se0Var.a;
                int size = arrayList6.size() - 1;
                while (size >= 0) {
                    ku4 ku4Var = (ku4) arrayList6.get(size);
                    int i8 = ku4Var.a;
                    if (i8 != i7) {
                        if (i8 != 3) {
                            switch (i8) {
                                case 8:
                                    qs4Var = null;
                                    break;
                                case 9:
                                    qs4Var = ku4Var.b;
                                    break;
                                case 10:
                                    ku4Var.i = ku4Var.h;
                                    break;
                            }
                            size--;
                            i7 = 1;
                        }
                        arrayList5.add(ku4Var.b);
                        size--;
                        i7 = 1;
                    }
                    arrayList5.remove(ku4Var.b);
                    size--;
                    i7 = 1;
                }
            } else {
                ArrayList arrayList7 = se0Var.a;
                int i9 = 0;
                while (i9 < arrayList7.size()) {
                    ku4 ku4Var2 = (ku4) arrayList7.get(i9);
                    boolean z6 = z4;
                    int i10 = ku4Var2.a;
                    int i11 = i6;
                    int i12 = 1;
                    if (i10 != 1) {
                        z3 = z5;
                        if (i10 != 2) {
                            if (i10 == 3 || i10 == 6) {
                                arrayList5.remove(ku4Var2.b);
                                qs4 qs4Var2 = ku4Var2.b;
                                if (qs4Var2 == qs4Var) {
                                    arrayList7.add(i9, new ku4(9, qs4Var2));
                                    i9++;
                                    qs4Var = null;
                                }
                            } else if (i10 == 7) {
                                i12 = 1;
                            } else if (i10 == 8) {
                                arrayList7.add(i9, new ku4(9, qs4Var, 0));
                                ku4Var2.c = true;
                                i9++;
                                qs4Var = ku4Var2.b;
                            }
                            i12 = 1;
                        } else {
                            qs4 qs4Var3 = ku4Var2.b;
                            int i13 = qs4Var3.P;
                            int size2 = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size2 >= 0) {
                                int i14 = size2;
                                qs4 qs4Var4 = (qs4) arrayList5.get(size2);
                                if (qs4Var4.P != i13) {
                                    i4 = i13;
                                } else if (qs4Var4 == qs4Var3) {
                                    i4 = i13;
                                    z7 = true;
                                } else {
                                    if (qs4Var4 == qs4Var) {
                                        i4 = i13;
                                        arrayList7.add(i9, new ku4(9, qs4Var4, 0));
                                        i9++;
                                        i5 = 0;
                                        qs4Var = null;
                                    } else {
                                        i4 = i13;
                                        i5 = 0;
                                    }
                                    ku4 ku4Var3 = new ku4(3, qs4Var4, i5);
                                    ku4Var3.d = ku4Var2.d;
                                    ku4Var3.f = ku4Var2.f;
                                    ku4Var3.e = ku4Var2.e;
                                    ku4Var3.g = ku4Var2.g;
                                    arrayList7.add(i9, ku4Var3);
                                    arrayList5.remove(qs4Var4);
                                    i9++;
                                    qs4Var = qs4Var;
                                }
                                size2 = i14 - 1;
                                i13 = i4;
                            }
                            i12 = 1;
                            if (z7) {
                                arrayList7.remove(i9);
                                i9--;
                            } else {
                                ku4Var2.a = 1;
                                ku4Var2.c = true;
                                arrayList5.add(qs4Var3);
                            }
                        }
                        i9 += i12;
                        z4 = z6;
                        i6 = i11;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(ku4Var2.b);
                    i9 += i12;
                    z4 = z6;
                    i6 = i11;
                    z5 = z3;
                }
                z = z4;
                i3 = i6;
                z2 = z5;
            }
            z5 = z2 || se0Var.g;
            i6 = i3 + 1;
            z4 = z;
        }
        boolean z8 = z4;
        boolean z9 = z5;
        this.N.clear();
        if (!z8 && this.v >= 1) {
            for (int i15 = i; i15 < i2; i15++) {
                ArrayList arrayList8 = ((se0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    qs4 qs4Var5 = ((ku4) obj).b;
                    if (qs4Var5 != null && qs4Var5.K != null) {
                        ugaVar.O(g(qs4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            se0 se0Var2 = (se0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                se0Var2.c(-1);
                ut4 ut4Var = se0Var2.q;
                ArrayList arrayList9 = se0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    ku4 ku4Var4 = (ku4) arrayList9.get(size4);
                    qs4 qs4Var6 = ku4Var4.b;
                    if (qs4Var6 != null) {
                        if (qs4Var6.Z != null) {
                            qs4Var6.j().a = z10;
                        }
                        int i18 = se0Var2.f;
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
                        if (qs4Var6.Z != null || c != 0) {
                            qs4Var6.j();
                            qs4Var6.Z.getClass();
                        }
                        qs4Var6.j();
                        qs4Var6.Z.getClass();
                    }
                    switch (ku4Var4.a) {
                        case 1:
                            qs4Var6.M(ku4Var4.d, ku4Var4.e, ku4Var4.f, ku4Var4.g);
                            z10 = true;
                            ut4Var.a0(qs4Var6, true);
                            ut4Var.V(qs4Var6);
                        case 2:
                        default:
                            ul4.e(ku4Var4.a, str2);
                            return;
                        case 3:
                            qs4Var6.M(ku4Var4.d, ku4Var4.e, ku4Var4.f, ku4Var4.g);
                            ut4Var.a(qs4Var6);
                            z10 = true;
                        case 4:
                            qs4Var6.M(ku4Var4.d, ku4Var4.e, ku4Var4.f, ku4Var4.g);
                            ut4Var.getClass();
                            e0(qs4Var6);
                            z10 = true;
                        case 5:
                            qs4Var6.M(ku4Var4.d, ku4Var4.e, ku4Var4.f, ku4Var4.g);
                            ut4Var.a0(qs4Var6, true);
                            ut4Var.J(qs4Var6);
                            z10 = true;
                        case 6:
                            qs4Var6.M(ku4Var4.d, ku4Var4.e, ku4Var4.f, ku4Var4.g);
                            ut4Var.c(qs4Var6);
                            z10 = true;
                        case 7:
                            qs4Var6.M(ku4Var4.d, ku4Var4.e, ku4Var4.f, ku4Var4.g);
                            ut4Var.a0(qs4Var6, true);
                            ut4Var.h(qs4Var6);
                            z10 = true;
                        case 8:
                            ut4Var.c0(null);
                            z10 = true;
                        case 9:
                            ut4Var.c0(qs4Var6);
                            z10 = true;
                        case 10:
                            ku4Var4.i = qs4Var6.d0;
                            ut4Var.b0(qs4Var6, ku4Var4.h);
                            z10 = true;
                    }
                }
            } else {
                se0Var2.c(1);
                ut4 ut4Var2 = se0Var2.q;
                ArrayList arrayList10 = se0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    ku4 ku4Var5 = (ku4) arrayList10.get(i19);
                    qs4 qs4Var7 = ku4Var5.b;
                    if (qs4Var7 != null) {
                        if (qs4Var7.Z != null) {
                            qs4Var7.j().a = false;
                        }
                        int i20 = se0Var2.f;
                        if (qs4Var7.Z != null || i20 != 0) {
                            qs4Var7.j();
                            qs4Var7.Z.getClass();
                        }
                        qs4Var7.j();
                        qs4Var7.Z.getClass();
                    }
                    switch (ku4Var5.a) {
                        case 1:
                            str = str2;
                            qs4Var7.M(ku4Var5.d, ku4Var5.e, ku4Var5.f, ku4Var5.g);
                            ut4Var2.a0(qs4Var7, false);
                            ut4Var2.a(qs4Var7);
                            i19++;
                            str2 = str;
                        case 2:
                        default:
                            ul4.e(ku4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            qs4Var7.M(ku4Var5.d, ku4Var5.e, ku4Var5.f, ku4Var5.g);
                            ut4Var2.V(qs4Var7);
                            i19++;
                            str2 = str;
                        case 4:
                            str = str2;
                            qs4Var7.M(ku4Var5.d, ku4Var5.e, ku4Var5.f, ku4Var5.g);
                            ut4Var2.J(qs4Var7);
                            i19++;
                            str2 = str;
                        case 5:
                            str = str2;
                            qs4Var7.M(ku4Var5.d, ku4Var5.e, ku4Var5.f, ku4Var5.g);
                            ut4Var2.a0(qs4Var7, false);
                            e0(qs4Var7);
                            i19++;
                            str2 = str;
                        case 6:
                            str = str2;
                            qs4Var7.M(ku4Var5.d, ku4Var5.e, ku4Var5.f, ku4Var5.g);
                            ut4Var2.h(qs4Var7);
                            i19++;
                            str2 = str;
                        case 7:
                            str = str2;
                            qs4Var7.M(ku4Var5.d, ku4Var5.e, ku4Var5.f, ku4Var5.g);
                            ut4Var2.a0(qs4Var7, false);
                            ut4Var2.c(qs4Var7);
                            i19++;
                            str2 = str;
                        case 8:
                            ut4Var2.c0(qs4Var7);
                            str = str2;
                            i19++;
                            str2 = str;
                        case 9:
                            ut4Var2.c0(null);
                            str = str2;
                            i19++;
                            str2 = str;
                        case 10:
                            ku4Var5.h = qs4Var7.d0;
                            ut4Var2.b0(qs4Var7, ku4Var5.i);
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
                linkedHashSet.addAll(F((se0) obj2));
            }
            if (this.h == null) {
                int size7 = arrayList3.size();
                int i22 = 0;
                while (i22 < size7) {
                    Object obj3 = arrayList3.get(i22);
                    i22++;
                    if (obj3 != null) {
                        ffc.d();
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
                        ffc.d();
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
            se0 se0Var3 = (se0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = se0Var3.a.size() - 1; size9 >= 0; size9--) {
                    qs4 qs4Var8 = ((ku4) se0Var3.a.get(size9)).b;
                    if (qs4Var8 != null) {
                        g(qs4Var8).j();
                    }
                }
            } else {
                ArrayList arrayList11 = se0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    qs4 qs4Var9 = ((ku4) obj5).b;
                    if (qs4Var9 != null) {
                        g(qs4Var9).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            df3 df3Var = (df3) it3.next();
            df3Var.e = booleanValue2;
            synchronized (df3Var.b) {
                df3Var.e();
                ArrayList arrayList12 = df3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    throw null;
                }
            }
            df3Var.b();
        }
        while (i26 < i2) {
            se0 se0Var4 = (se0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && se0Var4.s >= 0) {
                se0Var4.s = -1;
            }
            if (se0Var4.p != null) {
                for (int i27 = 0; i27 < se0Var4.p.size(); i27++) {
                    ((Runnable) se0Var4.p.get(i27)).run();
                }
                se0Var4.p = null;
            }
            i26++;
        }
        if (!z9 || arrayList3.size() <= 0) {
            return;
        }
        arrayList3.get(0).getClass();
        ffc.d();
    }

    public final qs4 C(int i) {
        uga ugaVar = this.c;
        ArrayList arrayList = (ArrayList) ugaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qs4 qs4Var = (qs4) arrayList.get(size);
            if (qs4Var != null && qs4Var.O == i) {
                return qs4Var;
            }
        }
        for (hu4 hu4Var : ((HashMap) ugaVar.c).values()) {
            if (hu4Var != null) {
                qs4 qs4Var2 = hu4Var.c;
                if (qs4Var2.O == i) {
                    return qs4Var2;
                }
            }
        }
        return null;
    }

    public final qs4 D(String str) {
        uga ugaVar = this.c;
        ArrayList arrayList = (ArrayList) ugaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            qs4 qs4Var = (qs4) arrayList.get(size);
            if (qs4Var != null && str.equals(qs4Var.Q)) {
                return qs4Var;
            }
        }
        for (hu4 hu4Var : ((HashMap) ugaVar.c).values()) {
            if (hu4Var != null) {
                qs4 qs4Var2 = hu4Var.c;
                if (str.equals(qs4Var2.Q)) {
                    return qs4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((df3) it.next()).getClass();
        }
    }

    public final ViewGroup G(qs4 qs4Var) {
        ViewGroup viewGroup = qs4Var.W;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (qs4Var.P <= 0 || !this.x.c()) {
            return null;
        }
        View b = this.x.b(qs4Var.P);
        if (b instanceof ViewGroup) {
            return (ViewGroup) b;
        }
        return null;
    }

    public final ot4 H() {
        qs4 qs4Var = this.y;
        return qs4Var != null ? qs4Var.K.H() : this.A;
    }

    public final um7 I() {
        qs4 qs4Var = this.y;
        return qs4Var != null ? qs4Var.K.I() : this.B;
    }

    public final void J(qs4 qs4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + qs4Var);
        }
        if (qs4Var.R) {
            return;
        }
        qs4Var.R = true;
        qs4Var.a0 = !qs4Var.a0;
        d0(qs4Var);
    }

    public final boolean M() {
        qs4 qs4Var = this.y;
        if (qs4Var == null) {
            return true;
        }
        return qs4Var.t() && this.y.p().M();
    }

    public final boolean P() {
        return this.H || this.I;
    }

    public final void Q(int i, boolean z) {
        ss4 ss4Var;
        if (this.w == null && i != -1) {
            bqb.d("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            uga ugaVar = this.c;
            HashMap hashMap = (HashMap) ugaVar.c;
            ArrayList arrayList = (ArrayList) ugaVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                hu4 hu4Var = (hu4) hashMap.get(((qs4) obj).e);
                if (hu4Var != null) {
                    hu4Var.j();
                }
            }
            for (hu4 hu4Var2 : hashMap.values()) {
                if (hu4Var2 != null) {
                    hu4Var2.j();
                    qs4 qs4Var = hu4Var2.c;
                    if (qs4Var.x && !qs4Var.v()) {
                        ugaVar.P(hu4Var2);
                    }
                }
            }
            f0();
            if (this.G && (ss4Var = this.w) != null && this.v == 7) {
                ss4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (qs4 qs4Var : this.c.D()) {
                if (qs4Var != null) {
                    qs4Var.M.R();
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
        qs4 qs4Var = this.z;
        if (qs4Var != null && i < 0 && qs4Var.l().S()) {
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
        ((HashMap) this.c.c).values().removeAll(Collections.singleton(null));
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
                    se0 se0Var = (se0) this.d.get(size);
                    if (i < 0 || i != se0Var.s) {
                        size--;
                    } else if (z) {
                        i3 = size;
                        while (i3 > 0) {
                            se0 se0Var2 = (se0) this.d.get(i3 - 1);
                            if (i < 0 || i != se0Var2.s) {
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
            arrayList.add((se0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(qs4 qs4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + qs4Var + " nesting=" + qs4Var.J);
        }
        boolean v = qs4Var.v();
        if (qs4Var.S && v) {
            return;
        }
        uga ugaVar = this.c;
        synchronized (((ArrayList) ugaVar.b)) {
            ((ArrayList) ugaVar.b).remove(qs4Var);
        }
        qs4Var.w = false;
        if (L(qs4Var)) {
            this.G = true;
        }
        qs4Var.x = true;
        d0(qs4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            bqb.d("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((se0) arrayList.get(i)).o) {
                if (i2 != i) {
                    B(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((se0) arrayList.get(i2)).o) {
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
        kt4 kt4Var;
        int i;
        int i2;
        Bundle bundle2;
        hu4 hu4Var;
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
        uga ugaVar = this.c;
        HashMap hashMap2 = (HashMap) ugaVar.d;
        HashMap hashMap3 = (HashMap) ugaVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        wt4 wt4Var = (wt4) bundle.getParcelable("state");
        if (wt4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = wt4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            kt4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle b0 = ugaVar.b0((String) obj, null);
            if (b0 != null) {
                qs4 qs4Var = (qs4) this.O.b.get(((gu4) b0.getParcelable("state")).b);
                if (qs4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + qs4Var);
                    } else {
                        i2 = 2;
                    }
                    hu4Var = new hu4(kt4Var, ugaVar, qs4Var, b0);
                    bundle2 = b0;
                } else {
                    i2 = 2;
                    bundle2 = b0;
                    hu4Var = new hu4(this.o, this.c, this.w.b.getClassLoader(), H(), b0);
                }
                qs4 qs4Var2 = hu4Var.c;
                qs4Var2.b = bundle2;
                qs4Var2.K = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + qs4Var2.e + "): " + qs4Var2);
                }
                hu4Var.l(this.w.b.getClassLoader());
                ugaVar.O(hu4Var);
                hu4Var.e = this.v;
            }
        }
        xt4 xt4Var = this.O;
        xt4Var.getClass();
        ArrayList arrayList2 = new ArrayList(xt4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            qs4 qs4Var3 = (qs4) obj2;
            if (hashMap3.get(qs4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + qs4Var3 + " that was not found in the set of active Fragments " + wt4Var.a);
                }
                this.O.f(qs4Var3);
                qs4Var3.K = this;
                hu4 hu4Var2 = new hu4(kt4Var, ugaVar, qs4Var3);
                hu4Var2.e = 1;
                hu4Var2.j();
                qs4Var3.x = true;
                hu4Var2.j();
            }
        }
        ArrayList arrayList3 = wt4Var.b;
        ((ArrayList) ugaVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                qs4 w = ugaVar.w(str3);
                if (w == null) {
                    bqb.d(bh4.y("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (K(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + w);
                }
                ugaVar.b(w);
            }
        }
        if (wt4Var.c != null) {
            this.d = new ArrayList(wt4Var.c.length);
            int i6 = 0;
            while (true) {
                te0[] te0VarArr = wt4Var.c;
                if (i6 >= te0VarArr.length) {
                    break;
                }
                te0 te0Var = te0VarArr[i6];
                ArrayList arrayList4 = te0Var.b;
                se0 se0Var = new se0(this);
                int[] iArr = te0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    ku4 ku4Var = new ku4();
                    int i9 = i7 + 1;
                    ku4Var.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + se0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    ku4Var.h = s86.values()[te0Var.c[i8]];
                    ku4Var.i = s86.values()[te0Var.d[i8]];
                    int i10 = i7 + 2;
                    ku4Var.c = iArr[i9] != 0;
                    int i11 = iArr[i10];
                    ku4Var.d = i11;
                    int i12 = iArr[i7 + 3];
                    ku4Var.e = i12;
                    int i13 = i7 + 5;
                    int i14 = iArr[i7 + 4];
                    ku4Var.f = i14;
                    i7 += 6;
                    int[] iArr2 = iArr;
                    int i15 = iArr2[i13];
                    ku4Var.g = i15;
                    se0Var.b = i11;
                    se0Var.c = i12;
                    se0Var.d = i14;
                    se0Var.e = i15;
                    se0Var.b(ku4Var);
                    i8++;
                    iArr = iArr2;
                }
                se0Var.f = te0Var.e;
                se0Var.h = te0Var.f;
                se0Var.g = true;
                se0Var.i = te0Var.n;
                se0Var.j = te0Var.r;
                se0Var.k = te0Var.s;
                se0Var.l = te0Var.w;
                se0Var.m = te0Var.x;
                se0Var.n = te0Var.y;
                se0Var.o = te0Var.E;
                se0Var.s = te0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((ku4) se0Var.a.get(i16)).b = ugaVar.w(str4);
                    }
                }
                se0Var.c(1);
                if (K(2)) {
                    StringBuilder m = op9.m(i6, "restoreAllState: back stack #", " (index ");
                    m.append(se0Var.s);
                    m.append("): ");
                    m.append(se0Var);
                    Log.v("FragmentManager", m.toString());
                    PrintWriter printWriter = new PrintWriter(new ck6());
                    se0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(se0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(wt4Var.d);
        String str5 = wt4Var.e;
        if (str5 != null) {
            qs4 w2 = ugaVar.w(str5);
            this.z = w2;
            r(w2);
        }
        ArrayList arrayList5 = wt4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (ue0) wt4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(wt4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        te0[] te0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        uga ugaVar = this.c;
        ugaVar.getClass();
        HashMap hashMap = (HashMap) ugaVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            hu4 hu4Var = (hu4) it.next();
            if (hu4Var != null) {
                qs4 qs4Var = hu4Var.c;
                String str = qs4Var.e;
                Bundle bundle3 = new Bundle();
                qs4 qs4Var2 = hu4Var.c;
                if (qs4Var2.a == -1 && (bundle = qs4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new gu4(qs4Var2));
                if (qs4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    qs4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    hu4Var.a.r(qs4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    qs4Var2.h0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = qs4Var2.M.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = qs4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = qs4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = qs4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                ugaVar.b0(str, bundle3);
                arrayList2.add(qs4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + qs4Var + ": " + qs4Var.b);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.c.d;
        if (!hashMap2.isEmpty()) {
            uga ugaVar2 = this.c;
            synchronized (((ArrayList) ugaVar2.b)) {
                if (((ArrayList) ugaVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) ugaVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) ugaVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        qs4 qs4Var3 = (qs4) obj;
                        arrayList.add(qs4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + qs4Var3.e + "): " + qs4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                te0VarArr = new te0[size2];
                for (i = 0; i < size2; i++) {
                    te0VarArr[i] = new te0((se0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder m = op9.m(i, "saveAllState: adding back stack #", ": ");
                        m.append(this.d.get(i));
                        Log.v("FragmentManager", m.toString());
                    }
                }
            } else {
                te0VarArr = null;
            }
            wt4 wt4Var = new wt4();
            wt4Var.e = null;
            ArrayList arrayList4 = new ArrayList();
            wt4Var.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            wt4Var.h = arrayList5;
            wt4Var.a = arrayList2;
            wt4Var.b = arrayList;
            wt4Var.c = te0VarArr;
            wt4Var.d = this.k.get();
            qs4 qs4Var4 = this.z;
            if (qs4Var4 != null) {
                wt4Var.e = qs4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            wt4Var.n = new ArrayList(this.F);
            bundle2.putParcelable("state", wt4Var);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(k10.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(k10.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final hu4 a(qs4 qs4Var) {
        String str = qs4Var.c0;
        if (str != null) {
            ju4.c(qs4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + qs4Var);
        }
        hu4 g = g(qs4Var);
        qs4Var.K = this;
        uga ugaVar = this.c;
        ugaVar.O(g);
        if (!qs4Var.S) {
            ugaVar.b(qs4Var);
            qs4Var.x = false;
            qs4Var.a0 = false;
            if (L(qs4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(qs4 qs4Var, boolean z) {
        ViewGroup G = G(qs4Var);
        if (G == null || !(G instanceof us4)) {
            return;
        }
        ((us4) G).setDrawDisappearingViewsLast(!z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(ss4 ss4Var, owe oweVar, qs4 qs4Var) {
        xt4 xt4Var;
        if (this.w != null) {
            bqb.d("Already attached");
            return;
        }
        this.w = ss4Var;
        this.x = oweVar;
        this.y = qs4Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (qs4Var != 0) {
            copyOnWriteArrayList.add(new pt4(qs4Var));
        } else if (ss4Var != null) {
            copyOnWriteArrayList.add(ss4Var);
        }
        if (this.y != null) {
            h0();
        }
        if (ss4Var != null) {
            oz7 p = ss4Var.e.p();
            this.g = p;
            ss4 ss4Var2 = qs4Var != 0 ? qs4Var : ss4Var;
            p.getClass();
            mt4 mt4Var = this.j;
            mt4Var.getClass();
            d96 m = ss4Var2.m();
            if (m.b != s86.a) {
                mt4Var.b.add(new mz7(p, m, mt4Var));
                p.c();
                mt4Var.c = new p23(0, p, oz7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
            }
        }
        if (qs4Var != 0) {
            xt4 xt4Var2 = qs4Var.K.O;
            HashMap hashMap = xt4Var2.c;
            xt4Var = (xt4) hashMap.get(qs4Var.e);
            if (xt4Var == null) {
                xt4Var = new xt4(xt4Var2.e);
                hashMap.put(qs4Var.e, xt4Var);
            }
            this.O = xt4Var;
        } else if (ss4Var != null) {
            xt4Var = (xt4) new dk9(ss4Var.e.f(), xt4.h).k(xt4.class);
            this.O = xt4Var;
        } else {
            xt4Var = new xt4(false);
            this.O = xt4Var;
        }
        xt4Var.g = P();
        this.c.e = this.O;
        ss4 ss4Var3 = this.w;
        byte b = 2;
        if (ss4Var3 != null && qs4Var == 0) {
            np g = ss4Var3.g();
            g.f("android:support:fragments", new hs2(this, b));
            Bundle c = g.c("android:support:fragments");
            if (c != null) {
                X(c);
            }
        }
        ss4 ss4Var4 = this.w;
        if (ss4Var4 != null) {
            js2 js2Var = ss4Var4.e.x;
            String concat = "FragmentManager:".concat(qs4Var != 0 ? k10.k(new StringBuilder(), qs4Var.e, ":") : "");
            this.C = js2Var.c(concat.concat("StartActivityForResult"), new v9((byte) 1), new wr3((Object) this, (byte) 6));
            this.D = js2Var.c(concat.concat("StartIntentSenderForResult"), new v9((byte) 3), new so4(this, b));
            this.E = js2Var.c(concat.concat("RequestPermissions"), new v9((byte) 0), new tm4(this, b));
        }
        ss4 ss4Var5 = this.w;
        if (ss4Var5 != null) {
            ss4Var5.e.o(this.q);
        }
        ss4 ss4Var6 = this.w;
        if (ss4Var6 != null) {
            ss4Var6.e.E.add(this.r);
        }
        ss4 ss4Var7 = this.w;
        if (ss4Var7 != null) {
            ss4Var7.e.G.add(this.s);
        }
        ss4 ss4Var8 = this.w;
        if (ss4Var8 != null) {
            ss4Var8.e.H.add(this.t);
        }
        ss4 ss4Var9 = this.w;
        if (ss4Var9 == null || qs4Var != 0) {
            return;
        }
        xo3 xo3Var = ss4Var9.e.c;
        ((CopyOnWriteArrayList) xo3Var.c).add(this.u);
        ((Runnable) xo3Var.b).run();
    }

    public final void b0(qs4 qs4Var, s86 s86Var) {
        if (qs4Var == this.c.w(qs4Var.e) && (qs4Var.L == null || qs4Var.K == this)) {
            qs4Var.d0 = s86Var;
        } else {
            t32.f("Fragment ", qs4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(qs4 qs4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + qs4Var);
        }
        if (qs4Var.S) {
            qs4Var.S = false;
            if (qs4Var.w) {
                return;
            }
            this.c.b(qs4Var);
            if (K(2)) {
                Log.v("FragmentManager", "add from attach: " + qs4Var);
            }
            if (L(qs4Var)) {
                this.G = true;
            }
        }
    }

    public final void c0(qs4 qs4Var) {
        if (qs4Var != null) {
            if (qs4Var != this.c.w(qs4Var.e) || (qs4Var.L != null && qs4Var.K != this)) {
                t32.f("Fragment ", qs4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        qs4 qs4Var2 = this.z;
        this.z = qs4Var;
        r(qs4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(qs4 qs4Var) {
        ViewGroup G = G(qs4Var);
        if (G != null) {
            ps4 ps4Var = qs4Var.Z;
            if ((ps4Var == null ? 0 : ps4Var.e) + (ps4Var == null ? 0 : ps4Var.d) + (ps4Var == null ? 0 : ps4Var.c) + (ps4Var == null ? 0 : ps4Var.b) > 0) {
                if (G.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    G.setTag(R.id.visible_removing_fragment_view_tag, qs4Var);
                }
                qs4 qs4Var2 = (qs4) G.getTag(R.id.visible_removing_fragment_view_tag);
                ps4 ps4Var2 = qs4Var.Z;
                boolean z = ps4Var2 != null ? ps4Var2.a : false;
                if (qs4Var2.Z != null) {
                    qs4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        df3 df3Var;
        HashSet hashSet = new HashSet();
        ArrayList y = this.c.y();
        int size = y.size();
        int i = 0;
        while (i < size) {
            Object obj = y.get(i);
            i++;
            ViewGroup viewGroup = ((hu4) obj).c.W;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof df3) {
                    df3Var = (df3) tag;
                } else {
                    df3Var = new df3(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, df3Var);
                }
                hashSet.add(df3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        df3 df3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((se0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                qs4 qs4Var = ((ku4) obj).b;
                if (qs4Var != null && (viewGroup = qs4Var.W) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                    if (tag instanceof df3) {
                        df3Var = (df3) tag;
                    } else {
                        df3Var = new df3(viewGroup);
                        viewGroup.setTag(R.id.special_effects_controller_view_tag, df3Var);
                    }
                    hashSet.add(df3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList y = this.c.y();
        int size = y.size();
        int i = 0;
        while (i < size) {
            Object obj = y.get(i);
            i++;
            hu4 hu4Var = (hu4) obj;
            qs4 qs4Var = hu4Var.c;
            if (qs4Var.X) {
                if (this.b) {
                    this.K = true;
                } else {
                    qs4Var.X = false;
                    hu4Var.j();
                }
            }
        }
    }

    public final hu4 g(qs4 qs4Var) {
        String str = qs4Var.e;
        uga ugaVar = this.c;
        hu4 hu4Var = (hu4) ((HashMap) ugaVar.c).get(str);
        if (hu4Var != null) {
            return hu4Var;
        }
        hu4 hu4Var2 = new hu4(this.o, ugaVar, qs4Var);
        hu4Var2.l(this.w.b.getClassLoader());
        hu4Var2.e = this.v;
        return hu4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ck6());
        ss4 ss4Var = this.w;
        if (ss4Var == null) {
            try {
                w("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            ss4Var.e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void h(qs4 qs4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + qs4Var);
        }
        if (qs4Var.S) {
            return;
        }
        qs4Var.S = true;
        if (qs4Var.w) {
            if (K(2)) {
                Log.v("FragmentManager", "remove from detach: " + qs4Var);
            }
            uga ugaVar = this.c;
            synchronized (((ArrayList) ugaVar.b)) {
                ((ArrayList) ugaVar.b).remove(qs4Var);
            }
            qs4Var.w = false;
            if (L(qs4Var)) {
                this.G = true;
            }
            d0(qs4Var);
        }
    }

    public final void h0() {
        synchronized (this.a) {
            if (!this.a.isEmpty()) {
                mt4 mt4Var = this.j;
                mt4Var.a = true;
                dv4 dv4Var = mt4Var.c;
                if (dv4Var != null) {
                    dv4Var.invoke();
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
            mt4 mt4Var2 = this.j;
            mt4Var2.a = z;
            dv4 dv4Var2 = mt4Var2.c;
            if (dv4Var2 != null) {
                dv4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (qs4 qs4Var : this.c.D()) {
            if (qs4Var != null) {
                qs4Var.onConfigurationChanged(configuration);
                if (z) {
                    qs4Var.M.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        if (this.v >= 1) {
            for (qs4 qs4Var : this.c.D()) {
                if (qs4Var != null) {
                    if (!qs4Var.R ? qs4Var.M.j() : false) {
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
        for (qs4 qs4Var : this.c.D()) {
            if (qs4Var != null && N(qs4Var)) {
                if (!qs4Var.R ? qs4Var.M.k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(qs4Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                qs4 qs4Var2 = (qs4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(qs4Var2)) {
                    qs4Var2.getClass();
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
        ss4 ss4Var = this.w;
        uga ugaVar = this.c;
        if (ss4Var != null) {
            z = ((xt4) ugaVar.e).f;
        } else {
            Context context = ss4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((ue0) it.next()).a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xt4) ugaVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        ss4 ss4Var2 = this.w;
        if (ss4Var2 != null) {
            ss4Var2.e.E.remove(this.r);
        }
        ss4 ss4Var3 = this.w;
        if (ss4Var3 != null) {
            ss4Var3.e.y.remove(this.q);
        }
        ss4 ss4Var4 = this.w;
        if (ss4Var4 != null) {
            ss4Var4.e.G.remove(this.s);
        }
        ss4 ss4Var5 = this.w;
        if (ss4Var5 != null) {
            ss4Var5.e.H.remove(this.t);
        }
        ss4 ss4Var6 = this.w;
        if (ss4Var6 != null && this.y == null) {
            xo3 xo3Var = ss4Var6.e.c;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) xo3Var.c;
            nt4 nt4Var = this.u;
            copyOnWriteArrayList.remove(nt4Var);
            if (((HashMap) xo3Var.d).remove(nt4Var) == null) {
                ((Runnable) xo3Var.b).run();
            } else {
                ffc.d();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it2 = this.j.b.iterator();
            while (it2.hasNext()) {
                ((dc1) it2.next()).cancel();
            }
            this.g = null;
        }
        x9 x9Var = this.C;
        if (x9Var != null) {
            x9Var.d.e(x9Var.b);
            x9 x9Var2 = this.D;
            x9Var2.d.e(x9Var2.b);
            x9 x9Var3 = this.E;
            x9Var3.d.e(x9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (qs4 qs4Var : this.c.D()) {
            if (qs4Var != null) {
                qs4Var.V = true;
                if (z) {
                    qs4Var.M.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (qs4 qs4Var : this.c.D()) {
            if (qs4Var != null && z) {
                qs4Var.M.n(true);
            }
        }
    }

    public final void o() {
        ArrayList z = this.c.z();
        int size = z.size();
        int i = 0;
        while (i < size) {
            Object obj = z.get(i);
            i++;
            qs4 qs4Var = (qs4) obj;
            if (qs4Var != null) {
                qs4Var.u();
                qs4Var.M.o();
            }
        }
    }

    public final boolean p() {
        if (this.v >= 1) {
            for (qs4 qs4Var : this.c.D()) {
                if (qs4Var != null) {
                    if (!qs4Var.R ? qs4Var.M.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v >= 1) {
            for (qs4 qs4Var : this.c.D()) {
                if (qs4Var != null && !qs4Var.R) {
                    qs4Var.M.q();
                }
            }
        }
    }

    public final void r(qs4 qs4Var) {
        if (qs4Var != null) {
            if (qs4Var == this.c.w(qs4Var.e)) {
                qs4Var.K.getClass();
                boolean O = O(qs4Var);
                Boolean bool = qs4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    qs4Var.s = Boolean.valueOf(O);
                    vt4 vt4Var = qs4Var.M;
                    vt4Var.h0();
                    vt4Var.r(vt4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (qs4 qs4Var : this.c.D()) {
            if (qs4Var != null && z) {
                qs4Var.M.s(true);
            }
        }
    }

    public final boolean t() {
        if (this.v < 1) {
            return false;
        }
        boolean z = false;
        for (qs4 qs4Var : this.c.D()) {
            if (qs4Var != null && N(qs4Var)) {
                if (!qs4Var.R ? qs4Var.M.t() : false) {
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
        qs4 qs4Var = this.y;
        if (qs4Var != null) {
            sb.append(qs4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            ss4 ss4Var = this.w;
            if (ss4Var != null) {
                sb.append(ss4Var.getClass().getSimpleName());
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
            for (hu4 hu4Var : ((HashMap) this.c.c).values()) {
                if (hu4Var != null) {
                    hu4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((df3) it.next()).c();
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
        String o = bh4.o(str, "    ");
        uga ugaVar = this.c;
        ArrayList arrayList = (ArrayList) ugaVar.b;
        String o2 = bh4.o(str, "    ");
        HashMap hashMap = (HashMap) ugaVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (hu4 hu4Var : hashMap.values()) {
                printWriter.print(str);
                if (hu4Var != null) {
                    qs4 qs4Var = hu4Var.c;
                    printWriter.println(qs4Var);
                    qs4Var.i(o2, fileDescriptor, printWriter, strArr);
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
                qs4 qs4Var2 = (qs4) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(qs4Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                qs4 qs4Var3 = (qs4) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(qs4Var3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                se0 se0Var = (se0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(se0Var.toString());
                se0Var.g(o, printWriter, true);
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
                    Object obj = (rt4) this.a.get(i4);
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
            ((df3) it.next()).c();
        }
    }

    public final void y(rt4 rt4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    bqb.d("FragmentManager has been destroyed");
                    return;
                } else {
                    bqb.d("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (P()) {
                bqb.d("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            if (this.w == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.a.add(rt4Var);
                Z();
            }
        }
    }

    public final void z(boolean z) {
        if (this.b) {
            bqb.d("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                bqb.d("FragmentManager has been destroyed");
                return;
            } else {
                bqb.d("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.c.getLooper()) {
            bqb.d("Must be called from main thread of fragment host");
            return;
        }
        if (!z && P()) {
            bqb.d("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }
}
