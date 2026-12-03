package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new rrd(5);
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
    public lxb w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.l(parcel, 5, this.d);
        v4f.l(parcel, 6, this.e);
        v4f.l(parcel, 7, this.f);
        v4f.l(parcel, 8, this.h);
        v4f.l(parcel, 9, this.n);
        int i2 = this.r;
        v4f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        v4f.p(parcel, 11, this.s);
        v4f.k(parcel, 12, this.w, i);
        v4f.p(parcel, 13, this.x);
        v4f.l(parcel, 14, this.y);
        v4f.l(parcel, 15, this.E);
        v4f.p(parcel, 16, this.F);
        boolean z = this.G;
        v4f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.p(parcel, 18, this.H);
        v4f.p(parcel, 19, this.I);
        v4f.p(parcel, 20, this.J);
        v4f.s(parcel, r);
    }
}
