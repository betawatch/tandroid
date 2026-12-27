// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class umh extends c4 {
    public static final Parcelable.Creator<umh> CREATOR = new gah(26);
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final String f;
    public final aah[] h;
    public final String n;
    public final mph r;

    public umh(String str, String str2, boolean z, int i, boolean z2, String str3, aah[] aahVarArr, String str4, mph mphVar) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = z2;
        this.f = str3;
        this.h = aahVarArr;
        this.n = str4;
        this.r = mphVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof umh)) {
            return false;
        }
        umh umhVar = (umh) obj;
        return this.c == umhVar.c && this.d == umhVar.d && this.e == umhVar.e && m1h.a(this.a, umhVar.a) && m1h.a(this.b, umhVar.b) && m1h.a(this.f, umhVar.f) && m1h.a(this.n, umhVar.n) && m1h.a(this.r, umhVar.r) && Arrays.equals(this.h, umhVar.h);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Boolean.valueOf(this.c), Integer.valueOf(this.d), Boolean.valueOf(this.e), this.f, Integer.valueOf(Arrays.hashCode(this.h)), this.n, this.r});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.l(parcel, 2, this.b);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        s4h.l(parcel, 6, this.f);
        s4h.o(parcel, 7, this.h, i);
        s4h.l(parcel, 11, this.n);
        s4h.k(parcel, 12, this.r, i);
        s4h.s(parcel, r);
    }
}
