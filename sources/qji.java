// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qji extends e4 {
    public static final Parcelable.Creator<qji> CREATOR = new kdi(11);
    public final float a;
    public final int b;

    public qji(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.s(parcel, r);
    }
}
