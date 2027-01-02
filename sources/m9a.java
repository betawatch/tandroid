// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m9a extends e4 {
    public static final Parcelable.Creator<m9a> CREATOR = new w2h((byte) 4);
    public final uu6 a;
    public String b;
    public final JSONObject c;

    public m9a(uu6 uu6Var, JSONObject jSONObject) {
        this.a = uu6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m9a)) {
            return false;
        }
        m9a m9aVar = (m9a) obj;
        if (ky5.a(this.c, m9aVar.c)) {
            return y5i.a(this.a, m9aVar.a);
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
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 2, this.a, i);
        c9i.l(parcel, 3, this.b);
        c9i.s(parcel, r);
    }
}
