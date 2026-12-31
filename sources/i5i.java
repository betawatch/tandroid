// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class i5i extends e4 {
    public static final Parcelable.Creator<i5i> CREATOR = new avh((byte) 5);
    public int a;
    public boolean b;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        o8i.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.s(parcel, r);
    }
}
