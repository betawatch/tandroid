// default package

import java.io.Serializable;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements nd, oic {
    public final /* synthetic */ fb a;

    public /* synthetic */ ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ht htVar;
        cec cecVar = (cec) obj;
        boolean I = cecVar.I(xa.class);
        fb fbVar = this.a;
        if (I) {
            String charSequence = cecVar.m.toString();
            tt ttVar = fbVar.M;
            if (ttVar != null) {
                ttVar.a(charSequence);
                return;
            }
            return;
        }
        if (!cecVar.I(bb.class) || (htVar = fbVar.O) == null) {
            return;
        }
        try {
            htVar.a(fb.a((u87) cecVar.I));
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
