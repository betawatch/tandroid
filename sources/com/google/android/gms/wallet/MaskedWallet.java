package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new psf((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public uxd e;
    public uxd f;
    public vv6[] h;
    public h78[] n;
    public UserAddress r;
    public UserAddress s;
    public z36[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.m(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.k(parcel, 6, this.e, i);
        umf.k(parcel, 7, this.f, i);
        umf.o(parcel, 8, this.h, i);
        umf.o(parcel, 9, this.n, i);
        umf.k(parcel, 10, this.r, i);
        umf.k(parcel, 11, this.s, i);
        umf.o(parcel, 12, this.w, i);
        umf.s(parcel, r);
    }
}
