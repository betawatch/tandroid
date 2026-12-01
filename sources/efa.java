// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class efa extends c4 {
    public static final Parcelable.Creator<efa> CREATOR = new zzd((byte) 4);
    public final ow6 a;
    public String b;
    public final JSONObject c;

    public efa(ow6 ow6Var, JSONObject jSONObject) {
        this.a = ow6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof efa)) {
            return false;
        }
        efa efaVar = (efa) obj;
        if (c06.a(this.c, efaVar.c)) {
            return r0f.a(this.a, efaVar.a);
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
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        x3f.l(parcel, 3, this.b);
        x3f.s(parcel, r);
    }
}
