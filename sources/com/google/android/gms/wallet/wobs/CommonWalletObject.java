package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new k6e(5);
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
    public iac w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.l(parcel, 6, this.e);
        hkf.l(parcel, 7, this.f);
        hkf.l(parcel, 8, this.h);
        hkf.l(parcel, 9, this.n);
        int i2 = this.r;
        hkf.q(parcel, 10, 4);
        parcel.writeInt(i2);
        hkf.p(parcel, 11, this.s);
        hkf.k(parcel, 12, this.w, i);
        hkf.p(parcel, 13, this.x);
        hkf.l(parcel, 14, this.y);
        hkf.l(parcel, 15, this.H);
        hkf.p(parcel, 16, this.I);
        boolean z = this.J;
        hkf.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.p(parcel, 18, this.K);
        hkf.p(parcel, 19, this.L);
        hkf.p(parcel, 20, this.M);
        hkf.s(parcel, r);
    }
}
