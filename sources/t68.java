// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class t68 extends c4 {
    public static final Parcelable.Creator<t68> CREATOR = new dgd(4);
    public String a;
    public be1 b;
    public UserAddress c;
    public b88 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.k(parcel, 2, this.b, i);
        v4f.k(parcel, 3, this.c, i);
        v4f.k(parcel, 4, this.d, i);
        v4f.l(parcel, 5, this.e);
        v4f.b(parcel, 6, this.f);
        v4f.l(parcel, 7, this.h);
        v4f.b(parcel, 8, this.n);
        v4f.s(parcel, r);
    }
}
