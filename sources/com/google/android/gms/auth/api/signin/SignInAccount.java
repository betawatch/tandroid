package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class SignInAccount extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new rgd((byte) 16);
    public final String a;
    public final GoogleSignInAccount b;
    public final String c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.b = googleSignInAccount;
        j7f.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.a = str;
        j7f.g(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 4, this.a);
        m9f.k(parcel, 7, this.b, i);
        m9f.l(parcel, 8, this.c);
        m9f.s(parcel, r);
    }
}
