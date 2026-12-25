// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b5f extends c4 {
    public static final Parcelable.Creator<b5f> CREATOR = new xpe((byte) 28);
    public final int a;
    public final long b;
    public final ArrayList c;

    public b5f(int i, long j, ArrayList arrayList) {
        this.a = i;
        this.b = j;
        this.c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        nlf.p(parcel, 4, this.c);
        nlf.s(parcel, r);
    }
}
