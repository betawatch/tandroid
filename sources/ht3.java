// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ht3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<ht3> CREATOR = new m41(15);
    public final gt3[] a;
    public int b;
    public final String c;
    public final int d;

    public ht3(Parcel parcel) {
        this.c = parcel.readString();
        gt3[] gt3VarArr = (gt3[]) parcel.createTypedArray(gt3.CREATOR);
        String str = pjf.a;
        this.a = gt3VarArr;
        this.d = gt3VarArr.length;
    }

    public final ht3 a(String str) {
        return Objects.equals(this.c, str) ? this : new ht3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        gt3 gt3Var = (gt3) obj;
        gt3 gt3Var2 = (gt3) obj2;
        UUID uuid = w61.b;
        return uuid.equals(gt3Var.b) ? uuid.equals(gt3Var2.b) ? 0 : 1 : gt3Var.b.compareTo(gt3Var2.b);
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
        if (obj != null && ht3.class == obj.getClass()) {
            ht3 ht3Var = (ht3) obj;
            if (Objects.equals(this.c, ht3Var.c) && Arrays.equals(this.a, ht3Var.a)) {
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

    public ht3(String str, boolean z, gt3... gt3VarArr) {
        this.c = str;
        gt3VarArr = z ? (gt3[]) gt3VarArr.clone() : gt3VarArr;
        this.a = gt3VarArr;
        this.d = gt3VarArr.length;
        Arrays.sort(gt3VarArr, this);
    }

    public ht3(String str, ArrayList arrayList) {
        this(str, false, (gt3[]) arrayList.toArray(new gt3[0]));
    }
}
