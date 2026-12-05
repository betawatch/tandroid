// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class so extends c4 {
    public static final Parcelable.Creator<so> CREATOR = new ydd((byte) 6);
    public final ArrayList a;
    public final boolean b;
    public final String c;
    public final String d;

    public so(ArrayList arrayList, boolean z, String str, String str2) {
        n4f.h(arrayList);
        this.a = arrayList;
        this.b = z;
        this.c = str;
        this.d = str2;
    }

    public static so b(List list, boolean z) {
        TreeSet treeSet = new TreeSet(wy6.h);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Collections.addAll(treeSet, ((e08) it.next()).a());
        }
        return new so(new ArrayList(treeSet), z, null, null);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof so)) {
            return false;
        }
        so soVar = (so) obj;
        return this.b == soVar.b && k3f.a(this.a, soVar.a) && k3f.a(this.c, soVar.c) && k3f.a(this.d, soVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.b), this.a, this.c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.p(parcel, 1, this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        q6f.l(parcel, 3, this.c);
        q6f.l(parcel, 4, this.d);
        q6f.s(parcel, r);
    }
}
