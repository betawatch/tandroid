// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qh6 extends e4 {
    public static final Parcelable.Creator<qh6> CREATOR = new pig((byte) 8);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public qh6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o8i.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        o8i.s(parcel, r);
    }
}
