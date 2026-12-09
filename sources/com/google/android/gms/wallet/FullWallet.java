package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new mve((byte) 22);
    public String a;
    public String b;
    public jld c;
    public String d;
    public tid e;
    public tid f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public qw5[] s;
    public wa8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.k(parcel, 4, this.c, i);
        r7f.l(parcel, 5, this.d);
        r7f.k(parcel, 6, this.e, i);
        r7f.k(parcel, 7, this.f, i);
        r7f.m(parcel, 8, this.h);
        r7f.k(parcel, 9, this.n, i);
        r7f.k(parcel, 10, this.r, i);
        r7f.o(parcel, 11, this.s, i);
        r7f.k(parcel, 12, this.w, i);
        r7f.s(parcel, r);
    }
}
