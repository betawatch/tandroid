// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class t60 extends e4 {
    public static final Parcelable.Creator<t60> CREATOR = new qtg(26);
    public final nb4 a;
    public final wpi b;
    public final qif c;
    public final uui d;
    public final cjg e;
    public final njg f;
    public final fsi h;
    public final ekg n;
    public final d45 r;
    public final ilg s;
    public final ung w;
    public final pkg x;

    public t60(nb4 nb4Var, wpi wpiVar, qif qifVar, uui uuiVar, cjg cjgVar, njg njgVar, fsi fsiVar, ekg ekgVar, d45 d45Var, ilg ilgVar, ung ungVar, pkg pkgVar) {
        this.a = nb4Var;
        this.c = qifVar;
        this.b = wpiVar;
        this.d = uuiVar;
        this.e = cjgVar;
        this.f = njgVar;
        this.h = fsiVar;
        this.n = ekgVar;
        this.r = d45Var;
        this.s = ilgVar;
        this.w = ungVar;
        this.x = pkgVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t60)) {
            return false;
        }
        t60 t60Var = (t60) obj;
        return y5i.a(this.a, t60Var.a) && y5i.a(this.b, t60Var.b) && y5i.a(this.c, t60Var.c) && y5i.a(this.d, t60Var.d) && y5i.a(this.e, t60Var.e) && y5i.a(this.f, t60Var.f) && y5i.a(this.h, t60Var.h) && y5i.a(this.n, t60Var.n) && y5i.a(this.r, t60Var.r) && y5i.a(this.s, t60Var.s) && y5i.a(this.w, t60Var.w) && y5i.a(this.x, t60Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String valueOf3 = String.valueOf(this.c);
        String valueOf4 = String.valueOf(this.d);
        String valueOf5 = String.valueOf(this.e);
        String valueOf6 = String.valueOf(this.f);
        String valueOf7 = String.valueOf(this.h);
        String valueOf8 = String.valueOf(this.n);
        String valueOf9 = String.valueOf(this.r);
        String valueOf10 = String.valueOf(this.s);
        String valueOf11 = String.valueOf(this.w);
        StringBuilder n = dja.n("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        s98.r(n, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        s98.r(n, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        s98.r(n, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        s98.r(n, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return b50.k(n, valueOf11, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        c9i.k(parcel, 3, this.b, i);
        c9i.k(parcel, 4, this.c, i);
        c9i.k(parcel, 5, this.d, i);
        c9i.k(parcel, 6, this.e, i);
        c9i.k(parcel, 7, this.f, i);
        c9i.k(parcel, 8, this.h, i);
        c9i.k(parcel, 9, this.n, i);
        c9i.k(parcel, 10, this.r, i);
        c9i.k(parcel, 11, this.s, i);
        c9i.k(parcel, 12, this.w, i);
        c9i.k(parcel, 13, this.x, i);
        c9i.s(parcel, r);
    }
}
