// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class eq extends c4 {
    public static final Parcelable.Creator<eq> CREATOR = new mbf((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public eq(ArrayList arrayList, boolean z, String str, String str2) {
        t2h.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static eq b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(d77.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((m98) it.next()).a());
        }
        return new eq(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof eq)) {
            return false;
        }
        eq eqVar = (eq) obj;
        return this.b == eqVar.b && m1h.a(this.a, eqVar.a) && m1h.a(this.c, eqVar.c) && m1h.a(this.d, eqVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.p(parcel, 1, this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        s4h.l(parcel, 3, this.c);
        s4h.l(parcel, 4, this.d);
        s4h.s(parcel, r);
    }
}
