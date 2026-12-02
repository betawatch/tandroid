// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class k50 extends n50 {
    public static final Parcelable.Creator<k50> CREATOR = new ase((byte) 12);
    public final zke a;
    public final zke b;
    public final zke c;
    public final zke d;
    public final zke e;

    public k50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        x1f.h(bArr);
        zke o = zke.o(bArr.length, bArr);
        x1f.h(bArr2);
        zke o2 = zke.o(bArr2.length, bArr2);
        x1f.h(bArr3);
        zke o3 = zke.o(bArr3.length, bArr3);
        x1f.h(bArr4);
        zke o4 = zke.o(bArr4.length, bArr4);
        zke o5 = bArr5 == null ? null : zke.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", lyd.b(this.b.p()));
            jSONObject.put("authenticatorData", lyd.b(this.c.p()));
            jSONObject.put("signature", lyd.b(this.d.p()));
            zke zkeVar = this.e;
            if (zkeVar != null) {
                jSONObject.put("userHandle", lyd.b(zkeVar == null ? null : zkeVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            nic.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k50)) {
            return false;
        }
        k50 k50Var = (k50) obj;
        return s0f.a(this.a, k50Var.a) && s0f.a(this.b, k50Var.b) && s0f.a(this.c, k50Var.c) && s0f.a(this.d, k50Var.d) && s0f.a(this.e, k50Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        is9 is9Var = new is9(getClass().getSimpleName(), (byte) 26);
        ehe eheVar = vhe.d;
        byte[] p = this.a.p();
        is9Var.B(eheVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        is9Var.B(eheVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        is9Var.B(eheVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        is9Var.B(eheVar.c(p4.length, p4), "signature");
        zke zkeVar = this.e;
        byte[] p5 = zkeVar == null ? null : zkeVar.p();
        if (p5 != null) {
            is9Var.B(eheVar.c(p5.length, p5), "userHandle");
        }
        return is9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.c(parcel, 2, this.a.p());
        y3f.c(parcel, 3, this.b.p());
        y3f.c(parcel, 4, this.c.p());
        y3f.c(parcel, 5, this.d.p());
        zke zkeVar = this.e;
        y3f.c(parcel, 6, zkeVar == null ? null : zkeVar.p());
        y3f.s(parcel, r);
    }
}
