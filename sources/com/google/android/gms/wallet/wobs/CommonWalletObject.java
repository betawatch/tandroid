package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new iod(5);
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
    public rub w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.l(parcel, 5, this.d);
        m1f.l(parcel, 6, this.e);
        m1f.l(parcel, 7, this.f);
        m1f.l(parcel, 8, this.h);
        m1f.l(parcel, 9, this.n);
        int i2 = this.r;
        m1f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        m1f.p(parcel, 11, this.s);
        m1f.k(parcel, 12, this.w, i);
        m1f.p(parcel, 13, this.x);
        m1f.l(parcel, 14, this.y);
        m1f.l(parcel, 15, this.E);
        m1f.p(parcel, 16, this.F);
        boolean z = this.G;
        m1f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        m1f.p(parcel, 18, this.H);
        m1f.p(parcel, 19, this.I);
        m1f.p(parcel, 20, this.J);
        m1f.s(parcel, r);
    }
}
