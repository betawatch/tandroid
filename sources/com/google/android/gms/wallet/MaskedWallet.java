package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new cqf((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public gvd e;
    public gvd f;
    public lu6[] h;
    public s58[] n;
    public UserAddress r;
    public UserAddress s;
    public s26[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.m(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.k(parcel, 6, this.e, i);
        hkf.k(parcel, 7, this.f, i);
        hkf.o(parcel, 8, this.h, i);
        hkf.o(parcel, 9, this.n, i);
        hkf.k(parcel, 10, this.r, i);
        hkf.k(parcel, 11, this.s, i);
        hkf.o(parcel, 12, this.w, i);
        hkf.s(parcel, r);
    }
}
