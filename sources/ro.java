// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ro extends c4 {
    public static final Parcelable.Creator<ro> CREATOR = new kcd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public ro(ArrayList arrayList, boolean z, String str, String str2) {
        v2f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static ro b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(ky6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((wy7) it.next()).a());
        }
        return new ro(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ro)) {
            return false;
        }
        ro roVar = (ro) obj;
        return this.b == roVar.b && q1f.a(this.a, roVar.a) && q1f.a(this.c, roVar.c) && q1f.a(this.d, roVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.p(parcel, 1, this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        w4f.l(parcel, 3, this.c);
        w4f.l(parcel, 4, this.d);
        w4f.s(parcel, r);
    }
}
