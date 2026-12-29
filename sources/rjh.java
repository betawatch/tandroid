// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rjh extends c4 {
    public static final Parcelable.Creator<rjh> CREATOR = new o4h((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public rjh(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        n0i.p(parcel, 4, this.c);
        n0i.s(parcel, r);
    }
}
