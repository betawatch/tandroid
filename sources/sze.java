// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sze extends c4 {
    public static final Parcelable.Creator<sze> CREATOR = new tue((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public sze(int i, int i2, float f, int i3) {
        if (i != 1) {
            eg6.i("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(1);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        u6f.s(parcel, r);
    }
}
