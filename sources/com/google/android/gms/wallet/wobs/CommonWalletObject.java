package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new oig(5);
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
    public qme w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.l(parcel, 5, this.d);
        wwh.l(parcel, 6, this.e);
        wwh.l(parcel, 7, this.f);
        wwh.l(parcel, 8, this.h);
        wwh.l(parcel, 9, this.n);
        int i2 = this.r;
        wwh.q(parcel, 10, 4);
        parcel.writeInt(i2);
        wwh.p(parcel, 11, this.s);
        wwh.k(parcel, 12, this.w, i);
        wwh.p(parcel, 13, this.x);
        wwh.l(parcel, 14, this.y);
        wwh.l(parcel, 15, this.H);
        wwh.p(parcel, 16, this.I);
        boolean z = this.J;
        wwh.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        wwh.p(parcel, 18, this.K);
        wwh.p(parcel, 19, this.L);
        wwh.p(parcel, 20, this.M);
        wwh.s(parcel, r);
    }
}
