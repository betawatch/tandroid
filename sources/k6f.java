// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class k6f extends c4 {
    public static final Parcelable.Creator<k6f> CREATOR = new gre((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public k6f(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        umf.p(parcel, 4, this.c);
        umf.s(parcel, r);
    }
}
