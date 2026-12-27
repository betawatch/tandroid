// default package

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t70 extends v70 {
    public static final Parcelable.Creator<t70> CREATOR = new wrg((byte) 18);
    public final vkg a;
    public final vkg b;
    public final vkg c;
    public final String[] d;

    public t70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        t2h.h(bArr);
        vkg o = vkg.o(bArr.length, bArr);
        t2h.h(bArr2);
        vkg o2 = vkg.o(bArr2.length, bArr2);
        t2h.h(bArr3);
        vkg o3 = vkg.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        t2h.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #8 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        xpg xpgVar;
        byte[] bArr;
        String[] strArr = this.d;
        vkg vkgVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", dzf.b(this.b.p()));
            jSONObject.put("attestationObject", dzf.b(vkgVar.p()));
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < strArr.length; i++) {
                if (strArr[i].equals("cable")) {
                    jSONArray.put(i, "hybrid");
                } else {
                    jSONArray.put(i, strArr[i]);
                }
            }
            try {
                jSONObject.put("transports", jSONArray);
                try {
                    try {
                        xpg xpgVar2 = (xpg) ((ipg) xpg.d(vkgVar.p()).b(ipg.class)).b.get(new mpg("authData"));
                        if (xpgVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (npg e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        vkg vkgVar2 = ((iog) xpgVar2.b(iog.class)).a;
                        byte[] bArr2 = vkgVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, vkgVar2.k()).asReadOnlyBuffer();
                        try {
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 32);
                            if ((asReadOnlyBuffer.get() & 64) == 0) {
                                try {
                                    throw new IllegalArgumentException("authData does not include credential data");
                                } catch (IllegalArgumentException e2) {
                                    e = e2;
                                    throw new IllegalArgumentException("ill-formed authenticator data", e);
                                }
                            }
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 4);
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + 16);
                            asReadOnlyBuffer.position(asReadOnlyBuffer.position() + asReadOnlyBuffer.getShort());
                            try {
                                try {
                                    int position = asReadOnlyBuffer.position();
                                    int n = vkg.n(position, bArr2.length, vkgVar2.k());
                                    mqg mqgVar = new mqg((n == 0 ? vkg.c : new ekg(bArr2, position, n)).m());
                                    try {
                                        xpg a = weh.a(mqgVar);
                                        try {
                                            mqgVar.close();
                                        } catch (IOException unused) {
                                        }
                                        xtf xtfVar = ((ipg) a.b(ipg.class)).b;
                                        xpg xpgVar3 = (xpg) xtfVar.get(new zog(3L));
                                        xpg xpgVar4 = (xpg) xtfVar.get(new zog(1L));
                                        if (xpgVar3 == null || xpgVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((zog) xpgVar3.b(zog.class)).a;
                                            j2 = ((zog) xpgVar4.b(zog.class)).a;
                                        } catch (npg e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", dzf.b(vkgVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (xpgVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((zog) xpgVar.b(zog.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                xpg xpgVar5 = (xpg) xtfVar.get(new zog(-2L));
                                                xpg xpgVar6 = (xpg) xtfVar.get(new zog(-3L));
                                                if (xpgVar5 == null || xpgVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                vkg vkgVar3 = ((iog) xpgVar5.b(iog.class)).a;
                                                vkg vkgVar4 = ((iog) xpgVar6.b(iog.class)).a;
                                                if (vkgVar3.b.length != 32 || vkgVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = leh.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), vkgVar3.p(), vkgVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                xpg xpgVar7 = (xpg) xtfVar.get(new zog(-2L));
                                                if (xpgVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                vkg vkgVar5 = ((iog) xpgVar7.b(iog.class)).a;
                                                if (vkgVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = leh.a(Base64.decode("MCowBQYDK2VwAyEA", 0), vkgVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", dzf.b(vkgVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (npg e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        xpgVar = (xpg) xtfVar.get(new zog(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                mqgVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (uog e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (npg e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (uog e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (npg e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (npg e10) {
                        e = e10;
                    }
                } catch (npg e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (uog e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                mvd.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t70)) {
            return false;
        }
        t70 t70Var = (t70) obj;
        return m1h.a(this.a, t70Var.a) && m1h.a(this.b, t70Var.b) && m1h.a(this.c, t70Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        ymf ymfVar = new ymf(getClass().getSimpleName(), (byte) 2);
        ahg ahgVar = rhg.d;
        byte[] p = this.a.p();
        ymfVar.b(ahgVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ymfVar.b(ahgVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ymfVar.b(ahgVar.c(p3.length, p3), "attestationObject");
        ymfVar.b(Arrays.toString(this.d), "transports");
        return ymfVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.c(parcel, 2, this.a.p());
        s4h.c(parcel, 3, this.b.p());
        s4h.c(parcel, 4, this.c.p());
        s4h.m(parcel, 5, this.d);
        s4h.s(parcel, r);
    }
}
