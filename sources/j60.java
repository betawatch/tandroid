// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class j60 extends m60 {
    public static final Parcelable.Creator<j60> CREATOR = new lxe((byte) 12);
    public final kqe a;
    public final kqe b;
    public final kqe c;
    public final kqe d;
    public final kqe e;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        n7f.h(bArr);
        kqe o = kqe.o(bArr.length, bArr);
        n7f.h(bArr2);
        kqe o2 = kqe.o(bArr2.length, bArr2);
        n7f.h(bArr3);
        kqe o3 = kqe.o(bArr3.length, bArr3);
        n7f.h(bArr4);
        kqe o4 = kqe.o(bArr4.length, bArr4);
        kqe o5 = bArr5 == null ? null : kqe.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", w3e.b(this.b.p()));
            jSONObject.put("authenticatorData", w3e.b(this.c.p()));
            jSONObject.put("signature", w3e.b(this.d.p()));
            kqe kqeVar = this.e;
            if (kqeVar != null) {
                jSONObject.put("userHandle", w3e.b(kqeVar == null ? null : kqeVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            rfc.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j60)) {
            return false;
        }
        j60 j60Var = (j60) obj;
        return l6f.a(this.a, j60Var.a) && l6f.a(this.b, j60Var.b) && l6f.a(this.c, j60Var.c) && l6f.a(this.d, j60Var.d) && l6f.a(this.e, j60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        en9 en9Var = new en9(getClass().getSimpleName(), (byte) 28);
        pme pmeVar = gne.d;
        byte[] p = this.a.p();
        en9Var.B(pmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        en9Var.B(pmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        en9Var.B(pmeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        en9Var.B(pmeVar.c(p4.length, p4), "signature");
        kqe kqeVar = this.e;
        byte[] p5 = kqeVar == null ? null : kqeVar.p();
        if (p5 != null) {
            en9Var.B(pmeVar.c(p5.length, p5), "userHandle");
        }
        return en9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.c(parcel, 2, this.a.p());
        q9f.c(parcel, 3, this.b.p());
        q9f.c(parcel, 4, this.c.p());
        q9f.c(parcel, 5, this.d.p());
        kqe kqeVar = this.e;
        q9f.c(parcel, 6, kqeVar == null ? null : kqeVar.p());
        q9f.s(parcel, r);
    }
}
