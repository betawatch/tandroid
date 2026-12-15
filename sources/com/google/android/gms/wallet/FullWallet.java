package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new xwe((byte) 22);
    public String a;
    public String b;
    public vmd c;
    public String d;
    public fkd e;
    public fkd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public kx5[] s;
    public pb8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.k(parcel, 4, this.c, i);
        c9f.l(parcel, 5, this.d);
        c9f.k(parcel, 6, this.e, i);
        c9f.k(parcel, 7, this.f, i);
        c9f.m(parcel, 8, this.h);
        c9f.k(parcel, 9, this.n, i);
        c9f.k(parcel, 10, this.r, i);
        c9f.o(parcel, 11, this.s, i);
        c9f.k(parcel, 12, this.w, i);
        c9f.s(parcel, r);
    }
}
