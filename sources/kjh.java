// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kjh extends c4 {
    public static final Parcelable.Creator<kjh> CREATOR = new gah((byte) 18);
    public final int a;
    public final ArrayList b;
    public final ewg c;

    public kjh(int i, ArrayList arrayList, ewg ewgVar) {
        this.a = i;
        this.b = arrayList;
        this.c = ewgVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.p(parcel, 2, this.b);
        s4h.k(parcel, 3, this.c, i);
        s4h.s(parcel, r);
    }
}
