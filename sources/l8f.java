// default package

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l8f {
    public static final String f;
    public static final String g;
    public final int a;
    public final String b;
    public final int c;
    public final wo4[] d;
    public int e;

    static {
        String str = ojf.a;
        f = "0";
        g = "1";
    }

    public l8f(String str, wo4... wo4VarArr) {
        d7i.f(wo4VarArr.length > 0);
        this.b = str;
        this.d = wo4VarArr;
        this.a = wo4VarArr.length;
        String str2 = wo4VarArr[0].t;
        this.c = TextUtils.isEmpty(str2) ? ch7.h(wo4VarArr[0].s) : ch7.h(str2);
        String str3 = wo4VarArr[0].d;
        str3 = (str3 == null || str3.equals("und")) ? "" : str3;
        int i = wo4VarArr[0].f | TLObject.FLAG_14;
        for (int i2 = 1; i2 < wo4VarArr.length; i2++) {
            String str4 = wo4VarArr[i2].d;
            if (!str3.equals((str4 == null || str4.equals("und")) ? "" : str4)) {
                b("languages", i2, wo4VarArr[0].d, wo4VarArr[i2].d);
                return;
            } else {
                if (i != (wo4VarArr[i2].f | TLObject.FLAG_14)) {
                    b("role flags", i2, Integer.toBinaryString(wo4VarArr[0].f), Integer.toBinaryString(wo4VarArr[i2].f));
                    return;
                }
            }
        }
    }

    public static void b(String str, int i, String str2, String str3) {
        StringBuilder n = dja.n("Different ", str, " combined in one TrackGroup: '", str2, "' (track 0) and '");
        n.append(str3);
        n.append("' (track ");
        n.append(i);
        n.append(")");
        dog.e("TrackGroup", "", new IllegalStateException(n.toString()));
    }

    public final int a(wo4 wo4Var) {
        int i = 0;
        while (true) {
            wo4[] wo4VarArr = this.d;
            if (i >= wo4VarArr.length) {
                return -1;
            }
            if (wo4Var == wo4VarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        wo4[] wo4VarArr = this.d;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(wo4VarArr.length);
        int length = wo4VarArr.length;
        int i = 0;
        while (i < length) {
            wo4 wo4Var = wo4VarArr[i];
            List list = wo4Var.w;
            Bundle bundle2 = new Bundle();
            bundle2.putString(wo4.a0, wo4Var.a);
            bundle2.putString(wo4.b0, wo4Var.b);
            String str = wo4.F0;
            xp5 xp5Var = wo4Var.c;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(xp5Var.size());
            int size = xp5Var.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = xp5Var.get(i2);
                i2++;
                h06 h06Var = (h06) obj;
                h06Var.getClass();
                Bundle bundle3 = new Bundle();
                wo4[] wo4VarArr2 = wo4VarArr;
                String str2 = h06Var.a;
                int i3 = length;
                if (str2 != null) {
                    bundle3.putString(h06.c, str2);
                }
                bundle3.putString(h06.d, h06Var.b);
                arrayList2.add(bundle3);
                wo4VarArr = wo4VarArr2;
                length = i3;
            }
            wo4[] wo4VarArr3 = wo4VarArr;
            int i4 = length;
            bundle2.putParcelableArrayList(str, arrayList2);
            bundle2.putString(wo4.c0, wo4Var.d);
            bundle2.putInt(wo4.d0, wo4Var.e);
            bundle2.putInt(wo4.e0, wo4Var.f);
            bundle2.putFloat(wo4.O0, wo4Var.g);
            int i5 = wo4Var.h;
            if (i5 != wo4.Z.h) {
                bundle2.putInt(wo4.G0, i5);
            }
            bundle2.putInt(wo4.f0, wo4Var.i);
            bundle2.putInt(wo4.g0, wo4Var.j);
            bundle2.putString(wo4.h0, wo4Var.l);
            String str3 = wo4Var.n;
            if (str3 != null) {
                bundle2.putString(wo4.K0, str3);
            }
            bundle2.putString(wo4.i0, wo4Var.s);
            bundle2.putString(wo4.j0, wo4Var.t);
            bundle2.putInt(wo4.k0, wo4Var.u);
            for (int i6 = 0; i6 < list.size(); i6++) {
                bundle2.putByteArray(wo4.l0 + "_" + Integer.toString(i6, 36), (byte[]) list.get(i6));
            }
            bundle2.putParcelable(wo4.m0, wo4Var.x);
            bundle2.putLong(wo4.n0, wo4Var.y);
            bundle2.putInt(wo4.o0, wo4Var.A);
            bundle2.putInt(wo4.p0, wo4Var.B);
            bundle2.putInt(wo4.N0, wo4Var.C);
            bundle2.putInt(wo4.I0, wo4Var.D);
            bundle2.putInt(wo4.J0, wo4Var.E);
            bundle2.putFloat(wo4.q0, wo4Var.F);
            bundle2.putInt(wo4.r0, wo4Var.G);
            bundle2.putBoolean(wo4.M0, wo4Var.H);
            bundle2.putFloat(wo4.s0, wo4Var.I);
            bundle2.putByteArray(wo4.t0, wo4Var.J);
            bundle2.putInt(wo4.u0, wo4Var.K);
            nl2 nl2Var = wo4Var.L;
            if (nl2Var != null) {
                String str4 = wo4.v0;
                Bundle bundle4 = new Bundle();
                bundle4.putInt(nl2.j, nl2Var.a);
                bundle4.putInt(nl2.k, nl2Var.b);
                bundle4.putInt(nl2.l, nl2Var.c);
                bundle4.putByteArray(nl2.m, nl2Var.d);
                bundle4.putInt(nl2.n, nl2Var.e);
                bundle4.putInt(nl2.o, nl2Var.f);
                bundle2.putBundle(str4, bundle4);
            }
            bundle2.putInt(wo4.H0, wo4Var.M);
            bundle2.putInt(wo4.w0, wo4Var.N);
            bundle2.putInt(wo4.L0, wo4Var.O);
            bundle2.putInt(wo4.x0, wo4Var.P);
            bundle2.putInt(wo4.y0, wo4Var.Q);
            bundle2.putInt(wo4.z0, wo4Var.R);
            bundle2.putInt(wo4.A0, wo4Var.S);
            bundle2.putInt(wo4.B0, wo4Var.T);
            bundle2.putInt(wo4.D0, wo4Var.V);
            bundle2.putInt(wo4.E0, wo4Var.W);
            bundle2.putInt(wo4.C0, wo4Var.X);
            arrayList.add(bundle2);
            i++;
            wo4VarArr = wo4VarArr3;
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
        if (obj != null && l8f.class == obj.getClass()) {
            l8f l8fVar = (l8f) obj;
            if (this.b.equals(l8fVar.b) && Arrays.equals(this.d, l8fVar.d)) {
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
        int hashCode = Arrays.hashCode(this.d) + sr2.k(527, 31, this.b);
        this.e = hashCode;
        return hashCode;
    }

    public final String toString() {
        return this.b + ": " + Arrays.toString(this.d);
    }
}
