package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new rqd(5);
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
    public rwb w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.l(parcel, 6, this.e);
        x3f.l(parcel, 7, this.f);
        x3f.l(parcel, 8, this.h);
        x3f.l(parcel, 9, this.n);
        int i2 = this.r;
        x3f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        x3f.p(parcel, 11, this.s);
        x3f.k(parcel, 12, this.w, i);
        x3f.p(parcel, 13, this.x);
        x3f.l(parcel, 14, this.y);
        x3f.l(parcel, 15, this.E);
        x3f.p(parcel, 16, this.F);
        boolean z = this.G;
        x3f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        x3f.p(parcel, 18, this.H);
        x3f.p(parcel, 19, this.I);
        x3f.p(parcel, 20, this.J);
        x3f.s(parcel, r);
    }
}
