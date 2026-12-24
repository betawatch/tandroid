package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new ejf((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public aod e;
    public aod f;
    public tp6[] h;
    public v08[] n;
    public UserAddress r;
    public UserAddress s;
    public ay5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.m(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.k(parcel, 6, this.e, i);
        ucf.k(parcel, 7, this.f, i);
        ucf.o(parcel, 8, this.h, i);
        ucf.o(parcel, 9, this.n, i);
        ucf.k(parcel, 10, this.r, i);
        ucf.k(parcel, 11, this.s, i);
        ucf.o(parcel, 12, this.w, i);
        ucf.s(parcel, r);
    }
}
