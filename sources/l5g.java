// default package

import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class l5g implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ l5g(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                long j = yhf.h(((Integer) obj).intValue()).c0;
                long j2 = yhf.h(((Integer) obj2).intValue()).c0;
                if (j > j2) {
                    return 1;
                }
                return j < j2 ? -1 : 0;
            case 1:
                return Integer.compare(((m8g) obj).a.b, ((m8g) obj2).a.b);
            case 2:
                return Long.compare(((l8g) obj).b, ((l8g) obj2).b);
            default:
                return Long.compare(((i9g) obj2).A, ((i9g) obj).A);
        }
    }
}
