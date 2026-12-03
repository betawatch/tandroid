package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new ukd(11);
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
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.l(parcel, 5, this.d);
        v4f.l(parcel, 6, this.e);
        v4f.l(parcel, 7, this.f);
        v4f.l(parcel, 8, this.h);
        v4f.l(parcel, 9, this.n);
        v4f.l(parcel, 10, this.r);
        v4f.l(parcel, 11, this.s);
        v4f.l(parcel, 12, this.w);
        v4f.l(parcel, 13, this.x);
        boolean z = this.y;
        v4f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.l(parcel, 15, this.E);
        v4f.l(parcel, 16, this.F);
        v4f.s(parcel, r);
    }
}
