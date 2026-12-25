// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dsa extends c4 {
    public static final Parcelable.Creator<dsa> CREATOR = new yge((byte) 4);
    public final i67 a;
    public String b;
    public final JSONObject c;

    public dsa(i67 i67Var, JSONObject jSONObject) {
        this.a = i67Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dsa)) {
            return false;
        }
        dsa dsaVar = (dsa) obj;
        if (y96.a(this.c, dsaVar.c)) {
            return lif.a(this.a, dsaVar.a);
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
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.l(parcel, 3, this.b);
        nlf.s(parcel, r);
    }
}
