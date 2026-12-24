// default package

import android.text.Spanned;
import android.text.style.ReplacementSpan;
import java.util.Comparator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class mo implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ mo(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((zo2) obj2);
                spanStart2 = spanned.getSpanStart((zo2) obj);
                break;
            case 2:
                spanStart = spanned.getSpanStart((r6c) obj2);
                spanStart2 = spanned.getSpanStart((r6c) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((s1a) obj2);
                spanStart2 = spanned.getSpanStart((s1a) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
