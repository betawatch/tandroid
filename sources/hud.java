// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class hud extends c4 {
    public static final Parcelable.Creator<hud> CREATOR = new msd((byte) 11);
    public final int a;
    public final wud b;

    public hud(int i, wud wudVar) {
        this.a = i;
        this.b = wudVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 2, this.b, i);
        nlf.s(parcel, r);
    }
}
