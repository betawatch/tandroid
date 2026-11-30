// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ko5 extends c4 {
    public static final Parcelable.Creator<ko5> CREATOR = new w7e((byte) 21);
    public final int a;
    public final int b;
    public final int c;

    public ko5(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u2f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
