// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ps3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<ps3> CREATOR = new g41(15);
    public final os3[] a;
    public int b;
    public final String c;
    public final int d;

    public ps3(Parcel parcel) {
        this.c = parcel.readString();
        os3[] os3VarArr = (os3[]) parcel.createTypedArray(os3.CREATOR);
        String str = ifc.a;
        this.a = os3VarArr;
        this.d = os3VarArr.length;
    }

    public final ps3 a(String str) {
        return Objects.equals(this.c, str) ? this : new ps3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        os3 os3Var = (os3) obj;
        os3 os3Var2 = (os3) obj2;
        UUID uuid = o61.b;
        return uuid.equals(os3Var.b) ? uuid.equals(os3Var2.b) ? 0 : 1 : os3Var.b.compareTo(os3Var2.b);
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
        if (obj != null && ps3.class == obj.getClass()) {
            ps3 ps3Var = (ps3) obj;
            if (Objects.equals(this.c, ps3Var.c) && Arrays.equals(this.a, ps3Var.a)) {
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

    public ps3(String str, boolean z, os3... os3VarArr) {
        this.c = str;
        os3VarArr = z ? (os3[]) os3VarArr.clone() : os3VarArr;
        this.a = os3VarArr;
        this.d = os3VarArr.length;
        Arrays.sort(os3VarArr, this);
    }

    public ps3(String str, ArrayList arrayList) {
        this(str, false, (os3[]) arrayList.toArray(new os3[0]));
    }
}
