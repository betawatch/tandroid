package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new bwd(5);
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
    public y1c w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.l(parcel, 4, this.c);
        o9f.l(parcel, 5, this.d);
        o9f.l(parcel, 6, this.e);
        o9f.l(parcel, 7, this.f);
        o9f.l(parcel, 8, this.h);
        o9f.l(parcel, 9, this.n);
        int i2 = this.r;
        o9f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        o9f.p(parcel, 11, this.s);
        o9f.k(parcel, 12, this.w, i);
        o9f.p(parcel, 13, this.x);
        o9f.l(parcel, 14, this.y);
        o9f.l(parcel, 15, this.E);
        o9f.p(parcel, 16, this.F);
        boolean z = this.G;
        o9f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        o9f.p(parcel, 18, this.H);
        o9f.p(parcel, 19, this.I);
        o9f.p(parcel, 20, this.J);
        o9f.s(parcel, r);
    }
}
