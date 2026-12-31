package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class CommonWalletObject extends e4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new xtg(5);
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
    public nye w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.l(parcel, 6, this.e);
        o8i.l(parcel, 7, this.f);
        o8i.l(parcel, 8, this.h);
        o8i.l(parcel, 9, this.n);
        int i2 = this.r;
        o8i.q(parcel, 10, 4);
        parcel.writeInt(i2);
        o8i.p(parcel, 11, this.s);
        o8i.k(parcel, 12, this.w, i);
        o8i.p(parcel, 13, this.x);
        o8i.l(parcel, 14, this.y);
        o8i.l(parcel, 15, this.H);
        o8i.p(parcel, 16, this.I);
        boolean z = this.J;
        o8i.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.p(parcel, 18, this.K);
        o8i.p(parcel, 19, this.L);
        o8i.p(parcel, 20, this.M);
        o8i.s(parcel, r);
    }
}
