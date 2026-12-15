// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class eu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<eu3> CREATOR = new p41(15);
    public final du3[] a;
    public int b;
    public final String c;
    public final int d;

    public eu3(Parcel parcel) {
        this.c = parcel.readString();
        du3[] du3VarArr = (du3[]) parcel.createTypedArray(du3.CREATOR);
        String str = gmc.a;
        this.a = du3VarArr;
        this.d = du3VarArr.length;
    }

    public final eu3 a(String str) {
        return Objects.equals(this.c, str) ? this : new eu3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        du3 du3Var = (du3) obj;
        du3 du3Var2 = (du3) obj2;
        UUID uuid = a71.b;
        return uuid.equals(du3Var.b) ? uuid.equals(du3Var2.b) ? 0 : 1 : du3Var.b.compareTo(du3Var2.b);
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
        if (obj != null && eu3.class == obj.getClass()) {
            eu3 eu3Var = (eu3) obj;
            if (Objects.equals(this.c, eu3Var.c) && Arrays.equals(this.a, eu3Var.a)) {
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

    public eu3(String str, boolean z, du3... du3VarArr) {
        this.c = str;
        du3VarArr = z ? (du3[]) du3VarArr.clone() : du3VarArr;
        this.a = du3VarArr;
        this.d = du3VarArr.length;
        Arrays.sort(du3VarArr, this);
    }

    public eu3(String str, ArrayList arrayList) {
        this(str, false, (du3[]) arrayList.toArray(new du3[0]));
    }
}
