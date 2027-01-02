// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tp extends e4 {
    public static final Parcelable.Creator<tp> CREATOR = new reg((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public tp(ArrayList arrayList, boolean z, String str, String str2) {
        c7i.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static tp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(wv6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((kx7) it.next()).a());
        }
        return new tp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof tp)) {
            return false;
        }
        tp tpVar = (tp) obj;
        return this.b == tpVar.b && y5i.a(this.a, tpVar.a) && y5i.a(this.c, tpVar.c) && y5i.a(this.d, tpVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.p(parcel, 1, this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9i.l(parcel, 3, this.c);
        c9i.l(parcel, 4, this.d);
        c9i.s(parcel, r);
    }
}
