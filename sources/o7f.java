// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class o7f extends c4 {
    public static final Parcelable.Creator<o7f> CREATOR = new q7f((byte) 4);
    public final byte[] a;

    public o7f(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 1, this.a);
        a1f.s(parcel, r);
    }
}
