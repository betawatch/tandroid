// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class c68 extends c4 {
    public static final Parcelable.Creator<c68> CREATOR = new efd(4);
    public String a;
    public pd1 b;
    public UserAddress c;
    public l78 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.k(parcel, 2, this.b, i);
        x3f.k(parcel, 3, this.c, i);
        x3f.k(parcel, 4, this.d, i);
        x3f.l(parcel, 5, this.e);
        x3f.b(parcel, 6, this.f);
        x3f.l(parcel, 7, this.h);
        x3f.b(parcel, 8, this.n);
        x3f.s(parcel, r);
    }
}
