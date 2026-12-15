// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class gu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<gu3> CREATOR = new p41(15);
    public final fu3[] a;
    public int b;
    public final String c;
    public final int d;

    public gu3(Parcel parcel) {
        this.c = parcel.readString();
        fu3[] fu3VarArr = (fu3[]) parcel.createTypedArray(fu3.CREATOR);
        String str = nmc.a;
        this.a = fu3VarArr;
        this.d = fu3VarArr.length;
    }

    public final gu3 a(String str) {
        return Objects.equals(this.c, str) ? this : new gu3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        fu3 fu3Var = (fu3) obj;
        fu3 fu3Var2 = (fu3) obj2;
        UUID uuid = a71.b;
        return uuid.equals(fu3Var.b) ? uuid.equals(fu3Var2.b) ? 0 : 1 : fu3Var.b.compareTo(fu3Var2.b);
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
        if (obj != null && gu3.class == obj.getClass()) {
            gu3 gu3Var = (gu3) obj;
            if (Objects.equals(this.c, gu3Var.c) && Arrays.equals(this.a, gu3Var.a)) {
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

    public gu3(String str, boolean z, fu3... fu3VarArr) {
        this.c = str;
        fu3VarArr = z ? (fu3[]) fu3VarArr.clone() : fu3VarArr;
        this.a = fu3VarArr;
        this.d = fu3VarArr.length;
        Arrays.sort(fu3VarArr, this);
    }

    public gu3(String str, ArrayList arrayList) {
        this(str, false, (fu3[]) arrayList.toArray(new fu3[0]));
    }
}
