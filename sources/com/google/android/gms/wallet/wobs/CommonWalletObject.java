package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new wnd(5);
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
    public fub w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.l(parcel, 5, this.d);
        a1f.l(parcel, 6, this.e);
        a1f.l(parcel, 7, this.f);
        a1f.l(parcel, 8, this.h);
        a1f.l(parcel, 9, this.n);
        int i2 = this.r;
        a1f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        a1f.p(parcel, 11, this.s);
        a1f.k(parcel, 12, this.w, i);
        a1f.p(parcel, 13, this.x);
        a1f.l(parcel, 14, this.y);
        a1f.l(parcel, 15, this.E);
        a1f.p(parcel, 16, this.F);
        boolean z = this.G;
        a1f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        a1f.p(parcel, 18, this.H);
        a1f.p(parcel, 19, this.I);
        a1f.p(parcel, 20, this.J);
        a1f.s(parcel, r);
    }
}
