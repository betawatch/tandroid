// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class dfg extends e4 {
    public static final Parcelable.Creator<dfg> CREATOR = new reg((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public dfg(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9i.l(parcel, 2, this.b);
        c9i.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9i.s(parcel, r);
    }
}
