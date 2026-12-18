// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class mra extends c4 {
    public static final Parcelable.Creator<mra> CREATOR = new rfe((byte) 4);
    public final l57 a;
    public String b;
    public final JSONObject c;

    public mra(l57 l57Var, JSONObject jSONObject) {
        this.a = l57Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mra)) {
            return false;
        }
        mra mraVar = (mra) obj;
        if (t86.a(this.c, mraVar.c)) {
            return ghf.a(this.a, mraVar.a);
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
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 2, this.a, i);
        hkf.l(parcel, 3, this.b);
        hkf.s(parcel, r);
    }
}
