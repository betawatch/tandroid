// default package

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class nz2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ nz2(Object obj, Collator collator, byte b) {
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
                b03 b03Var = (b03) obj3;
                return collator.compare(zfe.k(b03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), zfe.k(b03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                fv6 fv6Var = (fv6) obj3;
                return collator.compare(zfe.k((TLRPC.User) fv6Var.f(((TLRPC.TL_contact) obj).user_id), true), zfe.k((TLRPC.User) fv6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
