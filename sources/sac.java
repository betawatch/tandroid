// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class sac extends c4 {
    public static final Parcelable.Creator<sac> CREATOR = new jid((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        int i2 = this.a;
        i7f.q(parcel, 1, 4);
        parcel.writeInt(i2);
        i7f.l(parcel, 2, this.b);
        i7f.l(parcel, 3, this.c);
        i7f.s(parcel, r);
    }
}
