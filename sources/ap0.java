// default package

import java.util.Comparator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap0 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Comparator b;

    public /* synthetic */ ap0(Comparator comparator, byte b) {
        this.a = b;
        this.b = comparator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        Comparator comparator = this.b;
        switch (b) {
            case 0:
                return comparator.compare(((ujd) obj).default_name, ((ujd) obj2).default_name);
            case 1:
                return comparator.compare(((ujd) obj).default_name, ((ujd) obj2).default_name);
            default:
                return comparator.compare(((ox2) obj).a, ((ox2) obj2).a);
        }
    }
}
