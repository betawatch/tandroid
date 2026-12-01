// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class axe extends c4 {
    public static final Parcelable.Creator<axe> CREATOR = new ase((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public axe(int i, int i2, float f, int i3) {
        if (i != 1) {
            te6.i("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(1);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        y3f.s(parcel, r);
    }
}
