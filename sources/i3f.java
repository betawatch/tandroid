// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class i3f extends c4 {
    public static final Parcelable.Creator<i3f> CREATOR = new zse((byte) 20);
    public final byte[] a;

    public i3f(byte[] bArr) {
        this.a = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.c(parcel, 2, this.a);
        w4f.s(parcel, r);
    }
}
