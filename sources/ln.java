// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ ln(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((xn2) obj2);
                spanStart2 = spanned.getSpanStart((xn2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((p4c) obj2);
                spanStart2 = spanned.getSpanStart((p4c) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((b0a) obj2);
                spanStart2 = spanned.getSpanStart((b0a) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
