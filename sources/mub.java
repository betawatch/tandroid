// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mub extends c4 {
    public static final Parcelable.Creator<mub> CREATOR = new rgd((byte) 0);
    public final int a;
    public List b;

    public mub(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.p(parcel, 2, this.b);
        m9f.s(parcel, r);
    }
}
