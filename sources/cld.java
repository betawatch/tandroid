// default package

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class cld extends c4 {
    public static final Parcelable.Creator<cld> CREATOR = new jid(20);
    public final String a;
    public final String b;
    public final int c;
    public final int d;

    public cld(int i, int i2, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.d);
        i7f.s(parcel, r);
    }
}
