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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class c09 extends c4 {
    public static final Parcelable.Creator<c09> CREATOR = new jcd((byte) 23);
    public final f09 a;
    public final i09 b;
    public final byte[] c;
    public final ArrayList d;
    public final Double e;
    public final ArrayList f;
    public final e50 h;
    public final Integer n;
    public final rwb r;
    public final dy s;
    public final x40 w;
    public final String x;
    public final ResultReceiver y;

    public c09(f09 f09Var, i09 i09Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, e50 e50Var, Integer num, rwb rwbVar, String str, x40 x40Var, String str2, ResultReceiver resultReceiver) {
        this.y = resultReceiver;
        if (str2 != null) {
            try {
                c09 b = b(new JSONObject(str2));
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
        vye.h(f09Var);
        this.a = f09Var;
        vye.h(i09Var);
        this.b = i09Var;
        vye.h(bArr);
        this.c = bArr;
        vye.h(arrayList);
        this.d = arrayList;
        this.e = d;
        this.f = arrayList2;
        this.h = e50Var;
        this.n = num;
        this.r = rwbVar;
        if (str != null) {
            try {
                this.s = dy.a(str);
            } catch (cy e2) {
                throw new IllegalArgumentException(e2);
            }
        } else {
            this.s = null;
        }
        this.w = x40Var;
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
    public static c09 b(JSONObject jSONObject) {
        ArrayList arrayList;
        e50 e50Var;
        x40 x40Var;
        dy dyVar;
        int i;
        mfd mfdVar;
        mfd b;
        lkf lkfVar;
        umf umfVar;
        JSONArray jSONArray;
        String str;
        ArrayList arrayList2;
        JSONArray jSONArray2;
        String str2;
        fld fldVar;
        JSONObject jSONObject2 = jSONObject.getJSONObject("rp");
        String str3 = "id";
        f09 f09Var = new f09(jSONObject2.getString("id"), jSONObject2.getString("name"), jSONObject2.has("icon") ? jSONObject2.optString("icon") : null);
        JSONObject jSONObject3 = jSONObject.getJSONObject("user");
        i09 i09Var = new i09(jSONObject3.getString("name"), ivd.a(jSONObject3.getString("id")), jSONObject3.has("icon") ? jSONObject3.optString("icon") : null, jSONObject3.optString("displayName"));
        byte[] a = ivd.a(jSONObject.getString("challenge"));
        vye.h(a);
        JSONArray jSONArray3 = jSONObject.getJSONArray("pubKeyCredParams");
        ArrayList arrayList3 = new ArrayList();
        for (int i2 = 0; i2 < jSONArray3.length(); i2++) {
            JSONObject jSONObject4 = jSONArray3.getJSONObject(i2);
            try {
                fldVar = new nld(new e09(jSONObject4.getString(TeXSymbolParser.TYPE_ATTR), jSONObject4.getInt("alg")));
            } catch (IllegalArgumentException unused) {
                fldVar = nid.a;
            }
            if (fldVar.b()) {
                arrayList3.add(fldVar.a());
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
                Parcelable.Creator<d09> creator = d09.CREATOR;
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
                            } catch (s7c unused2) {
                                Log.w("Transport", "Ignoring unrecognized transport ".concat(string2));
                            }
                        }
                        i5++;
                        str3 = str2;
                    }
                    str = str3;
                    arrayList2 = new ArrayList(hashSet);
                }
                arrayList4.add(new d09(string, decode, arrayList2));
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
            e50Var = new e50(jSONObject6.has("authenticatorAttachment") ? jSONObject6.optString("authenticatorAttachment") : null, jSONObject6.has("requireResidentKey") ? Boolean.valueOf(jSONObject6.optBoolean("requireResidentKey")) : null, jSONObject6.has("userVerification") ? jSONObject6.optString("userVerification") : null, jSONObject6.has("residentKey") ? jSONObject6.optString("residentKey") : null);
        } else {
            e50Var = null;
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
                    b = mfd.b(jSONObject7.getJSONObject("prfAlreadyHashed"), true);
                } else {
                    mfdVar = null;
                    if (jSONObject7.has("cableAuthenticationExtension")) {
                        lkfVar = null;
                    } else {
                        JSONArray jSONArray5 = jSONObject7.getJSONArray("cableAuthenticationExtension");
                        ArrayList arrayList5 = new ArrayList();
                        while (i < jSONArray5.length()) {
                            JSONObject jSONObject8 = jSONArray5.getJSONObject(i);
                            arrayList5.add(new zgf(jSONObject8.getLong("version"), Base64.decode(jSONObject8.getString("clientEid"), 11), Base64.decode(jSONObject8.getString("authenticatorEid"), 11), Base64.decode(jSONObject8.getString("sessionPreKey"), 11)));
                            i++;
                        }
                        lkfVar = new lkf(arrayList5);
                    }
                    kec kecVar = !jSONObject7.has("userVerificationMethodExtension") ? new kec(jSONObject7.getJSONObject("userVerificationMethodExtension").getBoolean("uvm")) : null;
                    jpf jpfVar = !jSONObject7.has("google_multiAssertionExtension") ? new jpf(jSONObject7.getJSONObject("google_multiAssertionExtension").getBoolean("requestForMultiAssertion")) : null;
                    ddd dddVar = !jSONObject7.has("google_sessionIdExtension") ? new ddd(jSONObject7.getJSONObject("google_sessionIdExtension").getInt("sessionId")) : null;
                    pdd pddVar = !jSONObject7.has("google_silentVerificationExtension") ? new pdd(jSONObject7.getJSONObject("google_silentVerificationExtension").getBoolean("silentVerification")) : null;
                    if (jSONObject7.has("devicePublicKeyExtension")) {
                        umfVar = null;
                    } else {
                        jSONObject7.getJSONObject("devicePublicKeyExtension").getBoolean("devicePublicKey");
                        umfVar = new umf();
                    }
                    x40Var = new x40(nb4Var2, lkfVar, kecVar, jpfVar, dddVar, pddVar, umfVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new ied(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new e25(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, mfdVar, !jSONObject7.has("txAuthSimple") ? new xhd(jSONObject7.getString("txAuthSimple")) : null, null);
                }
            } else {
                if (jSONObject7.has("prfAlreadyHashed")) {
                    throw new JSONException("both prf and prfAlreadyHashed extensions found");
                }
                i = 0;
                b = mfd.b(jSONObject7.getJSONObject("prf"), false);
            }
            mfdVar = b;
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
            x40Var = new x40(nb4Var2, lkfVar, kecVar, jpfVar, dddVar, pddVar, umfVar, !jSONObject7.has("google_tunnelServerIdExtension") ? new ied(jSONObject7.getJSONObject("google_tunnelServerIdExtension").getString("tunnelServerId")) : null, !jSONObject7.has("google_thirdPartyPaymentExtension") ? new e25(jSONObject7.getJSONObject("google_thirdPartyPaymentExtension").getBoolean("thirdPartyPayment")) : null, mfdVar, !jSONObject7.has("txAuthSimple") ? new xhd(jSONObject7.getString("txAuthSimple")) : null, null);
        } else {
            x40Var = null;
        }
        if (jSONObject.has("attestation")) {
            try {
                dyVar = dy.a(jSONObject.getString("attestation"));
            } catch (cy e) {
                Log.w("PKCCreationOptions", "Invalid AttestationConveyancePreference", e);
                dyVar = dy.b;
            }
        } else {
            dyVar = null;
        }
        return new c09(f09Var, i09Var, a, arrayList3, valueOf, arrayList, e50Var, null, null, dyVar == null ? null : dyVar.a, x40Var, null, null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c09)) {
            return false;
        }
        c09 c09Var = (c09) obj;
        ArrayList arrayList = c09Var.f;
        ArrayList arrayList2 = c09Var.d;
        if (!txe.a(this.a, c09Var.a) || !txe.a(this.b, c09Var.b) || !Arrays.equals(this.c, c09Var.c) || !txe.a(this.e, c09Var.e)) {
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
        return txe.a(this.h, c09Var.h) && txe.a(this.n, c09Var.n) && txe.a(this.r, c09Var.r) && txe.a(this.s, c09Var.s) && txe.a(this.w, c09Var.w) && txe.a(this.x, c09Var.x);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, Integer.valueOf(Arrays.hashCode(this.c)), this.d, this.e, this.f, this.h, this.n, this.r, this.s, this.w, this.x});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(this.b);
        String b = ivd.b(this.c);
        String valueOf3 = String.valueOf(this.d);
        String valueOf4 = String.valueOf(this.f);
        String valueOf5 = String.valueOf(this.h);
        String valueOf6 = String.valueOf(this.r);
        String valueOf7 = String.valueOf(this.s);
        String valueOf8 = String.valueOf(this.w);
        StringBuilder l = mqb.l("PublicKeyCredentialCreationOptions{\n rp=", valueOf, ", \n user=", valueOf2, ", \n challenge=");
        uv6.u(l, b, ", \n parameters=", valueOf3, ", \n timeoutSeconds=");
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
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.k(parcel, 3, this.b, i);
        a1f.c(parcel, 4, this.c);
        a1f.p(parcel, 5, this.d);
        Double d = this.e;
        if (d != null) {
            a1f.q(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        a1f.p(parcel, 7, this.f);
        a1f.k(parcel, 8, this.h, i);
        a1f.i(parcel, 9, this.n);
        a1f.k(parcel, 10, this.r, i);
        dy dyVar = this.s;
        a1f.l(parcel, 11, dyVar == null ? null : dyVar.a);
        a1f.k(parcel, 12, this.w, i);
        a1f.l(parcel, 13, this.x);
        a1f.k(parcel, 14, this.y, i);
        a1f.s(parcel, r);
    }

    public c09(String str) {
        try {
            c09 b = b(new JSONObject(str));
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
