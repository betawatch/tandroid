// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class e7h extends e4 {
    public static final Parcelable.Creator<e7h> CREATOR = new d3h((byte) 12);
    public final int a;
    public final boolean b;

    public e7h(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.s(parcel, r);
    }
}
