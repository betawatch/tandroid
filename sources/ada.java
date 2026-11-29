// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ada extends c4 {
    public static final Parcelable.Creator<ada> CREATOR = new rxd((byte) 4);
    public final iv6 a;
    public String b;
    public final JSONObject c;

    public ada(iv6 iv6Var, JSONObject jSONObject) {
        this.a = iv6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ada)) {
            return false;
        }
        ada adaVar = (ada) obj;
        if (wy5.a(this.c, adaVar.c)) {
            return fye.a(this.a, adaVar.a);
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
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.l(parcel, 3, this.b);
        m1f.s(parcel, r);
    }
}
