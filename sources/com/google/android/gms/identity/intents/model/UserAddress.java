package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new u0e(11);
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
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.l(parcel, 6, this.e);
        nlf.l(parcel, 7, this.f);
        nlf.l(parcel, 8, this.h);
        nlf.l(parcel, 9, this.n);
        nlf.l(parcel, 10, this.r);
        nlf.l(parcel, 11, this.s);
        nlf.l(parcel, 12, this.w);
        nlf.l(parcel, 13, this.x);
        boolean z = this.y;
        nlf.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        nlf.l(parcel, 15, this.H);
        nlf.l(parcel, 16, this.I);
        nlf.s(parcel, r);
    }
}
