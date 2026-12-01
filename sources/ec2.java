// default package

import android.text.Spanned;
import java.util.Comparator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ec2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ ec2(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((ml2) obj2);
                spanStart2 = spanned.getSpanStart((ml2) obj);
                break;
            case 1:
                spanStart = spanned.getSpanStart((jrb) obj2);
                spanStart2 = spanned.getSpanStart((jrb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((yo9) obj2);
                spanStart2 = spanned.getSpanStart((yo9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
