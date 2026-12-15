// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class nee extends c4 {
    public static final Parcelable.Creator<nee> CREATOR = new m5e((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        q9f.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        q9f.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        q9f.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        q9f.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        q9f.q(parcel, 7, 4);
        parcel.writeFloat(f);
        q9f.s(parcel, r);
    }
}
