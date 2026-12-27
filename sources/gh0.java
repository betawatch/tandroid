// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gh0 extends c4 {
    public static final Parcelable.Creator<gh0> CREATOR = new rqf(20);
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean h;
    public String n;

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
        int i5 = this.d;
        s4h.q(parcel, 5, 4);
        parcel.writeInt(i5);
        int i6 = this.e;
        s4h.q(parcel, 6, 4);
        parcel.writeInt(i6);
        int i7 = this.f;
        s4h.q(parcel, 7, 4);
        parcel.writeInt(i7);
        boolean z = this.h;
        s4h.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        s4h.l(parcel, 9, this.n);
        s4h.s(parcel, r);
    }
}
