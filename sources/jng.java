// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jng extends c4 {
    public static final Parcelable.Creator<jng> CREATOR = new y8g((byte) 27);
    public final int a;
    public final int b;

    public jng(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        s4h.s(parcel, r);
    }
}
