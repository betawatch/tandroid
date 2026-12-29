package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new w5i((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public bbg e;
    public bbg f;
    public bq6[] h;
    public b18[] n;
    public UserAddress r;
    public UserAddress s;
    public ey5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.m(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.k(parcel, 6, this.e, i);
        n0i.k(parcel, 7, this.f, i);
        n0i.o(parcel, 8, this.h, i);
        n0i.o(parcel, 9, this.n, i);
        n0i.k(parcel, 10, this.r, i);
        n0i.k(parcel, 11, this.s, i);
        n0i.o(parcel, 12, this.w, i);
        n0i.s(parcel, r);
    }
}
