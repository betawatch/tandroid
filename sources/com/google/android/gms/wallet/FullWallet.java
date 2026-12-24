package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class FullWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new t0f((byte) 22);
    public String a;
    public String b;
    public qqd c;
    public String d;
    public aod e;
    public aod f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public ay5[] s;
    public kd8 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.k(parcel, 4, this.c, i);
        vcf.l(parcel, 5, this.d);
        vcf.k(parcel, 6, this.e, i);
        vcf.k(parcel, 7, this.f, i);
        vcf.m(parcel, 8, this.h);
        vcf.k(parcel, 9, this.n, i);
        vcf.k(parcel, 10, this.r, i);
        vcf.o(parcel, 11, this.s, i);
        vcf.k(parcel, 12, this.w, i);
        vcf.s(parcel, r);
    }
}
