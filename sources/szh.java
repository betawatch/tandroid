// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class szh extends e4 {
    public static final Parcelable.Creator<szh> CREATOR = new tuh((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public szh(int i, int i2, float f, int i3) {
        if (i != 1) {
            ld6.l("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(1);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        c9i.s(parcel, r);
    }
}
