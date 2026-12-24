package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new z8e(5);
    public String H;
    public boolean J;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public int r;
    public kcc w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.l(parcel, 6, this.e);
        umf.l(parcel, 7, this.f);
        umf.l(parcel, 8, this.h);
        umf.l(parcel, 9, this.n);
        int i2 = this.r;
        umf.q(parcel, 10, 4);
        parcel.writeInt(i2);
        umf.p(parcel, 11, this.s);
        umf.k(parcel, 12, this.w, i);
        umf.p(parcel, 13, this.x);
        umf.l(parcel, 14, this.y);
        umf.l(parcel, 15, this.H);
        umf.p(parcel, 16, this.I);
        boolean z = this.J;
        umf.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.p(parcel, 18, this.K);
        umf.p(parcel, 19, this.L);
        umf.p(parcel, 20, this.M);
        umf.s(parcel, r);
    }
}
