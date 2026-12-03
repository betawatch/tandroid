// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ozc extends c4 {
    public static final Parcelable.Creator<ozc> CREATOR = new kbf((byte) 9);
    public String a;
    public String b;
    public lxb c;
    public rgc d;
    public rgc e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.k(parcel, 4, this.c, i);
        v4f.k(parcel, 5, this.d, i);
        v4f.k(parcel, 6, this.e, i);
        v4f.s(parcel, r);
    }
}
