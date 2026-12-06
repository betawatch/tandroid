package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new mtd(5);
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
    public jzb w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.l(parcel, 6, this.e);
        u6f.l(parcel, 7, this.f);
        u6f.l(parcel, 8, this.h);
        u6f.l(parcel, 9, this.n);
        int i2 = this.r;
        u6f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        u6f.p(parcel, 11, this.s);
        u6f.k(parcel, 12, this.w, i);
        u6f.p(parcel, 13, this.x);
        u6f.l(parcel, 14, this.y);
        u6f.l(parcel, 15, this.E);
        u6f.p(parcel, 16, this.F);
        boolean z = this.G;
        u6f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        u6f.p(parcel, 18, this.H);
        u6f.p(parcel, 19, this.I);
        u6f.p(parcel, 20, this.J);
        u6f.s(parcel, r);
    }
}
