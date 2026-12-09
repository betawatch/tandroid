// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ep extends c4 {
    public static final Parcelable.Creator<ep> CREATOR = new xed((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public ep(ArrayList arrayList, boolean z, String str, String str2) {
        o5f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static ep b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(g07.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((q18) it.next()).a());
        }
        return new ep(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ep)) {
            return false;
        }
        ep epVar = (ep) obj;
        return this.b == epVar.b && m4f.a(this.a, epVar.a) && m4f.a(this.c, epVar.c) && m4f.a(this.d, epVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.p(parcel, 1, this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        r7f.l(parcel, 3, this.c);
        r7f.l(parcel, 4, this.d);
        r7f.s(parcel, r);
    }
}
