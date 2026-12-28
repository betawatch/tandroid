// default package

import java.util.Comparator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                return comparator.compare(((t8d) obj).default_name, ((t8d) obj2).default_name);
            case 1:
                return comparator.compare(((t8d) obj).default_name, ((t8d) obj2).default_name);
            default:
                return comparator.compare(((b03) obj).a, ((b03) obj2).a);
        }
    }
}
