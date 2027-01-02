// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class nm9 extends e4 {
    public static final Parcelable.Creator<nm9> CREATOR = new jig(17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public nm9(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        c9i.s(parcel, r);
    }
}
