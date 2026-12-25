// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class cke extends c4 {
    public static final Parcelable.Creator<cke> CREATOR = new yge((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public cke(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        nlf.s(parcel, r);
    }
}
