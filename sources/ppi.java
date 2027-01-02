// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ppi extends e4 {
    public static final Parcelable.Creator<ppi> CREATOR = new edi(26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final yci[] h;
    public final String n;
    public final gsi r;

    public ppi(String str, String str2, boolean z, int i, boolean z2, String str3, yci[] yciVarArr, String str4, gsi gsiVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = yciVarArr;
        this.n = str4;
        this.r = gsiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ppi)) {
            return false;
        }
        ppi ppiVar = (ppi) obj;
        return this.c == ppiVar.c && this.d == ppiVar.d && this.e == ppiVar.e && y5i.a(this.a, ppiVar.a) && y5i.a(this.b, ppiVar.b) && y5i.a(this.f, ppiVar.f) && y5i.a(this.n, ppiVar.n) && y5i.a(this.r, ppiVar.r) && Arrays.equals(this.h, ppiVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 1, this.a);
        c9i.l(parcel, 2, this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9i.l(parcel, 6, this.f);
        c9i.o(parcel, 7, this.h, i);
        c9i.l(parcel, 11, this.n);
        c9i.k(parcel, 12, this.r, i);
        c9i.s(parcel, r);
    }
}
