// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class p70 extends c4 {
    public static final Parcelable.Creator<p70> CREATOR = new rqf(26);
    public final aj4 a;
    public final bnh b;
    public final vee c;
    public final ash d;
    public final dgf e;
    public final ogf f;
    public final lph h;
    public final fhf n;
    public final vc5 r;
    public final jif s;
    public final tkf w;
    public final qhf x;

    public p70(aj4 aj4Var, bnh bnhVar, vee veeVar, ash ashVar, dgf dgfVar, ogf ogfVar, lph lphVar, fhf fhfVar, vc5 vc5Var, jif jifVar, tkf tkfVar, qhf qhfVar) {
        this.a = aj4Var;
        this.c = veeVar;
        this.b = bnhVar;
        this.d = ashVar;
        this.e = dgfVar;
        this.f = ogfVar;
        this.h = lphVar;
        this.n = fhfVar;
        this.r = vc5Var;
        this.s = jifVar;
        this.w = tkfVar;
        this.x = qhfVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p70)) {
            return false;
        }
        p70 p70Var = (p70) obj;
        return m1h.a(this.a, p70Var.a) && m1h.a(this.b, p70Var.b) && m1h.a(this.c, p70Var.c) && m1h.a(this.d, p70Var.d) && m1h.a(this.e, p70Var.e) && m1h.a(this.f, p70Var.f) && m1h.a(this.h, p70Var.h) && m1h.a(this.n, p70Var.n) && m1h.a(this.r, p70Var.r) && m1h.a(this.s, p70Var.s) && m1h.a(this.w, p70Var.w) && m1h.a(this.x, p70Var.x);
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
        StringBuilder m = uwb.m("AuthenticationExtensions{\n fidoAppIdExtension=", valueOf, ", \n cableAuthenticationExtension=", valueOf2, ", \n userVerificationMethodExtension=");
        cz6.w(m, valueOf3, ", \n googleMultiAssertionExtension=", valueOf4, ", \n googleSessionIdExtension=");
        cz6.w(m, valueOf5, ", \n googleSilentVerificationExtension=", valueOf6, ", \n devicePublicKeyExtension=");
        cz6.w(m, valueOf7, ", \n googleTunnelServerIdExtension=", valueOf8, ", \n googleThirdPartyPaymentExtension=");
        cz6.w(m, valueOf9, ", \n prfExtension=", valueOf10, ", \n simpleTransactionAuthorizationExtension=");
        return w50.k(m, valueOf11, "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 2, this.a, i);
        s4h.k(parcel, 3, this.b, i);
        s4h.k(parcel, 4, this.c, i);
        s4h.k(parcel, 5, this.d, i);
        s4h.k(parcel, 6, this.e, i);
        s4h.k(parcel, 7, this.f, i);
        s4h.k(parcel, 8, this.h, i);
        s4h.k(parcel, 9, this.n, i);
        s4h.k(parcel, 10, this.r, i);
        s4h.k(parcel, 11, this.s, i);
        s4h.k(parcel, 12, this.w, i);
        s4h.k(parcel, 13, this.x, i);
        s4h.s(parcel, r);
    }
}
