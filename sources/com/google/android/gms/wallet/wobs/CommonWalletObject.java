package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new srd(5);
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
    public mxb w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.l(parcel, 6, this.e);
        w4f.l(parcel, 7, this.f);
        w4f.l(parcel, 8, this.h);
        w4f.l(parcel, 9, this.n);
        int i2 = this.r;
        w4f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        w4f.p(parcel, 11, this.s);
        w4f.k(parcel, 12, this.w, i);
        w4f.p(parcel, 13, this.x);
        w4f.l(parcel, 14, this.y);
        w4f.l(parcel, 15, this.E);
        w4f.p(parcel, 16, this.F);
        boolean z = this.G;
        w4f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        w4f.p(parcel, 18, this.H);
        w4f.p(parcel, 19, this.I);
        w4f.p(parcel, 20, this.J);
        w4f.s(parcel, r);
    }
}
