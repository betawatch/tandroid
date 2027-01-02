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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lz8 extends e4 {
    public static final Parcelable.Creator<lz8> CREATOR = new jig((byte) 23);
    public final oz8 a;
    public final rz8 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final a70 h;
    public final Integer n;
    public final f1f r;
    public final yz s;
    public final t60 w;
    public final String x;
    public final ResultReceiver y;

    public lz8(oz8 oz8Var, rz8 rz8Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, a70 a70Var, Integer num, f1f f1fVar, String str, t60 t60Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                lz8 b = b(new JSONObject(str2));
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
        c7i.h(oz8Var);
        this.a = oz8Var;
        c7i.h(rz8Var);
        this.b = rz8Var;
        c7i.h(bArr);
        this.c = bArr;
        c7i.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = a70Var;
        this.n = num;
        this.r = f1fVar;
        if (str != null) {
            try {
                this.s = yz.a(str);
            } catch (xz e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = t60Var;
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
    public static lz8 b(JSONObject jSONObject) {
        ArrayList arrayList;
        a70 a70Var;
        t60 t60Var;
        yz yzVar;
        int i;
        ilg ilgVar;
        ilg b;
        wpi wpiVar;
        fsi fsiVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        zqg zqgVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        oz8 oz8Var = new oz8(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        rz8 rz8Var = new rz8(jSONObject3.getString("name"), n2h.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = n2h.a(jSONObject.getString("challenge"));
        c7i.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                zqgVar = new hrg(new nz8(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                zqgVar = kog.a;
            }
            if (zqgVar.b()) {
                arrayList3.add(zqgVar.a());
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
                Parcelable.Creator<mz8> creator = mz8.CREATOR;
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
                            } catch (jcf unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new mz8(string, decode, arrayList2));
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
            a70Var = new a70(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            a70Var = null;
        }
        if (jSONObject.has("extensions")) {
            JSONObject jSONObject7 = jSONObject.getJSONObject("extensions");
            nb4 nb4Var = jSONObject7.has("fidoAppIdExtension") ? new nb4(jSONObject7.getJSONObject("fidoAppIdExtension").getString("appid")) : null;
            if (jSONObject7.has("appid")) {
                nb4Var = new nb4(jSONObject7.getString("appid"));
            }
            nb4 nb4Var2 = nb4Var;
            if (!jSONObject7.has("prf")) {
                i = 0;
                if (jSONObject7.has("prfAlreadyHashed")) {
                    b = ilg.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    ilgVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        wpiVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new lmi(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        wpiVar = new wpi(arrayList5);
                    }
                    qif qifVar = !jSONObject7.has("userVerificationMethodExtension") ? new qif(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    uui uuiVar = !jSONObject7.has("google_multiAssertionExtension") ? new uui(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    cjg cjgVar = !jSONObject7.has("google_sessionIdExtension") ? new cjg(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    njg njgVar = !jSONObject7.has("google_silentVerificationExtension") ? new njg(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        fsiVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        fsiVar = new fsi();
                    }
                    t60Var = new t60(nb4Var2, wpiVar, qifVar, uuiVar, cjgVar, njgVar, fsiVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new ekg(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new d45(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, ilgVar, !jSONObject7.has("txAuthSimple") ? new ung(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = ilg.b(jSONObject7.getJSONObject("prf"), false);
            }
            ilgVar = b;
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
            t60Var = new t60(nb4Var2, wpiVar, qifVar, uuiVar, cjgVar, njgVar, fsiVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new ekg(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new d45(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, ilgVar, !jSONObject7.has("txAuthSimple") ? new ung(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            t60Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                yzVar = yz.a(jSONObject.getString("attestation"));
            } catch (xz e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                yzVar = yz.b;
            }
        } else {
            yzVar = null;
        }
        return new lz8(oz8Var, rz8Var, a, arrayList3, valueOf, arrayList, a70Var, null, null, yzVar == null ? null : yzVar.a, t60Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lz8)) {
            return false;
        }
        lz8 lz8Var = (lz8) obj;
        ArrayList arrayList = lz8Var.f;
        ArrayList arrayList2 = lz8Var.d;
        if (!y5i.a(this.a, lz8Var.a) || !y5i.a(this.b, lz8Var.b) || !Arrays.equals(this.c, lz8Var.c) || !y5i.a(this.e, lz8Var.e)) {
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
        return y5i.a(this.h, lz8Var.h) && y5i.a(this.n, lz8Var.n) && y5i.a(this.r, lz8Var.r) && y5i.a(this.s, lz8Var.s) && y5i.a(this.w, lz8Var.w) && y5i.a(this.x, lz8Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = n2h.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder n = dja.n("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        s98.r(n, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        c9i.k(parcel, 3, this.b, i);
        c9i.c(parcel, 4, this.c);
        c9i.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            c9i.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        c9i.p(parcel, 7, this.f);
        c9i.k(parcel, 8, this.h, i);
        c9i.i(parcel, 9, this.n);
        c9i.k(parcel, 10, this.r, i);
        yz yzVar = this.s;
        c9i.l(parcel, 11, yzVar == null ? null : yzVar.a);
        c9i.k(parcel, 12, this.w, i);
        c9i.l(parcel, 13, this.x);
        c9i.k(parcel, 14, this.y, i);
        c9i.s(parcel, r);
    }

    public lz8(String str) {
        try {
            lz8 b = b(new JSONObject(str));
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
