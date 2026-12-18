package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new pzd(11);
    public String H;
    public String I;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public String s;
    public String w;
    public String x;
    public boolean y;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.l(parcel, 6, this.e);
        hkf.l(parcel, 7, this.f);
        hkf.l(parcel, 8, this.h);
        hkf.l(parcel, 9, this.n);
        hkf.l(parcel, 10, this.r);
        hkf.l(parcel, 11, this.s);
        hkf.l(parcel, 12, this.w);
        hkf.l(parcel, 13, this.x);
        boolean z = this.y;
        hkf.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.l(parcel, 15, this.H);
        hkf.l(parcel, 16, this.I);
        hkf.s(parcel, r);
    }
}
