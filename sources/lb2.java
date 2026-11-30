// default package

import android.text.Spanned;
import java.util.Comparator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb2 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Spanned b;

    public /* synthetic */ lb2(Spanned spanned, byte b) {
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
                spanStart = spanned.getSpanStart((tk2) obj2);
                spanStart2 = spanned.getSpanStart((tk2) obj);
                break;
            case 1:
                spanStart = spanned.getSpanStart((dqb) obj2);
                spanStart2 = spanned.getSpanStart((dqb) obj);
                break;
            default:
                spanStart = spanned.getSpanStart((vn9) obj2);
                spanStart2 = spanned.getSpanStart((vn9) obj);
                break;
        }
        return spanStart - spanStart2;
    }
}
