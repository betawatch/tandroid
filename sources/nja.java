// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nja extends c4 {
    public static final Parcelable.Creator<nja> CREATOR = new i5e((byte) 4);
    public final pz6 a;
    public String b;
    public final JSONObject c;

    public nja(pz6 pz6Var, JSONObject jSONObject) {
        this.a = pz6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nja)) {
            return false;
        }
        nja njaVar = (nja) obj;
        if (m36.a(this.c, njaVar.c)) {
            return h6f.a(this.a, njaVar.a);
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
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 2, this.a, i);
        m9f.l(parcel, 3, this.b);
        m9f.s(parcel, r);
    }
}
