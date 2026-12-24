// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class j60 extends m60 {
    public static final Parcelable.Creator<j60> CREATOR = new t0f((byte) 12);
    public final ste a;
    public final ste b;
    public final ste c;
    public final ste d;
    public final ste e;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        raf.h(bArr);
        ste o = ste.o(bArr.length, bArr);
        raf.h(bArr2);
        ste o2 = ste.o(bArr2.length, bArr2);
        raf.h(bArr3);
        ste o3 = ste.o(bArr3.length, bArr3);
        raf.h(bArr4);
        ste o4 = ste.o(bArr4.length, bArr4);
        ste o5 = bArr5 == null ? null : ste.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", e7e.b(this.b.p()));
            jSONObject.put("authenticatorData", e7e.b(this.c.p()));
            jSONObject.put("signature", e7e.b(this.d.p()));
            ste steVar = this.e;
            if (steVar != null) {
                jSONObject.put("userHandle", e7e.b(steVar == null ? null : steVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            gic.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j60)) {
            return false;
        }
        j60 j60Var = (j60) obj;
        return o9f.a(this.a, j60Var.a) && o9f.a(this.b, j60Var.b) && o9f.a(this.c, j60Var.c) && o9f.a(this.d, j60Var.d) && o9f.a(this.e, j60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        on9 on9Var = new on9(getClass().getSimpleName(), (byte) 29);
        xpe xpeVar = oqe.d;
        byte[] p = this.a.p();
        on9Var.O(xpeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        on9Var.O(xpeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        on9Var.O(xpeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        on9Var.O(xpeVar.c(p4.length, p4), "signature");
        ste steVar = this.e;
        byte[] p5 = steVar == null ? null : steVar.p();
        if (p5 != null) {
            on9Var.O(xpeVar.c(p5.length, p5), "userHandle");
        }
        return on9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.c(parcel, 2, this.a.p());
        ucf.c(parcel, 3, this.b.p());
        ucf.c(parcel, 4, this.c.p());
        ucf.c(parcel, 5, this.d.p());
        ste steVar = this.e;
        ucf.c(parcel, 6, steVar == null ? null : steVar.p());
        ucf.s(parcel, r);
    }
}
