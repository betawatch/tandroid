// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class bha extends c4 {
    public static final Parcelable.Creator<bha> CREATOR = new p2e((byte) 4);
    public final sx6 a;
    public String b;
    public final JSONObject c;

    public bha(sx6 sx6Var, JSONObject jSONObject) {
        this.a = sx6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bha)) {
            return false;
        }
        bha bhaVar = (bha) obj;
        if (g16.a(this.c, bhaVar.c)) {
            return k3f.a(this.a, bhaVar.a);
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
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 2, this.a, i);
        q6f.l(parcel, 3, this.b);
        q6f.s(parcel, r);
    }
}
