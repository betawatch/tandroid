// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class bih extends c4 {
    public static final Parcelable.Creator<bih> CREATOR = new vbh(11);
    public final float a;
    public final int b;

    public bih(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        g6h.s(parcel, r);
    }
}
