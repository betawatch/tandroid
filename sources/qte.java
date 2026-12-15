// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qte extends c4 {
    public static final Parcelable.Creator<qte> CREATOR = new lee((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public qte(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        q9f.p(parcel, 4, this.c);
        q9f.s(parcel, r);
    }
}
