package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new hpd(11);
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
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.l(parcel, 5, this.d);
        q9f.l(parcel, 6, this.e);
        q9f.l(parcel, 7, this.f);
        q9f.l(parcel, 8, this.h);
        q9f.l(parcel, 9, this.n);
        q9f.l(parcel, 10, this.r);
        q9f.l(parcel, 11, this.s);
        q9f.l(parcel, 12, this.w);
        q9f.l(parcel, 13, this.x);
        boolean z = this.y;
        q9f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        q9f.l(parcel, 15, this.E);
        q9f.l(parcel, 16, this.F);
        q9f.s(parcel, r);
    }
}
