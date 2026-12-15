// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                spanStart = spanned.getSpanStart((dwb) obj2);
                spanStart2 = spanned.getSpanStart((dwb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((ys9) obj2);
                spanStart2 = spanned.getSpanStart((ys9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
