// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class ffa extends c4 {
    public static final Parcelable.Creator<ffa> CREATOR = new a0e((byte) 4);
    public final nw6 a;
    public String b;
    public final JSONObject c;

    public ffa(nw6 nw6Var, JSONObject jSONObject) {
        this.a = nw6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ffa)) {
            return false;
        }
        ffa ffaVar = (ffa) obj;
        if (b06.a(this.c, ffaVar.c)) {
            return s0f.a(this.a, ffaVar.a);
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
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 2, this.a, i);
        y3f.l(parcel, 3, this.b);
        y3f.s(parcel, r);
    }
}
