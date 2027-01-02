package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class FullWallet extends e4 implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWallet> CREATOR = new tuh((byte) 22);
    public String a;
    public String b;
    public xkg c;
    public String d;
    public lig e;
    public lig f;
    public String[] h;
    public UserAddress n;
    public UserAddress r;
    public vs5[] s;
    public c68 w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 2, this.a);
        c9i.l(parcel, 3, this.b);
        c9i.k(parcel, 4, this.c, i);
        c9i.l(parcel, 5, this.d);
        c9i.k(parcel, 6, this.e, i);
        c9i.k(parcel, 7, this.f, i);
        c9i.m(parcel, 8, this.h);
        c9i.k(parcel, 9, this.n, i);
        c9i.k(parcel, 10, this.r, i);
        c9i.o(parcel, 11, this.s, i);
        c9i.k(parcel, 12, this.w, i);
        c9i.s(parcel, r);
    }
}
