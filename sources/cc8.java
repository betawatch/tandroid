// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class cc8 extends c4 {
    public static final Parcelable.Creator<cc8> CREATOR = new ynd(4);
    public String a;
    public le1 b;
    public UserAddress c;
    public kd8 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.k(parcel, 2, this.b, i);
        ucf.k(parcel, 3, this.c, i);
        ucf.k(parcel, 4, this.d, i);
        ucf.l(parcel, 5, this.e);
        ucf.b(parcel, 6, this.f);
        ucf.l(parcel, 7, this.h);
        ucf.b(parcel, 8, this.n);
        ucf.s(parcel, r);
    }
}
