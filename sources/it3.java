// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class it3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<it3> CREATOR = new e41(15);
    public final ht3[] a;
    public int b;
    public final String c;
    public final int d;

    public it3(Parcel parcel) {
        this.c = parcel.readString();
        ht3[] ht3VarArr = (ht3[]) parcel.createTypedArray(ht3.CREATOR);
        String str = hic.a;
        this.a = ht3VarArr;
        this.d = ht3VarArr.length;
    }

    public final it3 a(String str) {
        return Objects.equals(this.c, str) ? this : new it3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ht3 ht3Var = (ht3) obj;
        ht3 ht3Var2 = (ht3) obj2;
        UUID uuid = m61.b;
        return uuid.equals(ht3Var.b) ? uuid.equals(ht3Var2.b) ? 0 : 1 : ht3Var.b.compareTo(ht3Var2.b);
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
        if (obj != null && it3.class == obj.getClass()) {
            it3 it3Var = (it3) obj;
            if (Objects.equals(this.c, it3Var.c) && Arrays.equals(this.a, it3Var.a)) {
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

    public it3(String str, boolean z, ht3... ht3VarArr) {
        this.c = str;
        ht3VarArr = z ? (ht3[]) ht3VarArr.clone() : ht3VarArr;
        this.a = ht3VarArr;
        this.d = ht3VarArr.length;
        Arrays.sort(ht3VarArr, this);
    }

    public it3(String str, ArrayList arrayList) {
        this(str, false, (ht3[]) arrayList.toArray(new ht3[0]));
    }
}
