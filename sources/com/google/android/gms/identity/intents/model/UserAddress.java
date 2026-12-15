package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new fpd(11);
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
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.l(parcel, 4, this.c);
        o9f.l(parcel, 5, this.d);
        o9f.l(parcel, 6, this.e);
        o9f.l(parcel, 7, this.f);
        o9f.l(parcel, 8, this.h);
        o9f.l(parcel, 9, this.n);
        o9f.l(parcel, 10, this.r);
        o9f.l(parcel, 11, this.s);
        o9f.l(parcel, 12, this.w);
        o9f.l(parcel, 13, this.x);
        boolean z = this.y;
        o9f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        o9f.l(parcel, 15, this.E);
        o9f.l(parcel, 16, this.F);
        o9f.s(parcel, r);
    }
}
