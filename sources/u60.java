// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u60 extends e4 {
    public static final Parcelable.Creator<u60> CREATOR = new qtg(7);
    public final ekf a;
    public final bch b;
    public final v60 c;
    public final nph d;
    public final String e;

    public u60(ekf ekfVar, bch bchVar, v60 v60Var, nph nphVar, String str) {
        this.a = ekfVar;
        this.b = bchVar;
        this.c = v60Var;
        this.d = nphVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            v60 v60Var = this.c;
            if (v60Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", v60Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            ekf ekfVar = this.a;
            if (ekfVar != null) {
                jSONObject.put("uvm", ekfVar.b());
            }
            nph nphVar = this.d;
            if (nphVar != null) {
                jSONObject.put("prf", nphVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            o7f.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u60)) {
            return false;
        }
        u60 u60Var = (u60) obj;
        return y5i.a(this.a, u60Var.a) && y5i.a(this.b, u60Var.b) && y5i.a(this.c, u60Var.c) && y5i.a(this.d, u60Var.d) && y5i.a(this.e, u60Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return tm6.p("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9i.r(parcel, 20293);
        c9i.k(parcel, 1, this.a, i);
        c9i.k(parcel, 2, this.b, i);
        c9i.k(parcel, 3, this.c, i);
        c9i.k(parcel, 4, this.d, i);
        c9i.l(parcel, 5, this.e);
        c9i.s(parcel, r);
    }
}
