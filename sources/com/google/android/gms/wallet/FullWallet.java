package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new hxe((byte) 22);
    public String a;
    public String b;
    public end c;
    public String d;
    public okd e;
    public okd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public mx5[] s;
    public sb8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.k(parcel, 4, this.c, i);
        m9f.l(parcel, 5, this.d);
        m9f.k(parcel, 6, this.e, i);
        m9f.k(parcel, 7, this.f, i);
        m9f.m(parcel, 8, this.h);
        m9f.k(parcel, 9, this.n, i);
        m9f.k(parcel, 10, this.r, i);
        m9f.o(parcel, 11, this.s, i);
        m9f.k(parcel, 12, this.w, i);
        m9f.s(parcel, r);
    }
}
