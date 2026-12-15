// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class mte extends c4 {
    public static final Parcelable.Creator<mte> CREATOR = new hee((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public mte(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        m9f.p(parcel, 4, this.c);
        m9f.s(parcel, r);
    }
}
