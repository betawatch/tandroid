// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ur3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<ur3> CREATOR = new h31(15);
    public final tr3[] a;
    public int b;
    public final String c;
    public final int d;

    public ur3(Parcel parcel) {
        this.c = parcel.readString();
        tr3[] tr3VarArr = (tr3[]) parcel.createTypedArray(tr3.CREATOR);
        String str = egc.a;
        this.a = tr3VarArr;
        this.d = tr3VarArr.length;
    }

    public final ur3 a(String str) {
        return Objects.equals(this.c, str) ? this : new ur3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        tr3 tr3Var = (tr3) obj;
        tr3 tr3Var2 = (tr3) obj2;
        UUID uuid = p51.b;
        return uuid.equals(tr3Var.b) ? uuid.equals(tr3Var2.b) ? 0 : 1 : tr3Var.b.compareTo(tr3Var2.b);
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
        if (obj != null && ur3.class == obj.getClass()) {
            ur3 ur3Var = (ur3) obj;
            if (Objects.equals(this.c, ur3Var.c) && Arrays.equals(this.a, ur3Var.a)) {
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

    public ur3(String str, boolean z, tr3... tr3VarArr) {
        this.c = str;
        tr3VarArr = z ? (tr3[]) tr3VarArr.clone() : tr3VarArr;
        this.a = tr3VarArr;
        this.d = tr3VarArr.length;
        Arrays.sort(tr3VarArr, this);
    }

    public ur3(String str, ArrayList arrayList) {
        this(str, false, (tr3[]) arrayList.toArray(new tr3[0]));
    }
}
