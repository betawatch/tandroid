package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new pvd(5);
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
    public p1c w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.l(parcel, 6, this.e);
        c9f.l(parcel, 7, this.f);
        c9f.l(parcel, 8, this.h);
        c9f.l(parcel, 9, this.n);
        int i2 = this.r;
        c9f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        c9f.p(parcel, 11, this.s);
        c9f.k(parcel, 12, this.w, i);
        c9f.p(parcel, 13, this.x);
        c9f.l(parcel, 14, this.y);
        c9f.l(parcel, 15, this.E);
        c9f.p(parcel, 16, this.F);
        boolean z = this.G;
        c9f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        c9f.p(parcel, 18, this.H);
        c9f.p(parcel, 19, this.I);
        c9f.p(parcel, 20, this.J);
        c9f.s(parcel, r);
    }
}
