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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t70 extends v70 {
    public static final Parcelable.Creator<t70> CREATOR = new ltg((byte) 18);
    public final kmg a;
    public final kmg b;
    public final kmg c;
    public final String[] d;

    public t70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        g4h.h(bArr);
        kmg o = kmg.o(bArr.length, bArr);
        g4h.h(bArr2);
        kmg o2 = kmg.o(bArr2.length, bArr2);
        g4h.h(bArr3);
        kmg o3 = kmg.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        g4h.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #6 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        mrg mrgVar;
        byte[] bArr;
        String[] strArr = this.d;
        kmg kmgVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", o0g.b(this.b.p()));
            jSONObject.put("attestationObject", o0g.b(kmgVar.p()));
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
                        mrg mrgVar2 = (mrg) ((xqg) mrg.d(kmgVar.p()).b(xqg.class)).b.get(new brg("authData"));
                        if (mrgVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (crg e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        kmg kmgVar2 = ((xpg) mrgVar2.b(xpg.class)).a;
                        byte[] bArr2 = kmgVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, kmgVar2.k()).asReadOnlyBuffer();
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
                                    int n = kmg.n(position, bArr2.length, kmgVar2.k());
                                    bsg bsgVar = new bsg((n == 0 ? kmg.c : new tlg(bArr2, position, n)).m());
                                    try {
                                        mrg a = igh.a(bsgVar);
                                        try {
                                            bsgVar.close();
                                        } catch (IOException unused) {
                                        }
                                        mvf mvfVar = ((xqg) a.b(xqg.class)).b;
                                        mrg mrgVar3 = (mrg) mvfVar.get(new oqg(3L));
                                        mrg mrgVar4 = (mrg) mvfVar.get(new oqg(1L));
                                        if (mrgVar3 == null || mrgVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((oqg) mrgVar3.b(oqg.class)).a;
                                            j2 = ((oqg) mrgVar4.b(oqg.class)).a;
                                        } catch (crg e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", o0g.b(kmgVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (mrgVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((oqg) mrgVar.b(oqg.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                mrg mrgVar5 = (mrg) mvfVar.get(new oqg(-2L));
                                                mrg mrgVar6 = (mrg) mvfVar.get(new oqg(-3L));
                                                if (mrgVar5 == null || mrgVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                kmg kmgVar3 = ((xpg) mrgVar5.b(xpg.class)).a;
                                                kmg kmgVar4 = ((xpg) mrgVar6.b(xpg.class)).a;
                                                if (kmgVar3.b.length != 32 || kmgVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = yfh.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), kmgVar3.p(), kmgVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                mrg mrgVar7 = (mrg) mvfVar.get(new oqg(-2L));
                                                if (mrgVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                kmg kmgVar5 = ((xpg) mrgVar7.b(xpg.class)).a;
                                                if (kmgVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = yfh.a(Base64.decode("MCowBQYDK2VwAyEA", 0), kmgVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", o0g.b(kmgVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (crg e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        mrgVar = (mrg) mvfVar.get(new oqg(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                bsgVar.close();
                                            } catch (IOException unused2) {
                                            }
                                        } catch (crg e5) {
                                            e = e5;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                        try {
                                            throw th;
                                        } catch (jqg e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (crg e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (jqg e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (crg e10) {
                        e = e10;
                    }
                } catch (crg e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (jqg e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                zwd.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return a3h.a(this.a, t70Var.a) && a3h.a(this.b, t70Var.b) && a3h.a(this.c, t70Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        nof nofVar = new nof(getClass().getSimpleName(), (byte) 2);
        pig pigVar = gjg.d;
        byte[] p = this.a.p();
        nofVar.b(pigVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        nofVar.b(pigVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        nofVar.b(pigVar.c(p3.length, p3), "attestationObject");
        nofVar.b(Arrays.toString(this.d), "transports");
        return nofVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 2, this.a.p());
        g6h.c(parcel, 3, this.b.p());
        g6h.c(parcel, 4, this.c.p());
        g6h.m(parcel, 5, this.d);
        g6h.s(parcel, r);
    }
}
