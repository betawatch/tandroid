// default package

import java.util.Comparator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kp0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Comparator b;

    public /* synthetic */ kp0(Comparator comparator, byte b) {
        this.a = b;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Comparator comparator = this.b;
        switch (b) {
            case 0:
                return comparator.compare(((nbd) obj).default_name, ((nbd) obj2).default_name);
            case 1:
                return comparator.compare(((nbd) obj).default_name, ((nbd) obj2).default_name);
            default:
                return comparator.compare(((d03) obj).a, ((d03) obj2).a);
        }
    }
}
