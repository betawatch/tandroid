// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d60 extends g60 {
    public static final Parcelable.Creator<d60> CREATOR = new tue((byte) 12);
    public final sne a;
    public final sne b;
    public final sne c;
    public final sne d;
    public final sne e;

    public d60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        r4f.h(bArr);
        sne o = sne.o(bArr.length, bArr);
        r4f.h(bArr2);
        sne o2 = sne.o(bArr2.length, bArr2);
        r4f.h(bArr3);
        sne o3 = sne.o(bArr3.length, bArr3);
        r4f.h(bArr4);
        sne o4 = sne.o(bArr4.length, bArr4);
        sne o5 = bArr5 == null ? null : sne.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", e1e.b(this.b.p()));
            jSONObject.put("authenticatorData", e1e.b(this.c.p()));
            jSONObject.put("signature", e1e.b(this.d.p()));
            sne sneVar = this.e;
            if (sneVar != null) {
                jSONObject.put("userHandle", e1e.b(sneVar == null ? null : sneVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            lec.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d60)) {
            return false;
        }
        d60 d60Var = (d60) obj;
        return o3f.a(this.a, d60Var.a) && o3f.a(this.b, d60Var.b) && o3f.a(this.c, d60Var.c) && o3f.a(this.d, d60Var.d) && o3f.a(this.e, d60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        ou9 ou9Var = new ou9(getClass().getSimpleName(), (byte) 26);
        xje xjeVar = oke.d;
        byte[] p = this.a.p();
        ou9Var.B(xjeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        ou9Var.B(xjeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        ou9Var.B(xjeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        ou9Var.B(xjeVar.c(p4.length, p4), "signature");
        sne sneVar = this.e;
        byte[] p5 = sneVar == null ? null : sneVar.p();
        if (p5 != null) {
            ou9Var.B(xjeVar.c(p5.length, p5), "userHandle");
        }
        return ou9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.c(parcel, 2, this.a.p());
        u6f.c(parcel, 3, this.b.p());
        u6f.c(parcel, 4, this.c.p());
        u6f.c(parcel, 5, this.d.p());
        sne sneVar = this.e;
        u6f.c(parcel, 6, sneVar == null ? null : sneVar.p());
        u6f.s(parcel, r);
    }
}
