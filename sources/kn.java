// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ kn(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((um2) obj2);
                spanStart2 = spanned.getSpanStart((um2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((mwb) obj2);
                spanStart2 = spanned.getSpanStart((mwb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((ct9) obj2);
                spanStart2 = spanned.getSpanStart((ct9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
