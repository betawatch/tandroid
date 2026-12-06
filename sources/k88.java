// default package

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class k88 extends c4 {
    public static final Parcelable.Creator<k88> CREATOR = new yhd(4);
    public String a;
    public he1 b;
    public UserAddress c;
    public r98 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.k(parcel, 2, this.b, i);
        u6f.k(parcel, 3, this.c, i);
        u6f.k(parcel, 4, this.d, i);
        u6f.l(parcel, 5, this.e);
        u6f.b(parcel, 6, this.f);
        u6f.l(parcel, 7, this.h);
        u6f.b(parcel, 8, this.n);
        u6f.s(parcel, r);
    }
}
