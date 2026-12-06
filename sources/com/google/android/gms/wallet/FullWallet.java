package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new tue((byte) 22);
    public String a;
    public String b;
    public qkd c;
    public String d;
    public aid e;
    public aid f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public mv5[] s;
    public r98 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.k(parcel, 4, this.c, i);
        u6f.l(parcel, 5, this.d);
        u6f.k(parcel, 6, this.e, i);
        u6f.k(parcel, 7, this.f, i);
        u6f.m(parcel, 8, this.h);
        u6f.k(parcel, 9, this.n, i);
        u6f.k(parcel, 10, this.r, i);
        u6f.o(parcel, 11, this.s, i);
        u6f.k(parcel, 12, this.w, i);
        u6f.s(parcel, r);
    }
}
