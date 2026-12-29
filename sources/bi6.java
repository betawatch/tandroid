// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class bi6 implements c66, gd8 {
    public final /* synthetic */ nbf a;

    public /* synthetic */ bi6(nbf nbfVar) {
        this.a = nbfVar;
    }

    @Override // gd8
    public final void d(int i) {
        nbf nbfVar = this.a;
        if (i == 1) {
            nbfVar.a(Boolean.TRUE, null);
        } else if (i != 3) {
            nbfVar.a(Boolean.FALSE, null);
        }
    }

    @Override // c66
    public final void l(Exception exc) {
        int i = LocalTranslate.a;
        nm.h3(new r95(this.a, (byte) 1));
    }
}
