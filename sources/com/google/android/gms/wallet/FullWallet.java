package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new s7f((byte) 22);
    public String a;
    public String b;
    public sxd c;
    public String d;
    public gvd e;
    public gvd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public s26[] s;
    public mi8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.k(parcel, 4, this.c, i);
        hkf.l(parcel, 5, this.d);
        hkf.k(parcel, 6, this.e, i);
        hkf.k(parcel, 7, this.f, i);
        hkf.m(parcel, 8, this.h);
        hkf.k(parcel, 9, this.n, i);
        hkf.k(parcel, 10, this.r, i);
        hkf.o(parcel, 11, this.s, i);
        hkf.k(parcel, 12, this.w, i);
        hkf.s(parcel, r);
    }
}
