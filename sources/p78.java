// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p78 extends e4 {
    public static final Parcelable.Creator<p78> CREATOR = new pig(4);
    public String a;
    public de1 b;
    public UserAddress c;
    public t88 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.k(parcel, 2, this.b, i);
        o8i.k(parcel, 3, this.c, i);
        o8i.k(parcel, 4, this.d, i);
        o8i.l(parcel, 5, this.e);
        o8i.b(parcel, 6, this.f);
        o8i.l(parcel, 7, this.h);
        o8i.b(parcel, 8, this.n);
        o8i.s(parcel, r);
    }
}
