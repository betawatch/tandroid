// default package

import java.util.ListIterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dy7 extends m36 implements yu4 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jy7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dy7(jy7 jy7Var, byte b) {
        super(0);
        this.b = b;
        this.c = jy7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    @Override // yu4
    public final Object invoke() {
        gt4 gt4Var;
        byte b = this.b;
        chc chcVar = chc.a;
        jy7 jy7Var = this.c;
        switch (b) {
            case 0:
                jy7Var.a();
                break;
            case 1:
                gt4 gt4Var2 = jy7Var.c;
                if (gt4Var2 == null) {
                    ct ctVar = jy7Var.b;
                    ListIterator listIterator = ctVar.listIterator(ctVar.c);
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            gt4Var = listIterator.previous();
                            if (((gt4) gt4Var).a) {
                            }
                        } else {
                            gt4Var = 0;
                        }
                    }
                    gt4Var2 = gt4Var;
                }
                jy7Var.c = null;
                if (gt4Var2 != null) {
                    gt4Var2.a();
                    break;
                }
                break;
            default:
                jy7Var.a();
                break;
        }
        return chcVar;
    }
}
