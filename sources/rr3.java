// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class rr3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<rr3> CREATOR = new h31(15);
    public final qr3[] a;
    public int b;
    public final String c;
    public final int d;

    public rr3(Parcel parcel) {
        this.c = parcel.readString();
        qr3[] qr3VarArr = (qr3[]) parcel.createTypedArray(qr3.CREATOR);
        String str = xec.a;
        this.a = qr3VarArr;
        this.d = qr3VarArr.length;
    }

    public final rr3 a(String str) {
        return Objects.equals(this.c, str) ? this : new rr3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        qr3 qr3Var = (qr3) obj;
        qr3 qr3Var2 = (qr3) obj2;
        UUID uuid = p51.b;
        return uuid.equals(qr3Var.b) ? uuid.equals(qr3Var2.b) ? 0 : 1 : qr3Var.b.compareTo(qr3Var2.b);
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
        if (obj != null && rr3.class == obj.getClass()) {
            rr3 rr3Var = (rr3) obj;
            if (Objects.equals(this.c, rr3Var.c) && Arrays.equals(this.a, rr3Var.a)) {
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

    public rr3(String str, boolean z, qr3... qr3VarArr) {
        this.c = str;
        qr3VarArr = z ? (qr3[]) qr3VarArr.clone() : qr3VarArr;
        this.a = qr3VarArr;
        this.d = qr3VarArr.length;
        Arrays.sort(qr3VarArr, this);
    }

    public rr3(String str, ArrayList arrayList) {
        this(str, false, (qr3[]) arrayList.toArray(new qr3[0]));
    }
}
