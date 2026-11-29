// default package

import java.io.Serializable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements fe, pfc {
    public final /* synthetic */ fb a;

    public /* synthetic */ ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        vt vtVar;
        ebc ebcVar = (ebc) obj;
        boolean H = ebcVar.H(xa.class);
        fb fbVar = this.a;
        if (H) {
            String charSequence = ebcVar.m.toString();
            gu guVar = fbVar.M;
            if (guVar != null) {
                guVar.a(charSequence);
                return;
            }
            return;
        }
        if (!ebcVar.H(bb.class) || (vtVar = fbVar.O) == null) {
            return;
        }
        try {
            vtVar.a(fb.a((s67) ebcVar.I));
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
