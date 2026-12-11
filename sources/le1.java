// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class le1 extends c4 {
    public static final Parcelable.Creator<le1> CREATOR = new g3e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.l(parcel, 2, this.b);
        i7f.l(parcel, 3, this.c);
        int i2 = this.d;
        i7f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        i7f.k(parcel, 5, this.e, i);
        i7f.s(parcel, r);
    }
}
