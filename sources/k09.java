// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.fido.common.Transport;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class k09 extends c4 {
    public static final Parcelable.Creator<k09> CREATOR = new vcd((byte) 23);
    public final n09 a;
    public final q09 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final e60 h;
    public final Integer n;
    public final bxb r;
    public final dz s;
    public final x50 w;
    public final String x;
    public final ResultReceiver y;

    public k09(n09 n09Var, q09 q09Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, e60 e60Var, Integer num, bxb bxbVar, String str, x50 x50Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                k09 b = b(new JSONObject(str2));
                this.a = b.a;
                this.b = b.b;
                this.c = b.c;
                this.d = b.d;
                this.e = b.e;
                this.f = b.f;
                this.h = b.h;
                this.n = b.n;
                this.r = b.r;
                this.s = b.s;
                this.w = b.w;
                this.x = str2;
                return;
            } catch (JSONException e) {
                throw new IllegalArgumentException(e);
            }
        }
        hze.h(n09Var);
        this.a = n09Var;
        hze.h(q09Var);
        this.b = q09Var;
        hze.h(bArr);
        this.c = bArr;
        hze.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = e60Var;
        this.n = num;
        this.r = bxbVar;
        if (str != null) {
            try {
                this.s = dz.a(str);
            } catch (cz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = x50Var;
        this.x = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0267  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static k09 b(JSONObject jSONObject) {
        ArrayList arrayList;
        e60 e60Var;
        x50 x50Var;
        dz dzVar;
        int i;
        yfd yfdVar;
        yfd b;
        xkf xkfVar;
        gnf gnfVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        rld rldVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        n09 n09Var = new n09(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        q09 q09Var = new q09(jSONObject3.getString("name"), awd.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = awd.a(jSONObject.getString("challenge"));
        hze.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                rldVar = new zld(new m09(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                rldVar = zid.a;
            }
            if (rldVar.b()) {
                arrayList3.add(rldVar.a());
            }
        }
        Double valueOf = jSONObject.has("timeout") ? Double.valueOf(jSONObject.getDouble("timeout") / 1000.0d) : null;
        int i3 = 11;
        if (jSONObject.has("excludeCredentials")) {
            JSONArray jSONArray4 = jSONObject.getJSONArray("excludeCredentials");
            ArrayList arrayList4 = new ArrayList();
            int i4 = 0;
            while (i4 < jSONArray4.length()) {
                JSONObject jSONObject5 = jSONArray4.getJSONObject(i4);
                Parcelable.Creator<l09> creator = l09.CREATOR;
                String string = jSONObject5.getString(TeXSymbolParser.TYPE_ATTR);
                byte[] decode = Base64.decode(jSONObject5.getString(str3), i3);
                if (!jSONObject5.has("transports") || (jSONArray2 = jSONObject5.getJSONArray("transports")) == null) {
                    jSONArray = jSONArray4;
                    str = str3;
                    arrayList2 = null;
                } else {
                    HashSet hashSet = new HashSet(jSONArray2.length());
                    jSONArray = jSONArray4;
                    int i5 = 0;
                    while (i5 < jSONArray2.length()) {
                        String string2 = jSONArray2.getString(i5);
                        if (string2 == null || string2.isEmpty()) {
                            str2 = str3;
                        } else {
                            str2 = str3;
                            try {
                                hashSet.add(Transport.a(string2));
                            } catch (c8c unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new l09(string, decode, arrayList2));
                i4++;
                jSONArray4 = jSONArray;
                str3 = str;
                i3 = 11;
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        if (jSONObject.has("authenticatorSelection")) {
            JSONObject jSONObject6 = jSONObject.getJSONObject("authenticatorSelection");
            e60Var = new e60(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            e60Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            ub4 ub4Var = jSONObject7.has("fidoAppIdExtension") ? new ub4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                ub4Var = new ub4(jSONObject7.getString("appid"));
            }
            ub4 ub4Var2 = ub4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = yfd.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    yfdVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        xkfVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new lhf(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        xkfVar = new xkf(arrayList5);
                    }
                    vec vecVar = !jSONObject7.has("userVerificationMethodExtension") ? new vec(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    vpf vpfVar = !jSONObject7.has("google_multiAssertionExtension") ? new vpf(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    pdd pddVar = !jSONObject7.has("google_sessionIdExtension") ? new pdd(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    bed bedVar = !jSONObject7.has("google_silentVerificationExtension") ? new bed(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        gnfVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        gnfVar = new gnf();
                    }
                    x50Var = new x50(ub4Var2, xkfVar, vecVar, vpfVar, pddVar, bedVar, gnfVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new ued(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new z25(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, yfdVar, !jSONObject7.has("txAuthSimple") ? new jid(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = yfd.b(jSONObject7.getJSONObject("prf"), false);
            }
            yfdVar = b;
            if (jSONObject7.has("cableAuthenticationExtension")) {
            }
            if (!jSONObject7.has("userVerificationMethodExtension")) {
            }
            if (!jSONObject7.has("google_multiAssertionExtension")) {
            }
            if (!jSONObject7.has("google_sessionIdExtension")) {
            }
            if (!jSONObject7.has("google_silentVerificationExtension")) {
            }
            if (jSONObject7.has("devicePublicKeyExtension")) {
            }
            x50Var = new x50(ub4Var2, xkfVar, vecVar, vpfVar, pddVar, bedVar, gnfVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new ued(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new z25(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, yfdVar, !jSONObject7.has("txAuthSimple") ? new jid(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            x50Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                dzVar = dz.a(jSONObject.getString("attestation"));
            } catch (cz e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                dzVar = dz.b;
            }
        } else {
            dzVar = null;
        }
        return new k09(n09Var, q09Var, a, arrayList3, valueOf, arrayList, e60Var, null, null, dzVar == null ? null : dzVar.a, x50Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k09)) {
            return false;
        }
        k09 k09Var = (k09) obj;
        ArrayList arrayList = k09Var.f;
        ArrayList arrayList2 = k09Var.d;
        if (!fye.a(this.a, k09Var.a) || !fye.a(this.b, k09Var.b) || !Arrays.equals(this.c, k09Var.c) || !fye.a(this.e, k09Var.e)) {
            return false;
        }
        ArrayList arrayList3 = this.d;
        if (!arrayList3.containsAll(arrayList2) || !arrayList2.containsAll(arrayList3)) {
            return false;
        }
        ArrayList arrayList4 = this.f;
        if (arrayList4 == null) {
            if (arrayList != null) {
                return false;
            }
        } else if (arrayList == null || !arrayList4.containsAll(arrayList) || !arrayList.containsAll(arrayList4)) {
            return false;
        }
        return fye.a(this.h, k09Var.h) && fye.a(this.n, k09Var.n) && fye.a(this.r, k09Var.r) && fye.a(this.s, k09Var.s) && fye.a(this.w, k09Var.w) && fye.a(this.x, k09Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = awd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = yqb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        ow6.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        l.append(this.e);
        l.append(", \n excludeList=");
        l.append(valueOf4);
        l.append(", \n authenticatorSelection=");
        l.append(valueOf5);
        l.append(", \n requestId=");
        l.append(this.n);
        l.append(", \n tokenBinding=");
        l.append(valueOf6);
        l.append(", \n attestationConveyancePreference=");
        l.append(valueOf7);
        l.append(", \n authenticationExtensions=");
        l.append(valueOf8);
        l.append("}");
        return l.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.k(parcel, 3, this.b, i);
        m1f.c(parcel, 4, this.c);
        m1f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            m1f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        m1f.p(parcel, 7, this.f);
        m1f.k(parcel, 8, this.h, i);
        m1f.i(parcel, 9, this.n);
        m1f.k(parcel, 10, this.r, i);
        dz dzVar = this.s;
        m1f.l(parcel, 11, dzVar == null ? null : dzVar.a);
        m1f.k(parcel, 12, this.w, i);
        m1f.l(parcel, 13, this.x);
        m1f.k(parcel, 14, this.y, i);
        m1f.s(parcel, r);
    }

    public k09(String str) {
        try {
            k09 b = b(new JSONObject(str));
            this.a = b.a;
            this.b = b.b;
            this.c = b.c;
            this.d = b.d;
            this.e = b.e;
            this.f = b.f;
            this.h = b.h;
            this.n = b.n;
            this.r = b.r;
            this.s = b.s;
            this.w = b.w;
            this.x = str;
        } catch (JSONException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
