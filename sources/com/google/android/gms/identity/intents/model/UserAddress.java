package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new psd(11);
    public String E;
    public String F;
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
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.l(parcel, 6, this.e);
        ucf.l(parcel, 7, this.f);
        ucf.l(parcel, 8, this.h);
        ucf.l(parcel, 9, this.n);
        ucf.l(parcel, 10, this.r);
        ucf.l(parcel, 11, this.s);
        ucf.l(parcel, 12, this.w);
        ucf.l(parcel, 13, this.x);
        boolean z = this.y;
        ucf.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        ucf.l(parcel, 15, this.E);
        ucf.l(parcel, 16, this.F);
        ucf.s(parcel, r);
    }
}
