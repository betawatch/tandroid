// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dsi extends e4 {
    public static final Parcelable.Creator<dsi> CREATOR = new edi(27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public dsi(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9i.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        c9i.s(parcel, r);
    }
}
