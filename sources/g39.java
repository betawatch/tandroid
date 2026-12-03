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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class g39 extends c4 {
    public static final Parcelable.Creator<g39> CREATOR = new egd((byte) 23);
    public final j39 a;
    public final m39 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final b60 h;
    public final Integer n;
    public final zzb r;
    public final cz s;
    public final u50 w;
    public final String x;
    public final ResultReceiver y;

    public g39(j39 j39Var, m39 m39Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, b60 b60Var, Integer num, zzb zzbVar, String str, u50 u50Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                g39 b = b(new JSONObject(str2));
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
        v2f.h(j39Var);
        this.a = j39Var;
        v2f.h(m39Var);
        this.b = m39Var;
        v2f.h(bArr);
        this.c = bArr;
        v2f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = b60Var;
        this.n = num;
        this.r = zzbVar;
        if (str != null) {
            try {
                this.s = cz.a(str);
            } catch (bz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = u50Var;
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
    public static g39 b(JSONObject jSONObject) {
        ArrayList arrayList;
        b60 b60Var;
        u50 u50Var;
        cz czVar;
        int i;
        hjd hjdVar;
        hjd b;
        gof gofVar;
        pqf pqfVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        cpd cpdVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        j39 j39Var = new j39(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        m39 m39Var = new m39(jSONObject3.getString("name"), lzd.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = lzd.a(jSONObject.getString("challenge"));
        v2f.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                cpdVar = new kpd(new i39(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                cpdVar = jmd.a;
            }
            if (cpdVar.b()) {
                arrayList3.add(cpdVar.a());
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
                Parcelable.Creator<h39> creator = h39.CREATOR;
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
                            } catch (abc unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new h39(string, decode, arrayList2));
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
            b60Var = new b60(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            b60Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            kd4 kd4Var = jSONObject7.has("fidoAppIdExtension") ? new kd4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                kd4Var = new kd4(jSONObject7.getString("appid"));
            }
            kd4 kd4Var2 = kd4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = hjd.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    hjdVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        gofVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new ukf(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        gofVar = new gof(arrayList5);
                    }
                    uhc uhcVar = !jSONObject7.has("userVerificationMethodExtension") ? new uhc(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    etf etfVar = !jSONObject7.has("google_multiAssertionExtension") ? new etf(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    ygd ygdVar = !jSONObject7.has("google_sessionIdExtension") ? new ygd(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    khd khdVar = !jSONObject7.has("google_silentVerificationExtension") ? new khd(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        pqfVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        pqfVar = new pqf();
                    }
                    u50Var = new u50(kd4Var2, gofVar, uhcVar, etfVar, ygdVar, khdVar, pqfVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new did(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new r45(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, hjdVar, !jSONObject7.has("txAuthSimple") ? new tld(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = hjd.b(jSONObject7.getJSONObject("prf"), false);
            }
            hjdVar = b;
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
            u50Var = new u50(kd4Var2, gofVar, uhcVar, etfVar, ygdVar, khdVar, pqfVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new did(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new r45(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, hjdVar, !jSONObject7.has("txAuthSimple") ? new tld(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            u50Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                czVar = cz.a(jSONObject.getString("attestation"));
            } catch (bz e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                czVar = cz.b;
            }
        } else {
            czVar = null;
        }
        return new g39(j39Var, m39Var, a, arrayList3, valueOf, arrayList, b60Var, null, null, czVar == null ? null : czVar.a, u50Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g39)) {
            return false;
        }
        g39 g39Var = (g39) obj;
        ArrayList arrayList = g39Var.f;
        ArrayList arrayList2 = g39Var.d;
        if (!q1f.a(this.a, g39Var.a) || !q1f.a(this.b, g39Var.b) || !Arrays.equals(this.c, g39Var.c) || !q1f.a(this.e, g39Var.e)) {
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
        return q1f.a(this.h, g39Var.h) && q1f.a(this.n, g39Var.n) && q1f.a(this.r, g39Var.r) && q1f.a(this.s, g39Var.s) && q1f.a(this.w, g39Var.w) && q1f.a(this.x, g39Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = lzd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = utb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        ny6.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.k(parcel, 3, this.b, i);
        w4f.c(parcel, 4, this.c);
        w4f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            w4f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        w4f.p(parcel, 7, this.f);
        w4f.k(parcel, 8, this.h, i);
        w4f.i(parcel, 9, this.n);
        w4f.k(parcel, 10, this.r, i);
        cz czVar = this.s;
        w4f.l(parcel, 11, czVar == null ? null : czVar.a);
        w4f.k(parcel, 12, this.w, i);
        w4f.l(parcel, 13, this.x);
        w4f.k(parcel, 14, this.y, i);
        w4f.s(parcel, r);
    }

    public g39(String str) {
        try {
            g39 b = b(new JSONObject(str));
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
