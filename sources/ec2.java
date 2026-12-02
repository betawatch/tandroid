// default package

import android.text.Spanned;
import java.util.Comparator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
