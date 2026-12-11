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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class j60 extends l60 {
    public static final Parcelable.Creator<j60> CREATOR = new eve((byte) 18);
    public final doe a;
    public final doe b;
    public final doe c;
    public final String[] d;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        f5f.h(bArr);
        doe o = doe.o(bArr.length, bArr);
        f5f.h(bArr2);
        doe o2 = doe.o(bArr2.length, bArr2);
        f5f.h(bArr3);
        doe o3 = doe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        f5f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #9 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:143:0x028e, B:144:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        fte fteVar;
        byte[] bArr;
        String[] strArr = this.d;
        doe doeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", q1e.b(this.b.p()));
            jSONObject.put("attestationObject", q1e.b(doeVar.p()));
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
                        fte fteVar2 = (fte) ((qse) fte.d(doeVar.p()).b(qse.class)).b.get(new use("authData"));
                        if (fteVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (vse e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        doe doeVar2 = ((qre) fteVar2.b(qre.class)).a;
                        byte[] bArr2 = doeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, doeVar2.k()).asReadOnlyBuffer();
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
                                    int n = doe.n(position, bArr2.length, doeVar2.k());
                                    ute uteVar = new ute((n == 0 ? doe.c : new mne(bArr2, position, n)).m());
                                    try {
                                        fte a = ogf.a(uteVar);
                                        try {
                                            uteVar.close();
                                        } catch (IOException unused) {
                                        }
                                        dxd dxdVar = ((qse) a.b(qse.class)).b;
                                        fte fteVar3 = (fte) dxdVar.get(new hse(3L));
                                        fte fteVar4 = (fte) dxdVar.get(new hse(1L));
                                        if (fteVar3 == null || fteVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((hse) fteVar3.b(hse.class)).a;
                                            j2 = ((hse) fteVar4.b(hse.class)).a;
                                        } catch (vse e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", q1e.b(doeVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (fteVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((hse) fteVar.b(hse.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                fte fteVar5 = (fte) dxdVar.get(new hse(-2L));
                                                fte fteVar6 = (fte) dxdVar.get(new hse(-3L));
                                                if (fteVar5 == null || fteVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                doe doeVar3 = ((qre) fteVar5.b(qre.class)).a;
                                                doe doeVar4 = ((qre) fteVar6.b(qre.class)).a;
                                                if (doeVar3.b.length != 32 || doeVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = agf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), doeVar3.p(), doeVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                fte fteVar7 = (fte) dxdVar.get(new hse(-2L));
                                                if (fteVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                doe doeVar5 = ((qre) fteVar7.b(qre.class)).a;
                                                if (doeVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = agf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), doeVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", q1e.b(doeVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (vse e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        fteVar = (fte) dxdVar.get(new hse(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                uteVar.close();
                                            } catch (IOException unused2) {
                                            }
                                        } catch (vse e5) {
                                            e = e5;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                        try {
                                            throw th;
                                        } catch (cse e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (cse e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (vse e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (vse e10) {
                        e = e10;
                    }
                } catch (cse e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (vse e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                odc.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j60)) {
            return false;
        }
        j60 j60Var = (j60) obj;
        return d4f.a(this.a, j60Var.a) && d4f.a(this.b, j60Var.b) && d4f.a(this.c, j60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        op9 op9Var = new op9(getClass().getSimpleName(), (byte) 27);
        ike ikeVar = zke.d;
        byte[] p = this.a.p();
        op9Var.B(ikeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        op9Var.B(ikeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        op9Var.B(ikeVar.c(p3.length, p3), "attestationObject");
        op9Var.B(Arrays.toString(this.d), "transports");
        return op9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.c(parcel, 2, this.a.p());
        i7f.c(parcel, 3, this.b.p());
        i7f.c(parcel, 4, this.c.p());
        i7f.m(parcel, 5, this.d);
        i7f.s(parcel, r);
    }
}
