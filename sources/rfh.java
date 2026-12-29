// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rfh extends c4 {
    public static final Parcelable.Creator<rfh> CREATOR = new o4h((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public rfh(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        n0i.s(parcel, r);
    }
}
