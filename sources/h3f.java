// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class h3f extends c4 {
    public static final Parcelable.Creator<h3f> CREATOR = new zse((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        int i2 = this.a;
        w4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        w4f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        w4f.s(parcel, r);
    }
}
