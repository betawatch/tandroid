// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u70 extends x70 {
    public static final Parcelable.Creator<u70> CREATOR = new w8f((byte) 12);
    public final v1f a;
    public final v1f b;
    public final v1f c;
    public final v1f d;
    public final v1f e;

    public u70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        rjf.h(bArr);
        v1f o = v1f.o(bArr.length, bArr);
        rjf.h(bArr2);
        v1f o2 = v1f.o(bArr2.length, bArr2);
        rjf.h(bArr3);
        v1f o3 = v1f.o(bArr3.length, bArr3);
        rjf.h(bArr4);
        v1f o4 = v1f.o(bArr4.length, bArr4);
        v1f o5 = bArr5 == null ? null : v1f.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", zfe.b(this.b.p()));
            jSONObject.put("authenticatorData", zfe.b(this.c.p()));
            jSONObject.put("signature", zfe.b(this.d.p()));
            v1f v1fVar = this.e;
            if (v1fVar != null) {
                jSONObject.put("userHandle", zfe.b(v1fVar == null ? null : v1fVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            qac.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u70)) {
            return false;
        }
        u70 u70Var = (u70) obj;
        return lif.a(this.a, u70Var.a) && lif.a(this.b, u70Var.b) && lif.a(this.c, u70Var.c) && lif.a(this.d, u70Var.d) && lif.a(this.e, u70Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        x3e x3eVar = new x3e(getClass().getSimpleName(), (byte) 2);
        aye ayeVar = rye.d;
        byte[] p = this.a.p();
        x3eVar.b(ayeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        x3eVar.b(ayeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        x3eVar.b(ayeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        x3eVar.b(ayeVar.c(p4.length, p4), "signature");
        v1f v1fVar = this.e;
        byte[] p5 = v1fVar == null ? null : v1fVar.p();
        if (p5 != null) {
            x3eVar.b(ayeVar.c(p5.length, p5), "userHandle");
        }
        return x3eVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.c(parcel, 2, this.a.p());
        nlf.c(parcel, 3, this.b.p());
        nlf.c(parcel, 4, this.c.p());
        nlf.c(parcel, 5, this.d.p());
        v1f v1fVar = this.e;
        nlf.c(parcel, 6, v1fVar == null ? null : v1fVar.p());
        nlf.s(parcel, r);
    }
}
