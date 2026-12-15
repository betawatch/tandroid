// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pe1 extends c4 {
    public static final Parcelable.Creator<pe1> CREATOR = new m5e((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.l(parcel, 2, this.b);
        q9f.l(parcel, 3, this.c);
        int i2 = this.d;
        q9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        q9f.k(parcel, 5, this.e, i);
        q9f.s(parcel, r);
    }
}
