package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new vjd(11);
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
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.l(parcel, 5, this.d);
        y3f.l(parcel, 6, this.e);
        y3f.l(parcel, 7, this.f);
        y3f.l(parcel, 8, this.h);
        y3f.l(parcel, 9, this.n);
        y3f.l(parcel, 10, this.r);
        y3f.l(parcel, 11, this.s);
        y3f.l(parcel, 12, this.w);
        y3f.l(parcel, 13, this.x);
        boolean z = this.y;
        y3f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        y3f.l(parcel, 15, this.E);
        y3f.l(parcel, 16, this.F);
        y3f.s(parcel, r);
    }
}
