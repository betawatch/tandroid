// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class pd1 extends c4 {
    public static final Parcelable.Creator<pd1> CREATOR = new zzd((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.l(parcel, 2, this.b);
        x3f.l(parcel, 3, this.c);
        int i2 = this.d;
        x3f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        x3f.k(parcel, 5, this.e, i);
        x3f.s(parcel, r);
    }
}
