package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new t0f((byte) 22);
    public String a;
    public String b;
    public qqd c;
    public String d;
    public aod e;
    public aod f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public ay5[] s;
    public kd8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.k(parcel, 4, this.c, i);
        ucf.l(parcel, 5, this.d);
        ucf.k(parcel, 6, this.e, i);
        ucf.k(parcel, 7, this.f, i);
        ucf.m(parcel, 8, this.h);
        ucf.k(parcel, 9, this.n, i);
        ucf.k(parcel, 10, this.r, i);
        ucf.o(parcel, 11, this.s, i);
        ucf.k(parcel, 12, this.w, i);
        ucf.s(parcel, r);
    }
}
