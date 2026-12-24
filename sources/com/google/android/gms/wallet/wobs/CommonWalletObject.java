package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.l(parcel, 6, this.e);
        ucf.l(parcel, 7, this.f);
        ucf.l(parcel, 8, this.h);
        ucf.l(parcel, 9, this.n);
        int i2 = this.r;
        ucf.q(parcel, 10, 4);
        parcel.writeInt(i2);
        ucf.p(parcel, 11, this.s);
        ucf.k(parcel, 12, this.w, i);
        ucf.p(parcel, 13, this.x);
        ucf.l(parcel, 14, this.y);
        ucf.l(parcel, 15, this.E);
        ucf.p(parcel, 16, this.F);
        boolean z = this.G;
        ucf.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        ucf.p(parcel, 18, this.H);
        ucf.p(parcel, 19, this.I);
        ucf.p(parcel, 20, this.J);
        ucf.s(parcel, r);
    }
}
