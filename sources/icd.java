// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class icd extends c4 {
    public static final Parcelable.Creator<icd> CREATOR = new had((byte) 12);
    public final int a;
    public final gt2 b;
    public final rcd c;

    public icd(int i, gt2 gt2Var, rcd rcdVar) {
        this.a = i;
        this.b = gt2Var;
        this.c = rcdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.k(parcel, 2, this.b, i);
        u2f.k(parcel, 3, this.c, i);
        u2f.s(parcel, r);
    }
}
