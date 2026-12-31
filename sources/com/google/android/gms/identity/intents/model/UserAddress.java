package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class UserAddress extends e4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new bng(11);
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
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.l(parcel, 6, this.e);
        o8i.l(parcel, 7, this.f);
        o8i.l(parcel, 8, this.h);
        o8i.l(parcel, 9, this.n);
        o8i.l(parcel, 10, this.r);
        o8i.l(parcel, 11, this.s);
        o8i.l(parcel, 12, this.w);
        o8i.l(parcel, 13, this.x);
        boolean z = this.y;
        o8i.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.l(parcel, 15, this.H);
        o8i.l(parcel, 16, this.I);
        o8i.s(parcel, r);
    }
}
