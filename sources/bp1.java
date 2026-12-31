// default package

import android.text.style.URLSpan;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp1 implements zjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // zjf
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) obj3;
                View view = (View) obj2;
                wu1Var.t6((URLSpan) obj, false, wu1Var.A5, view instanceof hc2 ? (hc2) view : null);
                return Boolean.TRUE;
            case 1:
                return mm8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                zxa zxaVar = (zxa) obj3;
                fwc fwcVar = (fwc) obj;
                ((yjf) obj2).a(fwcVar);
                axa axaVar = zxaVar.Z1.Q;
                for (ywa ywaVar : axaVar.n) {
                    if (ywaVar != null) {
                        fwc fwcVar2 = ywaVar.r;
                        if (fwcVar2 == null) {
                            fwcVar2 = null;
                        }
                        if (fwcVar2 == fwcVar) {
                            ywaVar.c(true);
                        }
                    }
                }
                return new av6((Object) zxaVar, (Object) fwcVar, (Object) new li9(axaVar, fwcVar, (byte) 18), (byte) 12);
        }
    }
}
