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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new hxe((byte) 18);
    public final gqe a;
    public final gqe b;
    public final gqe c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        j7f.h(bArr);
        gqe o = gqe.o(bArr.length, bArr);
        j7f.h(bArr2);
        gqe o2 = gqe.o(bArr2.length, bArr2);
        j7f.h(bArr3);
        gqe o3 = gqe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        j7f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #9 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:143:0x028e, B:144:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        ive iveVar;
        byte[] bArr;
        String[] strArr = this.d;
        gqe gqeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", s3e.b(this.b.p()));
            jSONObject.put("attestationObject", s3e.b(gqeVar.p()));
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
                        ive iveVar2 = (ive) ((tue) ive.d(gqeVar.p()).b(tue.class)).b.get(new xue("authData"));
                        if (iveVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (yue e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        gqe gqeVar2 = ((tte) iveVar2.b(tte.class)).a;
                        byte[] bArr2 = gqeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, gqeVar2.k()).asReadOnlyBuffer();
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
                                    int n = gqe.n(position, bArr2.length, gqeVar2.k());
                                    xve xveVar = new xve((n == 0 ? gqe.c : new ppe(bArr2, position, n)).m());
                                    try {
                                        ive a = sif.a(xveVar);
                                        try {
                                            xveVar.close();
                                        } catch (IOException unused) {
                                        }
                                        fzd fzdVar = ((tue) a.b(tue.class)).b;
                                        ive iveVar3 = (ive) fzdVar.get(new kue(3L));
                                        ive iveVar4 = (ive) fzdVar.get(new kue(1L));
                                        if (iveVar3 == null || iveVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((kue) iveVar3.b(kue.class)).a;
                                            long j2 = ((kue) iveVar4.b(kue.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", s3e.b(gqeVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (iveVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((kue) iveVar.b(kue.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    ive iveVar5 = (ive) fzdVar.get(new kue(-2L));
                                                    ive iveVar6 = (ive) fzdVar.get(new kue(-3L));
                                                    if (iveVar5 == null || iveVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    gqe gqeVar3 = ((tte) iveVar5.b(tte.class)).a;
                                                    gqe gqeVar4 = ((tte) iveVar6.b(tte.class)).a;
                                                    if (gqeVar3.b.length != 32 || gqeVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = eif.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), gqeVar3.p(), gqeVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    ive iveVar7 = (ive) fzdVar.get(new kue(-2L));
                                                    if (iveVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    gqe gqeVar5 = ((tte) iveVar7.b(tte.class)).a;
                                                    if (gqeVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = eif.a(Base64.decode("MCowBQYDK2VwAyEA", 0), gqeVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", s3e.b(gqeVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (yue e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            iveVar = (ive) fzdVar.get(new kue(-1L));
                                        } catch (yue e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                xveVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (fue e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (yue e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (fue e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (yue e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (yue e10) {
                        e = e10;
                    }
                } catch (fue e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (yue e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                nfc.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k60)) {
            return false;
        }
        k60 k60Var = (k60) obj;
        return h6f.a(this.a, k60Var.a) && h6f.a(this.b, k60Var.b) && h6f.a(this.c, k60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        bn9 bn9Var = new bn9(getClass().getSimpleName(), (byte) 28);
        lme lmeVar = cne.d;
        byte[] p = this.a.p();
        bn9Var.B(lmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        bn9Var.B(lmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        bn9Var.B(lmeVar.c(p3.length, p3), "attestationObject");
        bn9Var.B(Arrays.toString(this.d), "transports");
        return bn9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.c(parcel, 2, this.a.p());
        m9f.c(parcel, 3, this.b.p());
        m9f.c(parcel, 4, this.c.p());
        m9f.m(parcel, 5, this.d);
        m9f.s(parcel, r);
    }
}
