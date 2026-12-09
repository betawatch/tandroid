package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new eud(5);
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
    public d0c w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.l(parcel, 5, this.d);
        r7f.l(parcel, 6, this.e);
        r7f.l(parcel, 7, this.f);
        r7f.l(parcel, 8, this.h);
        r7f.l(parcel, 9, this.n);
        int i2 = this.r;
        r7f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        r7f.p(parcel, 11, this.s);
        r7f.k(parcel, 12, this.w, i);
        r7f.p(parcel, 13, this.x);
        r7f.l(parcel, 14, this.y);
        r7f.l(parcel, 15, this.E);
        r7f.p(parcel, 16, this.F);
        boolean z = this.G;
        r7f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        r7f.p(parcel, 18, this.H);
        r7f.p(parcel, 19, this.I);
        r7f.p(parcel, 20, this.J);
        r7f.s(parcel, r);
    }
}
