// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sme extends c4 {
    public static final Parcelable.Creator<sme> CREATOR = new obe((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public sme(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        q6f.s(parcel, r);
    }
}
