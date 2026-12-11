package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new qdf((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public lid e;
    public lid f;
    public eo6[] h;
    public my7[] n;
    public UserAddress r;
    public UserAddress s;
    public ow5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 2, this.a);
        i7f.l(parcel, 3, this.b);
        i7f.m(parcel, 4, this.c);
        i7f.l(parcel, 5, this.d);
        i7f.k(parcel, 6, this.e, i);
        i7f.k(parcel, 7, this.f, i);
        i7f.o(parcel, 8, this.h, i);
        i7f.o(parcel, 9, this.n, i);
        i7f.k(parcel, 10, this.r, i);
        i7f.k(parcel, 11, this.s, i);
        i7f.o(parcel, 12, this.w, i);
        i7f.s(parcel, r);
    }
}
