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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class uq4 {
    public final oq4 A;
    public final kci B;
    public y9 C;
    public y9 D;
    public y9 E;
    public ArrayDeque F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public ArrayList L;
    public ArrayList M;
    public ArrayList N;
    public xq4 O;
    public final zq3 P;
    public boolean b;
    public ArrayList e;
    public dv7 g;
    public final ArrayList n;
    public final cu3 o;
    public final CopyOnWriteArrayList p;
    public final lq4 q;
    public final lq4 r;
    public final lq4 s;
    public final lq4 t;
    public final nq4 u;
    public int v;
    public up4 w;
    public eyh x;
    public sp4 y;
    public sp4 z;
    public final ArrayList a = new ArrayList();
    public final f8a c = new f8a((byte) 7);
    public ArrayList d = new ArrayList();
    public final kq4 f = new kq4(this);
    public cf0 h = null;
    public boolean i = false;
    public final mq4 j = new mq4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [lq4] */
    /* JADX WARN: Type inference failed for: r0v17, types: [lq4] */
    /* JADX WARN: Type inference failed for: r0v18, types: [lq4] */
    /* JADX WARN: Type inference failed for: r0v19, types: [lq4] */
    public uq4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new cu3(this);
        this.p = new CopyOnWriteArrayList();
        final byte b = 0;
        this.q = new dt2(this) { // from class: lq4
            public final /* synthetic */ uq4 b;

            {
                this.b = this;
            }

            @Override // dt2
            public final void accept(Object obj) {
                byte b2 = b;
                uq4 uq4Var = this.b;
                switch (b2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (uq4Var.M()) {
                            uq4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (uq4Var.M() && num.intValue() == 80) {
                            uq4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        yj7 yj7Var = (yj7) obj;
                        if (uq4Var.M()) {
                            boolean z = yj7Var.a;
                            uq4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        gg8 gg8Var = (gg8) obj;
                        if (uq4Var.M()) {
                            boolean z2 = gg8Var.a;
                            uq4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.r = new dt2(this) { // from class: lq4
            public final /* synthetic */ uq4 b;

            {
                this.b = this;
            }

            @Override // dt2
            public final void accept(Object obj) {
                byte b22 = b2;
                uq4 uq4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (uq4Var.M()) {
                            uq4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (uq4Var.M() && num.intValue() == 80) {
                            uq4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        yj7 yj7Var = (yj7) obj;
                        if (uq4Var.M()) {
                            boolean z = yj7Var.a;
                            uq4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        gg8 gg8Var = (gg8) obj;
                        if (uq4Var.M()) {
                            boolean z2 = gg8Var.a;
                            uq4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.s = new dt2(this) { // from class: lq4
            public final /* synthetic */ uq4 b;

            {
                this.b = this;
            }

            @Override // dt2
            public final void accept(Object obj) {
                byte b22 = b3;
                uq4 uq4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (uq4Var.M()) {
                            uq4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (uq4Var.M() && num.intValue() == 80) {
                            uq4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        yj7 yj7Var = (yj7) obj;
                        if (uq4Var.M()) {
                            boolean z = yj7Var.a;
                            uq4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        gg8 gg8Var = (gg8) obj;
                        if (uq4Var.M()) {
                            boolean z2 = gg8Var.a;
                            uq4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.t = new dt2(this) { // from class: lq4
            public final /* synthetic */ uq4 b;

            {
                this.b = this;
            }

            @Override // dt2
            public final void accept(Object obj) {
                byte b22 = b4;
                uq4 uq4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (uq4Var.M()) {
                            uq4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (uq4Var.M() && num.intValue() == 80) {
                            uq4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        yj7 yj7Var = (yj7) obj;
                        if (uq4Var.M()) {
                            boolean z = yj7Var.a;
                            uq4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        gg8 gg8Var = (gg8) obj;
                        if (uq4Var.M()) {
                            boolean z2 = gg8Var.a;
                            uq4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        this.u = new nq4(this);
        this.v = -1;
        this.A = new oq4(this);
        this.B = new kci((byte) 21);
        this.F = new ArrayDeque();
        this.P = new zq3(this, (byte) 13);
    }

    public static HashSet F(cf0 cf0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < cf0Var.a.size(); i++) {
            sp4 sp4Var = ((kr4) cf0Var.a.get(i)).b;
            if (sp4Var != null && cf0Var.g) {
                hashSet.add(sp4Var);
            }
        }
        return hashSet;
    }

    public static boolean K(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean L(sp4 sp4Var) {
        ArrayList B = sp4Var.P.c.B();
        int size = B.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = B.get(i);
            i++;
            sp4 sp4Var2 = (sp4) obj;
            if (sp4Var2 != null) {
                z = L(sp4Var2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(sp4 sp4Var) {
        if (sp4Var == null) {
            return true;
        }
        if (sp4Var.X) {
            return sp4Var.N == null || N(sp4Var.Q);
        }
        return false;
    }

    public static boolean O(sp4 sp4Var) {
        if (sp4Var == null) {
            return true;
        }
        uq4 uq4Var = sp4Var.N;
        return sp4Var == uq4Var.z && O(uq4Var.y);
    }

    public static void e0(sp4 sp4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + sp4Var);
        }
        if (sp4Var.U) {
            sp4Var.U = false;
            sp4Var.d0 = !sp4Var.d0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        cf0 cf0Var;
        z(z);
        if (!this.i && (cf0Var = this.h) != null) {
            cf0Var.r = false;
            cf0Var.d();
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
                sp4 sp4Var = ((kr4) obj).b;
                if (sp4Var != null) {
                    sp4Var.y = false;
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
                            z2 |= ((rq4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        f8a f8aVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((cf0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(f8aVar.G());
        sp4 sp4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            cf0 cf0Var = (cf0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (booleanValue) {
                z = z4;
                i3 = i6;
                z2 = z5;
                int i7 = 1;
                ArrayList arrayList6 = cf0Var.a;
                int size = arrayList6.size() - 1;
                while (size >= 0) {
                    kr4 kr4Var = (kr4) arrayList6.get(size);
                    int i8 = kr4Var.a;
                    if (i8 != i7) {
                        if (i8 != 3) {
                            switch (i8) {
                                case 8:
                                    sp4Var = null;
                                    break;
                                case 9:
                                    sp4Var = kr4Var.b;
                                    break;
                                case 10:
                                    kr4Var.i = kr4Var.h;
                                    break;
                            }
                            size--;
                            i7 = 1;
                        }
                        arrayList5.add(kr4Var.b);
                        size--;
                        i7 = 1;
                    }
                    arrayList5.remove(kr4Var.b);
                    size--;
                    i7 = 1;
                }
            } else {
                ArrayList arrayList7 = cf0Var.a;
                int i9 = 0;
                while (i9 < arrayList7.size()) {
                    kr4 kr4Var2 = (kr4) arrayList7.get(i9);
                    boolean z6 = z4;
                    int i10 = kr4Var2.a;
                    int i11 = i6;
                    int i12 = 1;
                    if (i10 != 1) {
                        z3 = z5;
                        if (i10 != 2) {
                            if (i10 == 3 || i10 == 6) {
                                arrayList5.remove(kr4Var2.b);
                                sp4 sp4Var2 = kr4Var2.b;
                                if (sp4Var2 == sp4Var) {
                                    arrayList7.add(i9, new kr4(9, sp4Var2));
                                    i9++;
                                    sp4Var = null;
                                }
                            } else if (i10 == 7) {
                                i12 = 1;
                            } else if (i10 == 8) {
                                arrayList7.add(i9, new kr4(9, sp4Var, 0));
                                kr4Var2.c = true;
                                i9++;
                                sp4Var = kr4Var2.b;
                            }
                            i12 = 1;
                        } else {
                            sp4 sp4Var3 = kr4Var2.b;
                            int i13 = sp4Var3.S;
                            int size2 = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size2 >= 0) {
                                int i14 = size2;
                                sp4 sp4Var4 = (sp4) arrayList5.get(size2);
                                if (sp4Var4.S != i13) {
                                    i4 = i13;
                                } else if (sp4Var4 == sp4Var3) {
                                    i4 = i13;
                                    z7 = true;
                                } else {
                                    if (sp4Var4 == sp4Var) {
                                        i4 = i13;
                                        arrayList7.add(i9, new kr4(9, sp4Var4, 0));
                                        i9++;
                                        i5 = 0;
                                        sp4Var = null;
                                    } else {
                                        i4 = i13;
                                        i5 = 0;
                                    }
                                    kr4 kr4Var3 = new kr4(3, sp4Var4, i5);
                                    kr4Var3.d = kr4Var2.d;
                                    kr4Var3.f = kr4Var2.f;
                                    kr4Var3.e = kr4Var2.e;
                                    kr4Var3.g = kr4Var2.g;
                                    arrayList7.add(i9, kr4Var3);
                                    arrayList5.remove(sp4Var4);
                                    i9++;
                                    sp4Var = sp4Var;
                                }
                                size2 = i14 - 1;
                                i13 = i4;
                            }
                            i12 = 1;
                            if (z7) {
                                arrayList7.remove(i9);
                                i9--;
                            } else {
                                kr4Var2.a = 1;
                                kr4Var2.c = true;
                                arrayList5.add(sp4Var3);
                            }
                        }
                        i9 += i12;
                        z4 = z6;
                        i6 = i11;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(kr4Var2.b);
                    i9 += i12;
                    z4 = z6;
                    i6 = i11;
                    z5 = z3;
                }
                z = z4;
                i3 = i6;
                z2 = z5;
            }
            z5 = z2 || cf0Var.g;
            i6 = i3 + 1;
            z4 = z;
        }
        boolean z8 = z4;
        boolean z9 = z5;
        this.N.clear();
        if (!z8 && this.v >= 1) {
            for (int i15 = i; i15 < i2; i15++) {
                ArrayList arrayList8 = ((cf0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    sp4 sp4Var5 = ((kr4) obj).b;
                    if (sp4Var5 != null && sp4Var5.N != null) {
                        f8aVar.e0(g(sp4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            cf0 cf0Var2 = (cf0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                cf0Var2.c(-1);
                uq4 uq4Var = cf0Var2.q;
                ArrayList arrayList9 = cf0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    kr4 kr4Var4 = (kr4) arrayList9.get(size4);
                    sp4 sp4Var6 = kr4Var4.b;
                    if (sp4Var6 != null) {
                        if (sp4Var6.c0 != null) {
                            sp4Var6.j().a = z10;
                        }
                        int i18 = cf0Var2.f;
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
                        if (sp4Var6.c0 != null || c != 0) {
                            sp4Var6.j();
                            sp4Var6.c0.getClass();
                        }
                        sp4Var6.j();
                        sp4Var6.c0.getClass();
                    }
                    switch (kr4Var4.a) {
                        case 1:
                            sp4Var6.M(kr4Var4.d, kr4Var4.e, kr4Var4.f, kr4Var4.g);
                            z10 = true;
                            uq4Var.a0(sp4Var6, true);
                            uq4Var.V(sp4Var6);
                        case 2:
                        default:
                            ig7.h(kr4Var4.a, str2);
                            return;
                        case 3:
                            sp4Var6.M(kr4Var4.d, kr4Var4.e, kr4Var4.f, kr4Var4.g);
                            uq4Var.a(sp4Var6);
                            z10 = true;
                        case 4:
                            sp4Var6.M(kr4Var4.d, kr4Var4.e, kr4Var4.f, kr4Var4.g);
                            uq4Var.getClass();
                            e0(sp4Var6);
                            z10 = true;
                        case 5:
                            sp4Var6.M(kr4Var4.d, kr4Var4.e, kr4Var4.f, kr4Var4.g);
                            uq4Var.a0(sp4Var6, true);
                            uq4Var.J(sp4Var6);
                            z10 = true;
                        case 6:
                            sp4Var6.M(kr4Var4.d, kr4Var4.e, kr4Var4.f, kr4Var4.g);
                            uq4Var.c(sp4Var6);
                            z10 = true;
                        case 7:
                            sp4Var6.M(kr4Var4.d, kr4Var4.e, kr4Var4.f, kr4Var4.g);
                            uq4Var.a0(sp4Var6, true);
                            uq4Var.h(sp4Var6);
                            z10 = true;
                        case 8:
                            uq4Var.c0(null);
                            z10 = true;
                        case 9:
                            uq4Var.c0(sp4Var6);
                            z10 = true;
                        case 10:
                            kr4Var4.i = sp4Var6.g0;
                            uq4Var.b0(sp4Var6, kr4Var4.h);
                            z10 = true;
                    }
                }
            } else {
                cf0Var2.c(1);
                uq4 uq4Var2 = cf0Var2.q;
                ArrayList arrayList10 = cf0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    kr4 kr4Var5 = (kr4) arrayList10.get(i19);
                    sp4 sp4Var7 = kr4Var5.b;
                    if (sp4Var7 != null) {
                        if (sp4Var7.c0 != null) {
                            sp4Var7.j().a = false;
                        }
                        int i20 = cf0Var2.f;
                        if (sp4Var7.c0 != null || i20 != 0) {
                            sp4Var7.j();
                            sp4Var7.c0.getClass();
                        }
                        sp4Var7.j();
                        sp4Var7.c0.getClass();
                    }
                    switch (kr4Var5.a) {
                        case 1:
                            str = str2;
                            sp4Var7.M(kr4Var5.d, kr4Var5.e, kr4Var5.f, kr4Var5.g);
                            uq4Var2.a0(sp4Var7, false);
                            uq4Var2.a(sp4Var7);
                            i19++;
                            str2 = str;
                        case 2:
                        default:
                            ig7.h(kr4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            sp4Var7.M(kr4Var5.d, kr4Var5.e, kr4Var5.f, kr4Var5.g);
                            uq4Var2.V(sp4Var7);
                            i19++;
                            str2 = str;
                        case 4:
                            str = str2;
                            sp4Var7.M(kr4Var5.d, kr4Var5.e, kr4Var5.f, kr4Var5.g);
                            uq4Var2.J(sp4Var7);
                            i19++;
                            str2 = str;
                        case 5:
                            str = str2;
                            sp4Var7.M(kr4Var5.d, kr4Var5.e, kr4Var5.f, kr4Var5.g);
                            uq4Var2.a0(sp4Var7, false);
                            e0(sp4Var7);
                            i19++;
                            str2 = str;
                        case 6:
                            str = str2;
                            sp4Var7.M(kr4Var5.d, kr4Var5.e, kr4Var5.f, kr4Var5.g);
                            uq4Var2.h(sp4Var7);
                            i19++;
                            str2 = str;
                        case 7:
                            str = str2;
                            sp4Var7.M(kr4Var5.d, kr4Var5.e, kr4Var5.f, kr4Var5.g);
                            uq4Var2.a0(sp4Var7, false);
                            uq4Var2.c(sp4Var7);
                            i19++;
                            str2 = str;
                        case 8:
                            uq4Var2.c0(sp4Var7);
                            str = str2;
                            i19++;
                            str2 = str;
                        case 9:
                            uq4Var2.c0(null);
                            str = str2;
                            i19++;
                            str2 = str;
                        case 10:
                            kr4Var5.h = sp4Var7.g0;
                            uq4Var2.b0(sp4Var7, kr4Var5.i);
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
                linkedHashSet.addAll(F((cf0) obj2));
            }
            if (this.h == null) {
                int size7 = arrayList3.size();
                int i22 = 0;
                while (i22 < size7) {
                    Object obj3 = arrayList3.get(i22);
                    i22++;
                    if (obj3 != null) {
                        o7f.e();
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
                        o7f.e();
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
            cf0 cf0Var3 = (cf0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = cf0Var3.a.size() - 1; size9 >= 0; size9--) {
                    sp4 sp4Var8 = ((kr4) cf0Var3.a.get(size9)).b;
                    if (sp4Var8 != null) {
                        g(sp4Var8).j();
                    }
                }
            } else {
                ArrayList arrayList11 = cf0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    sp4 sp4Var9 = ((kr4) obj5).b;
                    if (sp4Var9 != null) {
                        g(sp4Var9).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            tc3 tc3Var = (tc3) it3.next();
            tc3Var.e = booleanValue2;
            synchronized (tc3Var.b) {
                tc3Var.e();
                ArrayList arrayList12 = tc3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    throw null;
                }
            }
            tc3Var.b();
        }
        while (i26 < i2) {
            cf0 cf0Var4 = (cf0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && cf0Var4.s >= 0) {
                cf0Var4.s = -1;
            }
            if (cf0Var4.p != null) {
                for (int i27 = 0; i27 < cf0Var4.p.size(); i27++) {
                    ((Runnable) cf0Var4.p.get(i27)).run();
                }
                cf0Var4.p = null;
            }
            i26++;
        }
        if (!z9 || arrayList3.size() <= 0) {
            return;
        }
        arrayList3.get(0).getClass();
        o7f.e();
    }

    public final sp4 C(int i) {
        f8a f8aVar = this.c;
        ArrayList arrayList = (ArrayList) f8aVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            sp4 sp4Var = (sp4) arrayList.get(size);
            if (sp4Var != null && sp4Var.R == i) {
                return sp4Var;
            }
        }
        for (hr4 hr4Var : ((HashMap) f8aVar.b).values()) {
            if (hr4Var != null) {
                sp4 sp4Var2 = hr4Var.c;
                if (sp4Var2.R == i) {
                    return sp4Var2;
                }
            }
        }
        return null;
    }

    public final sp4 D(String str) {
        f8a f8aVar = this.c;
        ArrayList arrayList = (ArrayList) f8aVar.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            sp4 sp4Var = (sp4) arrayList.get(size);
            if (sp4Var != null && str.equals(sp4Var.T)) {
                return sp4Var;
            }
        }
        for (hr4 hr4Var : ((HashMap) f8aVar.b).values()) {
            if (hr4Var != null) {
                sp4 sp4Var2 = hr4Var.c;
                if (str.equals(sp4Var2.T)) {
                    return sp4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((tc3) it.next()).getClass();
        }
    }

    public final ViewGroup G(sp4 sp4Var) {
        ViewGroup viewGroup = sp4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (sp4Var.S <= 0 || !this.x.c()) {
            return null;
        }
        View b = this.x.b(sp4Var.S);
        if (b instanceof ViewGroup) {
            return (ViewGroup) b;
        }
        return null;
    }

    public final oq4 H() {
        sp4 sp4Var = this.y;
        return sp4Var != null ? sp4Var.N.H() : this.A;
    }

    public final kci I() {
        sp4 sp4Var = this.y;
        return sp4Var != null ? sp4Var.N.I() : this.B;
    }

    public final void J(sp4 sp4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + sp4Var);
        }
        if (sp4Var.U) {
            return;
        }
        sp4Var.U = true;
        sp4Var.d0 = !sp4Var.d0;
        d0(sp4Var);
    }

    public final boolean M() {
        sp4 sp4Var = this.y;
        if (sp4Var == null) {
            return true;
        }
        return sp4Var.t() && this.y.p().M();
    }

    public final boolean P() {
        return this.H || this.I;
    }

    public final void Q(int i, boolean z) {
        up4 up4Var;
        if (this.w == null && i != -1) {
            fce.b("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            f8a f8aVar = this.c;
            HashMap hashMap = (HashMap) f8aVar.b;
            ArrayList arrayList = (ArrayList) f8aVar.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                hr4 hr4Var = (hr4) hashMap.get(((sp4) obj).e);
                if (hr4Var != null) {
                    hr4Var.j();
                }
            }
            for (hr4 hr4Var2 : hashMap.values()) {
                if (hr4Var2 != null) {
                    hr4Var2.j();
                    sp4 sp4Var = hr4Var2.c;
                    if (sp4Var.x && !sp4Var.v()) {
                        f8aVar.g0(hr4Var2);
                    }
                }
            }
            f0();
            if (this.G && (up4Var = this.w) != null && this.v == 7) {
                up4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (sp4 sp4Var : this.c.G()) {
                if (sp4Var != null) {
                    sp4Var.P.R();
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
        sp4 sp4Var = this.z;
        if (sp4Var != null && i < 0 && sp4Var.l().S()) {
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
                    cf0 cf0Var = (cf0) this.d.get(size);
                    if (i < 0 || i != cf0Var.s) {
                        size--;
                    } else if (z) {
                        i3 = size;
                        while (i3 > 0) {
                            cf0 cf0Var2 = (cf0) this.d.get(i3 - 1);
                            if (i < 0 || i != cf0Var2.s) {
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
            arrayList.add((cf0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(sp4 sp4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + sp4Var + " nesting=" + sp4Var.M);
        }
        boolean v = sp4Var.v();
        if (sp4Var.V && v) {
            return;
        }
        f8a f8aVar = this.c;
        synchronized (((ArrayList) f8aVar.a)) {
            ((ArrayList) f8aVar.a).remove(sp4Var);
        }
        sp4Var.w = false;
        if (L(sp4Var)) {
            this.G = true;
        }
        sp4Var.x = true;
        d0(sp4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            fce.b("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((cf0) arrayList.get(i)).o) {
                if (i2 != i) {
                    B(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((cf0) arrayList.get(i2)).o) {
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
        cu3 cu3Var;
        int i;
        int i2;
        Bundle bundle2;
        hr4 hr4Var;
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
        f8a f8aVar = this.c;
        HashMap hashMap2 = (HashMap) f8aVar.c;
        HashMap hashMap3 = (HashMap) f8aVar.b;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        wq4 wq4Var = (wq4) bundle.getParcelable("state");
        if (wq4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = wq4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            cu3Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle v0 = f8aVar.v0((String) obj, null);
            if (v0 != null) {
                sp4 sp4Var = (sp4) this.O.b.get(((gr4) v0.getParcelable("state")).b);
                if (sp4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + sp4Var);
                    } else {
                        i2 = 2;
                    }
                    hr4Var = new hr4(cu3Var, f8aVar, sp4Var, v0);
                    bundle2 = v0;
                } else {
                    i2 = 2;
                    bundle2 = v0;
                    hr4Var = new hr4(this.o, this.c, this.w.b.getClassLoader(), H(), v0);
                }
                sp4 sp4Var2 = hr4Var.c;
                sp4Var2.b = bundle2;
                sp4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + sp4Var2.e + "): " + sp4Var2);
                }
                hr4Var.l(this.w.b.getClassLoader());
                f8aVar.e0(hr4Var);
                hr4Var.e = this.v;
            }
        }
        xq4 xq4Var = this.O;
        xq4Var.getClass();
        ArrayList arrayList2 = new ArrayList(xq4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            sp4 sp4Var3 = (sp4) obj2;
            if (hashMap3.get(sp4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + sp4Var3 + " that was not found in the set of active Fragments " + wq4Var.a);
                }
                this.O.f(sp4Var3);
                sp4Var3.N = this;
                hr4 hr4Var2 = new hr4(cu3Var, f8aVar, sp4Var3);
                hr4Var2.e = 1;
                hr4Var2.j();
                sp4Var3.x = true;
                hr4Var2.j();
            }
        }
        ArrayList arrayList3 = wq4Var.b;
        ((ArrayList) f8aVar.a).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                sp4 s = f8aVar.s(str3);
                if (s == null) {
                    fce.b(tm6.p("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (K(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + s);
                }
                f8aVar.e(s);
            }
        }
        if (wq4Var.c != null) {
            this.d = new ArrayList(wq4Var.c.length);
            int i6 = 0;
            while (true) {
                df0[] df0VarArr = wq4Var.c;
                if (i6 >= df0VarArr.length) {
                    break;
                }
                df0 df0Var = df0VarArr[i6];
                ArrayList arrayList4 = df0Var.b;
                cf0 cf0Var = new cf0(this);
                int[] iArr = df0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    kr4 kr4Var = new kr4();
                    int i9 = i7 + 1;
                    kr4Var.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + cf0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    kr4Var.h = i46.values()[df0Var.c[i8]];
                    kr4Var.i = i46.values()[df0Var.d[i8]];
                    int i10 = i7 + 2;
                    kr4Var.c = iArr[i9] != 0;
                    int i11 = iArr[i10];
                    kr4Var.d = i11;
                    int i12 = iArr[i7 + 3];
                    kr4Var.e = i12;
                    int i13 = i7 + 5;
                    int i14 = iArr[i7 + 4];
                    kr4Var.f = i14;
                    i7 += 6;
                    int[] iArr2 = iArr;
                    int i15 = iArr2[i13];
                    kr4Var.g = i15;
                    cf0Var.b = i11;
                    cf0Var.c = i12;
                    cf0Var.d = i14;
                    cf0Var.e = i15;
                    cf0Var.b(kr4Var);
                    i8++;
                    iArr = iArr2;
                }
                cf0Var.f = df0Var.e;
                cf0Var.h = df0Var.f;
                cf0Var.g = true;
                cf0Var.i = df0Var.n;
                cf0Var.j = df0Var.r;
                cf0Var.k = df0Var.s;
                cf0Var.l = df0Var.w;
                cf0Var.m = df0Var.x;
                cf0Var.n = df0Var.y;
                cf0Var.o = df0Var.H;
                cf0Var.s = df0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((kr4) cf0Var.a.get(i16)).b = f8aVar.s(str4);
                    }
                }
                cf0Var.c(1);
                if (K(2)) {
                    StringBuilder m = dja.m(i6, "restoreAllState: back stack #", " (index ");
                    m.append(cf0Var.s);
                    m.append("): ");
                    m.append(cf0Var);
                    Log.v("FragmentManager", m.toString());
                    PrintWriter printWriter = new PrintWriter(new bg6());
                    cf0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(cf0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(wq4Var.d);
        String str5 = wq4Var.e;
        if (str5 != null) {
            sp4 s2 = f8aVar.s(str5);
            this.z = s2;
            r(s2);
        }
        ArrayList arrayList5 = wq4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (ef0) wq4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(wq4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        df0[] df0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        f8a f8aVar = this.c;
        f8aVar.getClass();
        HashMap hashMap = (HashMap) f8aVar.b;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            hr4 hr4Var = (hr4) it.next();
            if (hr4Var != null) {
                sp4 sp4Var = hr4Var.c;
                String str = sp4Var.e;
                Bundle bundle3 = new Bundle();
                sp4 sp4Var2 = hr4Var.c;
                if (sp4Var2.a == -1 && (bundle = sp4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new gr4(sp4Var2));
                if (sp4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    sp4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    hr4Var.a.t(sp4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    sp4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = sp4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = sp4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = sp4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = sp4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                f8aVar.v0(str, bundle3);
                arrayList2.add(sp4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + sp4Var + ": " + sp4Var.b);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.c.c;
        if (!hashMap2.isEmpty()) {
            f8a f8aVar2 = this.c;
            synchronized (((ArrayList) f8aVar2.a)) {
                if (((ArrayList) f8aVar2.a).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) f8aVar2.a).size());
                    ArrayList arrayList3 = (ArrayList) f8aVar2.a;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        sp4 sp4Var3 = (sp4) obj;
                        arrayList.add(sp4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + sp4Var3.e + "): " + sp4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                df0VarArr = new df0[size2];
                for (i = 0; i < size2; i++) {
                    df0VarArr[i] = new df0((cf0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder m = dja.m(i, "saveAllState: adding back stack #", ": ");
                        m.append(this.d.get(i));
                        Log.v("FragmentManager", m.toString());
                    }
                }
            } else {
                df0VarArr = null;
            }
            wq4 wq4Var = new wq4();
            wq4Var.e = null;
            ArrayList arrayList4 = new ArrayList();
            wq4Var.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            wq4Var.h = arrayList5;
            wq4Var.a = arrayList2;
            wq4Var.b = arrayList;
            wq4Var.c = df0VarArr;
            wq4Var.d = this.k.get();
            sp4 sp4Var4 = this.z;
            if (sp4Var4 != null) {
                wq4Var.e = sp4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            wq4Var.n = new ArrayList(this.F);
            bundle2.putParcelable("state", wq4Var);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(b50.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(b50.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final hr4 a(sp4 sp4Var) {
        String str = sp4Var.f0;
        if (str != null) {
            jr4.c(sp4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + sp4Var);
        }
        hr4 g = g(sp4Var);
        sp4Var.N = this;
        f8a f8aVar = this.c;
        f8aVar.e0(g);
        if (!sp4Var.V) {
            f8aVar.e(sp4Var);
            sp4Var.x = false;
            sp4Var.d0 = false;
            if (L(sp4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(sp4 sp4Var, boolean z) {
        ViewGroup G = G(sp4Var);
        if (G == null || !(G instanceof wp4)) {
            return;
        }
        ((wp4) G).setDrawDisappearingViewsLast(!z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(up4 up4Var, eyh eyhVar, sp4 sp4Var) {
        xq4 xq4Var;
        if (this.w != null) {
            fce.b("Already attached");
            return;
        }
        this.w = up4Var;
        this.x = eyhVar;
        this.y = sp4Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (sp4Var != 0) {
            copyOnWriteArrayList.add(new pq4(sp4Var));
        } else if (up4Var != null) {
            copyOnWriteArrayList.add(up4Var);
        }
        if (this.y != null) {
            h0();
        }
        if (up4Var != null) {
            dv7 p = up4Var.e.p();
            this.g = p;
            up4 up4Var2 = sp4Var != 0 ? sp4Var : up4Var;
            p.getClass();
            mq4 mq4Var = this.j;
            mq4Var.getClass();
            t46 m = up4Var2.m();
            if (m.b != i46.a) {
                mq4Var.b.add(new bv7(p, m, mq4Var));
                p.c();
                mq4Var.c = new qz2(0, p, dv7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
            }
        }
        if (sp4Var != 0) {
            xq4 xq4Var2 = sp4Var.N.O;
            HashMap hashMap = xq4Var2.c;
            xq4Var = (xq4) hashMap.get(sp4Var.e);
            if (xq4Var == null) {
                xq4Var = new xq4(xq4Var2.e);
                hashMap.put(sp4Var.e, xq4Var);
            }
            this.O = xq4Var;
        } else if (up4Var != null) {
            xq4Var = (xq4) new pqf(up4Var.e.f(), xq4.h).a(xq4.class);
            this.O = xq4Var;
        } else {
            xq4Var = new xq4(false);
            this.O = xq4Var;
        }
        xq4Var.g = P();
        this.c.d = this.O;
        up4 up4Var3 = this.w;
        if (up4Var3 != null && sp4Var == 0) {
            cq g = up4Var3.g();
            g.f("android:support:fragments", new sp2(this, (byte) 2));
            Bundle c = g.c("android:support:fragments");
            if (c != null) {
                X(c);
            }
        }
        up4 up4Var4 = this.w;
        if (up4Var4 != null) {
            up2 up2Var = up4Var4.e.x;
            String concat = "FragmentManager:".concat(sp4Var != 0 ? b50.k(new StringBuilder(), sp4Var.e, ":") : "");
            this.C = up2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new ya3((Object) this, (byte) 9));
            this.D = up2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new o53((Object) this, (byte) 12));
            this.E = up2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new kg4(this));
        }
        up4 up4Var5 = this.w;
        if (up4Var5 != null) {
            up4Var5.e.o(this.q);
        }
        up4 up4Var6 = this.w;
        if (up4Var6 != null) {
            up4Var6.e.H.add(this.r);
        }
        up4 up4Var7 = this.w;
        if (up4Var7 != null) {
            up4Var7.e.J.add(this.s);
        }
        up4 up4Var8 = this.w;
        if (up4Var8 != null) {
            up4Var8.e.K.add(this.t);
        }
        up4 up4Var9 = this.w;
        if (up4Var9 == null || sp4Var != 0) {
            return;
        }
        lu6 lu6Var = up4Var9.e.c;
        ((CopyOnWriteArrayList) lu6Var.c).add(this.u);
        ((Runnable) lu6Var.b).run();
    }

    public final void b0(sp4 sp4Var, i46 i46Var) {
        if (sp4Var == this.c.s(sp4Var.e) && (sp4Var.O == null || sp4Var.N == this)) {
            sp4Var.g0 = i46Var;
        } else {
            nw1.e("Fragment ", sp4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(sp4 sp4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + sp4Var);
        }
        if (sp4Var.V) {
            sp4Var.V = false;
            if (sp4Var.w) {
                return;
            }
            this.c.e(sp4Var);
            if (K(2)) {
                Log.v("FragmentManager", "add from attach: " + sp4Var);
            }
            if (L(sp4Var)) {
                this.G = true;
            }
        }
    }

    public final void c0(sp4 sp4Var) {
        if (sp4Var != null) {
            if (sp4Var != this.c.s(sp4Var.e) || (sp4Var.O != null && sp4Var.N != this)) {
                nw1.e("Fragment ", sp4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        sp4 sp4Var2 = this.z;
        this.z = sp4Var;
        r(sp4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(sp4 sp4Var) {
        ViewGroup G = G(sp4Var);
        if (G != null) {
            rp4 rp4Var = sp4Var.c0;
            if ((rp4Var == null ? 0 : rp4Var.e) + (rp4Var == null ? 0 : rp4Var.d) + (rp4Var == null ? 0 : rp4Var.c) + (rp4Var == null ? 0 : rp4Var.b) > 0) {
                if (G.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    G.setTag(R.id.visible_removing_fragment_view_tag, sp4Var);
                }
                sp4 sp4Var2 = (sp4) G.getTag(R.id.visible_removing_fragment_view_tag);
                rp4 rp4Var2 = sp4Var.c0;
                boolean z = rp4Var2 != null ? rp4Var2.a : false;
                if (sp4Var2.c0 != null) {
                    sp4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        tc3 tc3Var;
        HashSet hashSet = new HashSet();
        ArrayList A = this.c.A();
        int size = A.size();
        int i = 0;
        while (i < size) {
            Object obj = A.get(i);
            i++;
            ViewGroup viewGroup = ((hr4) obj).c.Z;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof tc3) {
                    tc3Var = (tc3) tag;
                } else {
                    tc3Var = new tc3(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, tc3Var);
                }
                hashSet.add(tc3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        tc3 tc3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((cf0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                sp4 sp4Var = ((kr4) obj).b;
                if (sp4Var != null && (viewGroup = sp4Var.Z) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                    if (tag instanceof tc3) {
                        tc3Var = (tc3) tag;
                    } else {
                        tc3Var = new tc3(viewGroup);
                        viewGroup.setTag(R.id.special_effects_controller_view_tag, tc3Var);
                    }
                    hashSet.add(tc3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList A = this.c.A();
        int size = A.size();
        int i = 0;
        while (i < size) {
            Object obj = A.get(i);
            i++;
            hr4 hr4Var = (hr4) obj;
            sp4 sp4Var = hr4Var.c;
            if (sp4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    sp4Var.a0 = false;
                    hr4Var.j();
                }
            }
        }
    }

    public final hr4 g(sp4 sp4Var) {
        String str = sp4Var.e;
        f8a f8aVar = this.c;
        hr4 hr4Var = (hr4) ((HashMap) f8aVar.b).get(str);
        if (hr4Var != null) {
            return hr4Var;
        }
        hr4 hr4Var2 = new hr4(this.o, f8aVar, sp4Var);
        hr4Var2.l(this.w.b.getClassLoader());
        hr4Var2.e = this.v;
        return hr4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new bg6());
        up4 up4Var = this.w;
        if (up4Var == null) {
            try {
                w("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            up4Var.e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void h(sp4 sp4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + sp4Var);
        }
        if (sp4Var.V) {
            return;
        }
        sp4Var.V = true;
        if (sp4Var.w) {
            if (K(2)) {
                Log.v("FragmentManager", "remove from detach: " + sp4Var);
            }
            f8a f8aVar = this.c;
            synchronized (((ArrayList) f8aVar.a)) {
                ((ArrayList) f8aVar.a).remove(sp4Var);
            }
            sp4Var.w = false;
            if (L(sp4Var)) {
                this.G = true;
            }
            d0(sp4Var);
        }
    }

    public final void h0() {
        synchronized (this.a) {
            if (!this.a.isEmpty()) {
                mq4 mq4Var = this.j;
                mq4Var.a = true;
                ls4 ls4Var = mq4Var.c;
                if (ls4Var != null) {
                    ls4Var.invoke();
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
            mq4 mq4Var2 = this.j;
            mq4Var2.a = z;
            ls4 ls4Var2 = mq4Var2.c;
            if (ls4Var2 != null) {
                ls4Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (sp4 sp4Var : this.c.G()) {
            if (sp4Var != null) {
                sp4Var.onConfigurationChanged(configuration);
                if (z) {
                    sp4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        if (this.v >= 1) {
            for (sp4 sp4Var : this.c.G()) {
                if (sp4Var != null) {
                    if (!sp4Var.U ? sp4Var.P.j() : false) {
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
        for (sp4 sp4Var : this.c.G()) {
            if (sp4Var != null && N(sp4Var)) {
                if (!sp4Var.U ? sp4Var.P.k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(sp4Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                sp4 sp4Var2 = (sp4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(sp4Var2)) {
                    sp4Var2.getClass();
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
        up4 up4Var = this.w;
        f8a f8aVar = this.c;
        if (up4Var != null) {
            z = ((xq4) f8aVar.d).f;
        } else {
            Context context = up4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((ef0) it.next()).a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((xq4) f8aVar.d).d((String) obj, false);
                }
            }
        }
        u(-1);
        up4 up4Var2 = this.w;
        if (up4Var2 != null) {
            up4Var2.e.H.remove(this.r);
        }
        up4 up4Var3 = this.w;
        if (up4Var3 != null) {
            up4Var3.e.y.remove(this.q);
        }
        up4 up4Var4 = this.w;
        if (up4Var4 != null) {
            up4Var4.e.J.remove(this.s);
        }
        up4 up4Var5 = this.w;
        if (up4Var5 != null) {
            up4Var5.e.K.remove(this.t);
        }
        up4 up4Var6 = this.w;
        if (up4Var6 != null && this.y == null) {
            lu6 lu6Var = up4Var6.e.c;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) lu6Var.c;
            nq4 nq4Var = this.u;
            copyOnWriteArrayList.remove(nq4Var);
            if (((HashMap) lu6Var.d).remove(nq4Var) == null) {
                ((Runnable) lu6Var.b).run();
            } else {
                o7f.e();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it2 = this.j.b.iterator();
            while (it2.hasNext()) {
                ((ob1) it2.next()).cancel();
            }
            this.g = null;
        }
        y9 y9Var = this.C;
        if (y9Var != null) {
            y9Var.d.e(y9Var.b);
            y9 y9Var2 = this.D;
            y9Var2.d.e(y9Var2.b);
            y9 y9Var3 = this.E;
            y9Var3.d.e(y9Var3.b);
        }
    }

    public final void m(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (sp4 sp4Var : this.c.G()) {
            if (sp4Var != null) {
                sp4Var.Y = true;
                if (z) {
                    sp4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (sp4 sp4Var : this.c.G()) {
            if (sp4Var != null && z) {
                sp4Var.P.n(true);
            }
        }
    }

    public final void o() {
        ArrayList B = this.c.B();
        int size = B.size();
        int i = 0;
        while (i < size) {
            Object obj = B.get(i);
            i++;
            sp4 sp4Var = (sp4) obj;
            if (sp4Var != null) {
                sp4Var.u();
                sp4Var.P.o();
            }
        }
    }

    public final boolean p() {
        if (this.v >= 1) {
            for (sp4 sp4Var : this.c.G()) {
                if (sp4Var != null) {
                    if (!sp4Var.U ? sp4Var.P.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v >= 1) {
            for (sp4 sp4Var : this.c.G()) {
                if (sp4Var != null && !sp4Var.U) {
                    sp4Var.P.q();
                }
            }
        }
    }

    public final void r(sp4 sp4Var) {
        if (sp4Var != null) {
            if (sp4Var == this.c.s(sp4Var.e)) {
                sp4Var.N.getClass();
                boolean O = O(sp4Var);
                Boolean bool = sp4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    sp4Var.s = Boolean.valueOf(O);
                    vq4 vq4Var = sp4Var.P;
                    vq4Var.h0();
                    vq4Var.r(vq4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (sp4 sp4Var : this.c.G()) {
            if (sp4Var != null && z) {
                sp4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        if (this.v < 1) {
            return false;
        }
        boolean z = false;
        for (sp4 sp4Var : this.c.G()) {
            if (sp4Var != null && N(sp4Var)) {
                if (!sp4Var.U ? sp4Var.P.t() : false) {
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
        sp4 sp4Var = this.y;
        if (sp4Var != null) {
            sb.append(sp4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            up4 up4Var = this.w;
            if (up4Var != null) {
                sb.append(up4Var.getClass().getSimpleName());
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
            for (hr4 hr4Var : ((HashMap) this.c.b).values()) {
                if (hr4Var != null) {
                    hr4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((tc3) it.next()).c();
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
        String r = vd4.r(str, "    ");
        f8a f8aVar = this.c;
        ArrayList arrayList = (ArrayList) f8aVar.a;
        String r2 = vd4.r(str, "    ");
        HashMap hashMap = (HashMap) f8aVar.b;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (hr4 hr4Var : hashMap.values()) {
                printWriter.print(str);
                if (hr4Var != null) {
                    sp4 sp4Var = hr4Var.c;
                    printWriter.println(sp4Var);
                    sp4Var.i(r2, fileDescriptor, printWriter, strArr);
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
                sp4 sp4Var2 = (sp4) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(sp4Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                sp4 sp4Var3 = (sp4) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(sp4Var3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                cf0 cf0Var = (cf0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(cf0Var.toString());
                cf0Var.g(r, printWriter, true);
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
                    Object obj = (rq4) this.a.get(i4);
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
            ((tc3) it.next()).c();
        }
    }

    public final void y(rq4 rq4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    fce.b("FragmentManager has been destroyed");
                    return;
                } else {
                    fce.b("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (P()) {
                fce.b("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            if (this.w == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.a.add(rq4Var);
                Z();
            }
        }
    }

    public final void z(boolean z) {
        if (this.b) {
            fce.b("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                fce.b("FragmentManager has been destroyed");
                return;
            } else {
                fce.b("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.c.getLooper()) {
            fce.b("Must be called from main thread of fragment host");
            return;
        }
        if (!z && P()) {
            fce.b("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }
}
