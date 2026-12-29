// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u85 extends c4 {
    public static final Parcelable.Creator<u85> CREATOR = new zag((byte) 16);
    public final boolean a;

    public u85(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u85) && this.a == ((u85) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.s(parcel, r);
    }
}
