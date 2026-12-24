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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new t0f((byte) 18);
    public final ste a;
    public final ste b;
    public final ste c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        raf.h(bArr);
        ste o = ste.o(bArr.length, bArr);
        raf.h(bArr2);
        ste o2 = ste.o(bArr2.length, bArr2);
        raf.h(bArr3);
        ste o3 = ste.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        raf.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #9 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:107:0x0247, B:110:0x0252, B:111:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        uye uyeVar;
        byte[] bArr;
        String[] strArr = this.d;
        ste steVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", e7e.b(this.b.p()));
            jSONObject.put("attestationObject", e7e.b(steVar.p()));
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
                        uye uyeVar2 = (uye) ((fye) uye.d(steVar.p()).b(fye.class)).b.get(new jye("authData"));
                        if (uyeVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (kye e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        ste steVar2 = ((fxe) uyeVar2.b(fxe.class)).a;
                        byte[] bArr2 = steVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, steVar2.k()).asReadOnlyBuffer();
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
                                    int n = ste.n(position, bArr2.length, steVar2.k());
                                    jze jzeVar = new jze((n == 0 ? ste.c : new bte(bArr2, position, n)).m());
                                    try {
                                        uye a = ulf.a(jzeVar);
                                        try {
                                            jzeVar.close();
                                        } catch (IOException unused) {
                                        }
                                        t2e t2eVar = ((fye) a.b(fye.class)).b;
                                        uye uyeVar3 = (uye) t2eVar.get(new wxe(3L));
                                        uye uyeVar4 = (uye) t2eVar.get(new wxe(1L));
                                        if (uyeVar3 == null || uyeVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((wxe) uyeVar3.b(wxe.class)).a;
                                            long j2 = ((wxe) uyeVar4.b(wxe.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", e7e.b(steVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (uyeVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((wxe) uyeVar.b(wxe.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    uye uyeVar5 = (uye) t2eVar.get(new wxe(-2L));
                                                    uye uyeVar6 = (uye) t2eVar.get(new wxe(-3L));
                                                    if (uyeVar5 == null || uyeVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    ste steVar3 = ((fxe) uyeVar5.b(fxe.class)).a;
                                                    ste steVar4 = ((fxe) uyeVar6.b(fxe.class)).a;
                                                    if (steVar3.b.length != 32 || steVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = nlf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), steVar3.p(), steVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    uye uyeVar7 = (uye) t2eVar.get(new wxe(-2L));
                                                    if (uyeVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    ste steVar5 = ((fxe) uyeVar7.b(fxe.class)).a;
                                                    if (steVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = nlf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), steVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", e7e.b(steVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (kye e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            uyeVar = (uye) t2eVar.get(new wxe(-1L));
                                        } catch (kye e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                jzeVar.close();
                                            } catch (kye e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (rxe e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (kye e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (rxe e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (kye e10) {
                        e = e10;
                    }
                } catch (kye e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (rxe e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                gic.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return o9f.a(this.a, k60Var.a) && o9f.a(this.b, k60Var.b) && o9f.a(this.c, k60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        on9 on9Var = new on9(getClass().getSimpleName(), (byte) 29);
        xpe xpeVar = oqe.d;
        byte[] p = this.a.p();
        on9Var.O(xpeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        on9Var.O(xpeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        on9Var.O(xpeVar.c(p3.length, p3), "attestationObject");
        on9Var.O(Arrays.toString(this.d), "transports");
        return on9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 2, this.a.p());
        ucf.c(parcel, 3, this.b.p());
        ucf.c(parcel, 4, this.c.p());
        ucf.m(parcel, 5, this.d);
        ucf.s(parcel, r);
    }
}
