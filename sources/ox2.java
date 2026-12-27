// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ox2 extends c4 {
    public static final Parcelable.Creator<ox2> CREATOR = new wrg((byte) 24);
    public final i3a a;
    public final boolean b;
    public final boolean c;
    public final int[] d;
    public final int e;
    public final int[] f;

    public ox2(i3a i3aVar, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.a = i3aVar;
        this.b = z;
        this.c = z2;
        this.d = iArr;
        this.e = i;
        this.f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        s4h.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        s4h.g(parcel, 4, this.d);
        s4h.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        s4h.g(parcel, 6, this.f);
        s4h.s(parcel, r);
    }
}
