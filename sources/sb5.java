// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class sb5 implements RequestDelegate {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ss7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ TLMethod g;

    public /* synthetic */ sb5(rd5 rd5Var, long j, bf[] bfVarArr, s8d s8dVar, boolean z, eke ekeVar) {
        this.d = rd5Var;
        this.b = j;
        this.e = bfVarArr;
        this.f = s8dVar;
        this.c = z;
        this.g = ekeVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        TLMethod tLMethod = this.g;
        Object obj = this.f;
        Object obj2 = this.e;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                rd5 rd5Var = (rd5) ss7Var;
                bf[] bfVarArr = (bf[]) obj2;
                s8d s8dVar = (s8d) obj;
                eke ekeVar = (eke) tLMethod;
                long j = this.b;
                if (tLObject == null) {
                    pm.h3(new bu0(rd5Var, bfVarArr, this.c, jxbVar, j, ekeVar));
                    break;
                } else {
                    gg7.w1(rd5Var.m1.a).d4((g8d) tLObject, false);
                    pm.h3(new dd7((Object) rd5Var, j, (Object) bfVarArr, (Object) s8dVar, (byte) 11));
                    break;
                }
            default:
                gg7 gg7Var = (gg7) ss7Var;
                p11 p11Var = (p11) obj2;
                e eVar = (e) obj;
                h2e h2eVar = (h2e) tLMethod;
                if (jxbVar != null) {
                    pm.h3(new sd7((Object) gg7Var, (Object) jxbVar, (Object) eVar, (Object) h2eVar, this.c, (byte) 0));
                    break;
                } else {
                    gg7Var.d4((g8d) tLObject, false);
                    pm.i3(new ce7(gg7Var, this.b, (byte) 16), 1000L);
                    if (p11Var != null) {
                        pm.h3(p11Var);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sb5(gg7 gg7Var, long j, p11 p11Var, e eVar, h2e h2eVar, boolean z) {
        this.d = gg7Var;
        this.b = j;
        this.e = p11Var;
        this.f = eVar;
        this.g = h2eVar;
        this.c = z;
    }
}
