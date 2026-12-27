package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new ltg((byte) 22);
    public String a;
    public String b;
    public njf c;
    public String d;
    public bhf e;
    public bhf f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public r36[] s;
    public uj8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.k(parcel, 4, this.c, i);
        g6h.l(parcel, 5, this.d);
        g6h.k(parcel, 6, this.e, i);
        g6h.k(parcel, 7, this.f, i);
        g6h.m(parcel, 8, this.h);
        g6h.k(parcel, 9, this.n, i);
        g6h.k(parcel, 10, this.r, i);
        g6h.o(parcel, 11, this.s, i);
        g6h.k(parcel, 12, this.w, i);
        g6h.s(parcel, r);
    }
}
