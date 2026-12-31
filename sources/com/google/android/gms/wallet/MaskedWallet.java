package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class MaskedWallet extends e4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new kdi((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public rig e;
    public rig f;
    public km6[] h;
    public uw7[] n;
    public UserAddress r;
    public UserAddress s;
    public uu5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.m(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.k(parcel, 6, this.e, i);
        o8i.k(parcel, 7, this.f, i);
        o8i.o(parcel, 8, this.h, i);
        o8i.o(parcel, 9, this.n, i);
        o8i.k(parcel, 10, this.r, i);
        o8i.k(parcel, 11, this.s, i);
        o8i.o(parcel, 12, this.w, i);
        o8i.s(parcel, r);
    }
}
