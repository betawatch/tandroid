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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class o49 extends c4 {
    public static final Parcelable.Creator<o49> CREATOR = new shd((byte) 23);
    public final r49 a;
    public final u49 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final c60 h;
    public final Integer n;
    public final o1c r;
    public final dz s;
    public final v50 w;
    public final String x;
    public final ResultReceiver y;

    public o49(r49 r49Var, u49 u49Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, c60 c60Var, Integer num, o1c o1cVar, String str, v50 v50Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                o49 b = b(new JSONObject(str2));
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
        n4f.h(r49Var);
        this.a = r49Var;
        n4f.h(u49Var);
        this.b = u49Var;
        n4f.h(bArr);
        this.c = bArr;
        n4f.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = c60Var;
        this.n = num;
        this.r = o1cVar;
        if (str != null) {
            try {
                this.s = dz.a(str);
            } catch (cz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = v50Var;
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
    public static o49 b(JSONObject jSONObject) {
        ArrayList arrayList;
        c60 c60Var;
        v50 v50Var;
        dz dzVar;
        int i;
        wkd wkdVar;
        wkd b;
        upf upfVar;
        dsf dsfVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        rqd rqdVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        r49 r49Var = new r49(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        u49 u49Var = new u49(jSONObject3.getString("name"), a1e.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = a1e.a(jSONObject.getString("challenge"));
        n4f.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                rqdVar = new zqd(new q49(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                rqdVar = ynd.a;
            }
            if (rqdVar.b()) {
                arrayList3.add(rqdVar.a());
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
                Parcelable.Creator<p49> creator = p49.CREATOR;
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
                            } catch (occ unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new p49(string, decode, arrayList2));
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
            c60Var = new c60(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            c60Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            td4 td4Var = jSONObject7.has("fidoAppIdExtension") ? new td4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                td4Var = new td4(jSONObject7.getString("appid"));
            }
            td4 td4Var2 = td4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = wkd.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    wkdVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        upfVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new imf(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        upfVar = new upf(arrayList5);
                    }
                    jjc jjcVar = !jSONObject7.has("userVerificationMethodExtension") ? new jjc(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    tuf tufVar = !jSONObject7.has("google_multiAssertionExtension") ? new tuf(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    mid midVar = !jSONObject7.has("google_sessionIdExtension") ? new mid(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    yid yidVar = !jSONObject7.has("google_silentVerificationExtension") ? new yid(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        dsfVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        dsfVar = new dsf();
                    }
                    v50Var = new v50(td4Var2, upfVar, jjcVar, tufVar, midVar, yidVar, dsfVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new rjd(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new a55(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, wkdVar, !jSONObject7.has("txAuthSimple") ? new ind(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = wkd.b(jSONObject7.getJSONObject("prf"), false);
            }
            wkdVar = b;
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
            v50Var = new v50(td4Var2, upfVar, jjcVar, tufVar, midVar, yidVar, dsfVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new rjd(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new a55(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, wkdVar, !jSONObject7.has("txAuthSimple") ? new ind(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            v50Var = null;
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
        return new o49(r49Var, u49Var, a, arrayList3, valueOf, arrayList, c60Var, null, null, dzVar == null ? null : dzVar.a, v50Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o49)) {
            return false;
        }
        o49 o49Var = (o49) obj;
        ArrayList arrayList = o49Var.f;
        ArrayList arrayList2 = o49Var.d;
        if (!k3f.a(this.a, o49Var.a) || !k3f.a(this.b, o49Var.b) || !Arrays.equals(this.c, o49Var.c) || !k3f.a(this.e, o49Var.e)) {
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
        return k3f.a(this.h, o49Var.h) && k3f.a(this.n, o49Var.n) && k3f.a(this.r, o49Var.r) && k3f.a(this.s, o49Var.s) && k3f.a(this.w, o49Var.w) && k3f.a(this.x, o49Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = a1e.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder m = wub.m("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        wx6.v(m, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        m.append(this.e);
        m.append(", \n excludeList=");
        m.append(valueOf4);
        m.append(", \n authenticatorSelection=");
        m.append(valueOf5);
        m.append(", \n requestId=");
        m.append(this.n);
        m.append(", \n tokenBinding=");
        m.append(valueOf6);
        m.append(", \n attestationConveyancePreference=");
        m.append(valueOf7);
        m.append(", \n authenticationExtensions=");
        m.append(valueOf8);
        m.append("}");
        return m.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.k(parcel, 3, this.b, i);
        q6f.c(parcel, 4, this.c);
        q6f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            q6f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        q6f.p(parcel, 7, this.f);
        q6f.k(parcel, 8, this.h, i);
        q6f.i(parcel, 9, this.n);
        q6f.k(parcel, 10, this.r, i);
        dz dzVar = this.s;
        q6f.l(parcel, 11, dzVar == null ? null : dzVar.a);
        q6f.k(parcel, 12, this.w, i);
        q6f.l(parcel, 13, this.x);
        q6f.k(parcel, 14, this.y, i);
        q6f.s(parcel, r);
    }

    public o49(String str) {
        try {
            o49 b = b(new JSONObject(str));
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
