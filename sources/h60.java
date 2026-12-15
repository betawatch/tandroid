// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class h60 extends c4 {
    public static final Parcelable.Creator<h60> CREATOR = new dwd(7);
    public final jnc a;
    public final ree b;
    public final i60 c;
    public final fse d;
    public final String e;

    public h60(jnc jncVar, ree reeVar, i60 i60Var, fse fseVar, String str) {
        this.a = jncVar;
        this.b = reeVar;
        this.c = i60Var;
        this.d = fseVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            i60 i60Var = this.c;
            if (i60Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", i60Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            jnc jncVar = this.a;
            if (jncVar != null) {
                jSONObject.put("uvm", jncVar.b());
            }
            fse fseVar = this.d;
            if (fseVar != null) {
                jSONObject.put("prf", fseVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            rfc.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h60)) {
            return false;
        }
        h60 h60Var = (h60) obj;
        return l6f.a(this.a, h60Var.a) && l6f.a(this.b, h60Var.b) && l6f.a(this.c, h60Var.c) && l6f.a(this.d, h60Var.d) && l6f.a(this.e, h60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return jo4.x("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.k(parcel, 2, this.b, i);
        q9f.k(parcel, 3, this.c, i);
        q9f.k(parcel, 4, this.d, i);
        q9f.l(parcel, 5, this.e);
        q9f.s(parcel, r);
    }
}
