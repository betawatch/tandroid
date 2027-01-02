// default package

import java.text.Collator;
import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class hu2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hu2(Object obj, Collator collator, byte b) {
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
                wu2 wu2Var = (wu2) obj3;
                return collator.compare(hif.k(wu2Var.getMessagesController().b2(Long.valueOf(((ppb) obj).user_id)), true), hif.k(wu2Var.getMessagesController().b2(Long.valueOf(((ppb) obj2).user_id)), true));
            default:
                xj6 xj6Var = (xj6) obj3;
                return collator.compare(hif.k((w8d) xj6Var.f(((ppb) obj).user_id), true), hif.k((w8d) xj6Var.f(((ppb) obj2).user_id), true));
        }
    }
}
