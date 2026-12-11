// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class lgd extends c4 {
    public static final Parcelable.Creator<lgd> CREATOR = new qed((byte) 11);
    public final int a;
    public final ygd b;

    public lgd(int i, ygd ygdVar) {
        this.a = i;
        this.b = ygdVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.k(parcel, 2, this.b, i);
        i7f.s(parcel, r);
    }
}
