package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new zre((byte) 22);
    public String a;
    public String b;
    public whd c;
    public String d;
    public gfd e;
    public gfd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public eu5[] s;
    public l78 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.k(parcel, 4, this.c, i);
        x3f.l(parcel, 5, this.d);
        x3f.k(parcel, 6, this.e, i);
        x3f.k(parcel, 7, this.f, i);
        x3f.m(parcel, 8, this.h);
        x3f.k(parcel, 9, this.n, i);
        x3f.k(parcel, 10, this.r, i);
        x3f.o(parcel, 11, this.s, i);
        x3f.k(parcel, 12, this.w, i);
        x3f.s(parcel, r);
    }
}
