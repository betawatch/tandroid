// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tsi extends e4 {
    public static final Parcelable.Creator<tsi> CREATOR = new vsi((byte) 0);
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public tsi(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9i.s(parcel, r);
    }
}
