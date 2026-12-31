// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gnh extends e4 {
    public static final Parcelable.Creator<gnh> CREATOR = new cch((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public gnh(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        o8i.s(parcel, r);
    }
}
