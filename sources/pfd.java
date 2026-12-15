// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class pfd extends c4 {
    public static final Parcelable.Creator<pfd> CREATOR = new r37((byte) 21);
    public final String a;

    public pfd(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.s(parcel, r);
    }
}
