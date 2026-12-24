package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new nzd(5);
    public String E;
    public boolean G;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public int r;
    public n4c w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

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
        int i2 = this.r;
        vcf.q(parcel, 10, 4);
        parcel.writeInt(i2);
        vcf.p(parcel, 11, this.s);
        vcf.k(parcel, 12, this.w, i);
        vcf.p(parcel, 13, this.x);
        vcf.l(parcel, 14, this.y);
        vcf.l(parcel, 15, this.E);
        vcf.p(parcel, 16, this.F);
        boolean z = this.G;
        vcf.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        vcf.p(parcel, 18, this.H);
        vcf.p(parcel, 19, this.I);
        vcf.p(parcel, 20, this.J);
        vcf.s(parcel, r);
    }
}
