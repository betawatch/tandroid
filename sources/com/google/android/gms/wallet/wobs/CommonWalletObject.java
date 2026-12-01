package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new sqd(5);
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
    public twb w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.l(parcel, 5, this.d);
        y3f.l(parcel, 6, this.e);
        y3f.l(parcel, 7, this.f);
        y3f.l(parcel, 8, this.h);
        y3f.l(parcel, 9, this.n);
        int i2 = this.r;
        y3f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        y3f.p(parcel, 11, this.s);
        y3f.k(parcel, 12, this.w, i);
        y3f.p(parcel, 13, this.x);
        y3f.l(parcel, 14, this.y);
        y3f.l(parcel, 15, this.E);
        y3f.p(parcel, 16, this.F);
        boolean z = this.G;
        y3f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        y3f.p(parcel, 18, this.H);
        y3f.p(parcel, 19, this.I);
        y3f.p(parcel, 20, this.J);
        y3f.s(parcel, r);
    }
}
