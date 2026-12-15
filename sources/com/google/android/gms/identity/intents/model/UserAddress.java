package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new dpd(11);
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
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.l(parcel, 6, this.e);
        m9f.l(parcel, 7, this.f);
        m9f.l(parcel, 8, this.h);
        m9f.l(parcel, 9, this.n);
        m9f.l(parcel, 10, this.r);
        m9f.l(parcel, 11, this.s);
        m9f.l(parcel, 12, this.w);
        m9f.l(parcel, 13, this.x);
        boolean z = this.y;
        m9f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        m9f.l(parcel, 15, this.E);
        m9f.l(parcel, 16, this.F);
        m9f.s(parcel, r);
    }
}
