// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class dm8 implements fu4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ dm8() {
    }

    @Override // fu4
    public final Object invoke() {
        hca[] hcaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (hcaVarArr = (hca[]) arrayList.toArray(new hca[0])) == null) ? bqg.a : hcaVarArr;
            default:
                wfb wfbVar = wfb.a;
                return new fa6(jt8.a);
        }
    }

    public /* synthetic */ dm8(em8 em8Var) {
    }
}
