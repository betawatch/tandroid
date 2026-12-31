// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ mkb c;
    public final /* synthetic */ s8d d;

    public /* synthetic */ gp1(wu1 wu1Var, mkb mkbVar, s8d s8dVar, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = mkbVar;
        this.d = s8dVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        s8d s8dVar = this.d;
        mkb mkbVar = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new lp1(wu1Var, mkbVar, jxbVar, s8dVar));
                break;
            default:
                pm.h3(new lp1(wu1Var, jxbVar, mkbVar, s8dVar));
                break;
        }
    }
}
