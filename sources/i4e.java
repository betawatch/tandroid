// default package

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i4e {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final bx4[] d;
    public int e;

    static {
        String str = ufe.a;
        f = "0";
        g = "1";
    }

    public i4e(String str, bx4... bx4VarArr) {
        v2h.f(bx4VarArr.length > 0);
        this.b = str;
        this.d = bx4VarArr;
        this.a = bx4VarArr.length;
        String str2 = bx4VarArr[0].t;
        this.c = TextUtils.isEmpty(str2) ? ht7.h(bx4VarArr[0].s) : ht7.h(str2);
        String str3 = bx4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = bx4VarArr[0].f | TLObject.FLAG_14;
        for (int i2 = 1; i2 < bx4VarArr.length; i2++) {
            String str4 = bx4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b("languages", i2, bx4VarArr[0].d, bx4VarArr[i2].d);
                return;
            } else {
                if (i != (bx4VarArr[i2].f | TLObject.FLAG_14)) {
                    b("role flags", i2, Integer.toBinaryString(bx4VarArr[0].f), Integer.toBinaryString(bx4VarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder m = uwb.m("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        m.append(str3);
        m.append("' (track ");
        m.append(i);
        m.append(")");
        flf.e("TrackGroup", "", new IllegalStateException(m.toString()));
    }

    public final int a(bx4 bx4Var) {
        int i = 0;
        while (true) {
            bx4[] bx4VarArr = this.d;
            if (i >= bx4VarArr.length) {
                return -1;
            }
            if (bx4Var == bx4VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        bx4[] bx4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(bx4VarArr.length);
        int length = bx4VarArr.length;
        int i = 0;
        while (i < length) {
            bx4 bx4Var = bx4VarArr[i];
            List list = bx4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(bx4.a0, bx4Var.a);
            bundle2.putString(bx4.b0, bx4Var.b);
            String str = bx4.F0;
            r06 r06Var = bx4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(r06Var.size());
            int size = r06Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = r06Var.get(i2);
                i2++;
                qb6 qb6Var = (qb6) obj;
                qb6Var.getClass();
                Bundle bundle3 = new Bundle();
                bx4[] bx4VarArr2 = bx4VarArr;
                String str2 = qb6Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(qb6.c, str2);
                }
                bundle3.putString(qb6.d, qb6Var.b);
                arrayList2.add(bundle3);
                bx4VarArr = bx4VarArr2;
                length = i3;
            }
            bx4[] bx4VarArr3 = bx4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(bx4.c0, bx4Var.d);
            bundle2.putInt(bx4.d0, bx4Var.e);
            bundle2.putInt(bx4.e0, bx4Var.f);
            bundle2.putFloat(bx4.O0, bx4Var.g);
            int i5 = bx4Var.h;
            if (i5 != bx4.Z.h) {
                bundle2.putInt(bx4.G0, i5);
            }
            bundle2.putInt(bx4.f0, bx4Var.i);
            bundle2.putInt(bx4.g0, bx4Var.j);
            bundle2.putString(bx4.h0, bx4Var.l);
            String str3 = bx4Var.n;
            if (str3 != null) {
                bundle2.putString(bx4.K0, str3);
            }
            bundle2.putString(bx4.i0, bx4Var.s);
            bundle2.putString(bx4.j0, bx4Var.t);
            bundle2.putInt(bx4.k0, bx4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(bx4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(bx4.m0, bx4Var.x);
            bundle2.putLong(bx4.n0, bx4Var.y);
            bundle2.putInt(bx4.o0, bx4Var.A);
            bundle2.putInt(bx4.p0, bx4Var.B);
            bundle2.putInt(bx4.N0, bx4Var.C);
            bundle2.putInt(bx4.I0, bx4Var.D);
            bundle2.putInt(bx4.J0, bx4Var.E);
            bundle2.putFloat(bx4.q0, bx4Var.F);
            bundle2.putInt(bx4.r0, bx4Var.G);
            bundle2.putBoolean(bx4.M0, bx4Var.H);
            bundle2.putFloat(bx4.s0, bx4Var.I);
            bundle2.putByteArray(bx4.t0, bx4Var.J);
            bundle2.putInt(bx4.u0, bx4Var.K);
            kq2 kq2Var = bx4Var.L;
            if (kq2Var != null) {
                String str4 = bx4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(kq2.j, kq2Var.a);
                bundle4.putInt(kq2.k, kq2Var.b);
                bundle4.putInt(kq2.l, kq2Var.c);
                bundle4.putByteArray(kq2.m, kq2Var.d);
                bundle4.putInt(kq2.n, kq2Var.e);
                bundle4.putInt(kq2.o, kq2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(bx4.H0, bx4Var.M);
            bundle2.putInt(bx4.w0, bx4Var.N);
            bundle2.putInt(bx4.L0, bx4Var.O);
            bundle2.putInt(bx4.x0, bx4Var.P);
            bundle2.putInt(bx4.y0, bx4Var.Q);
            bundle2.putInt(bx4.z0, bx4Var.R);
            bundle2.putInt(bx4.A0, bx4Var.S);
            bundle2.putInt(bx4.B0, bx4Var.T);
            bundle2.putInt(bx4.D0, bx4Var.V);
            bundle2.putInt(bx4.E0, bx4Var.W);
            bundle2.putInt(bx4.C0, bx4Var.X);
            arrayList.add(bundle2);
            i++;
            bx4VarArr = bx4VarArr3;
            length = i4;
        }
        bundle.putParcelableArrayList(f, arrayList);
        bundle.putString(g, this.b);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i4e.class == obj.getClass()) {
            i4e i4eVar = (i4e) obj;
            if (this.b.equals(i4eVar.b) && Arrays.equals(this.d, i4eVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.d) + rw2.k(527, 31, this.b);
        this.e = hashCode;
        return hashCode;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
