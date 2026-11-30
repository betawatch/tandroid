// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a50 extends d50 {
    public static final Parcelable.Creator<a50> CREATOR = new fpe((byte) 12);
    public final die a;
    public final die b;
    public final die c;
    public final die d;
    public final die e;

    public a50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        vye.h(bArr);
        die o = die.o(bArr.length, bArr);
        vye.h(bArr2);
        die o2 = die.o(bArr2.length, bArr2);
        vye.h(bArr3);
        die o3 = die.o(bArr3.length, bArr3);
        vye.h(bArr4);
        die o4 = die.o(bArr4.length, bArr4);
        die o5 = bArr5 == null ? null : die.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", ivd.b(this.b.p()));
            jSONObject.put("authenticatorData", ivd.b(this.c.p()));
            jSONObject.put("signature", ivd.b(this.d.p()));
            die dieVar = this.e;
            if (dieVar != null) {
                jSONObject.put("userHandle", ivd.b(dieVar == null ? null : dieVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            wtb.j("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a50)) {
            return false;
        }
        a50 a50Var = (a50) obj;
        return txe.a(this.a, a50Var.a) && txe.a(this.b, a50Var.b) && txe.a(this.c, a50Var.c) && txe.a(this.d, a50Var.d) && txe.a(this.e, a50Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        uq9 uq9Var = new uq9(getClass().getSimpleName(), (byte) 25);
        iee ieeVar = zee.d;
        byte[] p = this.a.p();
        uq9Var.B(ieeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        uq9Var.B(ieeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        uq9Var.B(ieeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        uq9Var.B(ieeVar.c(p4.length, p4), "signature");
        die dieVar = this.e;
        byte[] p5 = dieVar == null ? null : dieVar.p();
        if (p5 != null) {
            uq9Var.B(ieeVar.c(p5.length, p5), "userHandle");
        }
        return uq9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.c(parcel, 2, this.a.p());
        a1f.c(parcel, 3, this.b.p());
        a1f.c(parcel, 4, this.c.p());
        a1f.c(parcel, 5, this.d.p());
        die dieVar = this.e;
        a1f.c(parcel, 6, dieVar == null ? null : dieVar.p());
        a1f.s(parcel, r);
    }
}
