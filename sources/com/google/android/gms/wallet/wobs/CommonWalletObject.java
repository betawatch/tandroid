package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new img(5);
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
    public rpe w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.l(parcel, 6, this.e);
        n0i.l(parcel, 7, this.f);
        n0i.l(parcel, 8, this.h);
        n0i.l(parcel, 9, this.n);
        int i2 = this.r;
        n0i.q(parcel, 10, 4);
        parcel.writeInt(i2);
        n0i.p(parcel, 11, this.s);
        n0i.k(parcel, 12, this.w, i);
        n0i.p(parcel, 13, this.x);
        n0i.l(parcel, 14, this.y);
        n0i.l(parcel, 15, this.H);
        n0i.p(parcel, 16, this.I);
        boolean z = this.J;
        n0i.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        n0i.p(parcel, 18, this.K);
        n0i.p(parcel, 19, this.L);
        n0i.p(parcel, 20, this.M);
        n0i.s(parcel, r);
    }
}
