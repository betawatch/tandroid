// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class eo extends c4 {
    public static final Parcelable.Creator<eo> CREATOR = new kbd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public eo(ArrayList arrayList, boolean z, String str, String str2) {
        w1f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static eo b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(sx6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((fy7) it.next()).a());
        }
        return new eo(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof eo)) {
            return false;
        }
        eo eoVar = (eo) obj;
        return this.b == eoVar.b && r0f.a(this.a, eoVar.a) && r0f.a(this.c, eoVar.c) && r0f.a(this.d, eoVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.p(parcel, 1, this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x3f.l(parcel, 3, this.c);
        x3f.l(parcel, 4, this.d);
        x3f.s(parcel, r);
    }
}
