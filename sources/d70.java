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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class d70 extends f70 {
    public static final Parcelable.Creator<d70> CREATOR = new mnh((byte) 18);
    public final lgh a;
    public final lgh b;
    public final lgh c;
    public final String[] d;

    public d70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        ryh.h(bArr);
        lgh o = lgh.o(bArr.length, bArr);
        ryh.h(bArr2);
        lgh o2 = lgh.o(bArr2.length, bArr2);
        ryh.h(bArr3);
        lgh o3 = lgh.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        ryh.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #12 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        long j;
        long j2;
        nlh nlhVar;
        byte[] bArr;
        String[] strArr = this.d;
        lgh lghVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", xug.b(this.b.p()));
            jSONObject.put("attestationObject", xug.b(lghVar.p()));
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
                        nlh nlhVar2 = (nlh) ((ykh) nlh.d(lghVar.p()).b(ykh.class)).b.get(new clh("authData"));
                        if (nlhVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (dlh e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        lgh lghVar2 = ((yjh) nlhVar2.b(yjh.class)).a;
                        byte[] bArr2 = lghVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, lghVar2.k()).asReadOnlyBuffer();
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
                                    int n = lgh.n(position, bArr2.length, lghVar2.k());
                                    cmh cmhVar = new cmh((n == 0 ? lgh.c : new ufh(bArr2, position, n)).m());
                                    try {
                                        nlh a = zbi.a(cmhVar);
                                        try {
                                            cmhVar.close();
                                        } catch (IOException unused) {
                                        }
                                        npg npgVar = ((ykh) a.b(ykh.class)).b;
                                        nlh nlhVar3 = (nlh) npgVar.get(new pkh(3L));
                                        nlh nlhVar4 = (nlh) npgVar.get(new pkh(1L));
                                        if (nlhVar3 == null || nlhVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            j = ((pkh) nlhVar3.b(pkh.class)).a;
                                            j2 = ((pkh) nlhVar4.b(pkh.class)).a;
                                        } catch (dlh e3) {
                                            e = e3;
                                        }
                                        try {
                                            if (j2 != 1) {
                                                if (j2 != 2) {
                                                    bArr = null;
                                                    jSONObject.put("authenticatorData", xug.b(lghVar2.p()));
                                                    jSONObject.put("publicKeyAlgorithm", j);
                                                    if (bArr != null) {
                                                        jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                    }
                                                    return jSONObject;
                                                }
                                                j2 = 2;
                                            }
                                            if (nlhVar == null) {
                                                throw new IllegalArgumentException("COSE key missing required fields");
                                            }
                                            long j3 = ((pkh) nlhVar.b(pkh.class)).a;
                                            if (j2 == 2 && j3 == 1) {
                                                nlh nlhVar5 = (nlh) npgVar.get(new pkh(-2L));
                                                nlh nlhVar6 = (nlh) npgVar.get(new pkh(-3L));
                                                if (nlhVar5 == null || nlhVar6 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                lgh lghVar3 = ((yjh) nlhVar5.b(yjh.class)).a;
                                                lgh lghVar4 = ((yjh) nlhVar6.b(yjh.class)).a;
                                                if (lghVar3.b.length != 32 || lghVar4.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = gbi.b(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), lghVar3.p(), lghVar4.p());
                                            } else if (j2 == 1 && j3 == 6) {
                                                nlh nlhVar7 = (nlh) npgVar.get(new pkh(-2L));
                                                if (nlhVar7 == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                lgh lghVar5 = ((yjh) nlhVar7.b(yjh.class)).a;
                                                if (lghVar5.b.length != 32) {
                                                    throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                }
                                                bArr = gbi.b(Base64.decode("MCowBQYDK2VwAyEA", 0), lghVar5.p());
                                            } else {
                                                bArr = null;
                                            }
                                            jSONObject.put("authenticatorData", xug.b(lghVar2.p()));
                                            jSONObject.put("publicKeyAlgorithm", j);
                                            if (bArr != null) {
                                            }
                                            return jSONObject;
                                        } catch (dlh e4) {
                                            e = e4;
                                            throw new IllegalArgumentException("COSE key ill-formed", e);
                                        }
                                        nlhVar = (nlh) npgVar.get(new pkh(-1L));
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                cmhVar.close();
                                            } catch (dlh e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (kkh e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (kkh e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (dlh e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (dlh e10) {
                        e = e10;
                    }
                } catch (dlh e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (kkh e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                cze.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
                return null;
            }
        } catch (JSONException e14) {
            e = e14;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d70)) {
            return false;
        }
        d70 d70Var = (d70) obj;
        return kxh.a(this.a, d70Var.a) && kxh.a(this.b, d70Var.b) && kxh.a(this.c, d70Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        sbg sbgVar = new sbg(getClass().getSimpleName(), (byte) 7);
        rch rchVar = idh.d;
        byte[] p = this.a.p();
        sbgVar.c(rchVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        sbgVar.c(rchVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        sbgVar.c(rchVar.c(p3.length, p3), "attestationObject");
        sbgVar.c(Arrays.toString(this.d), "transports");
        return sbgVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.c(parcel, 2, this.a.p());
        n0i.c(parcel, 3, this.b.p());
        n0i.c(parcel, 4, this.c.p());
        n0i.m(parcel, 5, this.d);
        n0i.s(parcel, r);
    }
}
