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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k69 extends c4 {
    public static final Parcelable.Creator<k69> CREATOR = new f7g((byte) 23);
    public final n69 a;
    public final q69 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final g70 h;
    public final Integer n;
    public final epe r;
    public final d00 s;
    public final z60 w;
    public final String x;
    public final ResultReceiver y;

    public k69(n69 n69Var, q69 q69Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, g70 g70Var, Integer num, epe epeVar, String str, z60 z60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                k69 b = b(new JSONObject(str2));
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
        dvh.h(n69Var);
        this.a = n69Var;
        dvh.h(q69Var);
        this.b = q69Var;
        dvh.h(bArr);
        this.c = bArr;
        dvh.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = g70Var;
        this.n = num;
        this.r = epeVar;
        if (str != null) {
            try {
                this.s = d00.a(str);
            } catch (c00 e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = z60Var;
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
    public static k69 b(JSONObject jSONObject) {
        ArrayList arrayList;
        g70 g70Var;
        z60 z60Var;
        d00 d00Var;
        int i;
        fag fagVar;
        fag b;
        yei yeiVar;
        hhi hhiVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        vfg vfgVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        n69 n69Var = new n69(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        q69 q69Var = new q69(jSONObject3.getString("name"), grg.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = grg.a(jSONObject.getString("challenge"));
        dvh.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                vfgVar = new egg(new m69(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                vfgVar = gdg.a;
            }
            if (vfgVar.b()) {
                arrayList3.add(vfgVar.a());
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
                Parcelable.Creator<l69> creator = l69.CREATOR;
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
                            } catch (j0f unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new l69(string, decode, arrayList2));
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
            g70Var = new g70(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            g70Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            if4 if4Var = jSONObject7.has("fidoAppIdExtension") ? new if4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                if4Var = new if4(jSONObject7.getString("appid"));
            }
            if4 if4Var2 = if4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = fag.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    fagVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        yeiVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new mbi(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        yeiVar = new yei(arrayList5);
                    }
                    v6f v6fVar = !jSONObject7.has("userVerificationMethodExtension") ? new v6f(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    wji wjiVar = !jSONObject7.has("google_multiAssertionExtension") ? new wji(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    z7g z7gVar = !jSONObject7.has("google_sessionIdExtension") ? new z7g(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    k8g k8gVar = !jSONObject7.has("google_silentVerificationExtension") ? new k8g(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        hhiVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        hhiVar = new hhi();
                    }
                    z60Var = new z60(if4Var2, yeiVar, v6fVar, wjiVar, z7gVar, k8gVar, hhiVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new b9g(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new t85(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, fagVar, !jSONObject7.has("txAuthSimple") ? new qcg(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = fag.b(jSONObject7.getJSONObject("prf"), false);
            }
            fagVar = b;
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
            z60Var = new z60(if4Var2, yeiVar, v6fVar, wjiVar, z7gVar, k8gVar, hhiVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new b9g(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new t85(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, fagVar, !jSONObject7.has("txAuthSimple") ? new qcg(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            z60Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                d00Var = d00.a(jSONObject.getString("attestation"));
            } catch (c00 e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                d00Var = d00.b;
            }
        } else {
            d00Var = null;
        }
        return new k69(n69Var, q69Var, a, arrayList3, valueOf, arrayList, g70Var, null, null, d00Var == null ? null : d00Var.a, z60Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k69)) {
            return false;
        }
        k69 k69Var = (k69) obj;
        ArrayList arrayList = k69Var.f;
        ArrayList arrayList2 = k69Var.d;
        if (!tth.a(this.a, k69Var.a) || !tth.a(this.b, k69Var.b) || !Arrays.equals(this.c, k69Var.c) || !tth.a(this.e, k69Var.e)) {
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
        return tth.a(this.h, k69Var.h) && tth.a(this.n, k69Var.n) && tth.a(this.r, k69Var.r) && tth.a(this.s, k69Var.s) && tth.a(this.w, k69Var.w) && tth.a(this.x, k69Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = grg.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder n = emb.n("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        ss6.x(n, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        n.append(this.e);
        n.append(", \n excludeList=");
        n.append(valueOf4);
        n.append(", \n authenticatorSelection=");
        n.append(valueOf5);
        n.append(", \n requestId=");
        n.append(this.n);
        n.append(", \n tokenBinding=");
        n.append(valueOf6);
        n.append(", \n attestationConveyancePreference=");
        n.append(valueOf7);
        n.append(", \n authenticationExtensions=");
        n.append(valueOf8);
        n.append("}");
        return n.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.k(parcel, 3, this.b, i);
        wwh.c(parcel, 4, this.c);
        wwh.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            wwh.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        wwh.p(parcel, 7, this.f);
        wwh.k(parcel, 8, this.h, i);
        wwh.i(parcel, 9, this.n);
        wwh.k(parcel, 10, this.r, i);
        d00 d00Var = this.s;
        wwh.l(parcel, 11, d00Var == null ? null : d00Var.a);
        wwh.k(parcel, 12, this.w, i);
        wwh.l(parcel, 13, this.x);
        wwh.k(parcel, 14, this.y, i);
        wwh.s(parcel, r);
    }

    public k69(String str) {
        try {
            k69 b = b(new JSONObject(str));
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
