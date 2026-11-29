package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new lhd(11);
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
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.l(parcel, 5, this.d);
        m1f.l(parcel, 6, this.e);
        m1f.l(parcel, 7, this.f);
        m1f.l(parcel, 8, this.h);
        m1f.l(parcel, 9, this.n);
        m1f.l(parcel, 10, this.r);
        m1f.l(parcel, 11, this.s);
        m1f.l(parcel, 12, this.w);
        m1f.l(parcel, 13, this.x);
        boolean z = this.y;
        m1f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        m1f.l(parcel, 15, this.E);
        m1f.l(parcel, 16, this.F);
        m1f.s(parcel, r);
    }
}
