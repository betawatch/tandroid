// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fed extends c4 {
    public static final Parcelable.Creator<fed> CREATOR = new kcd((byte) 11);
    public final int a;
    public final sed b;

    public fed(int i, sed sedVar) {
        this.a = i;
        this.b = sedVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 2, this.b, i);
        w4f.s(parcel, r);
    }
}
