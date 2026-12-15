package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new dwd(5);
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
    public a2c w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.l(parcel, 5, this.d);
        q9f.l(parcel, 6, this.e);
        q9f.l(parcel, 7, this.f);
        q9f.l(parcel, 8, this.h);
        q9f.l(parcel, 9, this.n);
        int i2 = this.r;
        q9f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        q9f.p(parcel, 11, this.s);
        q9f.k(parcel, 12, this.w, i);
        q9f.p(parcel, 13, this.x);
        q9f.l(parcel, 14, this.y);
        q9f.l(parcel, 15, this.E);
        q9f.p(parcel, 16, this.F);
        boolean z = this.G;
        q9f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        q9f.p(parcel, 18, this.H);
        q9f.p(parcel, 19, this.I);
        q9f.p(parcel, 20, this.J);
        q9f.s(parcel, r);
    }
}
