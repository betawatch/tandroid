// default package

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ee7 implements RequestDelegate {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ s8d d;
    public final /* synthetic */ ss7 e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ee7(gg7 gg7Var, int i, iqb iqbVar, s8d s8dVar, boolean z) {
        this.e = gg7Var;
        this.b = i;
        this.f = iqbVar;
        this.d = s8dVar;
        this.c = z;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.f;
        ss7 ss7Var = this.e;
        switch (b) {
            case 0:
                gg7 gg7Var = (gg7) ss7Var;
                iqb iqbVar = (iqb) obj;
                gg7Var.getClass();
                if (jxbVar == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Integer.valueOf(this.b));
                    gg7Var.getMessagesStorage().k2(iqbVar != null ? -iqbVar.id : this.d.id, arrayList, !this.c, -1, 0, false, null);
                    gg7Var.d4((g8d) tLObject, false);
                    break;
                }
                break;
            default:
                pm.h3(new j75((pe8) ss7Var, (String) obj, this.b, tLObject, this.c, this.d));
                break;
        }
    }

    public /* synthetic */ ee7(pe8 pe8Var, String str, int i, boolean z, s8d s8dVar) {
        this.e = pe8Var;
        this.f = str;
        this.b = i;
        this.c = z;
        this.d = s8dVar;
    }
}
