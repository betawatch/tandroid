// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class dta extends c4 {
    public static final Parcelable.Creator<dta> CREATOR = new hie((byte) 4);
    public final x67 a;
    public String b;
    public final JSONObject c;

    public dta(x67 x67Var, JSONObject jSONObject) {
        this.a = x67Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dta)) {
            return false;
        }
        dta dtaVar = (dta) obj;
        if (ba6.a(this.c, dtaVar.c)) {
            return tjf.a(this.a, dtaVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, String.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        JSONObject jSONObject = this.c;
        this.b = jSONObject == null ? null : jSONObject.toString();
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.l(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
