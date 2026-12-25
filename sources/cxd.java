// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cxd extends c4 {
    public static final Parcelable.Creator<cxd> CREATOR = new jwd((byte) 11);
    public final long a;

    public cxd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cxd) && this.a == ((cxd) obj).a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        nlf.s(parcel, r);
    }
}
