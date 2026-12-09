// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rne extends c4 {
    public static final Parcelable.Creator<rne> CREATOR = new mce((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public rne(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        r7f.s(parcel, r);
    }
}
