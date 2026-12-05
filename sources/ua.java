// default package

import java.io.Serializable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements nd, dkc {
    public final /* synthetic */ fb a;

    public /* synthetic */ ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ht htVar;
        rfc rfcVar = (rfc) obj;
        boolean I = rfcVar.I(xa.class);
        fb fbVar = this.a;
        if (I) {
            String charSequence = rfcVar.m.toString();
            tt ttVar = fbVar.M;
            if (ttVar != null) {
                ttVar.a(charSequence);
                return;
            }
            return;
        }
        if (!rfcVar.I(bb.class) || (htVar = fbVar.O) == null) {
            return;
        }
        try {
            htVar.a(fb.a((e97) rfcVar.I));
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
