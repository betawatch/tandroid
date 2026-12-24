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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nf9 extends c4 {
    public static final Parcelable.Creator<nf9> CREATOR = new sxd((byte) 23);
    public final qf9 a;
    public final tf9 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final y70 h;
    public final Integer n;
    public final afc r;
    public final u00 s;
    public final r70 w;
    public final String x;
    public final ResultReceiver y;

    public nf9(qf9 qf9Var, tf9 tf9Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, y70 y70Var, Integer num, afc afcVar, String str, r70 r70Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                nf9 b = b(new JSONObject(str2));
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
        zkf.h(qf9Var);
        this.a = qf9Var;
        zkf.h(tf9Var);
        this.b = tf9Var;
        zkf.h(bArr);
        this.c = bArr;
        zkf.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = y70Var;
        this.n = num;
        this.r = afcVar;
        if (str != null) {
            try {
                this.s = u00.a(str);
            } catch (t00 e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = r70Var;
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
    public static nf9 b(JSONObject jSONObject) {
        ArrayList arrayList;
        y70 y70Var;
        r70 r70Var;
        u00 u00Var;
        int i;
        r0e r0eVar;
        r0e b;
        k5g k5gVar;
        t7g t7gVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        i6e i6eVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        qf9 qf9Var = new qf9(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        tf9 tf9Var = new tf9(jSONObject3.getString("name"), ehe.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = ehe.a(jSONObject.getString("challenge"));
        zkf.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                i6eVar = new q6e(new pf9(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                i6eVar = r3e.a;
            }
            if (i6eVar.b()) {
                arrayList3.add(i6eVar.a());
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
                Parcelable.Creator<of9> creator = of9.CREATOR;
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
                            } catch (iqc unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new of9(string, decode, arrayList2));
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
            y70Var = new y70(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            y70Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            ij4 ij4Var = jSONObject7.has("fidoAppIdExtension") ? new ij4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                ij4Var = new ij4(jSONObject7.getString("appid"));
            }
            ij4 ij4Var2 = ij4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = r0e.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    r0eVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        k5gVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new y1g(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        k5gVar = new k5g(arrayList5);
                    }
                    cxc cxcVar = !jSONObject7.has("userVerificationMethodExtension") ? new cxc(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    iag iagVar = !jSONObject7.has("google_multiAssertionExtension") ? new iag(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    lyd lydVar = !jSONObject7.has("google_sessionIdExtension") ? new lyd(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    wyd wydVar = !jSONObject7.has("google_silentVerificationExtension") ? new wyd(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        t7gVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        t7gVar = new t7g();
                    }
                    r70Var = new r70(ij4Var2, k5gVar, cxcVar, iagVar, lydVar, wydVar, t7gVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new nzd(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new cd5(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, r0eVar, !jSONObject7.has("txAuthSimple") ? new b3e(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = r0e.b(jSONObject7.getJSONObject("prf"), false);
            }
            r0eVar = b;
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
            r70Var = new r70(ij4Var2, k5gVar, cxcVar, iagVar, lydVar, wydVar, t7gVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new nzd(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new cd5(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, r0eVar, !jSONObject7.has("txAuthSimple") ? new b3e(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            r70Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                u00Var = u00.a(jSONObject.getString("attestation"));
            } catch (t00 e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                u00Var = u00.b;
            }
        } else {
            u00Var = null;
        }
        return new nf9(qf9Var, tf9Var, a, arrayList3, valueOf, arrayList, y70Var, null, null, u00Var == null ? null : u00Var.a, r70Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nf9)) {
            return false;
        }
        nf9 nf9Var = (nf9) obj;
        ArrayList arrayList = nf9Var.f;
        ArrayList arrayList2 = nf9Var.d;
        if (!tjf.a(this.a, nf9Var.a) || !tjf.a(this.b, nf9Var.b) || !Arrays.equals(this.c, nf9Var.c) || !tjf.a(this.e, nf9Var.e)) {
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
        return tjf.a(this.h, nf9Var.h) && tjf.a(this.n, nf9Var.n) && tjf.a(this.r, nf9Var.r) && tjf.a(this.s, nf9Var.s) && tjf.a(this.w, nf9Var.w) && tjf.a(this.x, nf9Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = ehe.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = xyb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        yz6.v(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.k(parcel, 3, this.b, i);
        umf.c(parcel, 4, this.c);
        umf.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            umf.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        umf.p(parcel, 7, this.f);
        umf.k(parcel, 8, this.h, i);
        umf.i(parcel, 9, this.n);
        umf.k(parcel, 10, this.r, i);
        u00 u00Var = this.s;
        umf.l(parcel, 11, u00Var == null ? null : u00Var.a);
        umf.k(parcel, 12, this.w, i);
        umf.l(parcel, 13, this.x);
        umf.k(parcel, 14, this.y, i);
        umf.s(parcel, r);
    }

    public nf9(String str) {
        try {
            nf9 b = b(new JSONObject(str));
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
