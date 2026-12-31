// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne6 implements r26, r88 {
    public final /* synthetic */ rjf a;

    public /* synthetic */ ne6(rjf rjfVar) {
        this.a = rjfVar;
    }

    @Override // r88
    public final void d(int i) {
        rjf rjfVar = this.a;
        if (i == 1) {
            rjfVar.a(Boolean.TRUE, null);
        } else if (i != 3) {
            rjfVar.a(Boolean.FALSE, null);
        }
    }

    @Override // r26
    public final void m(Exception exc) {
        int i = LocalTranslate.a;
        pm.h3(new x65(this.a, (byte) 1));
    }
}
