// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jph extends c4 {
    public static final Parcelable.Creator<jph> CREATOR = new gah(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public jph(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4h.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        s4h.s(parcel, r);
    }
}
