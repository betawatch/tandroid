// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class fp extends c4 {
    public static final Parcelable.Creator<fp> CREATOR = new rgd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public fp(ArrayList arrayList, boolean z, String str, String str2) {
        j7f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static fp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(s07.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((l28) it.next()).a());
        }
        return new fp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof fp)) {
            return false;
        }
        fp fpVar = (fp) obj;
        return this.b == fpVar.b && h6f.a(this.a, fpVar.a) && h6f.a(this.c, fpVar.c) && h6f.a(this.d, fpVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.p(parcel, 1, this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m9f.l(parcel, 3, this.c);
        m9f.l(parcel, 4, this.d);
        m9f.s(parcel, r);
    }
}
