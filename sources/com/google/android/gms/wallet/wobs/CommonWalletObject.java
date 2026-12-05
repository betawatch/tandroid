package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class CommonWalletObject extends c4 {
    public static final Parcelable.Creator<CommonWalletObject> CREATOR = new htd(5);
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
    public czb w;
    public String y;
    public ArrayList s = new ArrayList();
    public ArrayList x = new ArrayList();
    public ArrayList F = new ArrayList();
    public ArrayList H = new ArrayList();
    public ArrayList I = new ArrayList();
    public ArrayList J = new ArrayList();

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.l(parcel, 5, this.d);
        q6f.l(parcel, 6, this.e);
        q6f.l(parcel, 7, this.f);
        q6f.l(parcel, 8, this.h);
        q6f.l(parcel, 9, this.n);
        int i2 = this.r;
        q6f.q(parcel, 10, 4);
        parcel.writeInt(i2);
        q6f.p(parcel, 11, this.s);
        q6f.k(parcel, 12, this.w, i);
        q6f.p(parcel, 13, this.x);
        q6f.l(parcel, 14, this.y);
        q6f.l(parcel, 15, this.E);
        q6f.p(parcel, 16, this.F);
        boolean z = this.G;
        q6f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        q6f.p(parcel, 18, this.H);
        q6f.p(parcel, 19, this.I);
        q6f.p(parcel, 20, this.J);
        q6f.s(parcel, r);
    }
}
