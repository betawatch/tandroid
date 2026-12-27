// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class pw8 implements t05 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ pw8() {
    }

    @Override // t05
    public final Object invoke() {
        ypa[] ypaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (ypaVarArr = (ypa[]) arrayList.toArray(new ypa[0])) == null) ? umf.a : ypaVarArr;
            default:
                vvb vvbVar = vvb.a;
                return new sj6(h49.a);
        }
    }

    public /* synthetic */ pw8(qw8 qw8Var) {
    }
}
