// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lh8 extends c4 {
    public static final Parcelable.Creator<lh8> CREATOR = new kff(4);
    public String a;
    public zf1 b;
    public UserAddress c;
    public si8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 1, this.a);
        s4h.k(parcel, 2, this.b, i);
        s4h.k(parcel, 3, this.c, i);
        s4h.k(parcel, 4, this.d, i);
        s4h.l(parcel, 5, this.e);
        s4h.b(parcel, 6, this.f);
        s4h.l(parcel, 7, this.h);
        s4h.b(parcel, 8, this.n);
        s4h.s(parcel, r);
    }
}
