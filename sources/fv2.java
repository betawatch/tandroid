// default package

import java.text.Collator;
import java.util.Comparator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fv2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fv2(Object obj, Collator collator, byte b) {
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
                uv2 uv2Var = (uv2) obj3;
                return collator.compare(iif.k(uv2Var.getMessagesController().b2(Long.valueOf(((jub) obj).user_id)), true), iif.k(uv2Var.getMessagesController().b2(Long.valueOf(((jub) obj2).user_id)), true));
            default:
                bm6 bm6Var = (bm6) obj3;
                return collator.compare(iif.k((s8d) bm6Var.f(((jub) obj).user_id), true), iif.k((s8d) bm6Var.f(((jub) obj2).user_id), true));
        }
    }
}
