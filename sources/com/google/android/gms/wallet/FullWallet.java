package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new wrg((byte) 22);
    public String a;
    public String b;
    public yhf c;
    public String d;
    public mff e;
    public mff f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public p36[] s;
    public si8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.k(parcel, 4, this.c, i);
        s4h.l(parcel, 5, this.d);
        s4h.k(parcel, 6, this.e, i);
        s4h.k(parcel, 7, this.f, i);
        s4h.m(parcel, 8, this.h);
        s4h.k(parcel, 9, this.n, i);
        s4h.k(parcel, 10, this.r, i);
        s4h.o(parcel, 11, this.s, i);
        s4h.k(parcel, 12, this.w, i);
        s4h.s(parcel, r);
    }
}
