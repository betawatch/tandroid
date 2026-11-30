package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new rid(11);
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
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.l(parcel, 6, this.e);
        u2f.l(parcel, 7, this.f);
        u2f.l(parcel, 8, this.h);
        u2f.l(parcel, 9, this.n);
        u2f.l(parcel, 10, this.r);
        u2f.l(parcel, 11, this.s);
        u2f.l(parcel, 12, this.w);
        u2f.l(parcel, 13, this.x);
        boolean z = this.y;
        u2f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        u2f.l(parcel, 15, this.E);
        u2f.l(parcel, 16, this.F);
        u2f.s(parcel, r);
    }
}
