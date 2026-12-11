// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qt3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<qt3> CREATOR = new p41(15);
    public final pt3[] a;
    public int b;
    public final String c;
    public final int d;

    public qt3(Parcel parcel) {
        this.c = parcel.readString();
        pt3[] pt3VarArr = (pt3[]) parcel.createTypedArray(pt3.CREATOR);
        String str = nkc.a;
        this.a = pt3VarArr;
        this.d = pt3VarArr.length;
    }

    public final qt3 a(String str) {
        return Objects.equals(this.c, str) ? this : new qt3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        pt3 pt3Var = (pt3) obj;
        pt3 pt3Var2 = (pt3) obj2;
        UUID uuid = x61.b;
        return uuid.equals(pt3Var.b) ? uuid.equals(pt3Var2.b) ? 0 : 1 : pt3Var.b.compareTo(pt3Var2.b);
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
        if (obj != null && qt3.class == obj.getClass()) {
            qt3 qt3Var = (qt3) obj;
            if (Objects.equals(this.c, qt3Var.c) && Arrays.equals(this.a, qt3Var.a)) {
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

    public qt3(String str, boolean z, pt3... pt3VarArr) {
        this.c = str;
        pt3VarArr = z ? (pt3[]) pt3VarArr.clone() : pt3VarArr;
        this.a = pt3VarArr;
        this.d = pt3VarArr.length;
        Arrays.sort(pt3VarArr, this);
    }

    public qt3(String str, ArrayList arrayList) {
        this(str, false, (pt3[]) arrayList.toArray(new pt3[0]));
    }
}
