// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dd1 extends c4 {
    public static final Parcelable.Creator<dd1> CREATOR = new exd(18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.l(parcel, 3, this.c);
        int i2 = this.d;
        a1f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        a1f.k(parcel, 5, this.e, i);
        a1f.s(parcel, r);
    }
}
