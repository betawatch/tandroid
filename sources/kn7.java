// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class kn7 extends c4 {
    public static final Parcelable.Creator<kn7> CREATOR = new q37((byte) 29);
    public final boolean a;
    public final int b;

    public kn7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.s(parcel, r);
    }
}
