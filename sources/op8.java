// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class op8 implements rv4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ op8() {
    }

    @Override // rv4
    public final Object invoke() {
        pha[] phaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (phaVarArr = (pha[]) arrayList.toArray(new pha[0])) == null) ? xrd.a : phaVarArr;
            default:
                fnb fnbVar = fnb.a;
                return new ld6(cx8.a);
        }
    }

    public /* synthetic */ op8(pp8 pp8Var) {
    }
}
