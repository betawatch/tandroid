// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class fp extends c4 {
    public static final Parcelable.Creator<fp> CREATOR = new fkd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public fp(ArrayList arrayList, boolean z, String str, String str2) {
        raf.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static fp b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(y17.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((b48) it.next()).a());
        }
        return new fp(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof fp)) {
            return false;
        }
        fp fpVar = (fp) obj;
        return this.b == fpVar.b && o9f.a(this.a, fpVar.a) && o9f.a(this.c, fpVar.c) && o9f.a(this.d, fpVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.p(parcel, 1, this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        ucf.l(parcel, 3, this.c);
        ucf.l(parcel, 4, this.d);
        ucf.s(parcel, r);
    }
}
