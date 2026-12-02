// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class fke extends c4 {
    public static final Parcelable.Creator<fke> CREATOR = new a9e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public fke(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        y3f.s(parcel, r);
    }
}
