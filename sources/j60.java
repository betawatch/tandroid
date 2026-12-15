// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j60 extends m60 {
    public static final Parcelable.Creator<j60> CREATOR = new jxe((byte) 12);
    public final iqe a;
    public final iqe b;
    public final iqe c;
    public final iqe d;
    public final iqe e;

    public j60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        l7f.h(bArr);
        iqe o = iqe.o(bArr.length, bArr);
        l7f.h(bArr2);
        iqe o2 = iqe.o(bArr2.length, bArr2);
        l7f.h(bArr3);
        iqe o3 = iqe.o(bArr3.length, bArr3);
        l7f.h(bArr4);
        iqe o4 = iqe.o(bArr4.length, bArr4);
        iqe o5 = bArr5 == null ? null : iqe.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", u3e.b(this.b.p()));
            jSONObject.put("authenticatorData", u3e.b(this.c.p()));
            jSONObject.put("signature", u3e.b(this.d.p()));
            iqe iqeVar = this.e;
            if (iqeVar != null) {
                jSONObject.put("userHandle", u3e.b(iqeVar == null ? null : iqeVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            pfc.h("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j60)) {
            return false;
        }
        j60 j60Var = (j60) obj;
        return j6f.a(this.a, j60Var.a) && j6f.a(this.b, j60Var.b) && j6f.a(this.c, j60Var.c) && j6f.a(this.d, j60Var.d) && j6f.a(this.e, j60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        cn9 cn9Var = new cn9(getClass().getSimpleName(), (byte) 28);
        nme nmeVar = ene.d;
        byte[] p = this.a.p();
        cn9Var.B(nmeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        cn9Var.B(nmeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        cn9Var.B(nmeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        cn9Var.B(nmeVar.c(p4.length, p4), "signature");
        iqe iqeVar = this.e;
        byte[] p5 = iqeVar == null ? null : iqeVar.p();
        if (p5 != null) {
            cn9Var.B(nmeVar.c(p5.length, p5), "userHandle");
        }
        return cn9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.c(parcel, 2, this.a.p());
        o9f.c(parcel, 3, this.b.p());
        o9f.c(parcel, 4, this.c.p());
        o9f.c(parcel, 5, this.d.p());
        iqe iqeVar = this.e;
        o9f.c(parcel, 6, iqeVar == null ? null : iqeVar.p());
        o9f.s(parcel, r);
    }
}
