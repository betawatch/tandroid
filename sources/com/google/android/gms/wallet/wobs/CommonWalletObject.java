package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new gsf(5);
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
    public ovd w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.l(parcel, 5, this.d);
        g6h.l(parcel, 6, this.e);
        g6h.l(parcel, 7, this.f);
        g6h.l(parcel, 8, this.h);
        g6h.l(parcel, 9, this.n);
        int i2 = this.r;
        g6h.q(parcel, 10, 4);
        parcel.writeInt(i2);
        g6h.p(parcel, 11, this.s);
        g6h.k(parcel, 12, this.w, i);
        g6h.p(parcel, 13, this.x);
        g6h.l(parcel, 14, this.y);
        g6h.l(parcel, 15, this.H);
        g6h.p(parcel, 16, this.I);
        boolean z = this.J;
        g6h.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        g6h.p(parcel, 18, this.K);
        g6h.p(parcel, 19, this.L);
        g6h.p(parcel, 20, this.M);
        g6h.s(parcel, r);
    }
}
