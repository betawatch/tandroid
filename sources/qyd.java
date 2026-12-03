// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class qyd extends c4 {
    public static final Parcelable.Creator<qyd> CREATOR = new a1e((byte) 15);
    public final long a;
    public final ii5[] b;
    public final int c;
    public final boolean d;

    public qyd(long j, ii5[] ii5VarArr, int i, boolean z) {
        this.a = j;
        this.b = ii5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        w4f.o(parcel, 3, this.b, i);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        w4f.s(parcel, r);
    }
}
