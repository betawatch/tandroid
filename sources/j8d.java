// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class j8d extends c4 {
    public static final Parcelable.Creator<j8d> CREATOR = new jz6((byte) 25);
    public final String a;

    public j8d(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.s(parcel, r);
    }
}
