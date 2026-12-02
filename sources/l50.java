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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class l50 extends n50 {
    public static final Parcelable.Creator<l50> CREATOR = new ase((byte) 18);
    public final zke a;
    public final zke b;
    public final zke c;
    public final String[] d;

    public l50(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        x1f.h(bArr);
        zke o = zke.o(bArr.length, bArr);
        x1f.h(bArr2);
        zke o2 = zke.o(bArr2.length, bArr2);
        x1f.h(bArr3);
        zke o3 = zke.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        x1f.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        bqe bqeVar;
        byte[] bArr;
        String[] strArr = this.d;
        zke zkeVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", lyd.b(this.b.p()));
            jSONObject.put("attestationObject", lyd.b(zkeVar.p()));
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
                        bqe bqeVar2 = (bqe) ((mpe) bqe.d(zkeVar.p()).b(mpe.class)).b.get(new qpe("authData"));
                        if (bqeVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (rpe e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        zke zkeVar2 = ((moe) bqeVar2.b(moe.class)).a;
                        byte[] bArr2 = zkeVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, zkeVar2.k()).asReadOnlyBuffer();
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
                                    int n = zke.n(position, bArr2.length, zkeVar2.k());
                                    qqe qqeVar = new qqe((n == 0 ? zke.c : new ike(bArr2, position, n)).m());
                                    try {
                                        bqe a = ycf.a(qqeVar);
                                        try {
                                            qqeVar.close();
                                        } catch (IOException unused) {
                                        }
                                        ytd ytdVar = ((mpe) a.b(mpe.class)).b;
                                        bqe bqeVar3 = (bqe) ytdVar.get(new dpe(3L));
                                        bqe bqeVar4 = (bqe) ytdVar.get(new dpe(1L));
                                        if (bqeVar3 == null || bqeVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((dpe) bqeVar3.b(dpe.class)).a;
                                            long j2 = ((dpe) bqeVar4.b(dpe.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", lyd.b(zkeVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (bqeVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((dpe) bqeVar.b(dpe.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    bqe bqeVar5 = (bqe) ytdVar.get(new dpe(-2L));
                                                    bqe bqeVar6 = (bqe) ytdVar.get(new dpe(-3L));
                                                    if (bqeVar5 == null || bqeVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    zke zkeVar3 = ((moe) bqeVar5.b(moe.class)).a;
                                                    zke zkeVar4 = ((moe) bqeVar6.b(moe.class)).a;
                                                    if (zkeVar3.b.length != 32 || zkeVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = scf.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), zkeVar3.p(), zkeVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    bqe bqeVar7 = (bqe) ytdVar.get(new dpe(-2L));
                                                    if (bqeVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    zke zkeVar5 = ((moe) bqeVar7.b(moe.class)).a;
                                                    if (zkeVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = scf.a(Base64.decode("MCowBQYDK2VwAyEA", 0), zkeVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", lyd.b(zkeVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (rpe e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            bqeVar = (bqe) ytdVar.get(new dpe(-1L));
                                        } catch (rpe e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                qqeVar.close();
                                            } catch (rpe e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            throw th;
                                        } catch (yoe e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (yoe e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (rpe e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (rpe e10) {
                        e = e10;
                    }
                } catch (rpe e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (yoe e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                nic.g("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return s0f.a(this.a, l50Var.a) && s0f.a(this.b, l50Var.b) && s0f.a(this.c, l50Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        is9 is9Var = new is9(getClass().getSimpleName(), (byte) 26);
        ehe eheVar = vhe.d;
        byte[] p = this.a.p();
        is9Var.B(eheVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        is9Var.B(eheVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        is9Var.B(eheVar.c(p3.length, p3), "attestationObject");
        is9Var.B(Arrays.toString(this.d), "transports");
        return is9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 2, this.a.p());
        y3f.c(parcel, 3, this.b.p());
        y3f.c(parcel, 4, this.c.p());
        y3f.m(parcel, 5, this.d);
        y3f.s(parcel, r);
    }
}
