// default package

import java.util.Comparator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class dp0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Comparator b;

    public /* synthetic */ dp0(Comparator comparator, byte b) {
        this.a = b;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Comparator comparator = this.b;
        switch (b) {
            case 0:
                return comparator.compare(((qjd) obj).default_name, ((qjd) obj2).default_name);
            case 1:
                return comparator.compare(((qjd) obj).default_name, ((qjd) obj2).default_name);
            default:
                return comparator.compare(((oy2) obj).a, ((oy2) obj2).a);
        }
    }
}
