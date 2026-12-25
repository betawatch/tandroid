package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new q7e(5);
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
    public zac w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.l(parcel, 6, this.e);
        nlf.l(parcel, 7, this.f);
        nlf.l(parcel, 8, this.h);
        nlf.l(parcel, 9, this.n);
        int i2 = this.r;
        nlf.q(parcel, 10, 4);
        parcel.writeInt(i2);
        nlf.p(parcel, 11, this.s);
        nlf.k(parcel, 12, this.w, i);
        nlf.p(parcel, 13, this.x);
        nlf.l(parcel, 14, this.y);
        nlf.l(parcel, 15, this.H);
        nlf.p(parcel, 16, this.I);
        boolean z = this.J;
        nlf.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        nlf.p(parcel, 18, this.K);
        nlf.p(parcel, 19, this.L);
        nlf.p(parcel, 20, this.M);
        nlf.s(parcel, r);
    }
}
