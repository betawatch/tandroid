// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s70 extends v70 {
    public static final Parcelable.Creator<s70> CREATOR = new ltg((byte) 12);
    public final kmg a;
    public final kmg b;
    public final kmg c;
    public final kmg d;
    public final kmg e;

    public s70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        g4h.h(bArr);
        kmg o = kmg.o(bArr.length, bArr);
        g4h.h(bArr2);
        kmg o2 = kmg.o(bArr2.length, bArr2);
        g4h.h(bArr3);
        kmg o3 = kmg.o(bArr3.length, bArr3);
        g4h.h(bArr4);
        kmg o4 = kmg.o(bArr4.length, bArr4);
        kmg o5 = bArr5 == null ? null : kmg.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", o0g.b(this.b.p()));
            jSONObject.put("authenticatorData", o0g.b(this.c.p()));
            jSONObject.put("signature", o0g.b(this.d.p()));
            kmg kmgVar = this.e;
            if (kmgVar != null) {
                jSONObject.put("userHandle", o0g.b(kmgVar == null ? null : kmgVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            zwd.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s70)) {
            return false;
        }
        s70 s70Var = (s70) obj;
        return a3h.a(this.a, s70Var.a) && a3h.a(this.b, s70Var.b) && a3h.a(this.c, s70Var.c) && a3h.a(this.d, s70Var.d) && a3h.a(this.e, s70Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        nof nofVar = new nof(getClass().getSimpleName(), (byte) 2);
        pig pigVar = gjg.d;
        byte[] p = this.a.p();
        nofVar.b(pigVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        nofVar.b(pigVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        nofVar.b(pigVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        nofVar.b(pigVar.c(p4.length, p4), "signature");
        kmg kmgVar = this.e;
        byte[] p5 = kmgVar == null ? null : kmgVar.p();
        if (p5 != null) {
            nofVar.b(pigVar.c(p5.length, p5), "userHandle");
        }
        return nofVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.c(parcel, 2, this.a.p());
        g6h.c(parcel, 3, this.b.p());
        g6h.c(parcel, 4, this.c.p());
        g6h.c(parcel, 5, this.d.p());
        kmg kmgVar = this.e;
        g6h.c(parcel, 6, kmgVar == null ? null : kmgVar.p());
        g6h.s(parcel, r);
    }
}
