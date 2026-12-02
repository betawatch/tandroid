package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new vkd(11);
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
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.l(parcel, 6, this.e);
        w4f.l(parcel, 7, this.f);
        w4f.l(parcel, 8, this.h);
        w4f.l(parcel, 9, this.n);
        w4f.l(parcel, 10, this.r);
        w4f.l(parcel, 11, this.s);
        w4f.l(parcel, 12, this.w);
        w4f.l(parcel, 13, this.x);
        boolean z = this.y;
        w4f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        w4f.l(parcel, 15, this.E);
        w4f.l(parcel, 16, this.F);
        w4f.s(parcel, r);
    }
}
