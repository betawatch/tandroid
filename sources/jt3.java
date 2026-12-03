// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class jt3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<jt3> CREATOR = new f41(15);
    public final it3[] a;
    public int b;
    public final String c;
    public final int d;

    public jt3(Parcel parcel) {
        this.c = parcel.readString();
        it3[] it3VarArr = (it3[]) parcel.createTypedArray(it3.CREATOR);
        String str = hic.a;
        this.a = it3VarArr;
        this.d = it3VarArr.length;
    }

    public final jt3 a(String str) {
        return Objects.equals(this.c, str) ? this : new jt3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        it3 it3Var = (it3) obj;
        it3 it3Var2 = (it3) obj2;
        UUID uuid = n61.b;
        return uuid.equals(it3Var.b) ? uuid.equals(it3Var2.b) ? 0 : 1 : it3Var.b.compareTo(it3Var2.b);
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
        if (obj != null && jt3.class == obj.getClass()) {
            jt3 jt3Var = (jt3) obj;
            if (Objects.equals(this.c, jt3Var.c) && Arrays.equals(this.a, jt3Var.a)) {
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

    public jt3(String str, boolean z, it3... it3VarArr) {
        this.c = str;
        it3VarArr = z ? (it3[]) it3VarArr.clone() : it3VarArr;
        this.a = it3VarArr;
        this.d = it3VarArr.length;
        Arrays.sort(it3VarArr, this);
    }

    public jt3(String str, ArrayList arrayList) {
        this(str, false, (it3[]) arrayList.toArray(new it3[0]));
    }
}
