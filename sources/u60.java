// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u60 extends x60 {
    public static final Parcelable.Creator<u60> CREATOR = new s7f((byte) 12);
    public final q0f a;
    public final q0f b;
    public final q0f c;
    public final q0f d;
    public final q0f e;

    public u60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        mif.h(bArr);
        q0f o = q0f.o(bArr.length, bArr);
        mif.h(bArr2);
        q0f o2 = q0f.o(bArr2.length, bArr2);
        mif.h(bArr3);
        q0f o3 = q0f.o(bArr3.length, bArr3);
        mif.h(bArr4);
        q0f o4 = q0f.o(bArr4.length, bArr4);
        q0f o5 = bArr5 == null ? null : q0f.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", oee.b(this.b.p()));
            jSONObject.put("authenticatorData", oee.b(this.c.p()));
            jSONObject.put("signature", oee.b(this.d.p()));
            q0f q0fVar = this.e;
            if (q0fVar != null) {
                jSONObject.put("userHandle", oee.b(q0fVar == null ? null : q0fVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            nhc.k("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u60)) {
            return false;
        }
        u60 u60Var = (u60) obj;
        return ghf.a(this.a, u60Var.a) && ghf.a(this.b, u60Var.b) && ghf.a(this.c, u60Var.c) && ghf.a(this.d, u60Var.d) && ghf.a(this.e, u60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        r2e r2eVar = new r2e(getClass().getSimpleName(), (byte) 2);
        vwe vweVar = mxe.d;
        byte[] p = this.a.p();
        r2eVar.b(vweVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        r2eVar.b(vweVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        r2eVar.b(vweVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        r2eVar.b(vweVar.c(p4.length, p4), "signature");
        q0f q0fVar = this.e;
        byte[] p5 = q0fVar == null ? null : q0fVar.p();
        if (p5 != null) {
            r2eVar.b(vweVar.c(p5.length, p5), "userHandle");
        }
        return r2eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.c(parcel, 2, this.a.p());
        hkf.c(parcel, 3, this.b.p());
        hkf.c(parcel, 4, this.c.p());
        hkf.c(parcel, 5, this.d.p());
        q0f q0fVar = this.e;
        hkf.c(parcel, 6, q0fVar == null ? null : q0fVar.p());
        hkf.s(parcel, r);
    }
}
