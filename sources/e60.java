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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class e60 extends g60 {
    public static final Parcelable.Creator<e60> CREATOR = new tue((byte) 18);
    public final sne a;
    public final sne b;
    public final sne c;
    public final String[] d;

    public e60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        r4f.h(bArr);
        sne o = sne.o(bArr.length, bArr);
        r4f.h(bArr2);
        sne o2 = sne.o(bArr2.length, bArr2);
        r4f.h(bArr3);
        sne o3 = sne.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        r4f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        use useVar;
        byte[] bArr;
        String[] strArr = this.d;
        sne sneVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", e1e.b(this.b.p()));
            jSONObject.put("attestationObject", e1e.b(sneVar.p()));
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
                        use useVar2 = (use) ((fse) use.d(sneVar.p()).b(fse.class)).b.get(new jse("authData"));
                        if (useVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (kse e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        sne sneVar2 = ((fre) useVar2.b(fre.class)).a;
                        byte[] bArr2 = sneVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, sneVar2.k()).asReadOnlyBuffer();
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
                                    int n = sne.n(position, bArr2.length, sneVar2.k());
                                    jte jteVar = new jte((n == 0 ? sne.c : new bne(bArr2, position, n)).m());
                                    try {
                                        use a = vff.a(jteVar);
                                        try {
                                            jteVar.close();
                                        } catch (IOException unused) {
                                        }
                                        rwd rwdVar = ((fse) a.b(fse.class)).b;
                                        use useVar3 = (use) rwdVar.get(new wre(3L));
                                        use useVar4 = (use) rwdVar.get(new wre(1L));
                                        if (useVar3 == null || useVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((wre) useVar3.b(wre.class)).a;
                                            j2 = ((wre) useVar4.b(wre.class)).a;
                                        } catch (kse e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", e1e.b(sneVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (useVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((wre) useVar.b(wre.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                use useVar5 = (use) rwdVar.get(new wre(-2L));
                                                use useVar6 = (use) rwdVar.get(new wre(-3L));
                                                if (useVar5 == null || useVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                sne sneVar3 = ((fre) useVar5.b(fre.class)).a;
                                                sne sneVar4 = ((fre) useVar6.b(fre.class)).a;
                                                if (sneVar3.b.length != 32 || sneVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = off.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), sneVar3.p(), sneVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                use useVar7 = (use) rwdVar.get(new wre(-2L));
                                                if (useVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                sne sneVar5 = ((fre) useVar7.b(fre.class)).a;
                                                if (sneVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = off.a(Base64.decode("MCowBQYDK2VwAyEA", 0), sneVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", e1e.b(sneVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (kse e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        useVar = (use) rwdVar.get(new wre(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                jteVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (rre e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (kse e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (kse e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (rre e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (kse e10) {
                        e = e10;
                    }
                } catch (kse e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (rre e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                lec.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e60)) {
            return false;
        }
        e60 e60Var = (e60) obj;
        return o3f.a(this.a, e60Var.a) && o3f.a(this.b, e60Var.b) && o3f.a(this.c, e60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        ou9 ou9Var = new ou9(getClass().getSimpleName(), (byte) 26);
        xje xjeVar = oke.d;
        byte[] p = this.a.p();
        ou9Var.B(xjeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ou9Var.B(xjeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ou9Var.B(xjeVar.c(p3.length, p3), "attestationObject");
        ou9Var.B(Arrays.toString(this.d), "transports");
        return ou9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.c(parcel, 2, this.a.p());
        u6f.c(parcel, 3, this.b.p());
        u6f.c(parcel, 4, this.c.p());
        u6f.m(parcel, 5, this.d);
        u6f.s(parcel, r);
    }
}
