// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cae extends c4 {
    public static final Parcelable.Creator<cae> CREATOR = new i5e((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public cae(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.s(parcel, r);
    }
}
