// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hka extends c4 {
    public static final Parcelable.Creator<hka> CREATOR = new pvg((byte) 4);
    public final z07 a;
    public String b;
    public final JSONObject c;

    public hka(z07 z07Var, JSONObject jSONObject) {
        this.a = z07Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hka)) {
            return false;
        }
        hka hkaVar = (hka) obj;
        if (x36.a(this.c, hkaVar.c)) {
            return kxh.a(this.a, hkaVar.a);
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
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.l(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
