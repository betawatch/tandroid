package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new rpe((byte) 22);
    public String a;
    public String b;
    public nfd c;
    public String d;
    public xcd e;
    public xcd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public ys5[] s;
    public k58 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.k(parcel, 4, this.c, i);
        m1f.l(parcel, 5, this.d);
        m1f.k(parcel, 6, this.e, i);
        m1f.k(parcel, 7, this.f, i);
        m1f.m(parcel, 8, this.h);
        m1f.k(parcel, 9, this.n, i);
        m1f.k(parcel, 10, this.r, i);
        m1f.o(parcel, 11, this.s, i);
        m1f.k(parcel, 12, this.w, i);
        m1f.s(parcel, r);
    }
}
