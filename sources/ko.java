// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ko implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ ko(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((qo2) obj2);
                spanStart2 = spanned.getSpanStart((qo2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((mod) obj2);
                spanStart2 = spanned.getSpanStart((mod) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((m0a) obj2);
                spanStart2 = spanned.getSpanStart((m0a) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
