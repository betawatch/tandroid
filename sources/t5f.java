// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class t5f extends c4 {
    public static final Parcelable.Creator<t5f> CREATOR = new t0f((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public t5f(int i, int i2, float f, int i3) {
        if (i != 1) {
            vi6.i("Unknown language.");
            throw null;
        }
        this.a = i2;
        this.b = f;
        this.c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(1);
        vcf.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        vcf.s(parcel, r);
    }
}
