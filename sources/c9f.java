// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class c9f extends e4 {
    public static final Parcelable.Creator<c9f> CREATOR = new pig((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 1, 4);
        parcel.writeInt(i2);
        o8i.l(parcel, 2, this.b);
        o8i.l(parcel, 3, this.c);
        o8i.s(parcel, r);
    }
}
