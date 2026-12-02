// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta implements ed, thc {
    public final /* synthetic */ eb a;

    public /* synthetic */ ta(eb ebVar) {
        this.a = ebVar;
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ts tsVar;
        hdc hdcVar = (hdc) obj;
        boolean I = hdcVar.I(wa.class);
        eb ebVar = this.a;
        if (I) {
            String charSequence = hdcVar.m.toString();
            et etVar = ebVar.M;
            if (etVar != null) {
                etVar.a(charSequence);
                return;
            }
            return;
        }
        if (!hdcVar.I(ab.class) || (tsVar = ebVar.O) == null) {
            return;
        }
        try {
            tsVar.a(eb.a((z77) hdcVar.I));
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        eb ebVar = this.a;
        ebVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ebVar.x.g3.O(true);
    }
}
