package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new lbf((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public ggd e;
    public ggd f;
    public jm6[] h;
    public ew7[] n;
    public UserAddress r;
    public UserAddress s;
    public yu5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.m(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.k(parcel, 6, this.e, i);
        w4f.k(parcel, 7, this.f, i);
        w4f.o(parcel, 8, this.h, i);
        w4f.o(parcel, 9, this.n, i);
        w4f.k(parcel, 10, this.r, i);
        w4f.k(parcel, 11, this.s, i);
        w4f.o(parcel, 12, this.w, i);
        w4f.s(parcel, r);
    }
}
