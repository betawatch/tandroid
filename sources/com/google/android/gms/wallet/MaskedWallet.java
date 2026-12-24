package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new fjf((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public aod e;
    public aod f;
    public tp6[] h;
    public v08[] n;
    public UserAddress r;
    public UserAddress s;
    public ay5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.m(parcel, 4, this.c);
        vcf.l(parcel, 5, this.d);
        vcf.k(parcel, 6, this.e, i);
        vcf.k(parcel, 7, this.f, i);
        vcf.o(parcel, 8, this.h, i);
        vcf.o(parcel, 9, this.n, i);
        vcf.k(parcel, 10, this.r, i);
        vcf.k(parcel, 11, this.s, i);
        vcf.o(parcel, 12, this.w, i);
        vcf.s(parcel, r);
    }
}
