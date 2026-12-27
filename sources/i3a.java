// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i3a extends c4 {
    public static final Parcelable.Creator<i3a> CREATOR = new kff(17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public i3a(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        s4h.s(parcel, r);
    }
}
