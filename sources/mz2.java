// default package

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class mz2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mz2(Object obj, Collator collator, byte b) {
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
                a03 a03Var = (a03) obj3;
                return collator.compare(nee.k(a03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), nee.k(a03Var.getMessagesController().b2(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                dv6 dv6Var = (dv6) obj3;
                return collator.compare(nee.k((TLRPC.User) dv6Var.f(((TLRPC.TL_contact) obj).user_id), true), nee.k((TLRPC.User) dv6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
