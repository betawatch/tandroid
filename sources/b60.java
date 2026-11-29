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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class b60 extends d60 {
    public static final Parcelable.Creator<b60> CREATOR = new rpe((byte) 18);
    public final qie a;
    public final qie b;
    public final qie c;
    public final String[] d;

    public b60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        hze.h(bArr);
        qie o = qie.o(bArr.length, bArr);
        hze.h(bArr2);
        qie o2 = qie.o(bArr2.length, bArr2);
        hze.h(bArr3);
        qie o3 = qie.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        hze.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        sne sneVar;
        byte[] bArr;
        String[] strArr = this.d;
        qie qieVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", awd.b(this.b.p()));
            jSONObject.put("attestationObject", awd.b(qieVar.p()));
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
                        sne sneVar2 = (sne) ((dne) sne.d(qieVar.p()).b(dne.class)).b.get(new hne("authData"));
                        if (sneVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (ine e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        qie qieVar2 = ((dme) sneVar2.b(dme.class)).a;
                        byte[] bArr2 = qieVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, qieVar2.k()).asReadOnlyBuffer();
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
                                    int n = qie.n(position, bArr2.length, qieVar2.k());
                                    hoe hoeVar = new hoe((n == 0 ? qie.c : new zhe(bArr2, position, n)).m());
                                    try {
                                        sne a = maf.a(hoeVar);
                                        try {
                                            hoeVar.close();
                                        } catch (IOException unused) {
                                        }
                                        nrd nrdVar = ((dne) a.b(dne.class)).b;
                                        sne sneVar3 = (sne) nrdVar.get(new ume(3L));
                                        sne sneVar4 = (sne) nrdVar.get(new ume(1L));
                                        if (sneVar3 == null || sneVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((ume) sneVar3.b(ume.class)).a;
                                            long j2 = ((ume) sneVar4.b(ume.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", awd.b(qieVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (sneVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((ume) sneVar.b(ume.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    sne sneVar5 = (sne) nrdVar.get(new ume(-2L));
                                                    sne sneVar6 = (sne) nrdVar.get(new ume(-3L));
                                                    if (sneVar5 == null || sneVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    qie qieVar3 = ((dme) sneVar5.b(dme.class)).a;
                                                    qie qieVar4 = ((dme) sneVar6.b(dme.class)).a;
                                                    if (qieVar3.b.length != 32 || qieVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = faf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), qieVar3.p(), qieVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    sne sneVar7 = (sne) nrdVar.get(new ume(-2L));
                                                    if (sneVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    qie qieVar5 = ((dme) sneVar7.b(dme.class)).a;
                                                    if (qieVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = faf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), qieVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", awd.b(qieVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (ine e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            sneVar = (sne) nrdVar.get(new ume(-1L));
                                        } catch (ine e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                hoeVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (pme e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (ine e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (ine e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (pme e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (ine e10) {
                        e = e10;
                    }
                } catch (ine e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (pme e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                okb.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b60)) {
            return false;
        }
        b60 b60Var = (b60) obj;
        return fye.a(this.a, b60Var.a) && fye.a(this.b, b60Var.b) && fye.a(this.c, b60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        gq9 gq9Var = new gq9(getClass().getSimpleName(), (byte) 26);
        uee ueeVar = mfe.d;
        byte[] p = this.a.p();
        gq9Var.B(ueeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        gq9Var.B(ueeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        gq9Var.B(ueeVar.c(p3.length, p3), "attestationObject");
        gq9Var.B(Arrays.toString(this.d), "transports");
        return gq9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.c(parcel, 2, this.a.p());
        m1f.c(parcel, 3, this.b.p());
        m1f.c(parcel, 4, this.c.p());
        m1f.m(parcel, 5, this.d);
        m1f.s(parcel, r);
    }
}
