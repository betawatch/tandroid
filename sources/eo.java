// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class eo extends c4 {
    public static final Parcelable.Creator<eo> CREATOR = new p8d((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public eo(ArrayList arrayList, boolean z, String str, String str2) {
        vye.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static eo b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(rv6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((uv7) it.next()).a());
        }
        return new eo(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof eo)) {
            return false;
        }
        eo eoVar = (eo) obj;
        return this.b == eoVar.b && txe.a(this.a, eoVar.a) && txe.a(this.c, eoVar.c) && txe.a(this.d, eoVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.p(parcel, 1, this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        a1f.l(parcel, 3, this.c);
        a1f.l(parcel, 4, this.d);
        a1f.s(parcel, r);
    }
}
