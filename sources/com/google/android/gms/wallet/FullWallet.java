package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new yse((byte) 22);
    public String a;
    public String b;
    public vid c;
    public String d;
    public fgd e;
    public fgd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public xu5[] s;
    public b88 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.k(parcel, 4, this.c, i);
        v4f.l(parcel, 5, this.d);
        v4f.k(parcel, 6, this.e, i);
        v4f.k(parcel, 7, this.f, i);
        v4f.m(parcel, 8, this.h);
        v4f.k(parcel, 9, this.n, i);
        v4f.k(parcel, 10, this.r, i);
        v4f.o(parcel, 11, this.s, i);
        v4f.k(parcel, 12, this.w, i);
        v4f.s(parcel, r);
    }
}
