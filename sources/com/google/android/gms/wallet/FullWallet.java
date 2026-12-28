package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new sjh((byte) 22);
    public String a;
    public String b;
    public u9g c;
    public String d;
    public h7g e;
    public h7g f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public dy5[] s;
    public ob8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.k(parcel, 4, this.c, i);
        wwh.l(parcel, 5, this.d);
        wwh.k(parcel, 6, this.e, i);
        wwh.k(parcel, 7, this.f, i);
        wwh.m(parcel, 8, this.h);
        wwh.k(parcel, 9, this.n, i);
        wwh.k(parcel, 10, this.r, i);
        wwh.o(parcel, 11, this.s, i);
        wwh.k(parcel, 12, this.w, i);
        wwh.s(parcel, r);
    }
}
