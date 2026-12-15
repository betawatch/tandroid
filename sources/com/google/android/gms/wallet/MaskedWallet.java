package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new iff((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public fkd e;
    public fkd f;
    public ap6[] h;
    public lz7[] n;
    public UserAddress r;
    public UserAddress s;
    public kx5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.m(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.k(parcel, 6, this.e, i);
        c9f.k(parcel, 7, this.f, i);
        c9f.o(parcel, 8, this.h, i);
        c9f.o(parcel, 9, this.n, i);
        c9f.k(parcel, 10, this.r, i);
        c9f.k(parcel, 11, this.s, i);
        c9f.o(parcel, 12, this.w, i);
        c9f.s(parcel, r);
    }
}
