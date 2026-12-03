// default package

import java.io.Serializable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements md, nic {
    public final /* synthetic */ fb a;

    public /* synthetic */ ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override // nic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gt gtVar;
        bec becVar = (bec) obj;
        boolean I = becVar.I(xa.class);
        fb fbVar = this.a;
        if (I) {
            String charSequence = becVar.m.toString();
            st stVar = fbVar.M;
            if (stVar != null) {
                stVar.a(charSequence);
                return;
            }
            return;
        }
        if (!becVar.I(bb.class) || (gtVar = fbVar.O) == null) {
            return;
        }
        try {
            gtVar.a(fb.a((s87) becVar.I));
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
