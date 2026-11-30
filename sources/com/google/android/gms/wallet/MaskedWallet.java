package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new i9f((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public ded e;
    public ded f;
    public rk6[] h;
    public ju7[] n;
    public UserAddress r;
    public UserAddress s;
    public gt5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.m(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.k(parcel, 6, this.e, i);
        u2f.k(parcel, 7, this.f, i);
        u2f.o(parcel, 8, this.h, i);
        u2f.o(parcel, 9, this.n, i);
        u2f.k(parcel, 10, this.r, i);
        u2f.k(parcel, 11, this.s, i);
        u2f.o(parcel, 12, this.w, i);
        u2f.s(parcel, r);
    }
}
