// default package

import java.util.Comparator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class p5g implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ p5g(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                long j = zhf.h(((Integer) obj).intValue()).c0;
                long j2 = zhf.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 1:
                return Integer.compare(((s8g) obj).a.b, ((s8g) obj2).a.b);
            case 2:
                return Long.compare(((r8g) obj).b, ((r8g) obj2).b);
            default:
                return Long.compare(((n9g) obj2).A, ((n9g) obj).A);
        }
    }
}
