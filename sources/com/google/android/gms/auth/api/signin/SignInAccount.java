package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class SignInAccount extends e4 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new reg((byte) 16);
    public final String a;
    public final GoogleSignInAccount b;
    public final String c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.b = googleSignInAccount;
        c7i.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.a = str;
        c7i.g(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.l(parcel, 4, this.a);
        c9i.k(parcel, 7, this.b, i);
        c9i.l(parcel, 8, this.c);
        c9i.s(parcel, r);
    }
}
