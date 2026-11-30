// default package

import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta implements ed, efc {
    public final /* synthetic */ eb a;

    public /* synthetic */ ta(eb ebVar) {
        this.a = ebVar;
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        us usVar;
        tac tacVar = (tac) obj;
        boolean H = tacVar.H(wa.class);
        eb ebVar = this.a;
        if (H) {
            String charSequence = tacVar.m.toString();
            ft ftVar = ebVar.M;
            if (ftVar != null) {
                ftVar.a(charSequence);
                return;
            }
            return;
        }
        if (!tacVar.H(ab.class) || (usVar = ebVar.O) == null) {
            return;
        }
        try {
            usVar.a(eb.a((y57) tacVar.I));
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        eb ebVar = this.a;
        ebVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        ebVar.x.g3.O(true);
    }
}
