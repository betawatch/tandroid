// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class dpe extends c4 {
    public static final Parcelable.Creator<dpe> CREATOR = new y9e((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public dpe(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        v4f.p(parcel, 4, this.c);
        v4f.s(parcel, r);
    }
}
