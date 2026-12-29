// default package

import java.text.Collator;
import java.util.Comparator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class uw2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Collator b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uw2(Object obj, Collator collator, byte b) {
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
                jx2 jx2Var = (jx2) obj3;
                return collator.compare(faf.k(jx2Var.getMessagesController().b2(Long.valueOf(((zzb) obj).user_id)), true), faf.k(jx2Var.getMessagesController().b2(Long.valueOf(((zzb) obj2).user_id)), true));
            default:
                sp6 sp6Var = (sp6) obj3;
                return collator.compare(faf.k((k2d) sp6Var.f(((zzb) obj).user_id), true), faf.k((k2d) sp6Var.f(((zzb) obj2).user_id), true));
        }
    }
}
