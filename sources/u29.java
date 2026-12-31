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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u29 extends e4 {
    public static final Parcelable.Creator<u29> CREATOR = new pig((byte) 23);
    public final x29 a;
    public final a39 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final b70 h;
    public final Integer n;
    public final b1f r;
    public final zz s;
    public final u60 w;
    public final String x;
    public final ResultReceiver y;

    public u29(x29 x29Var, a39 a39Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, b70 b70Var, Integer num, b1f b1fVar, String str, u60 u60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                u29 b = b(new JSONObject(str2));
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
        z6i.h(x29Var);
        this.a = x29Var;
        z6i.h(a39Var);
        this.b = a39Var;
        z6i.h(bArr);
        this.c = bArr;
        z6i.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = b70Var;
        this.n = num;
        this.r = b1fVar;
        if (str != null) {
            try {
                this.s = zz.a(str);
            } catch (yz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = u60Var;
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
    public static u29 b(JSONObject jSONObject) {
        ArrayList arrayList;
        b70 b70Var;
        u60 u60Var;
        zz zzVar;
        int i;
        olg olgVar;
        olg b;
        dqi dqiVar;
        msi msiVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        grg grgVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        x29 x29Var = new x29(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        a39 a39Var = new a39(jSONObject3.getString("name"), u2h.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = u2h.a(jSONObject.getString("challenge"));
        z6i.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                grgVar = new org(new w29(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                grgVar = pog.a;
            }
            if (grgVar.b()) {
                arrayList3.add(grgVar.a());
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
                Parcelable.Creator<v29> creator = v29.CREATOR;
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
                            } catch (icf unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new v29(string, decode, arrayList2));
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
            b70Var = new b70(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            b70Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            gd4 gd4Var = jSONObject7.has("fidoAppIdExtension") ? new gd4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                gd4Var = new gd4(jSONObject7.getString("appid"));
            }
            gd4 gd4Var2 = gd4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = olg.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    olgVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        dqiVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new rmi(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        dqiVar = new dqi(arrayList5);
                    }
                    rif rifVar = !jSONObject7.has("userVerificationMethodExtension") ? new rif(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    bvi bviVar = !jSONObject7.has("google_multiAssertionExtension") ? new bvi(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    ijg ijgVar = !jSONObject7.has("google_sessionIdExtension") ? new ijg(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    tjg tjgVar = !jSONObject7.has("google_silentVerificationExtension") ? new tjg(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        msiVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        msiVar = new msi();
                    }
                    u60Var = new u60(gd4Var2, dqiVar, rifVar, bviVar, ijgVar, tjgVar, msiVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new kkg(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new z55(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, olgVar, !jSONObject7.has("txAuthSimple") ? new zng(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = olg.b(jSONObject7.getJSONObject("prf"), false);
            }
            olgVar = b;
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
            u60Var = new u60(gd4Var2, dqiVar, rifVar, bviVar, ijgVar, tjgVar, msiVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new kkg(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new z55(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, olgVar, !jSONObject7.has("txAuthSimple") ? new zng(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            u60Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                zzVar = zz.a(jSONObject.getString("attestation"));
            } catch (yz e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                zzVar = zz.b;
            }
        } else {
            zzVar = null;
        }
        return new u29(x29Var, a39Var, a, arrayList3, valueOf, arrayList, b70Var, null, null, zzVar == null ? null : zzVar.a, u60Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u29)) {
            return false;
        }
        u29 u29Var = (u29) obj;
        ArrayList arrayList = u29Var.f;
        ArrayList arrayList2 = u29Var.d;
        if (!t5i.a(this.a, u29Var.a) || !t5i.a(this.b, u29Var.b) || !Arrays.equals(this.c, u29Var.c) || !t5i.a(this.e, u29Var.e)) {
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
        return t5i.a(this.h, u29Var.h) && t5i.a(this.n, u29Var.n) && t5i.a(this.r, u29Var.r) && t5i.a(this.s, u29Var.s) && t5i.a(this.w, u29Var.w) && t5i.a(this.x, u29Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = u2h.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder o = loa.o("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        dd8.r(o, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
        o.append(this.e);
        o.append(", \n excludeList=");
        o.append(valueOf4);
        o.append(", \n authenticatorSelection=");
        o.append(valueOf5);
        o.append(", \n requestId=");
        o.append(this.n);
        o.append(", \n tokenBinding=");
        o.append(valueOf6);
        o.append(", \n attestationConveyancePreference=");
        o.append(valueOf7);
        o.append(", \n authenticationExtensions=");
        o.append(valueOf8);
        o.append("}");
        return o.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.k(parcel, 3, this.b, i);
        o8i.c(parcel, 4, this.c);
        o8i.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            o8i.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        o8i.p(parcel, 7, this.f);
        o8i.k(parcel, 8, this.h, i);
        o8i.i(parcel, 9, this.n);
        o8i.k(parcel, 10, this.r, i);
        zz zzVar = this.s;
        o8i.l(parcel, 11, zzVar == null ? null : zzVar.a);
        o8i.k(parcel, 12, this.w, i);
        o8i.l(parcel, 13, this.x);
        o8i.k(parcel, 14, this.y, i);
        o8i.s(parcel, r);
    }

    public u29(String str) {
        try {
            u29 b = b(new JSONObject(str));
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
