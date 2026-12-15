// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k2f extends c4 {
    public static final Parcelable.Creator<k2f> CREATOR = new lxe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public k2f(int i, int i2, float f, int i3) {
        if (i != 1) {
            ji6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(1);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        q9f.s(parcel, r);
    }
}
