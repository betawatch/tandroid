// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class g2f extends c4 {
    public static final Parcelable.Creator<g2f> CREATOR = new hxe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public g2f(int i, int i2, float f, int i3) {
        if (i != 1) {
            gi6.j("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(1);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        m9f.s(parcel, r);
    }
}
