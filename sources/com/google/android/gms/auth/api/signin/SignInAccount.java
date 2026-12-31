package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class SignInAccount extends e4 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new veg((byte) 16);
    public final String a;
    public final GoogleSignInAccount b;
    public final String c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.b = googleSignInAccount;
        z6i.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.a = str;
        z6i.g(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 4, this.a);
        o8i.k(parcel, 7, this.b, i);
        o8i.l(parcel, 8, this.c);
        o8i.s(parcel, r);
    }
}
