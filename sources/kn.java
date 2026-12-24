// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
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
                spanStart = spanned.getSpanStart((tm2) obj2);
                spanStart2 = spanned.getSpanStart((tm2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((vyb) obj2);
                spanStart2 = spanned.getSpanStart((vyb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((zu9) obj2);
                spanStart2 = spanned.getSpanStart((zu9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
