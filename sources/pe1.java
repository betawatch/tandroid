// default package

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class pe1 extends c4 {
    public static final Parcelable.Creator<pe1> CREATOR = new y4e(18);
    public String a;
    public String b;
    public String c;
    public int d;
    public UserAddress e;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.l(parcel, 2, this.b);
        c9f.l(parcel, 3, this.c);
        int i2 = this.d;
        c9f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        c9f.k(parcel, 5, this.e, i);
        c9f.s(parcel, r);
    }
}
