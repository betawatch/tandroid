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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class b50 extends d50 {
    public static final Parcelable.Creator<b50> CREATOR = new fpe((byte) 18);
    public final die a;
    public final die b;
    public final die c;
    public final String[] d;

    public b50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        vye.h(bArr);
        die o = die.o(bArr.length, bArr);
        vye.h(bArr2);
        die o2 = die.o(bArr2.length, bArr2);
        vye.h(bArr3);
        die o3 = die.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        vye.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #10 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:143:0x028e, B:144:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        gne gneVar;
        byte[] bArr;
        String[] strArr = this.d;
        die dieVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", ivd.b(this.b.p()));
            jSONObject.put("attestationObject", ivd.b(dieVar.p()));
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
                        gne gneVar2 = (gne) ((rme) gne.d(dieVar.p()).b(rme.class)).b.get(new vme("authData"));
                        if (gneVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (wme e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        die dieVar2 = ((rle) gneVar2.b(rle.class)).a;
                        byte[] bArr2 = dieVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, dieVar2.k()).asReadOnlyBuffer();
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
                                    int n = die.n(position, bArr2.length, dieVar2.k());
                                    vne vneVar = new vne((n == 0 ? die.c : new mhe(bArr2, position, n)).m());
                                    try {
                                        gne a = aaf.a(vneVar);
                                        try {
                                            vneVar.close();
                                        } catch (IOException unused) {
                                        }
                                        brd brdVar = ((rme) a.b(rme.class)).b;
                                        gne gneVar3 = (gne) brdVar.get(new ime(3L));
                                        gne gneVar4 = (gne) brdVar.get(new ime(1L));
                                        if (gneVar3 == null || gneVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((ime) gneVar3.b(ime.class)).a;
                                            long j2 = ((ime) gneVar4.b(ime.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", ivd.b(dieVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (gneVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((ime) gneVar.b(ime.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    gne gneVar5 = (gne) brdVar.get(new ime(-2L));
                                                    gne gneVar6 = (gne) brdVar.get(new ime(-3L));
                                                    if (gneVar5 == null || gneVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    die dieVar3 = ((rle) gneVar5.b(rle.class)).a;
                                                    die dieVar4 = ((rle) gneVar6.b(rle.class)).a;
                                                    if (dieVar3.b.length != 32 || dieVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = t9f.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), dieVar3.p(), dieVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    gne gneVar7 = (gne) brdVar.get(new ime(-2L));
                                                    if (gneVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    die dieVar5 = ((rle) gneVar7.b(rle.class)).a;
                                                    if (dieVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = t9f.a(Base64.decode("MCowBQYDK2VwAyEA", 0), dieVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", ivd.b(dieVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (wme e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            gneVar = (gne) brdVar.get(new ime(-1L));
                                        } catch (wme e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                vneVar.close();
                                            } catch (wme e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (dme e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (wme e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (dme e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (wme e10) {
                        e = e10;
                    }
                } catch (dme e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (wme e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                wtb.j("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return txe.a(this.a, b50Var.a) && txe.a(this.b, b50Var.b) && txe.a(this.c, b50Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        uq9 uq9Var = new uq9(getClass().getSimpleName(), (byte) 25);
        iee ieeVar = zee.d;
        byte[] p = this.a.p();
        uq9Var.B(ieeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        uq9Var.B(ieeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        uq9Var.B(ieeVar.c(p3.length, p3), "attestationObject");
        uq9Var.B(Arrays.toString(this.d), "transports");
        return uq9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 2, this.a.p());
        a1f.c(parcel, 3, this.b.p());
        a1f.c(parcel, 4, this.c.p());
        a1f.m(parcel, 5, this.d);
        a1f.s(parcel, r);
    }
}
