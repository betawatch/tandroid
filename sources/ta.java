// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta implements ed, qhc {
    public final /* synthetic */ eb a;

    public /* synthetic */ ta(eb ebVar) {
        this.a = ebVar;
    }

    @Override // qhc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ts tsVar;
        fdc fdcVar = (fdc) obj;
        boolean I = fdcVar.I(wa.class);
        eb ebVar = this.a;
        if (I) {
            String charSequence = fdcVar.m.toString();
            et etVar = ebVar.M;
            if (etVar != null) {
                etVar.a(charSequence);
                return;
            }
            return;
        }
        if (!fdcVar.I(ab.class) || (tsVar = ebVar.O) == null) {
            return;
        }
        try {
            tsVar.a(eb.a((a87) fdcVar.I));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        eb ebVar = this.a;
        ebVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ebVar.x.g3.O(true);
    }
}
