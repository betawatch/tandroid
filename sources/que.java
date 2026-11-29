// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class que extends c4 {
    public static final Parcelable.Creator<que> CREATOR = new rpe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public que(int i, int i2, float f, int i3) {
        if (i != 1) {
            no5.i("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(1);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        m1f.s(parcel, r);
    }
}
