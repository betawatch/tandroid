// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class gzf extends c4 {
    public static final Parcelable.Creator<gzf> CREATOR = new cqf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final acf c;

    public gzf(int i, ArrayList arrayList, acf acfVar) {
        this.a = i;
        this.b = arrayList;
        this.c = acfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.p(parcel, 2, this.b);
        hkf.k(parcel, 3, this.c, i);
        hkf.s(parcel, r);
    }
}
