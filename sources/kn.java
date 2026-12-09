// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                spanStart = spanned.getSpanStart((im2) obj2);
                spanStart2 = spanned.getSpanStart((im2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((uub) obj2);
                spanStart2 = spanned.getSpanStart((uub) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((as9) obj2);
                spanStart2 = spanned.getSpanStart((as9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
