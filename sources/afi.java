// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class afi extends c4 {
    public static final Parcelable.Creator<afi> CREATOR = new w5i((byte) 18);
    public final int a;
    public final ArrayList b;
    public final urh c;

    public afi(int i, ArrayList arrayList, urh urhVar) {
        this.a = i;
        this.b = arrayList;
        this.c = urhVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.p(parcel, 2, this.b);
        n0i.k(parcel, 3, this.c, i);
        n0i.s(parcel, r);
    }
}
