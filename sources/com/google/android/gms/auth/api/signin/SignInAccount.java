package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public class SignInAccount extends c4 implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new fkd((byte) 16);
    public final String a;
    public final GoogleSignInAccount b;
    public final String c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.b = googleSignInAccount;
        saf.g(str, "8.3 and 8.4 SDKs require non-null email");
        this.a = str;
        saf.g(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 4, this.a);
        vcf.k(parcel, 7, this.b, i);
        vcf.l(parcel, 8, this.c);
        vcf.s(parcel, r);
    }
}
