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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class l50 extends n50 {
    public static final Parcelable.Creator<l50> CREATOR = new zre((byte) 18);
    public final yke a;
    public final yke b;
    public final yke c;
    public final String[] d;

    public l50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        w1f.h(bArr);
        yke o = yke.o(bArr.length, bArr);
        w1f.h(bArr2);
        yke o2 = yke.o(bArr2.length, bArr2);
        w1f.h(bArr3);
        yke o3 = yke.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        w1f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #9 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        aqe aqeVar;
        byte[] bArr;
        String[] strArr = this.d;
        yke ykeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", kyd.b(this.b.p()));
            jSONObject.put("attestationObject", kyd.b(ykeVar.p()));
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
                        aqe aqeVar2 = (aqe) ((lpe) aqe.d(ykeVar.p()).b(lpe.class)).b.get(new ppe("authData"));
                        if (aqeVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (qpe e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        yke ykeVar2 = ((loe) aqeVar2.b(loe.class)).a;
                        byte[] bArr2 = ykeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, ykeVar2.k()).asReadOnlyBuffer();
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
                                    int n = yke.n(position, bArr2.length, ykeVar2.k());
                                    pqe pqeVar = new pqe((n == 0 ? yke.c : new hke(bArr2, position, n)).m());
                                    try {
                                        aqe a = xcf.a(pqeVar);
                                        try {
                                            pqeVar.close();
                                        } catch (IOException unused) {
                                        }
                                        xtd xtdVar = ((lpe) a.b(lpe.class)).b;
                                        aqe aqeVar3 = (aqe) xtdVar.get(new cpe(3L));
                                        aqe aqeVar4 = (aqe) xtdVar.get(new cpe(1L));
                                        if (aqeVar3 == null || aqeVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((cpe) aqeVar3.b(cpe.class)).a;
                                            long j2 = ((cpe) aqeVar4.b(cpe.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", kyd.b(ykeVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (aqeVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((cpe) aqeVar.b(cpe.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    aqe aqeVar5 = (aqe) xtdVar.get(new cpe(-2L));
                                                    aqe aqeVar6 = (aqe) xtdVar.get(new cpe(-3L));
                                                    if (aqeVar5 == null || aqeVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    yke ykeVar3 = ((loe) aqeVar5.b(loe.class)).a;
                                                    yke ykeVar4 = ((loe) aqeVar6.b(loe.class)).a;
                                                    if (ykeVar3.b.length != 32 || ykeVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = rcf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), ykeVar3.p(), ykeVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    aqe aqeVar7 = (aqe) xtdVar.get(new cpe(-2L));
                                                    if (aqeVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    yke ykeVar5 = ((loe) aqeVar7.b(loe.class)).a;
                                                    if (ykeVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = rcf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), ykeVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", kyd.b(ykeVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (qpe e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            aqeVar = (aqe) xtdVar.get(new cpe(-1L));
                                        } catch (qpe e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                pqeVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (xoe e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (qpe e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (xoe e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (qpe e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (qpe e10) {
                        e = e10;
                    }
                } catch (qpe e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (xoe e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                kic.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l50)) {
            return false;
        }
        l50 l50Var = (l50) obj;
        return r0f.a(this.a, l50Var.a) && r0f.a(this.b, l50Var.b) && r0f.a(this.c, l50Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        gs9 gs9Var = new gs9(getClass().getSimpleName(), (byte) 26);
        dhe dheVar = uhe.d;
        byte[] p = this.a.p();
        gs9Var.B(dheVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        gs9Var.B(dheVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        gs9Var.B(dheVar.c(p3.length, p3), "attestationObject");
        gs9Var.B(Arrays.toString(this.d), "transports");
        return gs9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.c(parcel, 2, this.a.p());
        x3f.c(parcel, 3, this.b.p());
        x3f.c(parcel, 4, this.c.p());
        x3f.m(parcel, 5, this.d);
        x3f.s(parcel, r);
    }
}
