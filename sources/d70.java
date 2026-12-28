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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d70 extends f70 {
    public static final Parcelable.Creator<d70> CREATOR = new sjh((byte) 18);
    public final rch a;
    public final rch b;
    public final rch c;
    public final String[] d;

    public d70(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        dvh.h(bArr);
        rch o = rch.o(bArr.length, bArr);
        dvh.h(bArr2);
        rch o2 = rch.o(bArr2.length, bArr2);
        dvh.h(bArr3);
        rch o3 = rch.o(bArr3.length, bArr3);
        this.a = o;
        this.b = o2;
        this.c = o3;
        dvh.h(strArr);
        this.d = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0216 A[Catch: JSONException -> 0x0296, TRY_LEAVE, TryCatch #11 {JSONException -> 0x0296, blocks: (B:48:0x0202, B:50:0x0216, B:61:0x0157, B:64:0x0173, B:66:0x0188, B:68:0x018d, B:69:0x01aa, B:70:0x01af, B:71:0x01b0, B:72:0x01b7, B:92:0x0230, B:93:0x0237, B:77:0x01c4, B:79:0x01d1, B:81:0x01de, B:82:0x01f4, B:83:0x01f9, B:84:0x01fa, B:85:0x01ff, B:89:0x0225, B:90:0x022a, B:96:0x0238, B:97:0x0240, B:104:0x0244, B:106:0x0247, B:109:0x0252, B:110:0x0259, B:121:0x025c, B:122:0x0263, B:125:0x0269, B:126:0x0270, B:132:0x0273, B:133:0x027a, B:136:0x0280, B:137:0x0287, B:144:0x028e, B:145:0x0295), top: B:13:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final JSONObject b() {
        thh thhVar;
        byte[] bArr;
        String[] strArr = this.d;
        rch rchVar = this.c;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", grg.b(this.b.p()));
            jSONObject.put("attestationObject", grg.b(rchVar.p()));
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
                        thh thhVar2 = (thh) ((ehh) thh.d(rchVar.p()).b(ehh.class)).b.get(new ihh("authData"));
                        if (thhVar2 == null) {
                            try {
                                throw new IllegalArgumentException("attestation object missing authData");
                            } catch (jhh e) {
                                e = e;
                                throw new IllegalArgumentException("authData value has wrong type", e);
                            }
                        }
                        rch rchVar2 = ((egh) thhVar2.b(egh.class)).a;
                        byte[] bArr2 = rchVar2.b;
                        ByteBuffer asReadOnlyBuffer = ByteBuffer.wrap(bArr2, 0, rchVar2.k()).asReadOnlyBuffer();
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
                                    int n = rch.n(position, bArr2.length, rchVar2.k());
                                    iih iihVar = new iih((n == 0 ? rch.c : new ach(bArr2, position, n)).m());
                                    try {
                                        thh a = i8i.a(iihVar);
                                        try {
                                            iihVar.close();
                                        } catch (IOException unused) {
                                        }
                                        tlg tlgVar = ((ehh) a.b(ehh.class)).b;
                                        thh thhVar3 = (thh) tlgVar.get(new vgh(3L));
                                        thh thhVar4 = (thh) tlgVar.get(new vgh(1L));
                                        if (thhVar3 == null || thhVar4 == null) {
                                            throw new IllegalArgumentException("COSE key missing required fields");
                                        }
                                        try {
                                            long j = ((vgh) thhVar3.b(vgh.class)).a;
                                            long j2 = ((vgh) thhVar4.b(vgh.class)).a;
                                            try {
                                                if (j2 != 1) {
                                                    if (j2 != 2) {
                                                        bArr = null;
                                                        jSONObject.put("authenticatorData", grg.b(rchVar2.p()));
                                                        jSONObject.put("publicKeyAlgorithm", j);
                                                        if (bArr != null) {
                                                            jSONObject.put("publicKey", Base64.encodeToString(bArr, 11));
                                                        }
                                                        return jSONObject;
                                                    }
                                                    j2 = 2;
                                                }
                                                if (thhVar == null) {
                                                    throw new IllegalArgumentException("COSE key missing required fields");
                                                }
                                                long j3 = ((vgh) thhVar.b(vgh.class)).a;
                                                if (j2 == 2 && j3 == 1) {
                                                    thh thhVar5 = (thh) tlgVar.get(new vgh(-2L));
                                                    thh thhVar6 = (thh) tlgVar.get(new vgh(-3L));
                                                    if (thhVar5 == null || thhVar6 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    rch rchVar3 = ((egh) thhVar5.b(egh.class)).a;
                                                    rch rchVar4 = ((egh) thhVar6.b(egh.class)).a;
                                                    if (rchVar3.b.length != 32 || rchVar4.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = w7i.a(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAE", 0), rchVar3.p(), rchVar4.p());
                                                } else if (j2 == 1 && j3 == 6) {
                                                    thh thhVar7 = (thh) tlgVar.get(new vgh(-2L));
                                                    if (thhVar7 == null) {
                                                        throw new IllegalArgumentException("COSE key missing required fields");
                                                    }
                                                    rch rchVar5 = ((egh) thhVar7.b(egh.class)).a;
                                                    if (rchVar5.b.length != 32) {
                                                        throw new IllegalArgumentException("COSE coordinates are the wrong size");
                                                    }
                                                    bArr = w7i.a(Base64.decode("MCowBQYDK2VwAyEA", 0), rchVar5.p());
                                                } else {
                                                    bArr = null;
                                                }
                                                jSONObject.put("authenticatorData", grg.b(rchVar2.p()));
                                                jSONObject.put("publicKeyAlgorithm", j);
                                                if (bArr != null) {
                                                }
                                                return jSONObject;
                                            } catch (jhh e3) {
                                                e = e3;
                                                throw new IllegalArgumentException("COSE key ill-formed", e);
                                            }
                                            thhVar = (thh) tlgVar.get(new vgh(-1L));
                                        } catch (jhh e4) {
                                            e = e4;
                                        }
                                    } catch (Throwable th) {
                                        try {
                                            try {
                                                iihVar.close();
                                            } catch (IOException unused2) {
                                            }
                                            try {
                                                throw th;
                                            } catch (qgh e5) {
                                                e = e5;
                                                throw new IllegalArgumentException("failed to parse COSE key", e);
                                            }
                                        } catch (jhh e6) {
                                            e = e6;
                                            throw new IllegalArgumentException("failed to parse COSE key", e);
                                        }
                                    }
                                } catch (qgh e7) {
                                    e = e7;
                                    throw new IllegalArgumentException("failed to parse COSE key", e);
                                }
                            } catch (jhh e8) {
                                e = e8;
                                throw new IllegalArgumentException("failed to parse COSE key", e);
                            }
                        } catch (IllegalArgumentException e9) {
                            e = e9;
                        }
                    } catch (jhh e10) {
                        e = e10;
                    }
                } catch (jhh e11) {
                    e = e11;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                } catch (qgh e12) {
                    e = e12;
                    throw new IllegalArgumentException("failed to parse attestation object", e);
                }
            } catch (JSONException e13) {
                e = e13;
                wte.i("Error encoding AuthenticatorAttestationResponse to JSON object", e);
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
        return tth.a(this.a, d70Var.a) && tth.a(this.b, d70Var.b) && tth.a(this.c, d70Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c}))});
    }

    public final String toString() {
        y7g y7gVar = new y7g(getClass().getSimpleName(), (byte) 7);
        x8h x8hVar = o9h.d;
        byte[] p = this.a.p();
        y7gVar.c(x8hVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        y7gVar.c(x8hVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        y7gVar.c(x8hVar.c(p3.length, p3), "attestationObject");
        y7gVar.c(Arrays.toString(this.d), "transports");
        return y7gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.c(parcel, 2, this.a.p());
        wwh.c(parcel, 3, this.b.p());
        wwh.c(parcel, 4, this.c.p());
        wwh.m(parcel, 5, this.d);
        wwh.s(parcel, r);
    }
}
