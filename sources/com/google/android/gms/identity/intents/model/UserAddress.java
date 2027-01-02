package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class UserAddress extends e4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new wmg(11);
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
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.l(parcel, 4, this.c);
        c9i.l(parcel, 5, this.d);
        c9i.l(parcel, 6, this.e);
        c9i.l(parcel, 7, this.f);
        c9i.l(parcel, 8, this.h);
        c9i.l(parcel, 9, this.n);
        c9i.l(parcel, 10, this.r);
        c9i.l(parcel, 11, this.s);
        c9i.l(parcel, 12, this.w);
        c9i.l(parcel, 13, this.x);
        boolean z = this.y;
        c9i.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        c9i.l(parcel, 15, this.H);
        c9i.l(parcel, 16, this.I);
        c9i.s(parcel, r);
    }
}
