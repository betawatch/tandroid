// default package

import java.io.Serializable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements md, oic {
    public final /* synthetic */ fb a;

    public /* synthetic */ ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gt gtVar;
        cec cecVar = (cec) obj;
        boolean I = cecVar.I(xa.class);
        fb fbVar = this.a;
        if (I) {
            String charSequence = cecVar.m.toString();
            st stVar = fbVar.M;
            if (stVar != null) {
                stVar.a(charSequence);
                return;
            }
            return;
        }
        if (!cecVar.I(bb.class) || (gtVar = fbVar.O) == null) {
            return;
        }
        try {
            gtVar.a(fb.a((t87) cecVar.I));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
