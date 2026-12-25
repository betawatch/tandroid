package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new w8f((byte) 22);
    public String a;
    public String b;
    public xyd c;
    public String d;
    public lwd e;
    public lwd f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public w36[] s;
    public xi8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.k(parcel, 4, this.c, i);
        nlf.l(parcel, 5, this.d);
        nlf.k(parcel, 6, this.e, i);
        nlf.k(parcel, 7, this.f, i);
        nlf.m(parcel, 8, this.h);
        nlf.k(parcel, 9, this.n, i);
        nlf.k(parcel, 10, this.r, i);
        nlf.o(parcel, 11, this.s, i);
        nlf.k(parcel, 12, this.w, i);
        nlf.s(parcel, r);
    }
}
