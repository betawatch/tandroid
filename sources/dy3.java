// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dy3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<dy3> CREATOR = new g61(15);
    public final cy3[] a;
    public int b;
    public final String c;
    public final int d;

    public dy3(Parcel parcel) {
        this.c = parcel.readString();
        cy3[] cy3VarArr = (cy3[]) parcel.createTypedArray(cy3.CREATOR);
        String str = ayc.a;
        this.a = cy3VarArr;
        this.d = cy3VarArr.length;
    }

    public final dy3 a(String str) {
        return Objects.equals(this.c, str) ? this : new dy3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        cy3 cy3Var = (cy3) obj;
        cy3 cy3Var2 = (cy3) obj2;
        UUID uuid = r81.b;
        return uuid.equals(cy3Var.b) ? uuid.equals(cy3Var2.b) ? 0 : 1 : cy3Var.b.compareTo(cy3Var2.b);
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
        if (obj != null && dy3.class == obj.getClass()) {
            dy3 dy3Var = (dy3) obj;
            if (Objects.equals(this.c, dy3Var.c) && Arrays.equals(this.a, dy3Var.a)) {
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

    public dy3(String str, boolean z, cy3... cy3VarArr) {
        this.c = str;
        cy3VarArr = z ? (cy3[]) cy3VarArr.clone() : cy3VarArr;
        this.a = cy3VarArr;
        this.d = cy3VarArr.length;
        Arrays.sort(cy3VarArr, this);
    }

    public dy3(String str, ArrayList arrayList) {
        this(str, false, (cy3[]) arrayList.toArray(new cy3[0]));
    }
}
