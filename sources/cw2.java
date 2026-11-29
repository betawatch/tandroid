// default package

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class cw2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cw2(Object obj, Collator collator, byte b) {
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
                rw2 rw2Var = (rw2) obj3;
                return collator.compare(nec.k(rw2Var.getMessagesController().Y1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), nec.k(rw2Var.getMessagesController().Y1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                zj6 zj6Var = (zj6) obj3;
                return collator.compare(nec.k((TLRPC.User) zj6Var.f(((TLRPC.TL_contact) obj).user_id), true), nec.k((TLRPC.User) zj6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
