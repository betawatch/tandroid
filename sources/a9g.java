// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class a9g extends c4 {
    public static final Parcelable.Creator<a9g> CREATOR = new yzf((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        int i2 = this.a;
        s4h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        s4h.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        s4h.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        s4h.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        s4h.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        s4h.q(parcel, 7, 4);
        parcel.writeFloat(f);
        s4h.s(parcel, r);
    }
}
