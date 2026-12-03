// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class dle extends c4 {
    public static final Parcelable.Creator<dle> CREATOR = new y9e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public dle(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        v4f.s(parcel, r);
    }
}
