// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua implements fd, lgc {
    public final /* synthetic */ fb a;

    public /* synthetic */ ua(fb fbVar) {
        this.a = fbVar;
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        us usVar;
        acc accVar = (acc) obj;
        boolean H = accVar.H(xa.class);
        fb fbVar = this.a;
        if (H) {
            String charSequence = accVar.m.toString();
            ft ftVar = fbVar.M;
            if (ftVar != null) {
                ftVar.a(charSequence);
                return;
            }
            return;
        }
        if (!accVar.H(bb.class) || (usVar = fbVar.O) == null) {
            return;
        }
        try {
            usVar.a(fb.a((a77) accVar.I));
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        fb fbVar = this.a;
        fbVar.getContext().getSharedPreferences("webhistory", 0).edit().remove("queries_json").apply();
        fbVar.x.g3.O(true);
    }
}
