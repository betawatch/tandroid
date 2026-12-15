package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new lxe((byte) 22);
    public String a;
    public String b;
    public ind c;
    public String d;
    public skd e;
    public skd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public px5[] s;
    public vb8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.k(parcel, 4, this.c, i);
        q9f.l(parcel, 5, this.d);
        q9f.k(parcel, 6, this.e, i);
        q9f.k(parcel, 7, this.f, i);
        q9f.m(parcel, 8, this.h);
        q9f.k(parcel, 9, this.n, i);
        q9f.k(parcel, 10, this.r, i);
        q9f.o(parcel, 11, this.s, i);
        q9f.k(parcel, 12, this.w, i);
        q9f.s(parcel, r);
    }
}
