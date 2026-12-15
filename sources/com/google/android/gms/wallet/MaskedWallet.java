package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new uff((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public qkd e;
    public qkd f;
    public dp6[] h;
    public pz7[] n;
    public UserAddress r;
    public UserAddress s;
    public nx5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.m(parcel, 4, this.c);
        o9f.l(parcel, 5, this.d);
        o9f.k(parcel, 6, this.e, i);
        o9f.k(parcel, 7, this.f, i);
        o9f.o(parcel, 8, this.h, i);
        o9f.o(parcel, 9, this.n, i);
        o9f.k(parcel, 10, this.r, i);
        o9f.k(parcel, 11, this.s, i);
        o9f.o(parcel, 12, this.w, i);
        o9f.s(parcel, r);
    }
}
