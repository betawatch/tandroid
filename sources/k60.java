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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class k60 extends m60 {
    public static final Parcelable.Creator<k60> CREATOR = new jxe((byte) 18);
    public final iqe a;
    public final iqe b;
    public final iqe c;
    public final String[] d;

    public k60(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        l7f.h(bArr);
        iqe o = iqe.o(bArr.length, bArr);
        l7f.h(bArr2);
        iqe o2 = iqe.o(bArr2.length, bArr2);
        l7f.h(bArr3);
        iqe o3 = iqe.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        l7f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #13 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        kve kveVar;
        byte[] bArr;
        String[] strArr = this.d;
        iqe iqeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", u3e.b(this.b.p()));
            jSONObject.put("attestationObject", u3e.b(iqeVar.p()));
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
                        kve kveVar2 = (kve) ((vue) kve.d(iqeVar.p()).b(vue.class)).b.get(new zue("authData"));
                        if (kveVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (ave e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        iqe iqeVar2 = ((vte) kveVar2.b(vte.class)).a;
                        byte[] bArr2 = iqeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, iqeVar2.k()).asReadOnlyBuffer();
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
                                    int n = iqe.n(position, bArr2.length, iqeVar2.k());
                                    zve zveVar = new zve((n == 0 ? iqe.c : new rpe(bArr2, position, n)).m());
                                    try {
                                        kve a = uif.a(zveVar);
                                        try {
                                            zveVar.close();
                                        } catch (IOException unused) {
                                        }
                                        hzd hzdVar = ((vue) a.b(vue.class)).b;
                                        kve kveVar3 = (kve) hzdVar.get(new mue(3L));
                                        kve kveVar4 = (kve) hzdVar.get(new mue(1L));
                                        if (kveVar3 == null || kveVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((mue) kveVar3.b(mue.class)).a;
                                            long j2 = ((mue) kveVar4.b(mue.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", u3e.b(iqeVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (kveVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((mue) kveVar.b(mue.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    kve kveVar5 = (kve) hzdVar.get(new mue(-2L));
                                                    kve kveVar6 = (kve) hzdVar.get(new mue(-3L));
                                                    if (kveVar5 == null || kveVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    iqe iqeVar3 = ((vte) kveVar5.b(vte.class)).a;
                                                    iqe iqeVar4 = ((vte) kveVar6.b(vte.class)).a;
                                                    if (iqeVar3.b.length != 32 || iqeVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = gif.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), iqeVar3.p(), iqeVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    kve kveVar7 = (kve) hzdVar.get(new mue(-2L));
                                                    if (kveVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    iqe iqeVar5 = ((vte) kveVar7.b(vte.class)).a;
                                                    if (iqeVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = gif.a(Base64.decode("MCowBQYDK2VwAyEA", 0), iqeVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", u3e.b(iqeVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (ave e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            kveVar = (kve) hzdVar.get(new mue(-1L));
                                        } catch (ave e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                zveVar.close();
                                            } catch (ave e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (hue e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (hue e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (ave e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (ave e10) {
                        e = e10;
                    }
                } catch (ave e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (hue e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                pfc.h("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return j6f.a(this.a, k60Var.a) && j6f.a(this.b, k60Var.b) && j6f.a(this.c, k60Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        cn9 cn9Var = new cn9(getClass().getSimpleName(), (byte) 28);
        nme nmeVar = ene.d;
        byte[] p = this.a.p();
        cn9Var.B(nmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        cn9Var.B(nmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        cn9Var.B(nmeVar.c(p3.length, p3), "attestationObject");
        cn9Var.B(Arrays.toString(this.d), "transports");
        return cn9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.c(parcel, 2, this.a.p());
        o9f.c(parcel, 3, this.b.p());
        o9f.c(parcel, 4, this.c.p());
        o9f.m(parcel, 5, this.d);
        o9f.s(parcel, r);
    }
}
