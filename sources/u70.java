// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class u70 extends x70 {
    public static final Parcelable.Creator<u70> CREATOR = new faf((byte) 12);
    public final e3f a;
    public final e3f b;
    public final e3f c;
    public final e3f d;
    public final e3f e;

    public u70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        zkf.h(bArr);
        e3f o = e3f.o(bArr.length, bArr);
        zkf.h(bArr2);
        e3f o2 = e3f.o(bArr2.length, bArr2);
        zkf.h(bArr3);
        e3f o3 = e3f.o(bArr3.length, bArr3);
        zkf.h(bArr4);
        e3f o4 = e3f.o(bArr4.length, bArr4);
        e3f o5 = bArr5 == null ? null : e3f.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", ehe.b(this.b.p()));
            jSONObject.put("authenticatorData", ehe.b(this.c.p()));
            jSONObject.put("signature", ehe.b(this.d.p()));
            e3f e3fVar = this.e;
            if (e3fVar != null) {
                jSONObject.put("userHandle", ehe.b(e3fVar == null ? null : e3fVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            w5c.i("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u70)) {
            return false;
        }
        u70 u70Var = (u70) obj;
        return tjf.a(this.a, u70Var.a) && tjf.a(this.b, u70Var.b) && tjf.a(this.c, u70Var.c) && tjf.a(this.d, u70Var.d) && tjf.a(this.e, u70Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        g5e g5eVar = new g5e(getClass().getSimpleName(), (byte) 2);
        jze jzeVar = a0f.d;
        byte[] p = this.a.p();
        g5eVar.b(jzeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        g5eVar.b(jzeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        g5eVar.b(jzeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        g5eVar.b(jzeVar.c(p4.length, p4), "signature");
        e3f e3fVar = this.e;
        byte[] p5 = e3fVar == null ? null : e3fVar.p();
        if (p5 != null) {
            g5eVar.b(jzeVar.c(p5.length, p5), "userHandle");
        }
        return g5eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.c(parcel, 2, this.a.p());
        umf.c(parcel, 3, this.b.p());
        umf.c(parcel, 4, this.c.p());
        umf.c(parcel, 5, this.d.p());
        e3f e3fVar = this.e;
        umf.c(parcel, 6, e3fVar == null ? null : e3fVar.p());
        umf.s(parcel, r);
    }
}
