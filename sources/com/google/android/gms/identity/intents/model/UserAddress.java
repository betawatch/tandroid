package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new pmd(11);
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
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.l(parcel, 6, this.e);
        u6f.l(parcel, 7, this.f);
        u6f.l(parcel, 8, this.h);
        u6f.l(parcel, 9, this.n);
        u6f.l(parcel, 10, this.r);
        u6f.l(parcel, 11, this.s);
        u6f.l(parcel, 12, this.w);
        u6f.l(parcel, 13, this.x);
        boolean z = this.y;
        u6f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        u6f.l(parcel, 15, this.E);
        u6f.l(parcel, 16, this.F);
        u6f.s(parcel, r);
    }
}
