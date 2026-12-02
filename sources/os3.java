// default package

import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class os3 implements Comparator, Parcelable {
    public static final Parcelable.Creator<os3> CREATOR = new s31(15);
    public final ns3[] a;
    public int b;
    public final String c;
    public final int d;

    public os3(Parcel parcel) {
        this.c = parcel.readString();
        ns3[] ns3VarArr = (ns3[]) parcel.createTypedArray(ns3.CREATOR);
        String str = mhc.a;
        this.a = ns3VarArr;
        this.d = ns3VarArr.length;
    }

    public final os3 a(String str) {
        return Objects.equals(this.c, str) ? this : new os3(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ns3 ns3Var = (ns3) obj;
        ns3 ns3Var2 = (ns3) obj2;
        UUID uuid = a61.b;
        return uuid.equals(ns3Var.b) ? uuid.equals(ns3Var2.b) ? 0 : 1 : ns3Var.b.compareTo(ns3Var2.b);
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
        if (obj != null && os3.class == obj.getClass()) {
            os3 os3Var = (os3) obj;
            if (Objects.equals(this.c, os3Var.c) && Arrays.equals(this.a, os3Var.a)) {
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

    public os3(String str, boolean z, ns3... ns3VarArr) {
        this.c = str;
        ns3VarArr = z ? (ns3[]) ns3VarArr.clone() : ns3VarArr;
        this.a = ns3VarArr;
        this.d = ns3VarArr.length;
        Arrays.sort(ns3VarArr, this);
    }

    public os3(String str, ArrayList arrayList) {
        this(str, false, (ns3[]) arrayList.toArray(new ns3[0]));
    }
}
