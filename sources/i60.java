// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class i60 extends l60 {
    public static final Parcelable.Creator<i60> CREATOR = new eve((byte) 12);
    public final doe a;
    public final doe b;
    public final doe c;
    public final doe d;
    public final doe e;

    public i60(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        f5f.h(bArr);
        doe o = doe.o(bArr.length, bArr);
        f5f.h(bArr2);
        doe o2 = doe.o(bArr2.length, bArr2);
        f5f.h(bArr3);
        doe o3 = doe.o(bArr3.length, bArr3);
        f5f.h(bArr4);
        doe o4 = doe.o(bArr4.length, bArr4);
        doe o5 = bArr5 == null ? null : doe.o(bArr5.length, bArr5);
        this.a = o;
        this.b = o2;
        this.c = o3;
        this.d = o4;
        this.e = o5;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("clientDataJSON", q1e.b(this.b.p()));
            jSONObject.put("authenticatorData", q1e.b(this.c.p()));
            jSONObject.put("signature", q1e.b(this.d.p()));
            doe doeVar = this.e;
            if (doeVar != null) {
                jSONObject.put("userHandle", q1e.b(doeVar == null ? null : doeVar.p()));
            }
            return jSONObject;
        } catch (JSONException e) {
            odc.g("Error encoding AuthenticatorAssertionResponse to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i60)) {
            return false;
        }
        i60 i60Var = (i60) obj;
        return d4f.a(this.a, i60Var.a) && d4f.a(this.b, i60Var.b) && d4f.a(this.c, i60Var.c) && d4f.a(this.d, i60Var.d) && d4f.a(this.e, i60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(new Object[]{this.a})), Integer.valueOf(Arrays.hashCode(new Object[]{this.b})), Integer.valueOf(Arrays.hashCode(new Object[]{this.c})), Integer.valueOf(Arrays.hashCode(new Object[]{this.d})), Integer.valueOf(Arrays.hashCode(new Object[]{this.e}))});
    }

    public final String toString() {
        op9 op9Var = new op9(getClass().getSimpleName(), (byte) 27);
        ike ikeVar = zke.d;
        byte[] p = this.a.p();
        op9Var.B(ikeVar.c(p.length, p), "keyHandle");
        byte[] p2 = this.b.p();
        op9Var.B(ikeVar.c(p2.length, p2), "clientDataJSON");
        byte[] p3 = this.c.p();
        op9Var.B(ikeVar.c(p3.length, p3), "authenticatorData");
        byte[] p4 = this.d.p();
        op9Var.B(ikeVar.c(p4.length, p4), "signature");
        doe doeVar = this.e;
        byte[] p5 = doeVar == null ? null : doeVar.p();
        if (p5 != null) {
            op9Var.B(ikeVar.c(p5.length, p5), "userHandle");
        }
        return op9Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.c(parcel, 2, this.a.p());
        i7f.c(parcel, 3, this.b.p());
        i7f.c(parcel, 4, this.c.p());
        i7f.c(parcel, 5, this.d.p());
        doe doeVar = this.e;
        i7f.c(parcel, 6, doeVar == null ? null : doeVar.p());
        i7f.s(parcel, r);
    }
}
