// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ dn(Spanned spanned, byte b) {
        this.a = b;
        this.b = spanned;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int spanStart;
        int spanStart2;
        byte b = this.a;
        Spanned spanned = this.b;
        switch (b) {
            case 0:
                return Integer.compare(spanned.getSpanStart((ReplacementSpan) obj), spanned.getSpanStart((ReplacementSpan) obj2));
            case 1:
                spanStart = spanned.getSpanStart((em2) obj2);
                spanStart2 = spanned.getSpanStart((em2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((ytb) obj2);
                spanStart2 = spanned.getSpanStart((ytb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((fr9) obj2);
                spanStart2 = spanned.getSpanStart((fr9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
