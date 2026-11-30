package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new opd(5);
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
    public mvb w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.l(parcel, 6, this.e);
        u2f.l(parcel, 7, this.f);
        u2f.l(parcel, 8, this.h);
        u2f.l(parcel, 9, this.n);
        int i2 = this.r;
        u2f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        u2f.p(parcel, 11, this.s);
        u2f.k(parcel, 12, this.w, i);
        u2f.p(parcel, 13, this.x);
        u2f.l(parcel, 14, this.y);
        u2f.l(parcel, 15, this.E);
        u2f.p(parcel, 16, this.F);
        boolean z = this.G;
        u2f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        u2f.p(parcel, 18, this.H);
        u2f.p(parcel, 19, this.I);
        u2f.p(parcel, 20, this.J);
        u2f.s(parcel, r);
    }
}
