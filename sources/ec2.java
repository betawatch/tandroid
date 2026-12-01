// default package

import android.text.Spanned;
import java.util.Comparator;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
                spanStart = spanned.getSpanStart((lrb) obj2);
                spanStart2 = spanned.getSpanStart((lrb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((ap9) obj2);
                spanStart2 = spanned.getSpanStart((ap9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
