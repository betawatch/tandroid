// default package

import java.io.Serializable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
