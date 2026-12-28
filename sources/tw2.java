// default package

import java.text.Collator;
import java.util.Comparator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class tw2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tw2(Object obj, Collator collator, byte b) {
        this.a = b;
        this.c = obj;
        this.b = collator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Collator collator = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                hx2 hx2Var = (hx2) obj3;
                return collator.compare(n6f.k(hx2Var.getMessagesController().b2(Long.valueOf(((rxb) obj).user_id)), true), n6f.k(hx2Var.getMessagesController().b2(Long.valueOf(((rxb) obj2).user_id)), true));
            default:
                xo6 xo6Var = (xo6) obj3;
                return collator.compare(n6f.k((qzc) xo6Var.f(((rxb) obj).user_id), true), n6f.k((qzc) xo6Var.f(((rxb) obj2).user_id), true));
        }
    }
}
