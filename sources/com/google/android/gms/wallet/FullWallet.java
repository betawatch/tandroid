package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new zse((byte) 22);
    public String a;
    public String b;
    public wid c;
    public String d;
    public ggd e;
    public ggd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public yu5[] s;
    public c88 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.k(parcel, 4, this.c, i);
        w4f.l(parcel, 5, this.d);
        w4f.k(parcel, 6, this.e, i);
        w4f.k(parcel, 7, this.f, i);
        w4f.m(parcel, 8, this.h);
        w4f.k(parcel, 9, this.n, i);
        w4f.k(parcel, 10, this.r, i);
        w4f.o(parcel, 11, this.s, i);
        w4f.k(parcel, 12, this.w, i);
        w4f.s(parcel, r);
    }
}
