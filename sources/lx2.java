// default package

import java.text.Collator;
import java.util.Comparator;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class lx2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lx2(Object obj, Collator collator, byte b) {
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
                yx2 yx2Var = (yx2) obj3;
                return collator.compare(moc.k(yx2Var.getMessagesController().Z1(Long.valueOf(((TLRPC.TL_contact) obj).user_id)), true), moc.k(yx2Var.getMessagesController().Z1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)), true));
            default:
                kp6 kp6Var = (kp6) obj3;
                return collator.compare(moc.k((TLRPC.User) kp6Var.f(((TLRPC.TL_contact) obj).user_id), true), moc.k((TLRPC.User) kp6Var.f(((TLRPC.TL_contact) obj2).user_id), true));
        }
    }
}
