package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new psd(11);
    public String E;
    public String F;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public String s;
    public String w;
    public String x;
    public boolean y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 2, this.a);
        vcf.l(parcel, 3, this.b);
        vcf.l(parcel, 4, this.c);
        vcf.l(parcel, 5, this.d);
        vcf.l(parcel, 6, this.e);
        vcf.l(parcel, 7, this.f);
        vcf.l(parcel, 8, this.h);
        vcf.l(parcel, 9, this.n);
        vcf.l(parcel, 10, this.r);
        vcf.l(parcel, 11, this.s);
        vcf.l(parcel, 12, this.w);
        vcf.l(parcel, 13, this.x);
        boolean z = this.y;
        vcf.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        vcf.l(parcel, 15, this.E);
        vcf.l(parcel, 16, this.F);
        vcf.s(parcel, r);
    }
}
