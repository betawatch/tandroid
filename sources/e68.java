// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class e68 extends c4 {
    public static final Parcelable.Creator<e68> CREATOR = new ffd(4);
    public String a;
    public pd1 b;
    public UserAddress c;
    public m78 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.k(parcel, 2, this.b, i);
        y3f.k(parcel, 3, this.c, i);
        y3f.k(parcel, 4, this.d, i);
        y3f.l(parcel, 5, this.e);
        y3f.b(parcel, 6, this.f);
        y3f.l(parcel, 7, this.h);
        y3f.b(parcel, 8, this.n);
        y3f.s(parcel, r);
    }
}
