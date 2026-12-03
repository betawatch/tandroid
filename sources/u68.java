// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class u68 extends c4 {
    public static final Parcelable.Creator<u68> CREATOR = new egd(4);
    public String a;
    public be1 b;
    public UserAddress c;
    public c88 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.k(parcel, 2, this.b, i);
        w4f.k(parcel, 3, this.c, i);
        w4f.k(parcel, 4, this.d, i);
        w4f.l(parcel, 5, this.e);
        w4f.b(parcel, 6, this.f);
        w4f.l(parcel, 7, this.h);
        w4f.b(parcel, 8, this.n);
        w4f.s(parcel, r);
    }
}
