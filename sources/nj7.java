// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class nj7 extends c4 {
    public static final Parcelable.Creator<nj7> CREATOR = new lbd(13);
    public final int a;
    public final int b;
    public final int c;
    public final long d;
    public final long e;
    public final String f;
    public final String h;
    public final int n;
    public final int r;

    public nj7(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = j2;
        this.f = str;
        this.h = str2;
        this.n = i4;
        this.r = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        y3f.q(parcel, 4, 8);
        parcel.writeLong(this.d);
        y3f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        y3f.l(parcel, 6, this.f);
        y3f.l(parcel, 7, this.h);
        y3f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        y3f.q(parcel, 9, 4);
        parcel.writeInt(this.r);
        y3f.s(parcel, r);
    }
}
