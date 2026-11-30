package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class SignInAccount extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new had((byte) 16);
    public final String a;
    public final GoogleSignInAccount b;
    public final String c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.b = googleSignInAccount;
        r0f.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.a = str;
        r0f.g(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 4, this.a);
        u2f.k(parcel, 7, this.b, i);
        u2f.l(parcel, 8, this.c);
        u2f.s(parcel, r);
    }
}
