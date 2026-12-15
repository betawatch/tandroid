package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new zvd(5);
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
    public w1c w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.l(parcel, 6, this.e);
        m9f.l(parcel, 7, this.f);
        m9f.l(parcel, 8, this.h);
        m9f.l(parcel, 9, this.n);
        int i2 = this.r;
        m9f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        m9f.p(parcel, 11, this.s);
        m9f.k(parcel, 12, this.w, i);
        m9f.p(parcel, 13, this.x);
        m9f.l(parcel, 14, this.y);
        m9f.l(parcel, 15, this.E);
        m9f.p(parcel, 16, this.F);
        boolean z = this.G;
        m9f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        m9f.p(parcel, 18, this.H);
        m9f.p(parcel, 19, this.I);
        m9f.p(parcel, 20, this.J);
        m9f.s(parcel, r);
    }
}
