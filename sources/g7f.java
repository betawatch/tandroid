// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class g7f extends c4 {
    public static final Parcelable.Creator<g7f> CREATOR = new xwe((byte) 20);
    public final byte[] a;

    public g7f(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.c(parcel, 2, this.a);
        c9f.s(parcel, r);
    }
}
