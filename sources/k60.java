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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new lxe((byte) 18);
    public final kqe a;
    public final kqe b;
    public final kqe c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        n7f.h(bArr);
        kqe o = kqe.o(bArr.length, bArr);
        n7f.h(bArr2);
        kqe o2 = kqe.o(bArr2.length, bArr2);
        n7f.h(bArr3);
        kqe o3 = kqe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        n7f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #13 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        mve mveVar;
        byte[] bArr;
        String[] strArr = this.d;
        kqe kqeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", w3e.b(this.b.p()));
            jSONObject.put("attestationObject", w3e.b(kqeVar.p()));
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
                        mve mveVar2 = (mve) ((xue) mve.d(kqeVar.p()).b(xue.class)).b.get(new bve("authData"));
                        if (mveVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (cve e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        kqe kqeVar2 = ((xte) mveVar2.b(xte.class)).a;
                        byte[] bArr2 = kqeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, kqeVar2.k()).asReadOnlyBuffer();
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
                                    int n = kqe.n(position, bArr2.length, kqeVar2.k());
                                    bwe bweVar = new bwe((n == 0 ? kqe.c : new tpe(bArr2, position, n)).m());
                                    try {
                                        mve a = wif.a(bweVar);
                                        try {
                                            bweVar.close();
                                        } catch (IOException unused) {
                                        }
                                        jzd jzdVar = ((xue) a.b(xue.class)).b;
                                        mve mveVar3 = (mve) jzdVar.get(new oue(3L));
                                        mve mveVar4 = (mve) jzdVar.get(new oue(1L));
                                        if (mveVar3 == null || mveVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((oue) mveVar3.b(oue.class)).a;
                                            j2 = ((oue) mveVar4.b(oue.class)).a;
                                        } catch (cve e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", w3e.b(kqeVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (mveVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((oue) mveVar.b(oue.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                mve mveVar5 = (mve) jzdVar.get(new oue(-2L));
                                                mve mveVar6 = (mve) jzdVar.get(new oue(-3L));
                                                if (mveVar5 == null || mveVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                kqe kqeVar3 = ((xte) mveVar5.b(xte.class)).a;
                                                kqe kqeVar4 = ((xte) mveVar6.b(xte.class)).a;
                                                if (kqeVar3.b.length != 32 || kqeVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = iif.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), kqeVar3.p(), kqeVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                mve mveVar7 = (mve) jzdVar.get(new oue(-2L));
                                                if (mveVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                kqe kqeVar5 = ((xte) mveVar7.b(xte.class)).a;
                                                if (kqeVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = iif.a(Base64.decode("MCowBQYDK2VwAyEA", 0), kqeVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", w3e.b(kqeVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (cve e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        mveVar = (mve) jzdVar.get(new oue(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                bweVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (jue e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (cve e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (jue e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (cve e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (cve e10) {
                        e = e10;
                    }
                } catch (cve e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (jue e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                rfc.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return l6f.a(this.a, k60Var.a) && l6f.a(this.b, k60Var.b) && l6f.a(this.c, k60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        en9 en9Var = new en9(getClass().getSimpleName(), (byte) 28);
        pme pmeVar = gne.d;
        byte[] p = this.a.p();
        en9Var.B(pmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        en9Var.B(pmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        en9Var.B(pmeVar.c(p3.length, p3), "attestationObject");
        en9Var.B(Arrays.toString(this.d), "transports");
        return en9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.c(parcel, 2, this.a.p());
        q9f.c(parcel, 3, this.b.p());
        q9f.c(parcel, 4, this.c.p());
        q9f.m(parcel, 5, this.d);
        q9f.s(parcel, r);
    }
}
