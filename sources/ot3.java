// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ot3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<ot3> CREATOR = new k41(15);
    public final nt3[] a;
    public int b;
    public final String c;
    public final int d;

    public ot3(Parcel parcel) {
        this.c = parcel.readString();
        nt3[] nt3VarArr = (nt3[]) parcel.createTypedArray(nt3.CREATOR);
        String str = dkc.a;
        this.a = nt3VarArr;
        this.d = nt3VarArr.length;
    }

    public final ot3 a(String str) {
        return Objects.equals(this.c, str) ? this : new ot3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        nt3 nt3Var = (nt3) obj;
        nt3 nt3Var2 = (nt3) obj2;
        UUID uuid = s61.b;
        return uuid.equals(nt3Var.b) ? uuid.equals(nt3Var2.b) ? 0 : 1 : nt3Var.b.compareTo(nt3Var2.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ot3.class == obj.getClass()) {
            ot3 ot3Var = (ot3) obj;
            if (Objects.equals(this.c, ot3Var.c) && Arrays.equals(this.a, ot3Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        String str = this.c;
        int hashCode = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.a);
        this.b = hashCode;
        return hashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }

    public ot3(String str, boolean z, nt3... nt3VarArr) {
        this.c = str;
        nt3VarArr = z ? (nt3[]) nt3VarArr.clone() : nt3VarArr;
        this.a = nt3VarArr;
        this.d = nt3VarArr.length;
        Arrays.sort(nt3VarArr, this);
    }

    public ot3(String str, ArrayList arrayList) {
        this(str, false, (nt3[]) arrayList.toArray(new nt3[0]));
    }
}
