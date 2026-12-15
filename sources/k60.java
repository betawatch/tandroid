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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new xwe((byte) 18);
    public final wpe a;
    public final wpe b;
    public final wpe c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        z6f.h(bArr);
        wpe o = wpe.o(bArr.length, bArr);
        z6f.h(bArr2);
        wpe o2 = wpe.o(bArr2.length, bArr2);
        z6f.h(bArr3);
        wpe o3 = wpe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        z6f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #10 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        yue yueVar;
        byte[] bArr;
        String[] strArr = this.d;
        wpe wpeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", i3e.b(this.b.p()));
            jSONObject.put("attestationObject", i3e.b(wpeVar.p()));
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
                        yue yueVar2 = (yue) ((jue) yue.d(wpeVar.p()).b(jue.class)).b.get(new nue("authData"));
                        if (yueVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (oue e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        wpe wpeVar2 = ((jte) yueVar2.b(jte.class)).a;
                        byte[] bArr2 = wpeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, wpeVar2.k()).asReadOnlyBuffer();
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
                                    int n = wpe.n(position, bArr2.length, wpeVar2.k());
                                    nve nveVar = new nve((n == 0 ? wpe.c : new fpe(bArr2, position, n)).m());
                                    try {
                                        yue a = iif.a(nveVar);
                                        try {
                                            nveVar.close();
                                        } catch (IOException unused) {
                                        }
                                        vyd vydVar = ((jue) a.b(jue.class)).b;
                                        yue yueVar3 = (yue) vydVar.get(new aue(3L));
                                        yue yueVar4 = (yue) vydVar.get(new aue(1L));
                                        if (yueVar3 == null || yueVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((aue) yueVar3.b(aue.class)).a;
                                            j2 = ((aue) yueVar4.b(aue.class)).a;
                                        } catch (oue e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", i3e.b(wpeVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (yueVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((aue) yueVar.b(aue.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                yue yueVar5 = (yue) vydVar.get(new aue(-2L));
                                                yue yueVar6 = (yue) vydVar.get(new aue(-3L));
                                                if (yueVar5 == null || yueVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                wpe wpeVar3 = ((jte) yueVar5.b(jte.class)).a;
                                                wpe wpeVar4 = ((jte) yueVar6.b(jte.class)).a;
                                                if (wpeVar3.b.length != 32 || wpeVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = uhf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), wpeVar3.p(), wpeVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                yue yueVar7 = (yue) vydVar.get(new aue(-2L));
                                                if (yueVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                wpe wpeVar5 = ((jte) yueVar7.b(jte.class)).a;
                                                if (wpeVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = uhf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), wpeVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", i3e.b(wpeVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (oue e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        yueVar = (yue) vydVar.get(new aue(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                nveVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (vte e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (oue e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (oue e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (vte e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (oue e10) {
                        e = e10;
                    }
                } catch (oue e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (vte e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                gfc.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return x5f.a(this.a, k60Var.a) && x5f.a(this.b, k60Var.b) && x5f.a(this.c, k60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        ym9 ym9Var = new ym9(getClass().getSimpleName(), (byte) 28);
        bme bmeVar = sme.d;
        byte[] p = this.a.p();
        ym9Var.B(bmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ym9Var.B(bmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ym9Var.B(bmeVar.c(p3.length, p3), "attestationObject");
        ym9Var.B(Arrays.toString(this.d), "transports");
        return ym9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.c(parcel, 2, this.a.p());
        c9f.c(parcel, 3, this.b.p());
        c9f.c(parcel, 4, this.c.p());
        c9f.m(parcel, 5, this.d);
        c9f.s(parcel, r);
    }
}
