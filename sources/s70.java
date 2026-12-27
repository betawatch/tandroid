// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s70 extends v70 {
    public static final Parcelable.Creator<s70> CREATOR = new wrg((byte) 12);
    public final vkg a;
    public final vkg b;
    public final vkg c;
    public final vkg d;
    public final vkg e;

    public s70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        t2h.h(bArr);
        vkg o = vkg.o(bArr.length, bArr);
        t2h.h(bArr2);
        vkg o2 = vkg.o(bArr2.length, bArr2);
        t2h.h(bArr3);
        vkg o3 = vkg.o(bArr3.length, bArr3);
        t2h.h(bArr4);
        vkg o4 = vkg.o(bArr4.length, bArr4);
        vkg o5 = bArr5 == null ? null : vkg.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", dzf.b(this.b.p()));
            jSONObject.put("authenticatorData", dzf.b(this.c.p()));
            jSONObject.put("signature", dzf.b(this.d.p()));
            vkg vkgVar = this.e;
            if (vkgVar != null) {
                jSONObject.put("userHandle", dzf.b(vkgVar == null ? null : vkgVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            mvd.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof s70)) {
            return false;
        }
        s70 s70Var = (s70) obj;
        return m1h.a(this.a, s70Var.a) && m1h.a(this.b, s70Var.b) && m1h.a(this.c, s70Var.c) && m1h.a(this.d, s70Var.d) && m1h.a(this.e, s70Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        ymf ymfVar = new ymf(getClass().getSimpleName(), (byte) 2);
        ahg ahgVar = rhg.d;
        byte[] p = this.a.p();
        ymfVar.b(ahgVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ymfVar.b(ahgVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ymfVar.b(ahgVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        ymfVar.b(ahgVar.c(p4.length, p4), "signature");
        vkg vkgVar = this.e;
        byte[] p5 = vkgVar == null ? null : vkgVar.p();
        if (p5 != null) {
            ymfVar.b(ahgVar.c(p5.length, p5), "userHandle");
        }
        return ymfVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.c(parcel, 2, this.a.p());
        s4h.c(parcel, 3, this.b.p());
        s4h.c(parcel, 4, this.c.p());
        s4h.c(parcel, 5, this.d.p());
        vkg vkgVar = this.e;
        s4h.c(parcel, 6, vkgVar == null ? null : vkgVar.p());
        s4h.s(parcel, r);
    }
}
