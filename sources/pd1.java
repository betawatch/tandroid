// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class pd1 extends c4 {
    public static final Parcelable.Creator<pd1> CREATOR = new a0e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.l(parcel, 3, this.c);
        int i2 = this.d;
        y3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        y3f.k(parcel, 5, this.e, i);
        y3f.s(parcel, r);
    }
}
