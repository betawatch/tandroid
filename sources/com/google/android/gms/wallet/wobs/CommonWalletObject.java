package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class CommonWalletObject extends e4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new qtg(5);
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
    public rye w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.l(parcel, 4, this.c);
        c9i.l(parcel, 5, this.d);
        c9i.l(parcel, 6, this.e);
        c9i.l(parcel, 7, this.f);
        c9i.l(parcel, 8, this.h);
        c9i.l(parcel, 9, this.n);
        int i2 = this.r;
        c9i.q(parcel, 10, 4);
        parcel.writeInt(i2);
        c9i.p(parcel, 11, this.s);
        c9i.k(parcel, 12, this.w, i);
        c9i.p(parcel, 13, this.x);
        c9i.l(parcel, 14, this.y);
        c9i.l(parcel, 15, this.H);
        c9i.p(parcel, 16, this.I);
        boolean z = this.J;
        c9i.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        c9i.p(parcel, 18, this.K);
        c9i.p(parcel, 19, this.L);
        c9i.p(parcel, 20, this.M);
        c9i.s(parcel, r);
    }
}
