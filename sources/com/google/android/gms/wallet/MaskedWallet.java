package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new zcf((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public uhd e;
    public uhd f;
    public um6[] h;
    public nx7[] n;
    public UserAddress r;
    public UserAddress s;
    public hv5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.m(parcel, 4, this.c);
        q6f.l(parcel, 5, this.d);
        q6f.k(parcel, 6, this.e, i);
        q6f.k(parcel, 7, this.f, i);
        q6f.o(parcel, 8, this.h, i);
        q6f.o(parcel, 9, this.n, i);
        q6f.k(parcel, 10, this.r, i);
        q6f.k(parcel, 11, this.s, i);
        q6f.o(parcel, 12, this.w, i);
        q6f.s(parcel, r);
    }
}
