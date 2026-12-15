package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.identity.intents.model.UserAddress;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class MaskedWallet extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<MaskedWallet> CREATOR = new sff((byte) 23);
    public String a;
    public String b;
    public String[] c;
    public String d;
    public okd e;
    public okd f;
    public cp6[] h;
    public oz7[] n;
    public UserAddress r;
    public UserAddress s;
    public mx5[] w;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.m(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.k(parcel, 6, this.e, i);
        m9f.k(parcel, 7, this.f, i);
        m9f.o(parcel, 8, this.h, i);
        m9f.o(parcel, 9, this.n, i);
        m9f.k(parcel, 10, this.r, i);
        m9f.k(parcel, 11, this.s, i);
        m9f.o(parcel, 12, this.w, i);
        m9f.s(parcel, r);
    }
}
