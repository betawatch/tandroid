// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class dd1 extends c4 {
    public static final Parcelable.Creator<dd1> CREATOR = new xyd((byte) 18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.l(parcel, 2, this.b);
        u2f.l(parcel, 3, this.c);
        int i2 = this.d;
        u2f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        u2f.k(parcel, 5, this.e, i);
        u2f.s(parcel, r);
    }
}
