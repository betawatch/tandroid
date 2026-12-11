// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ jn(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((im2) obj2);
                spanStart2 = spanned.getSpanStart((im2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((qub) obj2);
                spanStart2 = spanned.getSpanStart((qub) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((tr9) obj2);
                spanStart2 = spanned.getSpanStart((tr9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
