// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ka8 extends c4 {
    public static final Parcelable.Creator<ka8> CREATOR = new mkd(4);
    public String a;
    public pe1 b;
    public UserAddress c;
    public sb8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.k(parcel, 2, this.b, i);
        m9f.k(parcel, 3, this.c, i);
        m9f.k(parcel, 4, this.d, i);
        m9f.l(parcel, 5, this.e);
        m9f.b(parcel, 6, this.f);
        m9f.l(parcel, 7, this.h);
        m9f.b(parcel, 8, this.n);
        m9f.s(parcel, r);
    }
}
