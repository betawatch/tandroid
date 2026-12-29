package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new mnh((byte) 22);
    public String a;
    public String b;
    public odg c;
    public String d;
    public bbg e;
    public bbg f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public ey5[] s;
    public id8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.k(parcel, 4, this.c, i);
        n0i.l(parcel, 5, this.d);
        n0i.k(parcel, 6, this.e, i);
        n0i.k(parcel, 7, this.f, i);
        n0i.m(parcel, 8, this.h);
        n0i.k(parcel, 9, this.n, i);
        n0i.k(parcel, 10, this.r, i);
        n0i.o(parcel, 11, this.s, i);
        n0i.k(parcel, 12, this.w, i);
        n0i.s(parcel, r);
    }
}
