package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new rqf(5);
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
    public bud w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList K = new ArrayList();
    public ArrayList L = new ArrayList();
    public ArrayList M = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.l(parcel, 2, this.a);
        s4h.l(parcel, 3, this.b);
        s4h.l(parcel, 4, this.c);
        s4h.l(parcel, 5, this.d);
        s4h.l(parcel, 6, this.e);
        s4h.l(parcel, 7, this.f);
        s4h.l(parcel, 8, this.h);
        s4h.l(parcel, 9, this.n);
        int i2 = this.r;
        s4h.q(parcel, 10, 4);
        parcel.writeInt(i2);
        s4h.p(parcel, 11, this.s);
        s4h.k(parcel, 12, this.w, i);
        s4h.p(parcel, 13, this.x);
        s4h.l(parcel, 14, this.y);
        s4h.l(parcel, 15, this.H);
        s4h.p(parcel, 16, this.I);
        boolean z = this.J;
        s4h.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        s4h.p(parcel, 18, this.K);
        s4h.p(parcel, 19, this.L);
        s4h.p(parcel, 20, this.M);
        s4h.s(parcel, r);
    }
}
