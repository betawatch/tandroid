// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class se1 extends c4 {
    public static final Parcelable.Creator<se1> CREATOR = new pvg((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.l(parcel, 2, this.b);
        n0i.l(parcel, 3, this.c);
        int i2 = this.d;
        n0i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        n0i.k(parcel, 5, this.e, i);
        n0i.s(parcel, r);
    }
}
