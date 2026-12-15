// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hu3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<hu3> CREATOR = new p41(15);
    public final gu3[] a;
    public int b;
    public final String c;
    public final int d;

    public hu3(Parcel parcel) {
        this.c = parcel.readString();
        gu3[] gu3VarArr = (gu3[]) parcel.createTypedArray(gu3.CREATOR);
        String str = smc.a;
        this.a = gu3VarArr;
        this.d = gu3VarArr.length;
    }

    public final hu3 a(String str) {
        return Objects.equals(this.c, str) ? this : new hu3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        gu3 gu3Var = (gu3) obj;
        gu3 gu3Var2 = (gu3) obj2;
        UUID uuid = a71.b;
        return uuid.equals(gu3Var.b) ? uuid.equals(gu3Var2.b) ? 0 : 1 : gu3Var.b.compareTo(gu3Var2.b);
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
        if (obj != null && hu3.class == obj.getClass()) {
            hu3 hu3Var = (hu3) obj;
            if (Objects.equals(this.c, hu3Var.c) && Arrays.equals(this.a, hu3Var.a)) {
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

    public hu3(String str, boolean z, gu3... gu3VarArr) {
        this.c = str;
        gu3VarArr = z ? (gu3[]) gu3VarArr.clone() : gu3VarArr;
        this.a = gu3VarArr;
        this.d = gu3VarArr.length;
        Arrays.sort(gu3VarArr, this);
    }

    public hu3(String str, ArrayList arrayList) {
        this(str, false, (gu3[]) arrayList.toArray(new gu3[0]));
    }
}
