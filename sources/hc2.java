// default package

import android.text.Spanned;
import java.util.Comparator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ hc2(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((ql2) obj2);
                spanStart2 = spanned.getSpanStart((ql2) obj);
                break;
            case 1:
                spanStart = spanned.getSpanStart((hpb) obj2);
                spanStart2 = spanned.getSpanStart((hpb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((ym9) obj2);
                spanStart2 = spanned.getSpanStart((ym9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
