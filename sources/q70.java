// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class q70 extends c4 {
    public static final Parcelable.Creator<q70> CREATOR = new rqf(7);
    public final lge a;
    public final e9g b;
    public final r70 c;
    public final qmg d;
    public final String e;

    public q70(lge lgeVar, e9g e9gVar, r70 r70Var, qmg qmgVar, String str) {
        this.a = lgeVar;
        this.b = e9gVar;
        this.c = r70Var;
        this.d = qmgVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            r70 r70Var = this.c;
            if (r70Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", r70Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            lge lgeVar = this.a;
            if (lgeVar != null) {
                jSONObject.put("uvm", lgeVar.b());
            }
            qmg qmgVar = this.d;
            if (qmgVar != null) {
                jSONObject.put("prf", qmgVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            mvd.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof q70)) {
            return false;
        }
        q70 q70Var = (q70) obj;
        return m1h.a(this.a, q70Var.a) && m1h.a(this.b, q70Var.b) && m1h.a(this.c, q70Var.c) && m1h.a(this.d, q70Var.d) && m1h.a(this.e, q70Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return cz6.n("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = s4h.r(parcel, 20293);
        s4h.k(parcel, 1, this.a, i);
        s4h.k(parcel, 2, this.b, i);
        s4h.k(parcel, 3, this.c, i);
        s4h.k(parcel, 4, this.d, i);
        s4h.l(parcel, 5, this.e);
        s4h.s(parcel, r);
    }
}
