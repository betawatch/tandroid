// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class nn8 implements yu4 {
    public final /* synthetic */ byte a = 1;

    public /* synthetic */ nn8() {
    }

    @Override // yu4
    public final Object invoke() {
        tfa[] tfaVarArr;
        switch (this.a) {
            case 0:
                ArrayList arrayList = new ArrayList(0);
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                return (arrayList == null || (tfaVarArr = (tfa[]) arrayList.toArray(new tfa[0])) == null) ? hpd.a : tfaVarArr;
            default:
                skb skbVar = skb.a;
                return new ib6(dv8.a);
        }
    }

    public /* synthetic */ nn8(on8 on8Var) {
    }
}
