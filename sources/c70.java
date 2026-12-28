// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c70 extends f70 {
    public static final Parcelable.Creator<c70> CREATOR = new sjh((byte) 12);
    public final rch a;
    public final rch b;
    public final rch c;
    public final rch d;
    public final rch e;

    public c70(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        dvh.h(bArr);
        rch o = rch.o(bArr.length, bArr);
        dvh.h(bArr2);
        rch o2 = rch.o(bArr2.length, bArr2);
        dvh.h(bArr3);
        rch o3 = rch.o(bArr3.length, bArr3);
        dvh.h(bArr4);
        rch o4 = rch.o(bArr4.length, bArr4);
        rch o5 = bArr5 == null ? null : rch.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", grg.b(this.b.p()));
            jSONObject.put("authenticatorData", grg.b(this.c.p()));
            jSONObject.put("signature", grg.b(this.d.p()));
            rch rchVar = this.e;
            if (rchVar != null) {
                jSONObject.put("userHandle", grg.b(rchVar == null ? null : rchVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            wte.i("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c70)) {
            return false;
        }
        c70 c70Var = (c70) obj;
        return tth.a(this.a, c70Var.a) && tth.a(this.b, c70Var.b) && tth.a(this.c, c70Var.c) && tth.a(this.d, c70Var.d) && tth.a(this.e, c70Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        y7g y7gVar = new y7g(getClass().getSimpleName(), (byte) 7);
        x8h x8hVar = o9h.d;
        byte[] p = this.a.p();
        y7gVar.c(x8hVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        y7gVar.c(x8hVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        y7gVar.c(x8hVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        y7gVar.c(x8hVar.c(p4.length, p4), "signature");
        rch rchVar = this.e;
        byte[] p5 = rchVar == null ? null : rchVar.p();
        if (p5 != null) {
            y7gVar.c(x8hVar.c(p5.length, p5), "userHandle");
        }
        return y7gVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.c(parcel, 2, this.a.p());
        wwh.c(parcel, 3, this.b.p());
        wwh.c(parcel, 4, this.c.p());
        wwh.c(parcel, 5, this.d.p());
        rch rchVar = this.e;
        wwh.c(parcel, 6, rchVar == null ? null : rchVar.p());
        wwh.s(parcel, r);
    }
}
