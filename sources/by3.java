// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class by3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<by3> CREATOR = new e61(15);
    public final ay3[] a;
    public int b;
    public final String c;
    public final int d;

    public by3(Parcel parcel) {
        this.c = parcel.readString();
        ay3[] ay3VarArr = (ay3[]) parcel.createTypedArray(ay3.CREATOR);
        String str = swc.a;
        this.a = ay3VarArr;
        this.d = ay3VarArr.length;
    }

    public final by3 a(String str) {
        return Objects.equals(this.c, str) ? this : new by3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ay3 ay3Var = (ay3) obj;
        ay3 ay3Var2 = (ay3) obj2;
        UUID uuid = p81.b;
        return uuid.equals(ay3Var.b) ? uuid.equals(ay3Var2.b) ? 0 : 1 : ay3Var.b.compareTo(ay3Var2.b);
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
        if (obj != null && by3.class == obj.getClass()) {
            by3 by3Var = (by3) obj;
            if (Objects.equals(this.c, by3Var.c) && Arrays.equals(this.a, by3Var.a)) {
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

    public by3(String str, boolean z, ay3... ay3VarArr) {
        this.c = str;
        ay3VarArr = z ? (ay3[]) ay3VarArr.clone() : ay3VarArr;
        this.a = ay3VarArr;
        this.d = ay3VarArr.length;
        Arrays.sort(ay3VarArr, this);
    }

    public by3(String str, ArrayList arrayList) {
        this(str, false, (ay3[]) arrayList.toArray(new ay3[0]));
    }
}
