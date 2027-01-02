// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc6 implements o06, b68 {
    public final /* synthetic */ qjf a;

    public /* synthetic */ lc6(qjf qjfVar) {
        this.a = qjfVar;
    }

    @Override // b68
    public final void c(int i) {
        qjf qjfVar = this.a;
        if (i == 1) {
            qjfVar.a(Boolean.TRUE, null);
        } else if (i != 3) {
            qjfVar.a(Boolean.FALSE, null);
        }
    }

    @Override // o06
    public final void k(Exception exc) {
        int i = LocalTranslate.a;
        pm.h3(new a55(this.a, (byte) 1));
    }
}
