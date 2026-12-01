// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class il8 implements rt4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ il8() {
    }

    @Override // rt4
    public final Object invoke() {
        lda[] ldaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (ldaVarArr = (lda[]) arrayList.toArray(new lda[0])) == null) ? mmd.a : ldaVarArr;
            default:
                dib dibVar = dib.a;
                return new y96(ys8.a);
        }
    }

    public /* synthetic */ il8(jl8 jl8Var) {
    }
}
