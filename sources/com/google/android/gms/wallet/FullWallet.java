package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new fpe((byte) 22);
    public String a;
    public String b;
    public bfd c;
    public String d;
    public lcd e;
    public lcd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public ds5[] s;
    public a58 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.k(parcel, 4, this.c, i);
        a1f.l(parcel, 5, this.d);
        a1f.k(parcel, 6, this.e, i);
        a1f.k(parcel, 7, this.f, i);
        a1f.m(parcel, 8, this.h);
        a1f.k(parcel, 9, this.n, i);
        a1f.k(parcel, 10, this.r, i);
        a1f.o(parcel, 11, this.s, i);
        a1f.k(parcel, 12, this.w, i);
        a1f.s(parcel, r);
    }
}
