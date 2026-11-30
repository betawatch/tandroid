// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class s38 extends c4 {
    public static final Parcelable.Creator<s38> CREATOR = new jcd(4);
    public String a;
    public dd1 b;
    public UserAddress c;
    public a58 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.k(parcel, 2, this.b, i);
        a1f.k(parcel, 3, this.c, i);
        a1f.k(parcel, 4, this.d, i);
        a1f.l(parcel, 5, this.e);
        a1f.b(parcel, 6, this.f);
        a1f.l(parcel, 7, this.h);
        a1f.b(parcel, 8, this.n);
        a1f.s(parcel, r);
    }
}
