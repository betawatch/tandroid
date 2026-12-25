// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class k0g extends c4 {
    public static final Parcelable.Creator<k0g> CREATOR = new grf((byte) 18);
    public final int a;
    public final ArrayList b;
    public final edf c;

    public k0g(int i, ArrayList arrayList, edf edfVar) {
        this.a = i;
        this.b = arrayList;
        this.c = edfVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.p(parcel, 2, this.b);
        nlf.k(parcel, 3, this.c, i);
        nlf.s(parcel, r);
    }
}
