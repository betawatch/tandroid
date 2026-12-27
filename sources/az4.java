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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class az4 {
    public final uy4 A;
    public final qr5 B;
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
    public dz4 O;
    public final t04 P;
    public boolean b;
    public ArrayList e;
    public d78 g;
    public final ArrayList n;
    public final ts4 o;
    public final CopyOnWriteArrayList p;
    public final ry4 q;
    public final ry4 r;
    public final ry4 s;
    public final ry4 t;
    public final ty4 u;
    public int v;
    public zx4 w;
    public vtg x;
    public xx4 y;
    public xx4 z;
    public final ArrayList a = new ArrayList();
    public final jqa c = new jqa((byte) 6);
    public ArrayList d = new ArrayList();
    public final qy4 f = new qy4(this);
    public cg0 h = null;
    public boolean i = false;
    public final sy4 j = new sy4(this);
    public final AtomicInteger k = new AtomicInteger();
    public final Map l = DesugarCollections.synchronizedMap(new HashMap());
    public final Map m = DesugarCollections.synchronizedMap(new HashMap());

    /* JADX WARN: Type inference failed for: r0v16, types: [ry4] */
    /* JADX WARN: Type inference failed for: r0v17, types: [ry4] */
    /* JADX WARN: Type inference failed for: r0v18, types: [ry4] */
    /* JADX WARN: Type inference failed for: r0v19, types: [ry4] */
    public az4() {
        DesugarCollections.synchronizedMap(new HashMap());
        this.n = new ArrayList();
        this.o = new ts4(this);
        this.p = new CopyOnWriteArrayList();
        final byte b = 0;
        this.q = new fy2(this) { // from class: ry4
            public final /* synthetic */ az4 b;

            {
                this.b = this;
            }

            @Override // fy2
            public final void accept(Object obj) {
                byte b2 = b;
                az4 az4Var = this.b;
                switch (b2) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (az4Var.M()) {
                            az4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (az4Var.M() && num.intValue() == 80) {
                            az4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        ew7 ew7Var = (ew7) obj;
                        if (az4Var.M()) {
                            boolean z = ew7Var.a;
                            az4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        mt8 mt8Var = (mt8) obj;
                        if (az4Var.M()) {
                            boolean z2 = mt8Var.a;
                            az4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.r = new fy2(this) { // from class: ry4
            public final /* synthetic */ az4 b;

            {
                this.b = this;
            }

            @Override // fy2
            public final void accept(Object obj) {
                byte b22 = b2;
                az4 az4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (az4Var.M()) {
                            az4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (az4Var.M() && num.intValue() == 80) {
                            az4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        ew7 ew7Var = (ew7) obj;
                        if (az4Var.M()) {
                            boolean z = ew7Var.a;
                            az4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        mt8 mt8Var = (mt8) obj;
                        if (az4Var.M()) {
                            boolean z2 = mt8Var.a;
                            az4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b3 = 2;
        this.s = new fy2(this) { // from class: ry4
            public final /* synthetic */ az4 b;

            {
                this.b = this;
            }

            @Override // fy2
            public final void accept(Object obj) {
                byte b22 = b3;
                az4 az4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (az4Var.M()) {
                            az4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (az4Var.M() && num.intValue() == 80) {
                            az4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        ew7 ew7Var = (ew7) obj;
                        if (az4Var.M()) {
                            boolean z = ew7Var.a;
                            az4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        mt8 mt8Var = (mt8) obj;
                        if (az4Var.M()) {
                            boolean z2 = mt8Var.a;
                            az4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        final byte b4 = 3;
        this.t = new fy2(this) { // from class: ry4
            public final /* synthetic */ az4 b;

            {
                this.b = this;
            }

            @Override // fy2
            public final void accept(Object obj) {
                byte b22 = b4;
                az4 az4Var = this.b;
                switch (b22) {
                    case 0:
                        Configuration configuration = (Configuration) obj;
                        if (az4Var.M()) {
                            az4Var.i(false, configuration);
                            break;
                        }
                        break;
                    case 1:
                        Integer num = (Integer) obj;
                        if (az4Var.M() && num.intValue() == 80) {
                            az4Var.m(false);
                            break;
                        }
                        break;
                    case 2:
                        ew7 ew7Var = (ew7) obj;
                        if (az4Var.M()) {
                            boolean z = ew7Var.a;
                            az4Var.n(false);
                            break;
                        }
                        break;
                    default:
                        mt8 mt8Var = (mt8) obj;
                        if (az4Var.M()) {
                            boolean z2 = mt8Var.a;
                            az4Var.s(false);
                            break;
                        }
                        break;
                }
            }
        };
        this.u = new ty4(this);
        this.v = -1;
        this.A = new uy4(this);
        this.B = new qr5();
        this.F = new ArrayDeque();
        this.P = new t04(this, (byte) 10);
    }

    public static HashSet F(cg0 cg0Var) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < cg0Var.a.size(); i++) {
            xx4 xx4Var = ((qz4) cg0Var.a.get(i)).b;
            if (xx4Var != null && cg0Var.g) {
                hashSet.add(xx4Var);
            }
        }
        return hashSet;
    }

    public static boolean K(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean L(xx4 xx4Var) {
        ArrayList s = xx4Var.P.c.s();
        int size = s.size();
        boolean z = false;
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            xx4 xx4Var2 = (xx4) obj;
            if (xx4Var2 != null) {
                z = L(xx4Var2);
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public static boolean N(xx4 xx4Var) {
        if (xx4Var == null) {
            return true;
        }
        if (xx4Var.X) {
            return xx4Var.N == null || N(xx4Var.Q);
        }
        return false;
    }

    public static boolean O(xx4 xx4Var) {
        if (xx4Var == null) {
            return true;
        }
        az4 az4Var = xx4Var.N;
        return xx4Var == az4Var.z && O(az4Var.y);
    }

    public static void e0(xx4 xx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "show: " + xx4Var);
        }
        if (xx4Var.U) {
            xx4Var.U = false;
            xx4Var.d0 = !xx4Var.d0;
        }
    }

    public final boolean A(boolean z) {
        boolean z2;
        cg0 cg0Var;
        z(z);
        if (!this.i && (cg0Var = this.h) != null) {
            cg0Var.r = false;
            cg0Var.d();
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
                xx4 xx4Var = ((qz4) obj).b;
                if (xx4Var != null) {
                    xx4Var.y = false;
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
                            z2 |= ((xy4) this.a.get(i2)).a(arrayList2, arrayList3);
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
        jqa jqaVar = this.c;
        ArrayList arrayList3 = this.n;
        boolean z4 = ((cg0) arrayList.get(i)).o;
        ArrayList arrayList4 = this.N;
        if (arrayList4 == null) {
            this.N = new ArrayList();
        } else {
            arrayList4.clear();
        }
        this.N.addAll(jqaVar.t());
        xx4 xx4Var = this.z;
        int i6 = i;
        boolean z5 = false;
        while (i6 < i2) {
            cg0 cg0Var = (cg0) arrayList.get(i6);
            boolean booleanValue = ((Boolean) arrayList2.get(i6)).booleanValue();
            ArrayList arrayList5 = this.N;
            if (booleanValue) {
                z = z4;
                i3 = i6;
                z2 = z5;
                int i7 = 1;
                ArrayList arrayList6 = cg0Var.a;
                int size = arrayList6.size() - 1;
                while (size >= 0) {
                    qz4 qz4Var = (qz4) arrayList6.get(size);
                    int i8 = qz4Var.a;
                    if (i8 != i7) {
                        if (i8 != 3) {
                            switch (i8) {
                                case 8:
                                    xx4Var = null;
                                    break;
                                case 9:
                                    xx4Var = qz4Var.b;
                                    break;
                                case 10:
                                    qz4Var.i = qz4Var.h;
                                    break;
                            }
                            size--;
                            i7 = 1;
                        }
                        arrayList5.add(qz4Var.b);
                        size--;
                        i7 = 1;
                    }
                    arrayList5.remove(qz4Var.b);
                    size--;
                    i7 = 1;
                }
            } else {
                ArrayList arrayList7 = cg0Var.a;
                int i9 = 0;
                while (i9 < arrayList7.size()) {
                    qz4 qz4Var2 = (qz4) arrayList7.get(i9);
                    boolean z6 = z4;
                    int i10 = qz4Var2.a;
                    int i11 = i6;
                    int i12 = 1;
                    if (i10 != 1) {
                        z3 = z5;
                        if (i10 != 2) {
                            if (i10 == 3 || i10 == 6) {
                                arrayList5.remove(qz4Var2.b);
                                xx4 xx4Var2 = qz4Var2.b;
                                if (xx4Var2 == xx4Var) {
                                    arrayList7.add(i9, new qz4(9, xx4Var2));
                                    i9++;
                                    xx4Var = null;
                                }
                            } else if (i10 == 7) {
                                i12 = 1;
                            } else if (i10 == 8) {
                                arrayList7.add(i9, new qz4(9, xx4Var, 0));
                                qz4Var2.c = true;
                                i9++;
                                xx4Var = qz4Var2.b;
                            }
                            i12 = 1;
                        } else {
                            xx4 xx4Var3 = qz4Var2.b;
                            int i13 = xx4Var3.S;
                            int size2 = arrayList5.size() - 1;
                            boolean z7 = false;
                            while (size2 >= 0) {
                                int i14 = size2;
                                xx4 xx4Var4 = (xx4) arrayList5.get(size2);
                                if (xx4Var4.S != i13) {
                                    i4 = i13;
                                } else if (xx4Var4 == xx4Var3) {
                                    i4 = i13;
                                    z7 = true;
                                } else {
                                    if (xx4Var4 == xx4Var) {
                                        i4 = i13;
                                        arrayList7.add(i9, new qz4(9, xx4Var4, 0));
                                        i9++;
                                        i5 = 0;
                                        xx4Var = null;
                                    } else {
                                        i4 = i13;
                                        i5 = 0;
                                    }
                                    qz4 qz4Var3 = new qz4(3, xx4Var4, i5);
                                    qz4Var3.d = qz4Var2.d;
                                    qz4Var3.f = qz4Var2.f;
                                    qz4Var3.e = qz4Var2.e;
                                    qz4Var3.g = qz4Var2.g;
                                    arrayList7.add(i9, qz4Var3);
                                    arrayList5.remove(xx4Var4);
                                    i9++;
                                    xx4Var = xx4Var;
                                }
                                size2 = i14 - 1;
                                i13 = i4;
                            }
                            i12 = 1;
                            if (z7) {
                                arrayList7.remove(i9);
                                i9--;
                            } else {
                                qz4Var2.a = 1;
                                qz4Var2.c = true;
                                arrayList5.add(xx4Var3);
                            }
                        }
                        i9 += i12;
                        z4 = z6;
                        i6 = i11;
                        z5 = z3;
                    } else {
                        z3 = z5;
                    }
                    arrayList5.add(qz4Var2.b);
                    i9 += i12;
                    z4 = z6;
                    i6 = i11;
                    z5 = z3;
                }
                z = z4;
                i3 = i6;
                z2 = z5;
            }
            z5 = z2 || cg0Var.g;
            i6 = i3 + 1;
            z4 = z;
        }
        boolean z8 = z4;
        boolean z9 = z5;
        this.N.clear();
        if (!z8 && this.v >= 1) {
            for (int i15 = i; i15 < i2; i15++) {
                ArrayList arrayList8 = ((cg0) arrayList.get(i15)).a;
                int size3 = arrayList8.size();
                int i16 = 0;
                while (i16 < size3) {
                    Object obj = arrayList8.get(i16);
                    i16++;
                    xx4 xx4Var5 = ((qz4) obj).b;
                    if (xx4Var5 != null && xx4Var5.N != null) {
                        jqaVar.y(g(xx4Var5));
                    }
                }
            }
        }
        String str2 = "Unknown cmd: ";
        int i17 = i;
        while (i17 < i2) {
            cg0 cg0Var2 = (cg0) arrayList.get(i17);
            if (((Boolean) arrayList2.get(i17)).booleanValue()) {
                cg0Var2.c(-1);
                az4 az4Var = cg0Var2.q;
                ArrayList arrayList9 = cg0Var2.a;
                boolean z10 = true;
                for (int size4 = arrayList9.size() - 1; size4 >= 0; size4--) {
                    qz4 qz4Var4 = (qz4) arrayList9.get(size4);
                    xx4 xx4Var6 = qz4Var4.b;
                    if (xx4Var6 != null) {
                        if (xx4Var6.c0 != null) {
                            xx4Var6.j().a = z10;
                        }
                        int i18 = cg0Var2.f;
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
                        if (xx4Var6.c0 != null || c != 0) {
                            xx4Var6.j();
                            xx4Var6.c0.getClass();
                        }
                        xx4Var6.j();
                        xx4Var6.c0.getClass();
                    }
                    switch (qz4Var4.a) {
                        case 1:
                            xx4Var6.M(qz4Var4.d, qz4Var4.e, qz4Var4.f, qz4Var4.g);
                            z10 = true;
                            az4Var.a0(xx4Var6, true);
                            az4Var.V(xx4Var6);
                        case 2:
                        default:
                            ns7.i(qz4Var4.a, str2);
                            return;
                        case 3:
                            xx4Var6.M(qz4Var4.d, qz4Var4.e, qz4Var4.f, qz4Var4.g);
                            az4Var.a(xx4Var6);
                            z10 = true;
                        case 4:
                            xx4Var6.M(qz4Var4.d, qz4Var4.e, qz4Var4.f, qz4Var4.g);
                            az4Var.getClass();
                            e0(xx4Var6);
                            z10 = true;
                        case 5:
                            xx4Var6.M(qz4Var4.d, qz4Var4.e, qz4Var4.f, qz4Var4.g);
                            az4Var.a0(xx4Var6, true);
                            az4Var.J(xx4Var6);
                            z10 = true;
                        case 6:
                            xx4Var6.M(qz4Var4.d, qz4Var4.e, qz4Var4.f, qz4Var4.g);
                            az4Var.c(xx4Var6);
                            z10 = true;
                        case 7:
                            xx4Var6.M(qz4Var4.d, qz4Var4.e, qz4Var4.f, qz4Var4.g);
                            az4Var.a0(xx4Var6, true);
                            az4Var.h(xx4Var6);
                            z10 = true;
                        case 8:
                            az4Var.c0(null);
                            z10 = true;
                        case 9:
                            az4Var.c0(xx4Var6);
                            z10 = true;
                        case 10:
                            qz4Var4.i = xx4Var6.g0;
                            az4Var.b0(xx4Var6, qz4Var4.h);
                            z10 = true;
                    }
                }
            } else {
                cg0Var2.c(1);
                az4 az4Var2 = cg0Var2.q;
                ArrayList arrayList10 = cg0Var2.a;
                int size5 = arrayList10.size();
                int i19 = 0;
                while (i19 < size5) {
                    qz4 qz4Var5 = (qz4) arrayList10.get(i19);
                    xx4 xx4Var7 = qz4Var5.b;
                    if (xx4Var7 != null) {
                        if (xx4Var7.c0 != null) {
                            xx4Var7.j().a = false;
                        }
                        int i20 = cg0Var2.f;
                        if (xx4Var7.c0 != null || i20 != 0) {
                            xx4Var7.j();
                            xx4Var7.c0.getClass();
                        }
                        xx4Var7.j();
                        xx4Var7.c0.getClass();
                    }
                    switch (qz4Var5.a) {
                        case 1:
                            str = str2;
                            xx4Var7.M(qz4Var5.d, qz4Var5.e, qz4Var5.f, qz4Var5.g);
                            az4Var2.a0(xx4Var7, false);
                            az4Var2.a(xx4Var7);
                            i19++;
                            str2 = str;
                        case 2:
                        default:
                            ns7.i(qz4Var5.a, str2);
                            return;
                        case 3:
                            str = str2;
                            xx4Var7.M(qz4Var5.d, qz4Var5.e, qz4Var5.f, qz4Var5.g);
                            az4Var2.V(xx4Var7);
                            i19++;
                            str2 = str;
                        case 4:
                            str = str2;
                            xx4Var7.M(qz4Var5.d, qz4Var5.e, qz4Var5.f, qz4Var5.g);
                            az4Var2.J(xx4Var7);
                            i19++;
                            str2 = str;
                        case 5:
                            str = str2;
                            xx4Var7.M(qz4Var5.d, qz4Var5.e, qz4Var5.f, qz4Var5.g);
                            az4Var2.a0(xx4Var7, false);
                            e0(xx4Var7);
                            i19++;
                            str2 = str;
                        case 6:
                            str = str2;
                            xx4Var7.M(qz4Var5.d, qz4Var5.e, qz4Var5.f, qz4Var5.g);
                            az4Var2.h(xx4Var7);
                            i19++;
                            str2 = str;
                        case 7:
                            str = str2;
                            xx4Var7.M(qz4Var5.d, qz4Var5.e, qz4Var5.f, qz4Var5.g);
                            az4Var2.a0(xx4Var7, false);
                            az4Var2.c(xx4Var7);
                            i19++;
                            str2 = str;
                        case 8:
                            az4Var2.c0(xx4Var7);
                            str = str2;
                            i19++;
                            str2 = str;
                        case 9:
                            az4Var2.c0(null);
                            str = str2;
                            i19++;
                            str2 = str;
                        case 10:
                            qz4Var5.h = xx4Var7.g0;
                            az4Var2.b0(xx4Var7, qz4Var5.i);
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
                linkedHashSet.addAll(F((cg0) obj2));
            }
            if (this.h == null) {
                int size7 = arrayList3.size();
                int i22 = 0;
                while (i22 < size7) {
                    Object obj3 = arrayList3.get(i22);
                    i22++;
                    if (obj3 != null) {
                        mvd.f();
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
                        mvd.f();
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
            cg0 cg0Var3 = (cg0) arrayList.get(i24);
            if (booleanValue2) {
                for (int size9 = cg0Var3.a.size() - 1; size9 >= 0; size9--) {
                    xx4 xx4Var8 = ((qz4) cg0Var3.a.get(size9)).b;
                    if (xx4Var8 != null) {
                        g(xx4Var8).j();
                    }
                }
            } else {
                ArrayList arrayList11 = cg0Var3.a;
                int size10 = arrayList11.size();
                int i25 = 0;
                while (i25 < size10) {
                    Object obj5 = arrayList11.get(i25);
                    i25++;
                    xx4 xx4Var9 = ((qz4) obj5).b;
                    if (xx4Var9 != null) {
                        g(xx4Var9).j();
                    }
                }
            }
        }
        Q(this.v, true);
        int i26 = i;
        Iterator it3 = f(i26, i2, arrayList).iterator();
        while (it3.hasNext()) {
            hi3 hi3Var = (hi3) it3.next();
            hi3Var.e = booleanValue2;
            synchronized (hi3Var.b) {
                hi3Var.e();
                ArrayList arrayList12 = hi3Var.b;
                ListIterator listIterator = arrayList12.listIterator(arrayList12.size());
                if (listIterator.hasPrevious()) {
                    throw null;
                }
            }
            hi3Var.b();
        }
        while (i26 < i2) {
            cg0 cg0Var4 = (cg0) arrayList.get(i26);
            if (((Boolean) arrayList2.get(i26)).booleanValue() && cg0Var4.s >= 0) {
                cg0Var4.s = -1;
            }
            if (cg0Var4.p != null) {
                for (int i27 = 0; i27 < cg0Var4.p.size(); i27++) {
                    ((Runnable) cg0Var4.p.get(i27)).run();
                }
                cg0Var4.p = null;
            }
            i26++;
        }
        if (!z9 || arrayList3.size() <= 0) {
            return;
        }
        arrayList3.get(0).getClass();
        mvd.f();
    }

    public final xx4 C(int i) {
        jqa jqaVar = this.c;
        ArrayList arrayList = (ArrayList) jqaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xx4 xx4Var = (xx4) arrayList.get(size);
            if (xx4Var != null && xx4Var.R == i) {
                return xx4Var;
            }
        }
        for (nz4 nz4Var : ((HashMap) jqaVar.c).values()) {
            if (nz4Var != null) {
                xx4 xx4Var2 = nz4Var.c;
                if (xx4Var2.R == i) {
                    return xx4Var2;
                }
            }
        }
        return null;
    }

    public final xx4 D(String str) {
        jqa jqaVar = this.c;
        ArrayList arrayList = (ArrayList) jqaVar.b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            xx4 xx4Var = (xx4) arrayList.get(size);
            if (xx4Var != null && str.equals(xx4Var.T)) {
                return xx4Var;
            }
        }
        for (nz4 nz4Var : ((HashMap) jqaVar.c).values()) {
            if (nz4Var != null) {
                xx4 xx4Var2 = nz4Var.c;
                if (str.equals(xx4Var2.T)) {
                    return xx4Var2;
                }
            }
        }
        return null;
    }

    public final void E() {
        Iterator it = e().iterator();
        while (it.hasNext()) {
            ((hi3) it.next()).getClass();
        }
    }

    public final ViewGroup G(xx4 xx4Var) {
        ViewGroup viewGroup = xx4Var.Z;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (xx4Var.S <= 0 || !this.x.c()) {
            return null;
        }
        View b = this.x.b(xx4Var.S);
        if (b instanceof ViewGroup) {
            return (ViewGroup) b;
        }
        return null;
    }

    public final uy4 H() {
        xx4 xx4Var = this.y;
        return xx4Var != null ? xx4Var.N.H() : this.A;
    }

    public final qr5 I() {
        xx4 xx4Var = this.y;
        return xx4Var != null ? xx4Var.N.I() : this.B;
    }

    public final void J(xx4 xx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "hide: " + xx4Var);
        }
        if (xx4Var.U) {
            return;
        }
        xx4Var.U = true;
        xx4Var.d0 = !xx4Var.d0;
        d0(xx4Var);
    }

    public final boolean M() {
        xx4 xx4Var = this.y;
        if (xx4Var == null) {
            return true;
        }
        return xx4Var.t() && this.y.p().M();
    }

    public final boolean P() {
        return this.H || this.I;
    }

    public final void Q(int i, boolean z) {
        zx4 zx4Var;
        if (this.w == null && i != -1) {
            ujd.b("No activity");
            return;
        }
        if (z || i != this.v) {
            this.v = i;
            jqa jqaVar = this.c;
            HashMap hashMap = (HashMap) jqaVar.c;
            ArrayList arrayList = (ArrayList) jqaVar.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                nz4 nz4Var = (nz4) hashMap.get(((xx4) obj).e);
                if (nz4Var != null) {
                    nz4Var.j();
                }
            }
            for (nz4 nz4Var2 : hashMap.values()) {
                if (nz4Var2 != null) {
                    nz4Var2.j();
                    xx4 xx4Var = nz4Var2.c;
                    if (xx4Var.x && !xx4Var.v()) {
                        jqaVar.z(nz4Var2);
                    }
                }
            }
            f0();
            if (this.G && (zx4Var = this.w) != null && this.v == 7) {
                zx4Var.e.invalidateOptionsMenu();
                this.G = false;
            }
        }
    }

    public final void R() {
        if (this.w != null) {
            this.H = false;
            this.I = false;
            this.O.g = false;
            for (xx4 xx4Var : this.c.t()) {
                if (xx4Var != null) {
                    xx4Var.P.R();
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
        xx4 xx4Var = this.z;
        if (xx4Var != null && i < 0 && xx4Var.l().S()) {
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
                    cg0 cg0Var = (cg0) this.d.get(size);
                    if (i < 0 || i != cg0Var.s) {
                        size--;
                    } else if (z) {
                        i3 = size;
                        while (i3 > 0) {
                            cg0 cg0Var2 = (cg0) this.d.get(i3 - 1);
                            if (i < 0 || i != cg0Var2.s) {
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
            arrayList.add((cg0) this.d.remove(size2));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void V(xx4 xx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "remove: " + xx4Var + " nesting=" + xx4Var.M);
        }
        boolean v = xx4Var.v();
        if (xx4Var.V && v) {
            return;
        }
        jqa jqaVar = this.c;
        synchronized (((ArrayList) jqaVar.b)) {
            ((ArrayList) jqaVar.b).remove(xx4Var);
        }
        xx4Var.w = false;
        if (L(xx4Var)) {
            this.G = true;
        }
        xx4Var.x = true;
        d0(xx4Var);
    }

    public final void W(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            ujd.b("Internal error with the back stack records");
            return;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((cg0) arrayList.get(i)).o) {
                if (i2 != i) {
                    B(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((cg0) arrayList.get(i2)).o) {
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
        ts4 ts4Var;
        int i;
        int i2;
        Bundle bundle2;
        nz4 nz4Var;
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
        jqa jqaVar = this.c;
        HashMap hashMap2 = (HashMap) jqaVar.d;
        HashMap hashMap3 = (HashMap) jqaVar.c;
        hashMap2.clear();
        hashMap2.putAll(hashMap);
        cz4 cz4Var = (cz4) bundle.getParcelable("state");
        if (cz4Var == null) {
            return;
        }
        hashMap3.clear();
        ArrayList arrayList = cz4Var.a;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            ts4Var = this.o;
            if (i3 >= size) {
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            Bundle G = jqaVar.G((String) obj, null);
            if (G != null) {
                xx4 xx4Var = (xx4) this.O.b.get(((mz4) G.getParcelable("state")).b);
                if (xx4Var != null) {
                    if (K(2)) {
                        i2 = 2;
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + xx4Var);
                    } else {
                        i2 = 2;
                    }
                    nz4Var = new nz4(ts4Var, jqaVar, xx4Var, G);
                    bundle2 = G;
                } else {
                    i2 = 2;
                    bundle2 = G;
                    nz4Var = new nz4(this.o, this.c, this.w.b.getClassLoader(), H(), G);
                }
                xx4 xx4Var2 = nz4Var.c;
                xx4Var2.b = bundle2;
                xx4Var2.N = this;
                if (K(i2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + xx4Var2.e + "): " + xx4Var2);
                }
                nz4Var.l(this.w.b.getClassLoader());
                jqaVar.y(nz4Var);
                nz4Var.e = this.v;
            }
        }
        dz4 dz4Var = this.O;
        dz4Var.getClass();
        ArrayList arrayList2 = new ArrayList(dz4Var.b.values());
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            xx4 xx4Var3 = (xx4) obj2;
            if (hashMap3.get(xx4Var3.e) == null) {
                if (K(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + xx4Var3 + " that was not found in the set of active Fragments " + cz4Var.a);
                }
                this.O.f(xx4Var3);
                xx4Var3.N = this;
                nz4 nz4Var2 = new nz4(ts4Var, jqaVar, xx4Var3);
                nz4Var2.e = 1;
                nz4Var2.j();
                xx4Var3.x = true;
                nz4Var2.j();
            }
        }
        ArrayList arrayList3 = cz4Var.b;
        ((ArrayList) jqaVar.b).clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                String str3 = (String) obj3;
                xx4 p = jqaVar.p(str3);
                if (p == null) {
                    ujd.b(cz6.n("No instantiated fragment for (", str3, ")"));
                    return;
                }
                if (K(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str3 + "): " + p);
                }
                jqaVar.b(p);
            }
        }
        if (cz4Var.c != null) {
            this.d = new ArrayList(cz4Var.c.length);
            int i6 = 0;
            while (true) {
                dg0[] dg0VarArr = cz4Var.c;
                if (i6 >= dg0VarArr.length) {
                    break;
                }
                dg0 dg0Var = dg0VarArr[i6];
                ArrayList arrayList4 = dg0Var.b;
                cg0 cg0Var = new cg0(this);
                int[] iArr = dg0Var.a;
                int i7 = 0;
                int i8 = 0;
                while (i7 < iArr.length) {
                    qz4 qz4Var = new qz4();
                    int i9 = i7 + 1;
                    qz4Var.a = iArr[i7];
                    if (K(2)) {
                        Log.v("FragmentManager", "Instantiate " + cg0Var + " op #" + i8 + " base fragment #" + iArr[i9]);
                    }
                    qz4Var.h = uf6.values()[dg0Var.c[i8]];
                    qz4Var.i = uf6.values()[dg0Var.d[i8]];
                    int i10 = i7 + 2;
                    qz4Var.c = iArr[i9] != 0;
                    int i11 = iArr[i10];
                    qz4Var.d = i11;
                    int i12 = iArr[i7 + 3];
                    qz4Var.e = i12;
                    int i13 = i7 + 5;
                    int i14 = iArr[i7 + 4];
                    qz4Var.f = i14;
                    i7 += 6;
                    int[] iArr2 = iArr;
                    int i15 = iArr2[i13];
                    qz4Var.g = i15;
                    cg0Var.b = i11;
                    cg0Var.c = i12;
                    cg0Var.d = i14;
                    cg0Var.e = i15;
                    cg0Var.b(qz4Var);
                    i8++;
                    iArr = iArr2;
                }
                cg0Var.f = dg0Var.e;
                cg0Var.h = dg0Var.f;
                cg0Var.g = true;
                cg0Var.i = dg0Var.n;
                cg0Var.j = dg0Var.r;
                cg0Var.k = dg0Var.s;
                cg0Var.l = dg0Var.w;
                cg0Var.m = dg0Var.x;
                cg0Var.n = dg0Var.y;
                cg0Var.o = dg0Var.H;
                cg0Var.s = dg0Var.h;
                for (int i16 = 0; i16 < arrayList4.size(); i16++) {
                    String str4 = (String) arrayList4.get(i16);
                    if (str4 != null) {
                        ((qz4) cg0Var.a.get(i16)).b = jqaVar.p(str4);
                    }
                }
                cg0Var.c(1);
                if (K(2)) {
                    StringBuilder l = uwb.l(i6, "restoreAllState: back stack #", " (index ");
                    l.append(cg0Var.s);
                    l.append("): ");
                    l.append(cg0Var);
                    Log.v("FragmentManager", l.toString());
                    PrintWriter printWriter = new PrintWriter(new hr6());
                    cg0Var.g("  ", printWriter, false);
                    printWriter.close();
                }
                this.d.add(cg0Var);
                i6++;
            }
            i = 0;
        } else {
            i = 0;
            this.d = new ArrayList();
        }
        this.k.set(cz4Var.d);
        String str5 = cz4Var.e;
        if (str5 != null) {
            xx4 p2 = jqaVar.p(str5);
            this.z = p2;
            r(p2);
        }
        ArrayList arrayList5 = cz4Var.f;
        if (arrayList5 != null) {
            for (int i17 = i; i17 < arrayList5.size(); i17++) {
                this.l.put((String) arrayList5.get(i17), (eg0) cz4Var.h.get(i17));
            }
        }
        this.F = new ArrayDeque(cz4Var.n);
    }

    public final Bundle Y() {
        int i;
        ArrayList arrayList;
        dg0[] dg0VarArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        E();
        x();
        A(true);
        this.H = true;
        this.O.g = true;
        jqa jqaVar = this.c;
        jqaVar.getClass();
        HashMap hashMap = (HashMap) jqaVar.c;
        ArrayList arrayList2 = new ArrayList(hashMap.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            nz4 nz4Var = (nz4) it.next();
            if (nz4Var != null) {
                xx4 xx4Var = nz4Var.c;
                String str = xx4Var.e;
                Bundle bundle3 = new Bundle();
                xx4 xx4Var2 = nz4Var.c;
                if (xx4Var2.a == -1 && (bundle = xx4Var2.b) != null) {
                    bundle3.putAll(bundle);
                }
                bundle3.putParcelable("state", new mz4(xx4Var2));
                if (xx4Var2.a > 0) {
                    Bundle bundle4 = new Bundle();
                    xx4Var2.G(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    nz4Var.a.L(xx4Var2, bundle4, false);
                    Bundle bundle5 = new Bundle();
                    xx4Var2.k0.h(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle Y = xx4Var2.P.Y();
                    if (!Y.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", Y);
                    }
                    SparseArray<? extends Parcelable> sparseArray = xx4Var2.c;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = xx4Var2.d;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = xx4Var2.f;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                jqaVar.G(str, bundle3);
                arrayList2.add(xx4Var.e);
                if (K(2)) {
                    Log.v("FragmentManager", "Saved state of " + xx4Var + ": " + xx4Var.b);
                }
            }
        }
        HashMap hashMap2 = (HashMap) this.c.d;
        if (!hashMap2.isEmpty()) {
            jqa jqaVar2 = this.c;
            synchronized (((ArrayList) jqaVar2.b)) {
                if (((ArrayList) jqaVar2.b).isEmpty()) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList(((ArrayList) jqaVar2.b).size());
                    ArrayList arrayList3 = (ArrayList) jqaVar2.b;
                    int size = arrayList3.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList3.get(i2);
                        i2++;
                        xx4 xx4Var3 = (xx4) obj;
                        arrayList.add(xx4Var3.e);
                        if (K(2)) {
                            Log.v("FragmentManager", "saveAllState: adding fragment (" + xx4Var3.e + "): " + xx4Var3);
                        }
                    }
                }
            }
            int size2 = this.d.size();
            if (size2 > 0) {
                dg0VarArr = new dg0[size2];
                for (i = 0; i < size2; i++) {
                    dg0VarArr[i] = new dg0((cg0) this.d.get(i));
                    if (K(2)) {
                        StringBuilder l = uwb.l(i, "saveAllState: adding back stack #", ": ");
                        l.append(this.d.get(i));
                        Log.v("FragmentManager", l.toString());
                    }
                }
            } else {
                dg0VarArr = null;
            }
            cz4 cz4Var = new cz4();
            cz4Var.e = null;
            ArrayList arrayList4 = new ArrayList();
            cz4Var.f = arrayList4;
            ArrayList arrayList5 = new ArrayList();
            cz4Var.h = arrayList5;
            cz4Var.a = arrayList2;
            cz4Var.b = arrayList;
            cz4Var.c = dg0VarArr;
            cz4Var.d = this.k.get();
            xx4 xx4Var4 = this.z;
            if (xx4Var4 != null) {
                cz4Var.e = xx4Var4.e;
            }
            arrayList4.addAll(this.l.keySet());
            arrayList5.addAll(this.l.values());
            cz4Var.n = new ArrayList(this.F);
            bundle2.putParcelable("state", cz4Var);
            for (String str2 : this.m.keySet()) {
                bundle2.putBundle(w50.i("result_", str2), (Bundle) this.m.get(str2));
            }
            for (String str3 : hashMap2.keySet()) {
                bundle2.putBundle(w50.i("fragment_", str3), (Bundle) hashMap2.get(str3));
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

    public final nz4 a(xx4 xx4Var) {
        String str = xx4Var.f0;
        if (str != null) {
            pz4.c(xx4Var, str);
        }
        if (K(2)) {
            Log.v("FragmentManager", "add: " + xx4Var);
        }
        nz4 g = g(xx4Var);
        xx4Var.N = this;
        jqa jqaVar = this.c;
        jqaVar.y(g);
        if (!xx4Var.V) {
            jqaVar.b(xx4Var);
            xx4Var.x = false;
            xx4Var.d0 = false;
            if (L(xx4Var)) {
                this.G = true;
            }
        }
        return g;
    }

    public final void a0(xx4 xx4Var, boolean z) {
        ViewGroup G = G(xx4Var);
        if (G == null || !(G instanceof by4)) {
            return;
        }
        ((by4) G).setDrawDisappearingViewsLast(!z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(zx4 zx4Var, vtg vtgVar, xx4 xx4Var) {
        dz4 dz4Var;
        if (this.w != null) {
            ujd.b("Already attached");
            return;
        }
        this.w = zx4Var;
        this.x = vtgVar;
        this.y = xx4Var;
        CopyOnWriteArrayList copyOnWriteArrayList = this.p;
        if (xx4Var != 0) {
            copyOnWriteArrayList.add(new vy4(xx4Var));
        } else if (zx4Var != null) {
            copyOnWriteArrayList.add(zx4Var);
        }
        if (this.y != null) {
            h0();
        }
        if (zx4Var != null) {
            d78 p = zx4Var.e.p();
            this.g = p;
            zx4 zx4Var2 = xx4Var != 0 ? xx4Var : zx4Var;
            p.getClass();
            sy4 sy4Var = this.j;
            sy4Var.getClass();
            fg6 m = zx4Var2.m();
            if (m.b != uf6.a) {
                sy4Var.b.add(new b78(p, m, sy4Var));
                p.c();
                sy4Var.c = new y43(0, p, d78.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 3);
            }
        }
        if (xx4Var != 0) {
            dz4 dz4Var2 = xx4Var.N.O;
            HashMap hashMap = dz4Var2.c;
            dz4Var = (dz4) hashMap.get(xx4Var.e);
            if (dz4Var == null) {
                dz4Var = new dz4(dz4Var2.e);
                hashMap.put(xx4Var.e, dz4Var);
            }
            this.O = dz4Var;
        } else if (zx4Var != null) {
            dz4Var = (dz4) new qr8(zx4Var.e.f(), dz4.h).U0(dz4.class);
            this.O = dz4Var;
        } else {
            dz4Var = new dz4(false);
            this.O = dz4Var;
        }
        dz4Var.g = P();
        this.c.e = this.O;
        zx4 zx4Var3 = this.w;
        if (zx4Var3 != null && xx4Var == 0) {
            nq g = zx4Var3.g();
            g.f("android:support:fragments", new ru2(this, (byte) 2));
            Bundle c = g.c("android:support:fragments");
            if (c != null) {
                X(c);
            }
        }
        zx4 zx4Var4 = this.w;
        if (zx4Var4 != null) {
            tu2 tu2Var = zx4Var4.e.x;
            String concat = "FragmentManager:".concat(xx4Var != 0 ? w50.k(new StringBuilder(), xx4Var.e, ":") : "");
            this.C = tu2Var.c(concat.concat("StartActivityForResult"), new w9((byte) 1), new gk3((Object) this, (byte) 9));
            this.D = tu2Var.c(concat.concat("StartIntentSenderForResult"), new w9((byte) 3), new al3((Object) this, (byte) 6));
            this.E = tu2Var.c(concat.concat("RequestPermissions"), new w9((byte) 0), new vv6(this));
        }
        zx4 zx4Var5 = this.w;
        if (zx4Var5 != null) {
            zx4Var5.e.o(this.q);
        }
        zx4 zx4Var6 = this.w;
        if (zx4Var6 != null) {
            zx4Var6.e.H.add(this.r);
        }
        zx4 zx4Var7 = this.w;
        if (zx4Var7 != null) {
            zx4Var7.e.J.add(this.s);
        }
        zx4 zx4Var8 = this.w;
        if (zx4Var8 != null) {
            zx4Var8.e.K.add(this.t);
        }
        zx4 zx4Var9 = this.w;
        if (zx4Var9 == null || xx4Var != 0) {
            return;
        }
        s63 s63Var = zx4Var9.e.c;
        ((CopyOnWriteArrayList) s63Var.c).add(this.u);
        ((Runnable) s63Var.b).run();
    }

    public final void b0(xx4 xx4Var, uf6 uf6Var) {
        if (xx4Var == this.c.p(xx4Var.e) && (xx4Var.O == null || xx4Var.N == this)) {
            xx4Var.g0 = uf6Var;
        } else {
            tz1.e("Fragment ", xx4Var, " is not an active fragment of FragmentManager ", this);
        }
    }

    public final void c(xx4 xx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "attach: " + xx4Var);
        }
        if (xx4Var.V) {
            xx4Var.V = false;
            if (xx4Var.w) {
                return;
            }
            this.c.b(xx4Var);
            if (K(2)) {
                Log.v("FragmentManager", "add from attach: " + xx4Var);
            }
            if (L(xx4Var)) {
                this.G = true;
            }
        }
    }

    public final void c0(xx4 xx4Var) {
        if (xx4Var != null) {
            if (xx4Var != this.c.p(xx4Var.e) || (xx4Var.O != null && xx4Var.N != this)) {
                tz1.e("Fragment ", xx4Var, " is not an active fragment of FragmentManager ", this);
                return;
            }
        }
        xx4 xx4Var2 = this.z;
        this.z = xx4Var;
        r(xx4Var2);
        r(this.z);
    }

    public final void d() {
        this.b = false;
        this.M.clear();
        this.L.clear();
    }

    public final void d0(xx4 xx4Var) {
        ViewGroup G = G(xx4Var);
        if (G != null) {
            wx4 wx4Var = xx4Var.c0;
            if ((wx4Var == null ? 0 : wx4Var.e) + (wx4Var == null ? 0 : wx4Var.d) + (wx4Var == null ? 0 : wx4Var.c) + (wx4Var == null ? 0 : wx4Var.b) > 0) {
                if (G.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    G.setTag(R.id.visible_removing_fragment_view_tag, xx4Var);
                }
                xx4 xx4Var2 = (xx4) G.getTag(R.id.visible_removing_fragment_view_tag);
                wx4 wx4Var2 = xx4Var.c0;
                boolean z = wx4Var2 != null ? wx4Var2.a : false;
                if (xx4Var2.c0 != null) {
                    xx4Var2.j().a = z;
                }
            }
        }
    }

    public final HashSet e() {
        hi3 hi3Var;
        HashSet hashSet = new HashSet();
        ArrayList r = this.c.r();
        int size = r.size();
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            ViewGroup viewGroup = ((nz4) obj).c.Z;
            if (viewGroup != null) {
                I().getClass();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof hi3) {
                    hi3Var = (hi3) tag;
                } else {
                    hi3Var = new hi3(viewGroup);
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, hi3Var);
                }
                hashSet.add(hi3Var);
            }
        }
        return hashSet;
    }

    public final HashSet f(int i, int i2, ArrayList arrayList) {
        ViewGroup viewGroup;
        hi3 hi3Var;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((cg0) arrayList.get(i)).a;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                xx4 xx4Var = ((qz4) obj).b;
                if (xx4Var != null && (viewGroup = xx4Var.Z) != null) {
                    I().getClass();
                    Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                    if (tag instanceof hi3) {
                        hi3Var = (hi3) tag;
                    } else {
                        hi3Var = new hi3(viewGroup);
                        viewGroup.setTag(R.id.special_effects_controller_view_tag, hi3Var);
                    }
                    hashSet.add(hi3Var);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final void f0() {
        ArrayList r = this.c.r();
        int size = r.size();
        int i = 0;
        while (i < size) {
            Object obj = r.get(i);
            i++;
            nz4 nz4Var = (nz4) obj;
            xx4 xx4Var = nz4Var.c;
            if (xx4Var.a0) {
                if (this.b) {
                    this.K = true;
                } else {
                    xx4Var.a0 = false;
                    nz4Var.j();
                }
            }
        }
    }

    public final nz4 g(xx4 xx4Var) {
        String str = xx4Var.e;
        jqa jqaVar = this.c;
        nz4 nz4Var = (nz4) ((HashMap) jqaVar.c).get(str);
        if (nz4Var != null) {
            return nz4Var;
        }
        nz4 nz4Var2 = new nz4(this.o, jqaVar, xx4Var);
        nz4Var2.l(this.w.b.getClassLoader());
        nz4Var2.e = this.v;
        return nz4Var2;
    }

    public final void g0(IllegalStateException illegalStateException) {
        Log.e("FragmentManager", illegalStateException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new hr6());
        zx4 zx4Var = this.w;
        if (zx4Var == null) {
            try {
                w("  ", null, printWriter, new String[0]);
                throw illegalStateException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw illegalStateException;
            }
        }
        try {
            zx4Var.e.dump("  ", null, printWriter, new String[0]);
            throw illegalStateException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw illegalStateException;
        }
    }

    public final void h(xx4 xx4Var) {
        if (K(2)) {
            Log.v("FragmentManager", "detach: " + xx4Var);
        }
        if (xx4Var.V) {
            return;
        }
        xx4Var.V = true;
        if (xx4Var.w) {
            if (K(2)) {
                Log.v("FragmentManager", "remove from detach: " + xx4Var);
            }
            jqa jqaVar = this.c;
            synchronized (((ArrayList) jqaVar.b)) {
                ((ArrayList) jqaVar.b).remove(xx4Var);
            }
            xx4Var.w = false;
            if (L(xx4Var)) {
                this.G = true;
            }
            d0(xx4Var);
        }
    }

    public final void h0() {
        synchronized (this.a) {
            if (!this.a.isEmpty()) {
                sy4 sy4Var = this.j;
                sy4Var.a = true;
                t05 t05Var = sy4Var.c;
                if (t05Var != null) {
                    t05Var.invoke();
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
            sy4 sy4Var2 = this.j;
            sy4Var2.a = z;
            t05 t05Var2 = sy4Var2.c;
            if (t05Var2 != null) {
                t05Var2.invoke();
            }
        }
    }

    public final void i(boolean z, Configuration configuration) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (xx4 xx4Var : this.c.t()) {
            if (xx4Var != null) {
                xx4Var.onConfigurationChanged(configuration);
                if (z) {
                    xx4Var.P.i(true, configuration);
                }
            }
        }
    }

    public final boolean j() {
        if (this.v >= 1) {
            for (xx4 xx4Var : this.c.t()) {
                if (xx4Var != null) {
                    if (!xx4Var.U ? xx4Var.P.j() : false) {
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
        for (xx4 xx4Var : this.c.t()) {
            if (xx4Var != null && N(xx4Var)) {
                if (!xx4Var.U ? xx4Var.P.k() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(xx4Var);
                    z = true;
                }
            }
        }
        if (this.e != null) {
            for (int i = 0; i < this.e.size(); i++) {
                xx4 xx4Var2 = (xx4) this.e.get(i);
                if (arrayList == null || !arrayList.contains(xx4Var2)) {
                    xx4Var2.getClass();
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
        zx4 zx4Var = this.w;
        jqa jqaVar = this.c;
        if (zx4Var != null) {
            z = ((dz4) jqaVar.e).f;
        } else {
            Context context = zx4Var.b;
            if (context instanceof Activity) {
                z = true ^ ((Activity) context).isChangingConfigurations();
            }
        }
        if (z) {
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                ArrayList arrayList = ((eg0) it.next()).a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((dz4) jqaVar.e).d((String) obj, false);
                }
            }
        }
        u(-1);
        zx4 zx4Var2 = this.w;
        if (zx4Var2 != null) {
            zx4Var2.e.H.remove(this.r);
        }
        zx4 zx4Var3 = this.w;
        if (zx4Var3 != null) {
            zx4Var3.e.y.remove(this.q);
        }
        zx4 zx4Var4 = this.w;
        if (zx4Var4 != null) {
            zx4Var4.e.J.remove(this.s);
        }
        zx4 zx4Var5 = this.w;
        if (zx4Var5 != null) {
            zx4Var5.e.K.remove(this.t);
        }
        zx4 zx4Var6 = this.w;
        if (zx4Var6 != null && this.y == null) {
            s63 s63Var = zx4Var6.e.c;
            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) s63Var.c;
            ty4 ty4Var = this.u;
            copyOnWriteArrayList.remove(ty4Var);
            if (((HashMap) s63Var.d).remove(ty4Var) == null) {
                ((Runnable) s63Var.b).run();
            } else {
                mvd.f();
            }
        }
        this.w = null;
        this.x = null;
        this.y = null;
        if (this.g != null) {
            Iterator it2 = this.j.b.iterator();
            while (it2.hasNext()) {
                ((pd1) it2.next()).cancel();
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
        for (xx4 xx4Var : this.c.t()) {
            if (xx4Var != null) {
                xx4Var.Y = true;
                if (z) {
                    xx4Var.P.m(true);
                }
            }
        }
    }

    public final void n(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (xx4 xx4Var : this.c.t()) {
            if (xx4Var != null && z) {
                xx4Var.P.n(true);
            }
        }
    }

    public final void o() {
        ArrayList s = this.c.s();
        int size = s.size();
        int i = 0;
        while (i < size) {
            Object obj = s.get(i);
            i++;
            xx4 xx4Var = (xx4) obj;
            if (xx4Var != null) {
                xx4Var.u();
                xx4Var.P.o();
            }
        }
    }

    public final boolean p() {
        if (this.v >= 1) {
            for (xx4 xx4Var : this.c.t()) {
                if (xx4Var != null) {
                    if (!xx4Var.U ? xx4Var.P.p() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void q() {
        if (this.v >= 1) {
            for (xx4 xx4Var : this.c.t()) {
                if (xx4Var != null && !xx4Var.U) {
                    xx4Var.P.q();
                }
            }
        }
    }

    public final void r(xx4 xx4Var) {
        if (xx4Var != null) {
            if (xx4Var == this.c.p(xx4Var.e)) {
                xx4Var.N.getClass();
                boolean O = O(xx4Var);
                Boolean bool = xx4Var.s;
                if (bool == null || bool.booleanValue() != O) {
                    xx4Var.s = Boolean.valueOf(O);
                    bz4 bz4Var = xx4Var.P;
                    bz4Var.h0();
                    bz4Var.r(bz4Var.z);
                }
            }
        }
    }

    public final void s(boolean z) {
        if (z && this.w != null) {
            g0(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (xx4 xx4Var : this.c.t()) {
            if (xx4Var != null && z) {
                xx4Var.P.s(true);
            }
        }
    }

    public final boolean t() {
        if (this.v < 1) {
            return false;
        }
        boolean z = false;
        for (xx4 xx4Var : this.c.t()) {
            if (xx4Var != null && N(xx4Var)) {
                if (!xx4Var.U ? xx4Var.P.t() : false) {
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
        xx4 xx4Var = this.y;
        if (xx4Var != null) {
            sb.append(xx4Var.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.y)));
            sb.append("}");
        } else {
            zx4 zx4Var = this.w;
            if (zx4Var != null) {
                sb.append(zx4Var.getClass().getSimpleName());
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
            for (nz4 nz4Var : ((HashMap) this.c.c).values()) {
                if (nz4Var != null) {
                    nz4Var.e = i;
                }
            }
            Q(i, false);
            Iterator it = e().iterator();
            while (it.hasNext()) {
                ((hi3) it.next()).c();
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
        String q = jl4.q(str, "    ");
        jqa jqaVar = this.c;
        ArrayList arrayList = (ArrayList) jqaVar.b;
        String q2 = jl4.q(str, "    ");
        HashMap hashMap = (HashMap) jqaVar.c;
        if (!hashMap.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (nz4 nz4Var : hashMap.values()) {
                printWriter.print(str);
                if (nz4Var != null) {
                    xx4 xx4Var = nz4Var.c;
                    printWriter.println(xx4Var);
                    xx4Var.i(q2, fileDescriptor, printWriter, strArr);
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
                xx4 xx4Var2 = (xx4) arrayList.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(xx4Var2.toString());
            }
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                xx4 xx4Var3 = (xx4) this.e.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(xx4Var3.toString());
            }
        }
        int size3 = this.d.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                cg0 cg0Var = (cg0) this.d.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(cg0Var.toString());
                cg0Var.g(q, printWriter, true);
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
                    Object obj = (xy4) this.a.get(i4);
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
            ((hi3) it.next()).c();
        }
    }

    public final void y(xy4 xy4Var, boolean z) {
        if (!z) {
            if (this.w == null) {
                if (this.J) {
                    ujd.b("FragmentManager has been destroyed");
                    return;
                } else {
                    ujd.b("FragmentManager has not been attached to a host.");
                    return;
                }
            }
            if (P()) {
                ujd.b("Can not perform this action after onSaveInstanceState");
                return;
            }
        }
        synchronized (this.a) {
            if (this.w == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.a.add(xy4Var);
                Z();
            }
        }
    }

    public final void z(boolean z) {
        if (this.b) {
            ujd.b("FragmentManager is already executing transactions");
            return;
        }
        if (this.w == null) {
            if (this.J) {
                ujd.b("FragmentManager has been destroyed");
                return;
            } else {
                ujd.b("FragmentManager has not been attached to a host.");
                return;
            }
        }
        if (Looper.myLooper() != this.w.c.getLooper()) {
            ujd.b("Must be called from main thread of fragment host");
            return;
        }
        if (!z && P()) {
            ujd.b("Can not perform this action after onSaveInstanceState");
        } else if (this.L == null) {
            this.L = new ArrayList();
            this.M = new ArrayList();
        }
    }
}
