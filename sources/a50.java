// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a50 extends d50 {
    public static final Parcelable.Creator<a50> CREATOR = new xqe((byte) 12);
    public final wje a;
    public final wje b;
    public final wje c;
    public final wje d;
    public final wje e;

    public a50(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        r0f.h(bArr);
        wje o = wje.o(bArr.length, bArr);
        r0f.h(bArr2);
        wje o2 = wje.o(bArr2.length, bArr2);
        r0f.h(bArr3);
        wje o3 = wje.o(bArr3.length, bArr3);
        r0f.h(bArr4);
        wje o4 = wje.o(bArr4.length, bArr4);
        wje o5 = bArr5 == null ? null : wje.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", hxd.b(this.b.p()));
            jSONObject.put("authenticatorData", hxd.b(this.c.p()));
            jSONObject.put("signature", hxd.b(this.d.p()));
            wje wjeVar = this.e;
            if (wjeVar != null) {
                jSONObject.put("userHandle", hxd.b(wjeVar == null ? null : wjeVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            fhc.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a50)) {
            return false;
        }
        a50 a50Var = (a50) obj;
        return nze.a(this.a, a50Var.a) && nze.a(this.b, a50Var.b) && nze.a(this.c, a50Var.c) && nze.a(this.d, a50Var.d) && nze.a(this.e, a50Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        er9 er9Var = new er9(getClass().getSimpleName(), (byte) 26);
        age ageVar = sge.d;
        byte[] p = this.a.p();
        er9Var.B(ageVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        er9Var.B(ageVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        er9Var.B(ageVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        er9Var.B(ageVar.c(p4.length, p4), "signature");
        wje wjeVar = this.e;
        byte[] p5 = wjeVar == null ? null : wjeVar.p();
        if (p5 != null) {
            er9Var.B(ageVar.c(p5.length, p5), "userHandle");
        }
        return er9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.c(parcel, 2, this.a.p());
        u2f.c(parcel, 3, this.b.p());
        u2f.c(parcel, 4, this.c.p());
        u2f.c(parcel, 5, this.d.p());
        wje wjeVar = this.e;
        u2f.c(parcel, 6, wjeVar == null ? null : wjeVar.p());
        u2f.s(parcel, r);
    }
}
