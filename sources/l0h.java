// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l0h extends e4 {
    public static final Parcelable.Creator<l0h> CREATOR = new w2h((byte) 15);
    public final long a;
    public final gg5[] b;
    public final int c;
    public final boolean d;

    public l0h(long j, gg5[] gg5VarArr, int i, boolean z) {
        this.a = j;
        this.b = gg5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        c9i.o(parcel, 3, this.b, i);
        c9i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        c9i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        c9i.s(parcel, r);
    }
}
