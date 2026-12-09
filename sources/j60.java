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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j60 extends l60 {
    public static final Parcelable.Creator<j60> CREATOR = new mve((byte) 18);
    public final loe a;
    public final loe b;
    public final loe c;
    public final String[] d;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        o5f.h(bArr);
        loe o = loe.o(bArr.length, bArr);
        o5f.h(bArr2);
        loe o2 = loe.o(bArr2.length, bArr2);
        o5f.h(bArr3);
        loe o3 = loe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        o5f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #7 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        nte nteVar;
        byte[] bArr;
        String[] strArr = this.d;
        loe loeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", x1e.b(this.b.p()));
            jSONObject.put("attestationObject", x1e.b(loeVar.p()));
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
                        nte nteVar2 = (nte) ((yse) nte.d(loeVar.p()).b(yse.class)).b.get(new cte("authData"));
                        if (nteVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (dte e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        loe loeVar2 = ((yre) nteVar2.b(yre.class)).a;
                        byte[] bArr2 = loeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, loeVar2.k()).asReadOnlyBuffer();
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
                                    int n = loe.n(position, bArr2.length, loeVar2.k());
                                    cue cueVar = new cue((n == 0 ? loe.c : new une(bArr2, position, n)).m());
                                    try {
                                        nte a = wgf.a(cueVar);
                                        try {
                                            cueVar.close();
                                        } catch (IOException unused) {
                                        }
                                        kxd kxdVar = ((yse) a.b(yse.class)).b;
                                        nte nteVar3 = (nte) kxdVar.get(new pse(3L));
                                        nte nteVar4 = (nte) kxdVar.get(new pse(1L));
                                        if (nteVar3 == null || nteVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((pse) nteVar3.b(pse.class)).a;
                                            j2 = ((pse) nteVar4.b(pse.class)).a;
                                        } catch (dte e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", x1e.b(loeVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (nteVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((pse) nteVar.b(pse.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                nte nteVar5 = (nte) kxdVar.get(new pse(-2L));
                                                nte nteVar6 = (nte) kxdVar.get(new pse(-3L));
                                                if (nteVar5 == null || nteVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                loe loeVar3 = ((yre) nteVar5.b(yre.class)).a;
                                                loe loeVar4 = ((yre) nteVar6.b(yre.class)).a;
                                                if (loeVar3.b.length != 32 || loeVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = igf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), loeVar3.p(), loeVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                nte nteVar7 = (nte) kxdVar.get(new pse(-2L));
                                                if (nteVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                loe loeVar5 = ((yre) nteVar7.b(yre.class)).a;
                                                if (loeVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = igf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), loeVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", x1e.b(loeVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (dte e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        nteVar = (nte) kxdVar.get(new pse(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                cueVar.close();
                                            } catch (IOException unused2) {
                                            }
                                        } catch (dte e5) {
                                            e = e5;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                        try {
                                            throw th;
                                        } catch (kse e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (kse e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (dte e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (dte e10) {
                        e = e10;
                    }
                } catch (dte e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (kse e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                ffc.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return m4f.a(this.a, j60Var.a) && m4f.a(this.b, j60Var.b) && m4f.a(this.c, j60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        kv9 kv9Var = new kv9(getClass().getSimpleName(), (byte) 26);
        qke qkeVar = hle.d;
        byte[] p = this.a.p();
        kv9Var.B(qkeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        kv9Var.B(qkeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        kv9Var.B(qkeVar.c(p3.length, p3), "attestationObject");
        kv9Var.B(Arrays.toString(this.d), "transports");
        return kv9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 2, this.a.p());
        r7f.c(parcel, 3, this.b.p());
        r7f.c(parcel, 4, this.c.p());
        r7f.m(parcel, 5, this.d);
        r7f.s(parcel, r);
    }
}
