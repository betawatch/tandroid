package com.google.android.gms.identity.intents.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class UserAddress extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new ind(11);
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
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 2, this.a);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        r7f.l(parcel, 5, this.d);
        r7f.l(parcel, 6, this.e);
        r7f.l(parcel, 7, this.f);
        r7f.l(parcel, 8, this.h);
        r7f.l(parcel, 9, this.n);
        r7f.l(parcel, 10, this.r);
        r7f.l(parcel, 11, this.s);
        r7f.l(parcel, 12, this.w);
        r7f.l(parcel, 13, this.x);
        boolean z = this.y;
        r7f.q(parcel, 14, 4);
        parcel.writeInt(z ? 1 : 0);
        r7f.l(parcel, 15, this.E);
        r7f.l(parcel, 16, this.F);
        r7f.s(parcel, r);
    }
}
