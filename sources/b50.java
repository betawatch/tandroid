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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class b50 extends d50 {
    public static final Parcelable.Creator<b50> CREATOR = new xqe((byte) 18);
    public final wje a;
    public final wje b;
    public final wje c;
    public final String[] d;

    public b50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        r0f.h(bArr);
        wje o = wje.o(bArr.length, bArr);
        r0f.h(bArr2);
        wje o2 = wje.o(bArr2.length, bArr2);
        r0f.h(bArr3);
        wje o3 = wje.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        r0f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #8 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        yoe yoeVar;
        byte[] bArr;
        String[] strArr = this.d;
        wje wjeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", hxd.b(this.b.p()));
            jSONObject.put("attestationObject", hxd.b(wjeVar.p()));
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
                        yoe yoeVar2 = (yoe) ((joe) yoe.d(wjeVar.p()).b(joe.class)).b.get(new noe("authData"));
                        if (yoeVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (ooe e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        wje wjeVar2 = ((jne) yoeVar2.b(jne.class)).a;
                        byte[] bArr2 = wjeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, wjeVar2.k()).asReadOnlyBuffer();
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
                                    int n = wje.n(position, bArr2.length, wjeVar2.k());
                                    npe npeVar = new npe((n == 0 ? wje.c : new fje(bArr2, position, n)).m());
                                    try {
                                        yoe a = ubf.a(npeVar);
                                        try {
                                            npeVar.close();
                                        } catch (IOException unused) {
                                        }
                                        tsd tsdVar = ((joe) a.b(joe.class)).b;
                                        yoe yoeVar3 = (yoe) tsdVar.get(new aoe(3L));
                                        yoe yoeVar4 = (yoe) tsdVar.get(new aoe(1L));
                                        if (yoeVar3 == null || yoeVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((aoe) yoeVar3.b(aoe.class)).a;
                                            long j2 = ((aoe) yoeVar4.b(aoe.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", hxd.b(wjeVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (yoeVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((aoe) yoeVar.b(aoe.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    yoe yoeVar5 = (yoe) tsdVar.get(new aoe(-2L));
                                                    yoe yoeVar6 = (yoe) tsdVar.get(new aoe(-3L));
                                                    if (yoeVar5 == null || yoeVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    wje wjeVar3 = ((jne) yoeVar5.b(jne.class)).a;
                                                    wje wjeVar4 = ((jne) yoeVar6.b(jne.class)).a;
                                                    if (wjeVar3.b.length != 32 || wjeVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = mbf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), wjeVar3.p(), wjeVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    yoe yoeVar7 = (yoe) tsdVar.get(new aoe(-2L));
                                                    if (yoeVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    wje wjeVar5 = ((jne) yoeVar7.b(jne.class)).a;
                                                    if (wjeVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = mbf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), wjeVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", hxd.b(wjeVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (ooe e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            yoeVar = (yoe) tsdVar.get(new aoe(-1L));
                                        } catch (ooe e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                npeVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (vne e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (ooe e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (vne e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (ooe e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (ooe e10) {
                        e = e10;
                    }
                } catch (ooe e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (vne e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                fhc.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b50)) {
            return false;
        }
        b50 b50Var = (b50) obj;
        return nze.a(this.a, b50Var.a) && nze.a(this.b, b50Var.b) && nze.a(this.c, b50Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        er9 er9Var = new er9(getClass().getSimpleName(), (byte) 26);
        age ageVar = sge.d;
        byte[] p = this.a.p();
        er9Var.B(ageVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        er9Var.B(ageVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        er9Var.B(ageVar.c(p3.length, p3), "attestationObject");
        er9Var.B(Arrays.toString(this.d), "transports");
        return er9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.c(parcel, 2, this.a.p());
        u2f.c(parcel, 3, this.b.p());
        u2f.c(parcel, 4, this.c.p());
        u2f.m(parcel, 5, this.d);
        u2f.s(parcel, r);
    }
}
