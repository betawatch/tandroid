// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class urd extends c4 {
    public static final Parcelable.Creator<urd> CREATOR = new ynd(26);
    public final String a;
    public final ArrayList b;

    public urd(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
        raf.h(str);
        raf.h(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || urd.class != obj.getClass()) {
            return false;
        }
        urd urdVar = (urd) obj;
        String str = urdVar.a;
        String str2 = this.a;
        if (str2 != null) {
            if (!str2.equals(str)) {
                return false;
            }
        } else if (str != null) {
            return false;
        }
        ArrayList arrayList = urdVar.b;
        ArrayList arrayList2 = this.b;
        return arrayList2 != null ? arrayList2.equals(arrayList) : arrayList == null;
    }

    public final int hashCode() {
        String str = this.a;
        int hashCode = ((str != null ? str.hashCode() : 0) + 31) * 31;
        ArrayList arrayList = this.b;
        return hashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final String toString() {
        return o40.k("CapabilityInfo{", this.a, ", ", String.valueOf(this.b), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.p(parcel, 3, this.b);
        ucf.s(parcel, r);
    }
}
