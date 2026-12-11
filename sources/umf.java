// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class umf extends c4 {
    public static final Parcelable.Creator<umf> CREATOR = new qdf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final mze c;

    public umf(int i, ArrayList arrayList, mze mzeVar) {
        this.a = i;
        this.b = arrayList;
        this.c = mzeVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.p(parcel, 2, this.b);
        i7f.k(parcel, 3, this.c, i);
        i7f.s(parcel, r);
    }
}
