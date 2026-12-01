package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new ase((byte) 22);
    public String a;
    public String b;
    public xhd c;
    public String d;
    public hfd e;
    public hfd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public du5[] s;
    public m78 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.k(parcel, 4, this.c, i);
        y3f.l(parcel, 5, this.d);
        y3f.k(parcel, 6, this.e, i);
        y3f.k(parcel, 7, this.f, i);
        y3f.m(parcel, 8, this.h);
        y3f.k(parcel, 9, this.n, i);
        y3f.k(parcel, 10, this.r, i);
        y3f.o(parcel, 11, this.s, i);
        y3f.k(parcel, 12, this.w, i);
        y3f.s(parcel, r);
    }
}
