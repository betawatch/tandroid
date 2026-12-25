package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new grf((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public lwd e;
    public lwd f;
    public sv6[] h;
    public t68[] n;
    public UserAddress r;
    public UserAddress s;
    public w36[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.m(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.k(parcel, 6, this.e, i);
        nlf.k(parcel, 7, this.f, i);
        nlf.o(parcel, 8, this.h, i);
        nlf.o(parcel, 9, this.n, i);
        nlf.k(parcel, 10, this.r, i);
        nlf.k(parcel, 11, this.s, i);
        nlf.o(parcel, 12, this.w, i);
        nlf.s(parcel, r);
    }
}
