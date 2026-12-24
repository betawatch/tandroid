// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class iu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<iu3> CREATOR = new m41(15);
    public final hu3[] a;
    public int b;
    public final String c;
    public final int d;

    public iu3(Parcel parcel) {
        this.c = parcel.readString();
        hu3[] hu3VarArr = (hu3[]) parcel.createTypedArray(hu3.CREATOR);
        String str = spc.a;
        this.a = hu3VarArr;
        this.d = hu3VarArr.length;
    }

    public final iu3 a(String str) {
        return Objects.equals(this.c, str) ? this : new iu3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        hu3 hu3Var = (hu3) obj;
        hu3 hu3Var2 = (hu3) obj2;
        UUID uuid = x61.b;
        return uuid.equals(hu3Var.b) ? uuid.equals(hu3Var2.b) ? 0 : 1 : hu3Var.b.compareTo(hu3Var2.b);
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
        if (obj != null && iu3.class == obj.getClass()) {
            iu3 iu3Var = (iu3) obj;
            if (Objects.equals(this.c, iu3Var.c) && Arrays.equals(this.a, iu3Var.a)) {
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

    public iu3(String str, boolean z, hu3... hu3VarArr) {
        this.c = str;
        hu3VarArr = z ? (hu3[]) hu3VarArr.clone() : hu3VarArr;
        this.a = hu3VarArr;
        this.d = hu3VarArr.length;
        Arrays.sort(hu3VarArr, this);
    }

    public iu3(String str, ArrayList arrayList) {
        this(str, false, (hu3[]) arrayList.toArray(new hu3[0]));
    }
}
