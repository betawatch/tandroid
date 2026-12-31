// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class lji extends e4 {
    public static final Parcelable.Creator<lji> CREATOR = new kdi((byte) 10);
    public final String a;
    public final float b;
    public final String c;
    public final int d;

    public lji(float f, int i, String str, String str2) {
        this.a = str;
        this.b = f;
        this.c = str2;
        this.d = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeFloat(this.b);
        o8i.l(parcel, 3, this.c);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o8i.s(parcel, r);
    }
}
