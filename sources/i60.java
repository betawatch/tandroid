// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class i60 extends l60 {
    public static final Parcelable.Creator<i60> CREATOR = new mve((byte) 12);
    public final loe a;
    public final loe b;
    public final loe c;
    public final loe d;
    public final loe e;

    public i60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        o5f.h(bArr);
        loe o = loe.o(bArr.length, bArr);
        o5f.h(bArr2);
        loe o2 = loe.o(bArr2.length, bArr2);
        o5f.h(bArr3);
        loe o3 = loe.o(bArr3.length, bArr3);
        o5f.h(bArr4);
        loe o4 = loe.o(bArr4.length, bArr4);
        loe o5 = bArr5 == null ? null : loe.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", x1e.b(this.b.p()));
            jSONObject.put("authenticatorData", x1e.b(this.c.p()));
            jSONObject.put("signature", x1e.b(this.d.p()));
            loe loeVar = this.e;
            if (loeVar != null) {
                jSONObject.put("userHandle", x1e.b(loeVar == null ? null : loeVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            ffc.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i60)) {
            return false;
        }
        i60 i60Var = (i60) obj;
        return m4f.a(this.a, i60Var.a) && m4f.a(this.b, i60Var.b) && m4f.a(this.c, i60Var.c) && m4f.a(this.d, i60Var.d) && m4f.a(this.e, i60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        kv9 kv9Var = new kv9(getClass().getSimpleName(), (byte) 26);
        qke qkeVar = hle.d;
        byte[] p = this.a.p();
        kv9Var.B(qkeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        kv9Var.B(qkeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        kv9Var.B(qkeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        kv9Var.B(qkeVar.c(p4.length, p4), "signature");
        loe loeVar = this.e;
        byte[] p5 = loeVar == null ? null : loeVar.p();
        if (p5 != null) {
            kv9Var.B(qkeVar.c(p5.length, p5), "userHandle");
        }
        return kv9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.c(parcel, 2, this.a.p());
        r7f.c(parcel, 3, this.b.p());
        r7f.c(parcel, 4, this.c.p());
        r7f.c(parcel, 5, this.d.p());
        loe loeVar = this.e;
        r7f.c(parcel, 6, loeVar == null ? null : loeVar.p());
        r7f.s(parcel, r);
    }
}
